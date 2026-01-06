package com.rifai410.myapplication

import androidx.annotation.Keep

@Keep
data class Task(
    var id: String? = null,
    var title: String? = null,
    var description: String? = null,
    var deadline: String? = null,
    var done: Boolean = false
)