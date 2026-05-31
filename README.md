# Gilded Rose starting position in Java

## Coding guidelines and mindset
- the code should work and provide the desired output (**first make it work, then make it pretty**)
- the code should be simple, readable and maintainable (**keep cognitive load low**)
- the code should be optimized. Don't execute code that is not needed (**fail/continue fast**)
- respect the **KISS principle**, solve the problem presented in the task and don't overengineer for possible future requirements
- for writing tests, please follow the **given/when/then** structure for the body and the "**when_action_thenExpectedResult**" template for the name

## Tests

```
The tests covering the Gilded Rose Kata are written in GuildedRoseTest.java.
```

### For simulating the behaviour of the code for a specific number of days, run the following command by also specifying the number of Days

For e.g. 10 days:

```
./gradlew -q text --args 10
```

You should make sure the gradle commands shown above work when you execute them in a terminal before trying to use TextTest (see below).
