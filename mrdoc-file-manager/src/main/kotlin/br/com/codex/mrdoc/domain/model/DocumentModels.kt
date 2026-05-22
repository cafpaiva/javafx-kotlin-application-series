package br.com.codex.mrdoc.domain.model

import java.time.LocalDate

@JvmInline
value class FileSize private constructor(val megabytes: Int) {
    companion object {
        fun ofMegabytes(value: Int): FileSize {
            require(value >= 0) { "File size cannot be negative." }
            return FileSize(value)
        }
    }

    fun display(): String = if (megabytes >= 1024) {
        "${megabytes / 1024} GB"
    } else {
        "$megabytes MB"
    }
}

enum class FileType(val label: String, val accentClass: String) {
    PDF("PDF", "accent-red"),
    IMAGE("IMG", "accent-teal"),
    ARCHIVE("ZIP", "accent-yellow"),
    PRESENTATION("PPT", "accent-orange"),
    DOCUMENT("DOC", "accent-blue")
}

data class DocumentFile(
    val id: String,
    val name: String,
    val type: FileType,
    val size: FileSize,
    val lastEdit: LocalDate,
    val description: String,
    val keywords: List<String>
)

data class FolderSummary(
    val id: String,
    val name: String,
    val totalFiles: Int,
    val accentClass: String
)

data class StorageQuota(
    val usedGigabytes: Double,
    val totalGigabytes: Double
) {
    val usagePercent: Double
        get() = if (totalGigabytes == 0.0) 0.0 else usedGigabytes / totalGigabytes
}

data class Dashboard(
    val userName: String,
    val quota: StorageQuota,
    val folders: List<FolderSummary>,
    val recentFiles: List<DocumentFile>,
    val highlightedFile: DocumentFile
)
