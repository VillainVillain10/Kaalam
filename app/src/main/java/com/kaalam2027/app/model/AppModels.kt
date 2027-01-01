package com.kaalam2027.app.model

enum class AppLanguage(val label: String) {
    TAMIL("தமிழ்"),
    ENGLISH("English"),
    TANGLISH("Tanglish")
}

enum class GlassPreset(val label: String) {
    LIQUID("Liquid Glass"),
    FROSTED("Frosted"),
    SOLID("Solid"),
    CUSTOM("Custom")
}

enum class AccentTheme(val label: String) {
    GOLD_TEAL("Temple Gold + Teal"),
    EMERALD("Emerald"),
    OCEAN_BLUE("Ocean Blue"),
    MAROON("Classic Maroon")
}

enum class UserMode(val label: String) {
    FAMILY("Family"),
    STUDENT("Student"),
    ASPIRANT("Govt Aspirant")
}

enum class WeatherAlertLevel(val code: String, val labelTa: String, val labelEn: String) {
    NONE("NONE", "எச்சரிக்கை இல்லை", "No Alert"),
    YELLOW("YELLOW", "மஞ்சள் எச்சரிக்கை", "Yellow Alert"),
    ORANGE("ORANGE", "ஆரஞ்சு எச்சரிக்கை", "Orange Alert"),
    RED("RED", "சிவப்பு எச்சரிக்கை", "Red Alert")
}

data class TnDistrict(
    val code: String,
    val nameEn: String,
    val nameTa: String,
    val region: String,
    val lat: Double,
    val lon: Double,
    val market: String,
    val coastal: Boolean
)

data class TamilDateInfo(
    val tamilYearTa: String,
    val tamilYearEn: String,
    val thiruvalluvarYear: Int,
    val masamTa: String,
    val masamEn: String,
    val dayOfMonth: Int,
    val tithiTa: String,
    val nakshatraTa: String,
    val rahuKalam: String,
    val yamagandam: String,
    val kuligai: String,
    val nallaNeram: String
)

data class LocalContact(
    val role: String,
    val name: String,
    val phone: String
)

data class PriceEntry(
    val itemTa: String,
    val itemEn: String,
    val unit: String,
    val rate: Double,
    val delta: Double
)
