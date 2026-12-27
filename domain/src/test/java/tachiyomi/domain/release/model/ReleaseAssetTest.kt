package tachiyomi.domain.release.model

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class ReleaseAssetTest {
    private val arm64 = "mihonsy-1.5.0-arm64-v8a.apk"
    private val universal = "mihonsy-1.5.0-universal.apk"

    @Test
    fun prefersDedicatedBuildRegardlessOfOrder() {
        val release = Release("1.5.0", "", "", listOf("SHA256SUMS.txt", universal, arm64))
        release.getDownloadLink("arm64-v8a") shouldBe arm64
    }

    @Test
    fun fallsBackToUniversalOnOtherArchitectures() {
        val release = Release("1.5.0", "", "", listOf(arm64, "SHA256SUMS.txt", universal))
        release.getDownloadLink("x86_64") shouldBe universal
        release.getDownloadLink(null) shouldBe universal
    }
}
