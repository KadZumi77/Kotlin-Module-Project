fun main(args: Array<String>) {
    val archives = mutableListOf<Archive>()
    val input = Console()

    MenuArchives(archives, input).show()

    println("Процесс завершён!")
}