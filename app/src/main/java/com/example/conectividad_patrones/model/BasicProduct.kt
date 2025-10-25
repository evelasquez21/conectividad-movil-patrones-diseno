package com.example.conectividad_patrones.model

class BasicProduct (
    val name: String,
    val basePrice: Double
) : Product {
    override fun getDescription(): String = name

    override fun getPrice(): Double = basePrice
    }