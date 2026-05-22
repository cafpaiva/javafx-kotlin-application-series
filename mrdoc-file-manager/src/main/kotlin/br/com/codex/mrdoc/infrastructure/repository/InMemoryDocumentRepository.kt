package br.com.codex.mrdoc.infrastructure.repository

import br.com.codex.mrdoc.domain.model.Dashboard
import br.com.codex.mrdoc.domain.model.DocumentFile
import br.com.codex.mrdoc.domain.model.FileSize
import br.com.codex.mrdoc.domain.model.FileType
import br.com.codex.mrdoc.domain.model.FolderSummary
import br.com.codex.mrdoc.domain.model.StorageQuota
import br.com.codex.mrdoc.domain.repository.DocumentRepository
import java.time.LocalDate

class InMemoryDocumentRepository : DocumentRepository {
    override fun dashboard(): Dashboard {
        val files = listOf(
            DocumentFile(
                id = "file-1",
                name = "Gustavia entertainment productivity",
                type = FileType.ARCHIVE,
                size = FileSize.ofMegabytes(252),
                lastEdit = LocalDate.of(2021, 6, 10),
                description = "A compact productivity archive for shared entertainment assets.",
                keywords = listOf("archive", "workflow", "assets")
            ),
            DocumentFile(
                id = "file-2",
                name = "Nauru-6015 small fighter left gender",
                type = FileType.IMAGE,
                size = FileSize.ofMegabytes(5),
                lastEdit = LocalDate.of(2021, 6, 9),
                description = "Reference image set for the Nauru campaign.",
                keywords = listOf("image", "campaign", "reference")
            ),
            DocumentFile(
                id = "file-3",
                name = "Licence Agreement on Waterfall INC",
                type = FileType.PDF,
                size = FileSize.ofMegabytes(12),
                lastEdit = LocalDate.of(2021, 6, 9),
                description = "It is a long established fact that a reader will be distracted by readable content when looking at its layout.",
                keywords = listOf("pdf", "credit", "disagree", "sight", "therapist", "enfix", "kettle")
            ),
            DocumentFile(
                id = "file-4",
                name = "Socio respectively 366996",
                type = FileType.PRESENTATION,
                size = FileSize.ofMegabytes(43),
                lastEdit = LocalDate.of(2021, 6, 8),
                description = "Executive deck with social trend metrics.",
                keywords = listOf("slides", "social", "metrics")
            )
        )

        return Dashboard(
            userName = "Amine",
            quota = StorageQuota(45.5, 50.0),
            folders = listOf(
                FolderSummary("folder-1", "Assets", 147, "accent-yellow"),
                FolderSummary("folder-2", "Analytics", 17, "accent-slate"),
                FolderSummary("folder-3", "Marketing", 57, "accent-purple"),
                FolderSummary("folder-4", "Images", 257, "accent-teal")
            ),
            recentFiles = files,
            highlightedFile = files[2]
        )
    }
}
