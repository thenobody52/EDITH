package com.example.data.model

data class IndexedSymbol(
    val symbolName: String,
    val kind: String, // Class, Interface, Function, Enum
    val filePath: String,
    val lineNum: Int
)

data class CodebaseArchitectureSummary(
    val rootName: String,
    val totalFiles: Int,
    val fileTreeSummary: String,
    val mainModules: List<String>,
    val symbols: List<IndexedSymbol>,
    val estimatedTotalTokens: Int
)
