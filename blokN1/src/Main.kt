//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how GIGA IDE suggests fixing it.
    var amount: Int = 1234
    val commission: Double = 0.027
    var tax =amount*commission
    val betmoney: Int=35

    if (tax<betmoney){
        println("Cумма за перевод составляет: ${tax}")

    } else {
        println("Cумма за перевод составляет: ${betmoney}")

    }
    }
