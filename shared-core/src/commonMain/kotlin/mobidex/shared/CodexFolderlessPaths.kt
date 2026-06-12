package mobidex.shared

object CodexFolderlessPaths {
    fun isFolderlessCwd(cwd: String): Boolean {
        val path = cwd.trim().trimEnd('/')
        if (path.isBlank()) return true
        val components = path.split('/').filter { it.isNotEmpty() }
        val documentsIndex = components.indexOfLast { it == "Documents" }
        val codexIndex = documentsIndex + 1
        val dateIndex = documentsIndex + 2
        val folderIndex = documentsIndex + 3
        return documentsIndex >= 0 &&
            folderIndex in components.indices &&
            codexIndex in components.indices &&
            dateIndex in components.indices &&
            components[codexIndex] == "Codex" &&
            isIsoDateFolder(components[dateIndex]) &&
            components[folderIndex].isNotEmpty()
    }

    private fun isIsoDateFolder(value: String): Boolean =
        value.length == 10 &&
            value[4] == '-' &&
            value[7] == '-' &&
            value.withIndex().all { (index, char) ->
                index == 4 || index == 7 || char.isDigit()
            }
}
