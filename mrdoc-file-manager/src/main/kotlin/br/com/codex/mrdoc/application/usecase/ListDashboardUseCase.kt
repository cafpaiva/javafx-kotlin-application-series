package br.com.codex.mrdoc.application.usecase

import br.com.codex.mrdoc.domain.model.Dashboard
import br.com.codex.mrdoc.domain.repository.DocumentRepository

class ListDashboardUseCase(
    private val documentRepository: DocumentRepository
) {
    fun execute(): Dashboard = documentRepository.dashboard()
}
