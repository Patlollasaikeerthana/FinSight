package com.saikeerthana.finsight

import javax.inject.Inject

class Greeter @Inject constructor() {

    fun getString(): String {
        return "Barabar"
    }
}