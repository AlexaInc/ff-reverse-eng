package com.google.firebase.crashlytics.internal.common;

/* renamed from: com.google.firebase.crashlytics.internal.common.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C1846k {

    /* renamed from: d, reason: collision with root package name */
    private static final java.io.FilenameFilter f22081d = new java.io.FilenameFilter() { // from class: com.google.firebase.crashlytics.internal.common.i
        @Override // java.io.FilenameFilter
        public final boolean accept(java.io.File file, java.lang.String str) {
            boolean startsWith;
            startsWith = str.startsWith("aqs.");
            return startsWith;
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final java.util.Comparator f22082e = new java.util.Comparator() { // from class: com.google.firebase.crashlytics.internal.common.j
        @Override // java.util.Comparator
        public final int compare(java.lang.Object obj, java.lang.Object obj2) {
            int compare;
            compare = java.lang.Long.compare(((java.io.File) obj2).lastModified(), ((java.io.File) obj).lastModified());
            return compare;
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.FileStore f22083a;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.String f22084b = null;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.String f22085c = null;

    C1846k(com.google.firebase.crashlytics.internal.persistence.FileStore fileStore) {
        this.f22083a = fileStore;
    }

    private static void d(com.google.firebase.crashlytics.internal.persistence.FileStore fileStore, java.lang.String str, java.lang.String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            fileStore.q(str, "aqs." + str2).createNewFile();
        } catch (java.io.IOException e9) {
            s5.f.f().l("Failed to persist App Quality Sessions session id.", e9);
        }
    }

    static java.lang.String e(com.google.firebase.crashlytics.internal.persistence.FileStore fileStore, java.lang.String str) {
        java.util.List r9 = fileStore.r(str, f22081d);
        if (!r9.isEmpty()) {
            return ((java.io.File) java.util.Collections.min(r9, f22082e)).getName().substring(4);
        }
        s5.f.f().k("Unable to read App Quality Sessions session id.");
        return null;
    }

    public synchronized java.lang.String c(java.lang.String str) {
        if (j$.util.Objects.equals(this.f22084b, str)) {
            return this.f22085c;
        }
        return e(this.f22083a, str);
    }

    public synchronized void f(java.lang.String str) {
        if (!j$.util.Objects.equals(this.f22085c, str)) {
            d(this.f22083a, this.f22084b, str);
            this.f22085c = str;
        }
    }

    public synchronized void g(java.lang.String str) {
        if (!j$.util.Objects.equals(this.f22084b, str)) {
            d(this.f22083a, str, this.f22085c);
            this.f22084b = str;
        }
    }
}
