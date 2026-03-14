package com.example.calculator

open class CalculatorOperations(val symbol: String) {
    object Add : CalculatorOperations("+")
    object Subtract : CalculatorOperations("-")
    object Multiply : CalculatorOperations("×")
    object Division : CalculatorOperations("/")

}