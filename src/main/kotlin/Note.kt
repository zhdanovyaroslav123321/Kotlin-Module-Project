class Note(private var contents: String, parent: Tree?): Tree(parent) {
    override fun GetContents(): List<String> = listOf(contents)
    override fun AddNewBranch(name: String, branch: Tree): Boolean = false
    override fun AddContents(contents: String): Boolean {
        this.contents = contents
        return true
    }

    override val type = Type.FINAL
}