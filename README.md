# 🚖 Taxi Booking System (Java, Console-Based)

A console-based taxi booking system implemented in Java that enforces strict business rules for taxi allocation, availability, and fare calculation using a clean, layered design.

## Enforced Business Logic
- Taxis operate between fixed locations (A–F), where each adjacent location equals 5 km
- A taxi can accept a booking only if it is available at the current time (`currentTime ≥ freeTime`)
- Bookings are processed sequentially in real time; future or past reservations are not allowed
- Taxi allocation rules:
  - Select the taxi nearest to the pickup location
  - If multiple taxis are equally near, select the taxi with the lowest total earnings
  - If still tied, select by taxi ID
- Fare calculation rules:
  - ₹100 base fare for the first 5 km
  - ₹15 per km for every additional kilometer beyond 5 km
- Travel time is calculated as 1 hour per unit distance, and taxi availability is updated accordingly
- Each taxi maintains its own booking history and cumulative earnings

## Design Summary
- Layered architecture: entity, repository, service, utility, and main
- In-memory storage with no database or frameworks
- Focus on correctness, fairness, and clear state management

## How to Run
1. Open the project in a Java-supported IDE
2. Mark `src` as the source root
3. Run `TaxiBooking.java` and follow the console menu

This project emphasizes enforced business rules, predictable system behavior, and clean object-oriented design.
