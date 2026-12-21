package app.aemu.update

/** VManager: update APKs are published as VManager-<version>.apk for this package only. GPL-3.0; see NOTICE.md. */
object UpdateAssetPolicy {
    const val PACKAGE = "com.ducknet53.vmanager"

    fun matches(name: String, applicationId: String): Boolean =
        applicationId == PACKAGE && name.startsWith("VManager-", ignoreCase = true) &&
            name.endsWith(".apk", ignoreCase = true)
}
