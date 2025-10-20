package calculator

import camp.nextstep.edu.missionutils.Console

fun main() {
    println("덧셈할 문자열을 입력해 주세요.")
    val input = Console.readLine()
    val result = if (input.isEmpty()) {
        0
    } else {
        calculate(input)
    }

    println("결과 : $result")
}

private fun calculate(input: String): Int {
    // custom delimiter
    if (input.startsWith("//")) {
        val delimiterEndIndex = input.indexOf("\\n")
        var skipLength = 2

        val customDelimiter = input.substring(2, delimiterEndIndex)
        val numbersString = input.substring(delimiterEndIndex + skipLength)

        val numbers = numbersString.split(customDelimiter)
        return numbers.sumOf { it.toInt() }
    }
    // basic delimiter
    val numbers = input.split(",", ":")
    return numbers.sumOf { it.toInt() }
}
