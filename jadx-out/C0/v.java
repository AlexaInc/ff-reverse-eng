package C0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class v implements C0.h, G0.h, java.lang.AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f378a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f379b;

    /* renamed from: c, reason: collision with root package name */
    private final java.io.File f380c;

    /* renamed from: d, reason: collision with root package name */
    private final java.util.concurrent.Callable f381d;

    /* renamed from: e, reason: collision with root package name */
    private final int f382e;

    /* renamed from: f, reason: collision with root package name */
    private final G0.h f383f;

    /* renamed from: g, reason: collision with root package name */
    private C0.g f384g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f385h;

    public v(android.content.Context context, java.lang.String str, java.io.File file, java.util.concurrent.Callable callable, int i9, G0.h delegate) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f378a = context;
        this.f379b = str;
        this.f380c = file;
        this.f381d = callable;
        this.f382e = i9;
        this.f383f = delegate;
    }

    private final void b(java.io.File file, boolean z9) {
        java.nio.channels.ReadableByteChannel newChannel;
        if (this.f379b != null) {
            newChannel = java.nio.channels.Channels.newChannel(this.f378a.getAssets().open(this.f379b));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.f380c != null) {
            newChannel = new java.io.FileInputStream(this.f380c).getChannel();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newChannel, "FileInputStream(copyFromFile).channel");
        } else {
            java.util.concurrent.Callable callable = this.f381d;
            if (callable == null) {
                throw new java.lang.IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                newChannel = java.nio.channels.Channels.newChannel((java.io.InputStream) callable.call());
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newChannel, "newChannel(inputStream)");
            } catch (java.lang.Exception e9) {
                throw new java.io.IOException("inputStreamCallable exception on call", e9);
            }
        }
        java.io.File intermediateFile = java.io.File.createTempFile("room-copy-helper", ".tmp", this.f378a.getCacheDir());
        intermediateFile.deleteOnExit();
        java.nio.channels.FileChannel output = new java.io.FileOutputStream(intermediateFile).getChannel();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(output, "output");
        E0.c.a(newChannel, output);
        java.io.File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new java.io.IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(intermediateFile, "intermediateFile");
        c(intermediateFile, z9);
        if (intermediateFile.renameTo(file)) {
            return;
        }
        throw new java.io.IOException("Failed to move intermediate file (" + intermediateFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void c(java.io.File file, boolean z9) {
        C0.g gVar = this.f384g;
        if (gVar == null) {
            kotlin.jvm.internal.Intrinsics.q("databaseConfiguration");
            gVar = null;
        }
        gVar.getClass();
    }

    private final void e(boolean z9) {
        java.lang.String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new java.lang.IllegalStateException("Required value was null.");
        }
        java.io.File databaseFile = this.f378a.getDatabasePath(databaseName);
        C0.g gVar = this.f384g;
        C0.g gVar2 = null;
        if (gVar == null) {
            kotlin.jvm.internal.Intrinsics.q("databaseConfiguration");
            gVar = null;
        }
        I0.a aVar = new I0.a(databaseName, this.f378a.getFilesDir(), gVar.f303s);
        try {
            I0.a.c(aVar, false, 1, null);
            if (!databaseFile.exists()) {
                try {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                    b(databaseFile, z9);
                    aVar.d();
                    return;
                } catch (java.io.IOException e9) {
                    throw new java.lang.RuntimeException("Unable to copy database file.", e9);
                }
            }
            try {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(databaseFile, "databaseFile");
                int c9 = E0.b.c(databaseFile);
                if (c9 == this.f382e) {
                    aVar.d();
                    return;
                }
                C0.g gVar3 = this.f384g;
                if (gVar3 == null) {
                    kotlin.jvm.internal.Intrinsics.q("databaseConfiguration");
                } else {
                    gVar2 = gVar3;
                }
                if (gVar2.a(c9, this.f382e)) {
                    aVar.d();
                    return;
                }
                if (this.f378a.deleteDatabase(databaseName)) {
                    try {
                        b(databaseFile, z9);
                    } catch (java.io.IOException e10) {
                        android.util.Log.w("ROOM", "Unable to copy database file.", e10);
                    }
                } else {
                    android.util.Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar.d();
                return;
            } catch (java.io.IOException e11) {
                android.util.Log.w("ROOM", "Unable to read database version.", e11);
                aVar.d();
                return;
            }
        } catch (java.lang.Throwable th) {
            aVar.d();
            throw th;
        }
        aVar.d();
        throw th;
    }

    @Override // G0.h
    public G0.g R0() {
        if (!this.f385h) {
            e(true);
            this.f385h = true;
        }
        return a().R0();
    }

    @Override // C0.h
    public G0.h a() {
        return this.f383f;
    }

    @Override // G0.h, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        a().close();
        this.f385h = false;
    }

    public final void d(C0.g databaseConfiguration) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(databaseConfiguration, "databaseConfiguration");
        this.f384g = databaseConfiguration;
    }

    @Override // G0.h
    public java.lang.String getDatabaseName() {
        return a().getDatabaseName();
    }

    @Override // G0.h
    public void setWriteAheadLoggingEnabled(boolean z9) {
        a().setWriteAheadLoggingEnabled(z9);
    }
}
