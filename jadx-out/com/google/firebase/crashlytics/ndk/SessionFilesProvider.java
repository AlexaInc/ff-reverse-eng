package com.google.firebase.crashlytics.ndk;

/* loaded from: /home/user/ff_apk/classes3.dex */
class SessionFilesProvider implements s5.g {
    private final com.google.firebase.crashlytics.ndk.SessionFiles sessionFiles;

    SessionFilesProvider(com.google.firebase.crashlytics.ndk.SessionFiles sessionFiles) {
        this.sessionFiles = sessionFiles;
    }

    @Override // s5.g
    public java.io.File getAppFile() {
        return this.sessionFiles.app;
    }

    @Override // s5.g
    public x5.F.a getApplicationExitInto() {
        com.google.firebase.crashlytics.ndk.SessionFiles.NativeCore nativeCore = this.sessionFiles.nativeCore;
        if (nativeCore != null) {
            return nativeCore.applicationExitInfo;
        }
        return null;
    }

    public java.io.File getBinaryImagesFile() {
        return this.sessionFiles.binaryImages;
    }

    @Override // s5.g
    public java.io.File getDeviceFile() {
        return this.sessionFiles.device;
    }

    @Override // s5.g
    public java.io.File getMetadataFile() {
        return this.sessionFiles.metadata;
    }

    @Override // s5.g
    public java.io.File getMinidumpFile() {
        return this.sessionFiles.nativeCore.minidump;
    }

    @Override // s5.g
    public java.io.File getOsFile() {
        return this.sessionFiles.os;
    }

    @Override // s5.g
    public java.io.File getSessionFile() {
        return this.sessionFiles.session;
    }
}
