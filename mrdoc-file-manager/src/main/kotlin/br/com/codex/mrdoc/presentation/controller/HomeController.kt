package br.com.codex.mrdoc.presentation.controller

import br.com.codex.mrdoc.application.usecase.ListDashboardUseCase
import br.com.codex.mrdoc.domain.model.Dashboard
import br.com.codex.mrdoc.domain.model.DocumentFile
import br.com.codex.mrdoc.domain.model.FolderSummary
import br.com.codex.mrdoc.infrastructure.repository.InMemoryDocumentRepository
import br.com.codex.mrdoc.presentation.viewmodel.DashboardViewModel
import javafx.fxml.FXML
import javafx.geometry.Pos
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.ProgressBar
import javafx.scene.control.TextField
import javafx.scene.layout.HBox
import javafx.scene.layout.TilePane
import javafx.scene.layout.VBox
import java.time.format.DateTimeFormatter
import java.util.Locale

class HomeController {
    @FXML private lateinit var usedLabel: Label
    @FXML private lateinit var quotaLabel: Label
    @FXML private lateinit var quotaProgress: ProgressBar
    @FXML private lateinit var greetingLabel: Label
    @FXML private lateinit var searchField: TextField
    @FXML private lateinit var folderPane: TilePane
    @FXML private lateinit var recentFilesBox: VBox
    @FXML private lateinit var previewIcon: Label
    @FXML private lateinit var previewTitle: Label
    @FXML private lateinit var previewMeta: Label
    @FXML private lateinit var previewDescription: Label
    @FXML private lateinit var previewKeywords: Label
    @FXML private lateinit var uploadButton: Button

    private val viewModel = DashboardViewModel(
        ListDashboardUseCase(InMemoryDocumentRepository())
    )
    private val dateFormatter = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.US)

    @FXML
    fun initialize() {
        val dashboard = viewModel.load()
        bindDashboard(dashboard)
        searchField.textProperty().addListener { _, _, query -> filterFiles(dashboard, query.orEmpty()) }
        uploadButton.setOnAction { uploadButton.text = "Ready to upload" }
    }

    private fun bindDashboard(dashboard: Dashboard) {
        greetingLabel.text = "Hello ${dashboard.userName}, welcome!"
        usedLabel.text = "${dashboard.quota.usedGigabytes} GB"
        quotaLabel.text = "${dashboard.quota.totalGigabytes.toInt()} GB"
        quotaProgress.progress = dashboard.quota.usagePercent

        folderPane.children.setAll(dashboard.folders.map(::createFolderCard))
        recentFilesBox.children.setAll(dashboard.recentFiles.map(::createFileRow))
        bindPreview(dashboard.highlightedFile)
    }

    private fun filterFiles(dashboard: Dashboard, query: String) {
        val normalizedQuery = query.trim().lowercase()
        val files = if (normalizedQuery.isBlank()) {
            dashboard.recentFiles
        } else {
            dashboard.recentFiles.filter { it.name.lowercase().contains(normalizedQuery) }
        }
        recentFilesBox.children.setAll(files.map(::createFileRow))
    }

    private fun createFolderCard(folder: FolderSummary): HBox {
        val icon = Label(folder.name.take(1).uppercase())
        icon.styleClass.addAll("folder-icon", folder.accentClass)

        val title = Label(folder.name)
        title.styleClass.add("folder-title")
        val count = Label("${folder.totalFiles} Files")
        count.styleClass.add("muted")

        val menu = Label("...")
        menu.styleClass.add("menu-dots")

        val copy = VBox(title, count)
        copy.alignment = Pos.CENTER_LEFT
        copy.spacing = 2.0

        return HBox(icon, copy, menu).apply {
            alignment = Pos.CENTER_LEFT
            spacing = 14.0
            styleClass.add("folder-card")
        }
    }

    private fun createFileRow(file: DocumentFile): HBox {
        val icon = Label(file.type.label)
        icon.styleClass.addAll("file-chip", file.type.accentClass)

        val name = Label(file.name)
        name.styleClass.add("file-name")
        val size = Label(file.size.display())
        size.styleClass.add("file-cell")
        val lastEdit = Label(file.lastEdit.format(dateFormatter))
        lastEdit.styleClass.add("file-cell")
        val menu = Label("...")
        menu.styleClass.add("menu-dots")

        return HBox(icon, name, size, lastEdit, menu).apply {
            alignment = Pos.CENTER_LEFT
            spacing = 16.0
            styleClass.add("file-row")
            setOnMouseClicked { bindPreview(file) }
        }
    }

    private fun bindPreview(file: DocumentFile) {
        previewIcon.text = file.type.label
        previewIcon.styleClass.setAll("preview-icon", file.type.accentClass)
        previewTitle.text = file.name
        previewMeta.text = "${file.size.display()}, ${file.lastEdit.format(dateFormatter)}"
        previewDescription.text = file.description
        previewKeywords.text = file.keywords.joinToString(" / ")
    }
}
