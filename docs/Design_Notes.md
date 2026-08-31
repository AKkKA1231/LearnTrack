# Design Notes

## Why ArrayList instead of arrays?

The number of students, courses, and enrollments changes while the application runs. An array has a fixed length, while `ArrayList` grows automatically and provides simple `add`, `remove`, and lookup operations. This makes it suitable for an in-memory management system.

## Where are static members used?

`IdGenerator` contains static counters and methods for student, course, and enrollment IDs. There should be one shared counter for each entity type across the entire application, so these values belong to the class rather than to individual objects. The class has a private constructor because it is not meant to be instantiated.

## Where is inheritance used?

`Student` and `Trainer` inherit common identity fields from `Person`. This avoids duplicating `id`, names, email, and their accessors. Both subclasses override `getDisplayName()`. `Main` stores them as `Person` references and calls the overridden method, demonstrating basic runtime polymorphism.

## Separation of concerns

- Entity classes represent data.
- Service classes contain application rules and manage `ArrayList` collections.
- Utility classes handle reusable validation and IDs.
- Exceptions communicate expected failures clearly.
- `Main` displays menus, reads input, and calls services.
