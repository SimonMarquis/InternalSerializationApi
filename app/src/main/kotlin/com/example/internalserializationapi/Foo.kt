package com.example.internalserializationapi

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
public class Foo(
    @SerialName("foo") val foo: String,
)
