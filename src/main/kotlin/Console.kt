import java.util.Scanner

class Console {
    private val scanner = Scanner(System.`in`)

    fun readNonBlank(message: String): String {
        while (true) {
            print(message)
            val value = scanner.nextLine().trim()

            if (value.isNotBlank()) {
                return value
            }

            println("Значение не должно быть пустым")
        }
    }
}