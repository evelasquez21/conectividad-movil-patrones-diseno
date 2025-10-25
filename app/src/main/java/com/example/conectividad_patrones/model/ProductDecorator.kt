package com.example.conectividad_patrones.model

abstract class ProductDecorator(protected  val wrapperProduct: Product) : Product {
    // Llamada al objeto envuelto
    override fun getDescription(): String = wrapperProduct.getDescription()
    override fun getPrice(): Double = wrapperProduct.getPrice()
}

// Garantia
class ExtendendWarrantyDecorator(product: Product) : ProductDecorator(product){

    override fun getDescription(): String {
        return "${super.getDescription()} + Garantía Extendida"
    }

    override fun getPrice(): Double {
        return super.getPrice() * 1.10
    }
}
// Papel de regalo
class GiftWrapDecorator(product: Product) : ProductDecorator(product) {

    override fun getDescription(): String {
        return "${ super.getDescription() } + Envoltura de regalo"
    }

    override fun getPrice(): Double {
        return super.getPrice() + 5
    }
}