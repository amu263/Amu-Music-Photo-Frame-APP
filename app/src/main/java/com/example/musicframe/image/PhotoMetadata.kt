package com.example.musicframe.image

data class PhotoMetadata(
    val createdDateTime: String?,
    val latitude: Double?,
    val longitude: Double?,
    val altitude: Double? = null,
    val deviceModel: String?,
    val isMotionPhoto: Boolean = false,
    val motionVideoOffset: Long? = null,
    val locationText: String? = null,
    val focalLength: String? = null,
    val aperture: String? = null,
    val exposureTime: String? = null,
    val iso: String? = null
) {
    fun getCameraInfoText(): String? {
        val parts = mutableListOf<String>()
        focalLength?.let { parts += it }
        aperture?.let { parts += it }
        exposureTime?.let { parts += it }
        iso?.let { parts += "ISO$it" }
        return parts.joinToString("  ").takeIf { it.isNotBlank() }
    }

    private fun Double.format(pattern: String) = String.format(pattern, this)
}