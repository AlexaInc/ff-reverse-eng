package i8;

/* renamed from: i8.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface InterfaceC2115a {

    /* renamed from: a, reason: collision with root package name */
    public static final i8.InterfaceC2115a.C0331a f24961a = i8.InterfaceC2115a.C0331a.f24963a;

    /* renamed from: b, reason: collision with root package name */
    public static final i8.InterfaceC2115a f24962b = new i8.InterfaceC2115a.C0331a.C0332a();

    /* renamed from: i8.a$a, reason: collision with other inner class name */
    public static final class C0331a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ i8.InterfaceC2115a.C0331a f24963a = new i8.InterfaceC2115a.C0331a();

        /* renamed from: i8.a$a$a, reason: collision with other inner class name */
        private static final class C0332a implements i8.InterfaceC2115a {
            @Override // i8.InterfaceC2115a
            public o8.Z a(java.io.File file) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
                return o8.K.j(file);
            }

            @Override // i8.InterfaceC2115a
            public o8.X b(java.io.File file) {
                o8.X g9;
                o8.X g10;
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
                try {
                    g10 = o8.L.g(file, false, 1, null);
                    return g10;
                } catch (java.io.FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    g9 = o8.L.g(file, false, 1, null);
                    return g9;
                }
            }

            @Override // i8.InterfaceC2115a
            public void c(java.io.File directory) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(directory, "directory");
                java.io.File[] listFiles = directory.listFiles();
                if (listFiles == null) {
                    throw new java.io.IOException("not a readable directory: " + directory);
                }
                for (java.io.File file : listFiles) {
                    if (file.isDirectory()) {
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(file, "file");
                        c(file);
                    }
                    if (!file.delete()) {
                        throw new java.io.IOException("failed to delete " + file);
                    }
                }
            }

            @Override // i8.InterfaceC2115a
            public boolean d(java.io.File file) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
                return file.exists();
            }

            @Override // i8.InterfaceC2115a
            public void e(java.io.File from, java.io.File to) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(from, "from");
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(to, "to");
                f(to);
                if (from.renameTo(to)) {
                    return;
                }
                throw new java.io.IOException("failed to rename " + from + " to " + to);
            }

            @Override // i8.InterfaceC2115a
            public void f(java.io.File file) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new java.io.IOException("failed to delete " + file);
            }

            @Override // i8.InterfaceC2115a
            public o8.X g(java.io.File file) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
                try {
                    return o8.K.a(file);
                } catch (java.io.FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return o8.K.a(file);
                }
            }

            @Override // i8.InterfaceC2115a
            public long h(java.io.File file) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(file, "file");
                return file.length();
            }

            public java.lang.String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C0331a() {
        }
    }

    o8.Z a(java.io.File file);

    o8.X b(java.io.File file);

    void c(java.io.File file);

    boolean d(java.io.File file);

    void e(java.io.File file, java.io.File file2);

    void f(java.io.File file);

    o8.X g(java.io.File file);

    long h(java.io.File file);
}
