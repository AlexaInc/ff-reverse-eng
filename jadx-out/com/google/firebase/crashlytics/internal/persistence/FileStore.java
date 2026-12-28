package com.google.firebase.crashlytics.internal.persistence;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class FileStore {

    /* renamed from: a, reason: collision with root package name */
    final java.lang.String f22135a;

    /* renamed from: b, reason: collision with root package name */
    private final java.io.File f22136b;

    /* renamed from: c, reason: collision with root package name */
    private final java.io.File f22137c;

    /* renamed from: d, reason: collision with root package name */
    private final java.io.File f22138d;

    /* renamed from: e, reason: collision with root package name */
    private final java.io.File f22139e;

    /* renamed from: f, reason: collision with root package name */
    private final java.io.File f22140f;

    /* renamed from: g, reason: collision with root package name */
    private final java.io.File f22141g;

    public FileStore(android.content.Context context) {
        java.lang.String str;
        java.lang.String d9 = s5.i.f30662a.e(context).d();
        this.f22135a = d9;
        java.io.File filesDir = context.getFilesDir();
        this.f22136b = filesDir;
        if (x()) {
            str = ".crashlytics.v3" + java.io.File.separator + w(d9);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        java.io.File s9 = s(new java.io.File(filesDir, str));
        this.f22137c = s9;
        this.f22138d = s(new java.io.File(s9, "open-sessions"));
        this.f22139e = s(new java.io.File(s9, "reports"));
        this.f22140f = s(new java.io.File(s9, "priority-reports"));
        this.f22141g = s(new java.io.File(s9, "native-reports"));
    }

    private void b(java.lang.String str) {
        java.io.File file = new java.io.File(this.f22136b, str);
        if (file.exists() && u(file)) {
            s5.f.f().b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    private void c(final java.lang.String str) {
        java.lang.String[] list;
        if (!this.f22136b.exists() || (list = this.f22136b.list(new java.io.FilenameFilter() { // from class: A5.e
            @Override // java.io.FilenameFilter
            public final boolean accept(java.io.File file, java.lang.String str2) {
                boolean startsWith;
                startsWith = str2.startsWith(str);
                return startsWith;
            }
        })) == null) {
            return;
        }
        for (java.lang.String str2 : list) {
            b(str2);
        }
    }

    private java.io.File p(java.lang.String str) {
        return t(new java.io.File(this.f22138d, str));
    }

    private static synchronized java.io.File s(java.io.File file) {
        synchronized (com.google.firebase.crashlytics.internal.persistence.FileStore.class) {
            try {
                if (file.exists()) {
                    if (file.isDirectory()) {
                        return file;
                    }
                    s5.f.f().b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                    file.delete();
                }
                if (!file.mkdirs()) {
                    s5.f.f().d("Could not create Crashlytics-specific directory: " + file);
                }
                return file;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    private static java.io.File t(java.io.File file) {
        file.mkdirs();
        return file;
    }

    static boolean u(java.io.File file) {
        java.io.File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (java.io.File file2 : listFiles) {
                u(file2);
            }
        }
        return file.delete();
    }

    private static java.util.List v(java.lang.Object[] objArr) {
        return objArr == null ? java.util.Collections.EMPTY_LIST : java.util.Arrays.asList(objArr);
    }

    static java.lang.String w(java.lang.String str) {
        return str.length() > 40 ? com.google.firebase.crashlytics.internal.common.AbstractC1843h.A(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    private boolean x() {
        return !this.f22135a.isEmpty();
    }

    public void d() {
        b(".com.google.firebase.crashlytics");
        b(".com.google.firebase.crashlytics-ndk");
        if (x()) {
            b(".com.google.firebase.crashlytics.files.v1");
            c(".com.google.firebase.crashlytics.files.v2" + java.io.File.pathSeparator);
        }
    }

    public boolean e(java.lang.String str) {
        return u(new java.io.File(this.f22138d, str));
    }

    public java.util.List f() {
        return v(this.f22138d.list());
    }

    public java.io.File g(java.lang.String str) {
        return new java.io.File(this.f22137c, str);
    }

    public java.util.List h(java.io.FilenameFilter filenameFilter) {
        return v(this.f22137c.listFiles(filenameFilter));
    }

    public java.io.File i(java.lang.String str) {
        return new java.io.File(this.f22141g, str);
    }

    public java.util.List j() {
        return v(this.f22141g.listFiles());
    }

    public java.io.File k(java.lang.String str) {
        return t(new java.io.File(p(str), "native"));
    }

    public java.io.File l(java.lang.String str) {
        return new java.io.File(this.f22140f, str);
    }

    public java.util.List m() {
        return v(this.f22140f.listFiles());
    }

    public java.io.File n(java.lang.String str) {
        return new java.io.File(this.f22139e, str);
    }

    public java.util.List o() {
        return v(this.f22139e.listFiles());
    }

    public java.io.File q(java.lang.String str, java.lang.String str2) {
        return new java.io.File(p(str), str2);
    }

    public java.util.List r(java.lang.String str, java.io.FilenameFilter filenameFilter) {
        return v(p(str).listFiles(filenameFilter));
    }
}
