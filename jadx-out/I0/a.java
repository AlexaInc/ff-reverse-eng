package I0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final I0.a.C0032a f1567e = new I0.a.C0032a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final java.util.Map f1568f = new java.util.HashMap();

    /* renamed from: a, reason: collision with root package name */
    private final boolean f1569a;

    /* renamed from: b, reason: collision with root package name */
    private final java.io.File f1570b;

    /* renamed from: c, reason: collision with root package name */
    private final java.util.concurrent.locks.Lock f1571c;

    /* renamed from: d, reason: collision with root package name */
    private java.nio.channels.FileChannel f1572d;

    /* renamed from: I0.a$a, reason: collision with other inner class name */
    public static final class C0032a {
        public /* synthetic */ C0032a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final java.util.concurrent.locks.Lock b(java.lang.String str) {
            java.util.concurrent.locks.Lock lock;
            synchronized (I0.a.f1568f) {
                try {
                    java.util.Map map = I0.a.f1568f;
                    java.lang.Object obj = map.get(str);
                    if (obj == null) {
                        obj = new java.util.concurrent.locks.ReentrantLock();
                        map.put(str, obj);
                    }
                    lock = (java.util.concurrent.locks.Lock) obj;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            return lock;
        }

        private C0032a() {
        }
    }

    public a(java.lang.String name, java.io.File file, boolean z9) {
        java.io.File file2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        this.f1569a = z9;
        if (file != null) {
            file2 = new java.io.File(file, name + ".lck");
        } else {
            file2 = null;
        }
        this.f1570b = file2;
        this.f1571c = f1567e.b(name);
    }

    public static /* synthetic */ void c(I0.a aVar, boolean z9, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            z9 = aVar.f1569a;
        }
        aVar.b(z9);
    }

    public final void b(boolean z9) {
        this.f1571c.lock();
        if (z9) {
            try {
                java.io.File file = this.f1570b;
                if (file == null) {
                    throw new java.io.IOException("No lock directory was provided.");
                }
                java.io.File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                java.nio.channels.FileChannel channel = new java.io.FileOutputStream(this.f1570b).getChannel();
                channel.lock();
                this.f1572d = channel;
            } catch (java.io.IOException e9) {
                this.f1572d = null;
                android.util.Log.w("SupportSQLiteLock", "Unable to grab file lock.", e9);
            }
        }
    }

    public final void d() {
        try {
            java.nio.channels.FileChannel fileChannel = this.f1572d;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (java.io.IOException unused) {
        }
        this.f1571c.unlock();
    }
}
