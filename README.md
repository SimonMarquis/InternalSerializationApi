# InternalSerializationApi

Adding `com.google.dagger:hilt-android` as a dependency will flag all `@Serializable` with an opt-in with error-level severity:

```
This declaration is opt-in and its usage should be marked with `@kotlinx.serialization.InternalSerializationApi` or `@OptIn(markerClass = kotlinx.serialization.InternalSerializationApi.class)`
Add '@kotlinx.serialization.InternalSerializationApi' annotation to containing class '$serializer'
```
