package br.com.codex.mrdoc.presentation.viewmodel

import br.com.codex.mrdoc.application.usecase.ListDashboardUseCase
import br.com.codex.mrdoc.domain.model.Dashboard

class DashboardViewModel(
    private val listDashboardUseCase: ListDashboardUseCase
) {
    fun load(): Dashboard = listDashboardUseCase.execute()
}
