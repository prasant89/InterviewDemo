package com.prasant.interviewdemo

fun main() {

    repeat(1000) {
        normalExecute { println("Normal Function $it") }
        inlineExecute { println("Inline function $it") }
    }

    fun callApi(apiName: String, onSucess: (String) -> Unit, onError: (String) -> Unit) {
        println("Calling $apiName API...")
        // Simulating API response
        val isSuccess = true
        if (isSuccess) {
            onSucess("API call successful")
        } else {
            onError("API call failed")
        }
    }

    callApi(
        apiName = "Login",
        onSucess = { responces -> println("Login Response: $responces") },
        onError = { responces -> println("Login Error: $responces") })
    callApi(
        apiName = "Payment",
        onSucess = { responces -> println("Payment Response: $responces") },
        onError = { responces -> println("Payment Error: $responces") })

    callApi(
        apiName = "Profile",
        onSucess = { responces -> println("Profile Response: $responces") },
        onError = { responces -> println("Profile Error: $responces") })
}

fun normalExecute(action: () -> Unit) {
    action()
}

inline fun inlineExecute(operation: () -> Unit) {
    operation()
}

fun allScopeFunction() {
    var name = "Prasant"
    var result = name.let {
        it.uppercase()
    }
    println(result)

    val transaction = Transaction(121, 200.00)
    var resultRun = transaction.run {
        tranctionId + transactionAmount
    }
    println(resultRun)

    val user = User().apply {
        "Prasant"
        36
    }
    println(user.name)

}

data class Transaction(val tranctionId: Int, val transactionAmount: Double)
data class User(val name: String = "", var age: Int = 0)