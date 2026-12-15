import java.util.Scanner

class Menu(
    private val title: String,
    private val itemsProvider: () -> List<MenuItem>,
    private val exitTitle: String
) {
    fun show() {
        while (true) {
            val items = itemsProvider()

            println("\n$title")

            items.forEachIndexed { index, item ->
                println("$index. ${item.title}")
            }

            val exitNumber = items.size
            println("$exitNumber. $exitTitle")
            print("Выберите пункт: ")

            val choice = Scanner(System.`in`).nextLine().toIntOrNull()

            when {
                choice == null -> {
                    println("Введите число.")
                }

                choice == exitNumber -> {
                    return
                }

                choice in items.indices -> {
                    items[choice].action()
                }

                else -> {
                    println("Такого пункта нет.")
                }
            }
        }
    }
}