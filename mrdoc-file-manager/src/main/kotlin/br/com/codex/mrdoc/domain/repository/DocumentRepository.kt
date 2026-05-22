package br.com.codex.mrdoc.domain.repository

import br.com.codex.mrdoc.domain.model.Dashboard

interface DocumentRepository {
    fun dashboard(): Dashboard
}
