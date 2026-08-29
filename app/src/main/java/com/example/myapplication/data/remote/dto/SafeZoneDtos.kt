package com.example.myapplication.data.remote.dto

/** Corpo de POST /api/safezones. */
data class SafeZoneRequest(
    val mapa: String,
    val observacao: String? = null,
    val xmin: Int,
    val ymin: Int,
    val xmax: Int,
    val ymax: Int,
)

/** Retornado por POST /api/safezones e GET /api/safezones/{mapa}. */
data class SafeZone(
    val id: Long? = null,
    val mapa: String? = null,
    val observacao: String? = null,
    /** ISO-8601 date-time. */
    val criadoEm: String? = null,
    val xmin: Int? = null,
    val ymin: Int? = null,
    val xmax: Int? = null,
    val ymax: Int? = null,
)
