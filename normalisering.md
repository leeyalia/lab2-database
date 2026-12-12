## Original data (unnormalized)
| rental_number | date | customer details | film title | running time |
|---|---|---|---|---|
| 101 | 2026-11-01 | Anna Berg, anna@example.com, 070-1111111 | Stjärnresan | 119 min |
| 102 | 2026-11-02 | Erik Lind, erik@example.com, 070-2222222 | Månjakten | 99 min |
| 103 | 2026-11-05 | Anna Berg, anna@example.com, 070-1111111 | Månjakten | 99 min |

**Problems:**
- The customer cell holds three separate facts.
- Anna's data is repeated in rows 101 and 103. If her phone number or email address change, it need to be updated in 
two places.
- The film "Månjakten" and its running time are repeated in rows 102 and 103.

## Step 1: Split the customer cell
| rental_number | date | name | email | phone | film title | running time |
|---|---|---|---|---|---|---|
| 101 | 2026-11-01 | Anna Berg | anna@example.com | 070-1111111 | Stjärnresan | 119 min |
| 102 | 2026-11-02 | Erik Lind | erik@example.com | 070-2222222 | Månjakten | 99 min |
| 103 | 2026-11-05 | Anna Berg | anna@example.com | 070-1111111 | Månjakten | 99 min |
Each cell now holds one value but customer and film data are still repeated.

## Step 2: Separate the customers into an individual table
| customer_id (PK) | name | email | phone |
|---|---|---|---|
| 1 | Anna Berg | anna@example.com | 070-1111111 |
| 2 | Erik Lind | erik@example.com | 070-2222222 |

## Step 3: Update the rental table with the customer id as a reference
| rental_number | date | customer_id (FK) | film title | running time |
|---|---|---|---|---|
| 101 | 2026-11-01 | 1 | Stjärnresan | 119 min |
| 102 | 2026-11-02 | 2 | Månjakten | 99 min |
| 103 | 2026-11-05 | 1 | Månjakten | 99 min |

Anna's contact details are now stored once. Changing her phone number is a single update.
However, film title and running time are still repeated.

## Step 4: Separate the films into its own table
| film_id (PK) | title | running time |
|---|---|---|
| 1 | Stjärnresan | 119 min |
| 2 | Månjakten | 99 min |

## Step 5: Update the rental table
| rental_number | date | customer_id (FK) | film_id (FK) |
|---|---|---|---|
| 101 | 2026-11-01 | 1 | 1 |
| 102 | 2026-11-02 | 2 | 2 |
| 103 | 2026-11-05 | 1 | 2 |
Each film's running time is stored once.
Nothing that is repeated now. Each table holds one kind of fact.

## Step 6: Choose keys
- **customer_id** is an auto-generated primary key. Email addresses could change, so using a number keeps the table 
stable. The email is still `UNIQUE`, because the assignment says it identifies the customer.
- **film_id** is an auto-generated primary key. The title is `UNIQUE`, because the assignment says the title 
identifies the film.
- **rental_number** is the primary key of the rental table, since it already identifies each rental.
- **customer_id** and **film_id** in the rental table are foreign keys. They link each rental to one customer 
and one film.


## Relationships:
- **customer → rental:** one-to-many. One customer can have many rentals, and each rental belongs to exactly one customer.
- **film → rental:** one-to-many. One film can appear in many rentals, and each rental is for exactly one film.


## SQL for the final structure

```sql
CREATE TABLE customer (
    customer_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(20)
);

CREATE TABLE film (
    film_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100) NOT NULL UNIQUE,
    running_time INT NOT NULL
);

CREATE TABLE rental (
    rental_number INT PRIMARY KEY,
    rental_date DATE NOT NULL,
    customer_id INT NOT NULL,
    film_id INT NOT NULL,
    FOREIGN KEY (customer_id) REFERENCES customer(customer_id),
    FOREIGN KEY (film_id) REFERENCES film(film_id)
);
```

## Check all information is still there

```sql
SELECT r.rental_number, r.rental_date, c.name, c.email, c.phone,
       f.title, f.running_time
FROM rental r
JOIN customer c ON r.customer_id = c.customer_id
JOIN film f ON r.film_id = f.film_id
ORDER BY r.rental_number;
```
![checking result](image/normalization.png)


## Summary

The original table mixed three kinds of facts: rentals, customers and films. Splitting them into three tables means 
each fact is stored once. The keys let the tables be joined back together, as the check query shows.