package com.schmitzzr.geostudy.presentation.common

data class CountryUi(
    val code: String = "",
    val name: String = "",
    val capital: String = "",
    val population: Long = 0L,
    val flagImgUrl: String = ""
) {
    override fun toString(): String {
        return "CountryUi(code='$code', name='$name', capital='$capital', population=$population, flagImgUrl='$flagImgUrl')"
    }
}