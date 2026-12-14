open class Tree(private val parent: Tree?) {
    open fun GetElement(name: String): Tree? = null
    fun GetParent() = parent
    fun GetType() = type
    open fun AddNewBranch(name: String, branch: Tree): Boolean = false
    open fun AddContents(contents: String): Boolean = false
    open fun GetContents(): List<String> = listOf<String>()

    protected open val type = Type.DEFAULT
    protected val branches = mutableMapOf<String, Tree>()

    enum class Type(val code: Int) {
        DEFAULT(-1),
        BRANCHING(0),
        FINAL(1)
    }
}