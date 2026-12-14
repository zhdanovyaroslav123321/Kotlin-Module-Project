import java.util.Scanner

class InputHandler(var stem: Tree) {
    private val scanner = Scanner(System.`in`)
    private val exitCommand = "завершить"

    private fun ReadNextCommand(): Boolean {
        val nextCommand = scanner.nextLine().lowercase().trim()

        if (nextCommand == exitCommand) {
            return false
        }

        val nextAction: (() -> ((String) -> Boolean)?)? = if(actions.containsKey(nextCommand)) actions.get(nextCommand) else null

        if(nextAction != null) {
            val namingAction = nextAction()
            if(namingAction != null) {
                var name = scanner.nextLine().trim()
                while (name == "") {
                    println("Введена пустая строка")
                    println("Введите другие данные:")
                    name = scanner.nextLine().trim()
                }
                if(!namingAction(name)) {
                    println("Не удалось выполнить действие")
                }
            }
            println("Введите следующую команду:")
            return true
        }

        println("Неизвестная команда")
        return true
    }

    fun Start() {
        println("Приложение «Заметки» готово к работе. Введите команду:")
        println("[содержимое - показывает текст заметки или содержимое папки]")
        println("[назад - вернуться на шаг назад]")
        println("[создать папку - создать новую папку (если открыта другая папка)]")
        println("[создать заметку - создать новую заметку (если открыта папка)]")
        println("[редактировать - заменить текущий текст на новый, старый удаляется (если открыта заметка)]")
        println("[открыть - открыть папку или заметку по ее имени]")
        println("[завершить - выйти из приложения]")

        while(ReadNextCommand()) {}
    }

    private val actions = mutableMapOf<String, () -> ((String) -> Boolean)?>(
        "содержимое" to {println(stem.GetContents()); null},
        "назад" to {stem = if(stem.GetParent() != null) stem.GetParent()!! else stem; null},
        "создать папку" to {println("Введите название папки:"); actionsWithName["name_folder"]},
        "создать заметку" to {println("Введите название заметки:"); actionsWithName["name_note"]},
        "редактировать" to {println("Введите текст заметки:"); actionsWithName["create_note_body"]},
        "открыть" to {println("Введите название папки или заметки:"); actionsWithName["open"]}
    )


    private val actionsWithName = mutableMapOf<String, (String) -> Boolean>(
        "name_folder" to {name -> stem.AddNewBranch(name, Archive(stem))},
        "name_note" to {name -> stem.AddNewBranch(name, Note("", stem))},
        "create_note_body" to {name -> stem.AddContents(name)},
        "open" to {name ->
            if(stem.GetElement(name) != null ){
                stem = stem.GetElement(name)!!
                true
            } else {
                false
            }}
    )
}