package com.speakflow.app

import com.speakflow.app.data.model.RemoteAppVersion
import com.speakflow.app.engine.isUpdateAvailable
import com.speakflow.app.engine.isValidApkHeader
import com.speakflow.app.engine.normalizeVersionName
import com.speakflow.app.engine.parseRemoteVersion
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class AppUpdateManagerTest {

    @Test
    fun rootVersionJsonIsValidAndTargetsMasterApk() {
        val versionFile = File("../version.json")
        assertTrue("Expected root version.json to exist", versionFile.exists())

        val remote = parseRemoteVersion(versionFile.readText())
        assertTrue("versionCode should be >= 2", remote.versionCode >= 2)
        assertTrue("versionName should not be blank", remote.versionName.isNotBlank())
        assertTrue("apkUrl should point to master branch", remote.apkUrl.contains("/master/"))
        assertTrue("apkUrl should point to app-debug.apk", remote.apkUrl.endsWith("app-debug.apk"))
    }

    @Test
    fun isUpdateAvailableDetectsVersionCodeOrVersionNameDifference() {
        val remote = RemoteAppVersion(
            versionCode = 3,
            versionName = "3.2.0",
            apkUrl = RemoteAppVersion.DEFAULT_MASTER_APK_URL
        )
        assertTrue(isUpdateAvailable(localVersionCode = 2, localVersionName = "3.1.0-debug", remote = remote))
        assertTrue(isUpdateAvailable(localVersionCode = 3, localVersionName = "3.1.0", remote = remote))
        assertTrue(isUpdateAvailable(localVersionCode = 2, localVersionName = "3.2.0", remote = remote))

        assertEquals("3.2.0", normalizeVersionName("3.2.0-debug"))
        assertFalse(isUpdateAvailable(localVersionCode = 3, localVersionName = "3.2.0-debug", remote = remote))
        // an older build on the server would fail to install (downgrade) after a long download
        assertFalse(isUpdateAvailable(localVersionCode = 4, localVersionName = "3.3.0", remote = remote))
    }

    @Test
    fun updateStampIgnoresBuildSuffix() {
        val remote = RemoteAppVersion(versionCode = 3, versionName = "3.2.0-debug")
        assertEquals("3|3.2.0", com.speakflow.app.engine.updateStamp(remote))
    }

    @Test
    fun isValidApkHeaderAcceptsZipMagicAndRejectsLfsPointer() {
        assertTrue(isValidApkHeader(byteArrayOf(0x50, 0x4B, 0x03, 0x04)))
        assertFalse(isValidApkHeader("version https://git-lfs.github.com/spec/v1\n".toByteArray()))
        assertFalse(isValidApkHeader("<!DOCTYPE html>".toByteArray()))
        assertFalse(isValidApkHeader(byteArrayOf(0x50)))
    }
}
