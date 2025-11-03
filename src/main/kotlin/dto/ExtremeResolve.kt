package com.jv1ctor.dto

import org.example.data.Stations

data class ExtremeResolve(
    val maximals: MutableList<Stations>,
    val minimals: MutableList<Stations>,
    val maxs: MutableList<Stations>,
    val mins: MutableList<Stations>,
)
