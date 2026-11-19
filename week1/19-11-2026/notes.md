# 19 Nov 2026 - Optional and Date/Time API

## Optional
- A container that may or may not hold a value. Used to avoid `NullPointerException`.
- Create: `Optional.of(x)` (x must not be null), `Optional.ofNullable(x)`, `Optional.empty()`.
- Check: `isPresent()`, `isEmpty()`.
- Use the value: `ifPresent()`, `ifPresentOrElse()`.
- Defaults: `orElse(value)` (always evaluated), `orElseGet(supplier)` (lazy), `orElseThrow()`.
- Transform: `map()`, `flatMap()`, `filter()`.
- Use it as a return type, not for fields or method parameters.

## java.time
- `LocalDate` (date only), `LocalTime` (time only), `LocalDateTime` (both).
- Objects are immutable: `plusDays()` returns a new object.
- `Period` = difference in years/months/days. `Duration` = difference in hours/minutes/seconds.
- `ChronoUnit.DAYS.between(a, b)` for a simple count.
- `DateTimeFormatter.ofPattern("dd-MM-yyyy")` to format and parse.
