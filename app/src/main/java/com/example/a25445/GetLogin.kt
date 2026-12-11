package com.example.a25445

class GetLogin(val Log: String, val pw: String) {

    fun logs(): Boolean {
        var check = false
        if (Log.length > 10) {
            check = true
        }
        return check
    }
    fun isSameAsPassword(): Boolean {
        return Log == pw
    }
    fun checkPassword(): Boolean {
        var check = false
        if (pw.length > 10 && pw.any { it.isUpperCase() } && pw.any { it.isDigit() }) {
            check = true
        }
        return check
    }
}