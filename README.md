Requirements

- An endpoint to create an article with the following fields: title, author, content, publishingDate.
- All fields are mandatory.
- title must not exceed 100 characters.
- publishingDate must follow the ISO 8601 format (e.g. 2025-01-13T15:30:00Z).
- Article listing results must be paginated.
- A statistics endpoint must be accessible only by admins and return the count of published articles on a daily basis for the last 7 days.
- The functionality must be covered with tests (unit and integration).
