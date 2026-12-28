package com.google.firebase.platforminfo;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class GlobalLibraryVersionRegistrar {
    private static volatile com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar INSTANCE;
    private final java.util.Set<com.google.firebase.platforminfo.e> infos = new java.util.HashSet();

    GlobalLibraryVersionRegistrar() {
    }

    public static com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar getInstance() {
        com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar;
        com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar globalLibraryVersionRegistrar2 = INSTANCE;
        if (globalLibraryVersionRegistrar2 != null) {
            return globalLibraryVersionRegistrar2;
        }
        synchronized (com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar.class) {
            try {
                globalLibraryVersionRegistrar = INSTANCE;
                if (globalLibraryVersionRegistrar == null) {
                    globalLibraryVersionRegistrar = new com.google.firebase.platforminfo.GlobalLibraryVersionRegistrar();
                    INSTANCE = globalLibraryVersionRegistrar;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return globalLibraryVersionRegistrar;
    }

    java.util.Set<com.google.firebase.platforminfo.e> getRegisteredVersions() {
        java.util.Set<com.google.firebase.platforminfo.e> unmodifiableSet;
        synchronized (this.infos) {
            unmodifiableSet = j$.util.DesugarCollections.unmodifiableSet(this.infos);
        }
        return unmodifiableSet;
    }

    public void registerVersion(java.lang.String str, java.lang.String str2) {
        synchronized (this.infos) {
            this.infos.add(com.google.firebase.platforminfo.e.a(str, str2));
        }
    }
}
