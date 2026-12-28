package C0;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class v implements h, G0.h, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final Context f303a;

    /* renamed from: b, reason: collision with root package name */
    private final String f304b;

    /* renamed from: c, reason: collision with root package name */
    private final File f305c;

    /* renamed from: d, reason: collision with root package name */
    private final Callable f306d;

    /* renamed from: e, reason: collision with root package name */
    private final int f307e;

    /* renamed from: f, reason: collision with root package name */
    private final G0.h f308f;

    /* renamed from: g, reason: collision with root package name */
    private g f309g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f310h;

    public v(Context context, String str, File file, Callable callable, int i5, G0.h hVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hVar, "delegate");
        this.f303a = context;
        this.f304b = str;
        this.f305c = file;
        this.f306d = callable;
        this.f307e = i5;
        this.f308f = hVar;
    }

    private final void b(File file, boolean z5) {
        ReadableByteChannel newChannel;
        if (this.f304b != null) {
            newChannel = Channels.newChannel(this.f303a.getAssets().open(this.f304b));
            Intrinsics.checkNotNullExpressionValue(newChannel, "newChannel(context.assets.open(copyFromAssetPath))");
        } else if (this.f305c != null) {
            newChannel = new FileInputStream(this.f305c).getChannel();
            Intrinsics.checkNotNullExpressionValue(newChannel, "FileInputStream(copyFromFile).channel");
        } else {
            Callable callable = this.f306d;
            if (callable == null) {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
            try {
                newChannel = Channels.newChannel((InputStream) callable.call());
                Intrinsics.checkNotNullExpressionValue(newChannel, "newChannel(inputStream)");
            } catch (Exception e5) {
                throw new IOException("inputStreamCallable exception on call", e5);
            }
        }
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f303a.getCacheDir());
        createTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(createTempFile).getChannel();
        Intrinsics.checkNotNullExpressionValue(channel, "output");
        E0.c.a(newChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException("Failed to create directories for " + file.getAbsolutePath());
        }
        Intrinsics.checkNotNullExpressionValue(createTempFile, "intermediateFile");
        c(createTempFile, z5);
        if (createTempFile.renameTo(file)) {
            return;
        }
        throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
    }

    private final void c(File file, boolean z5) {
        g gVar = this.f309g;
        if (gVar == null) {
            Intrinsics.q("databaseConfiguration");
            gVar = null;
        }
        gVar.getClass();
    }

    private final void e(boolean z5) {
        String databaseName = getDatabaseName();
        if (databaseName == null) {
            throw new IllegalStateException("Required value was null.");
        }
        File databasePath = this.f303a.getDatabasePath(databaseName);
        g gVar = this.f309g;
        g gVar2 = null;
        if (gVar == null) {
            Intrinsics.q("databaseConfiguration");
            gVar = null;
        }
        I0.a aVar = new I0.a(databaseName, this.f303a.getFilesDir(), gVar.f228s);
        try {
            I0.a.c(aVar, false, 1, null);
            if (!databasePath.exists()) {
                try {
                    Intrinsics.checkNotNullExpressionValue(databasePath, "databaseFile");
                    b(databasePath, z5);
                    aVar.d();
                    return;
                } catch (IOException e5) {
                    throw new RuntimeException("Unable to copy database file.", e5);
                }
            }
            try {
                Intrinsics.checkNotNullExpressionValue(databasePath, "databaseFile");
                int c5 = E0.b.c(databasePath);
                if (c5 == this.f307e) {
                    aVar.d();
                    return;
                }
                g gVar3 = this.f309g;
                if (gVar3 == null) {
                    Intrinsics.q("databaseConfiguration");
                } else {
                    gVar2 = gVar3;
                }
                if (gVar2.a(c5, this.f307e)) {
                    aVar.d();
                    return;
                }
                if (this.f303a.deleteDatabase(databaseName)) {
                    try {
                        b(databasePath, z5);
                    } catch (IOException e6) {
                        Log.w("ROOM", "Unable to copy database file.", e6);
                    }
                } else {
                    Log.w("ROOM", "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                }
                aVar.d();
                return;
            } catch (IOException e7) {
                Log.w("ROOM", "Unable to read database version.", e7);
                aVar.d();
                return;
            }
        } catch (Throwable th) {
            aVar.d();
            throw th;
        }
        aVar.d();
        throw th;
    }

    @Override // G0.h
    public G0.g R0() {
        if (!this.f310h) {
            e(true);
            this.f310h = true;
        }
        return a().R0();
    }

    @Override // C0.h
    public G0.h a() {
        return this.f308f;
    }

    @Override // G0.h, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        a().close();
        this.f310h = false;
    }

    public final void d(g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "databaseConfiguration");
        this.f309g = gVar;
    }

    @Override // G0.h
    public String getDatabaseName() {
        return a().getDatabaseName();
    }

    @Override // G0.h
    public void setWriteAheadLoggingEnabled(boolean z5) {
        a().setWriteAheadLoggingEnabled(z5);
    }
}
