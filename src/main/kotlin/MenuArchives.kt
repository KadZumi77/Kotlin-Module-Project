class MenuArchives(
    private val archives: MutableList<Archive>,
    private val input: Console
) {
    fun show() {
        val menu = Menu(
            title = "Список архивов:",
            itemsProvider = {
                val items = mutableListOf<MenuItem>()

                items.add(
                    MenuItem("Создать архив") {
                        val title = input.readNonBlank(
                            "Введите название архива: "
                        )

                        archives.add(Archive(title))
                        println("Архив «$title» создан.")
                    }
                )

                archives.forEach { archive ->
                    items.add(
                        MenuItem(archive.title) {
                            MenuNotes(archive, input).show()
                        }
                    )
                }

                items
            },
            exitTitle = "Выход"
        )

        menu.show()
    }
}