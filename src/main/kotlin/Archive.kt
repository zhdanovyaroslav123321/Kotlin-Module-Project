class Archive(parent: Tree?) : Tree(parent) {
    override fun GetElement(name: String): Tree? {
        if (branches.containsKey(name)) {
            return branches[name]
        }
        return null
    }
    override fun AddNewBranch(name: String, branch: Tree): Boolean {
        if (GetElement(name) == null) {
            branches.put(name, branch)
            return true
        }
        return false
    }
    fun GetInnerArchives(): ArrayList<String> {
        return GetContentsByType(Type.BRANCHING)
    }

    fun GetInnerNotes(): ArrayList<String> {
        return GetContentsByType(Type.FINAL)
    }

    override fun GetContents(): List<String> {
        return GetInnerArchives().map{element -> "Папка: " + element} +
                GetInnerNotes().map{element -> "Заметка: " + element}
    }

    private fun GetContentsByType(type: Type): ArrayList<String> {
        val result = arrayListOf<String>()
        for((key, element) in branches) {
            if (element.GetType() == type) {
                result.add(key)
            }
        }
        return result
    }

    override val type = Type.BRANCHING
}