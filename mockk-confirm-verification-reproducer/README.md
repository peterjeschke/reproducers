# MockK confirm verification

See the two files in `src/test/kotlin`.

- Run this reproducer with `gradlew test`
- You should see `B_MockkWithExtension` fail
- If you run the tests on their own they will both succeed

The reason is that `A_MockkWithoutExtension` does a manual mock and does not have the `MockKExtension` enabled that makes sure to clear the mock.
Next, `B_MockkWithExtension` runs with a `@ConfirmVerification` but picks up the mock from `A_MockkWithoutExtension` and sees that the mock from there was not
verified.

If you don't observe the failing build, make sure that `A_MockkWithoutExtension` is run first.

## Expected behavior

`B_MockkWithExtension` should be completely standalone and not fail due to what happened in the test before.
`MockKExtension` and `@ConfirmVerification` should separate the tests from each other.