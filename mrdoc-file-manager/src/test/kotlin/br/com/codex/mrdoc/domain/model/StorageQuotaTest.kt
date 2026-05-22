package br.com.codex.mrdoc.domain.model

import kotlin.test.Test
import kotlin.test.assertEquals

class StorageQuotaTest {
    @Test
    fun `calculates usage percent`() {
        val quota = StorageQuota(45.5, 50.0)

        assertEquals(0.91, quota.usagePercent)
    }

    @Test
    fun `zero total quota avoids division by zero`() {
        val quota = StorageQuota(10.0, 0.0)

        assertEquals(0.0, quota.usagePercent)
    }
}
