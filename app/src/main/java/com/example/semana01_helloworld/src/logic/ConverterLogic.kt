package com.example.semana01_helloworld.src.logic

enum class ConvertionType(val label: String){
    CM_TO_M("CM to M"),
    CM_TO_KM("CM to KM"),
    M_TO_CM("M to CM"),
    M_TO_KM("M to KM"),
    KM_TO_CM("KM to CM"),
    KM_TO_M("KM to M")
}

data class ConversionResult(val value: Double, val unit: String)

fun safeConvert(typeLabel: String, value: Double): Result<Double>{
    return try{
        val typeEnum = ConvertionType.entries.find { it.label == typeLabel }
            ?: throw IllegalArgumentException("Tipo de conversão inválido")

        val result = selectTypeConvertion(typeEnum, value)

        Result.success(result)
    } catch (e: Exception){
        Result.failure(e)
    }
}

fun selectTypeConvertion(type: ConvertionType, value: Double): Double{
    return when (type) {
        ConvertionType.CM_TO_M -> convertCentimetersToMeters(value)
        ConvertionType.CM_TO_KM -> convertCentimetersToKilometers(value)
        ConvertionType.M_TO_CM -> convertMeterToCentimeters(value)
        ConvertionType.M_TO_KM -> convertMeterToKilometers(value)
        ConvertionType.KM_TO_CM -> convertKilometersToCentimeters(value)
        ConvertionType.KM_TO_M -> convertKilometersToMeters(value)
    }
}

fun convertCentimetersToMeters(value: Double): Double{
    return value/100
}

fun convertCentimetersToKilometers(value: Double):Double{
    return value/100000
}

fun convertMeterToCentimeters(value: Double): Double{
    return value * 100
}

fun convertMeterToKilometers(value: Double): Double{
    return value/1000
}

fun convertKilometersToMeters(value: Double): Double{
    return value * 1000
}

fun convertKilometersToCentimeters(value: Double): Double{
    return value * 100000
}