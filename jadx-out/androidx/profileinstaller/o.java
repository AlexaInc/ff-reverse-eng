package androidx.profileinstaller;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.f f10652a = androidx.concurrent.futures.f.x();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.Object f10653b = new java.lang.Object();

    /* renamed from: c, reason: collision with root package name */
    private static androidx.profileinstaller.o.c f10654c = null;

    private static class a {
        static android.content.pm.PackageInfo a(android.content.pm.PackageManager packageManager, android.content.Context context) throws android.content.pm.PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), android.content.pm.PackageManager.PackageInfoFlags.of(0L));
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f10655a;

        /* renamed from: b, reason: collision with root package name */
        final int f10656b;

        /* renamed from: c, reason: collision with root package name */
        final long f10657c;

        /* renamed from: d, reason: collision with root package name */
        final long f10658d;

        b(int i9, int i10, long j9, long j10) {
            this.f10655a = i9;
            this.f10656b = i10;
            this.f10657c = j9;
            this.f10658d = j10;
        }

        static androidx.profileinstaller.o.b a(java.io.File file) {
            java.io.DataInputStream dataInputStream = new java.io.DataInputStream(new java.io.FileInputStream(file));
            try {
                androidx.profileinstaller.o.b bVar = new androidx.profileinstaller.o.b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        void b(java.io.File file) {
            file.delete();
            java.io.DataOutputStream dataOutputStream = new java.io.DataOutputStream(new java.io.FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f10655a);
                dataOutputStream.writeInt(this.f10656b);
                dataOutputStream.writeLong(this.f10657c);
                dataOutputStream.writeLong(this.f10658d);
                dataOutputStream.close();
            } catch (java.lang.Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (java.lang.Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof androidx.profileinstaller.o.b)) {
                androidx.profileinstaller.o.b bVar = (androidx.profileinstaller.o.b) obj;
                if (this.f10656b == bVar.f10656b && this.f10657c == bVar.f10657c && this.f10655a == bVar.f10655a && this.f10658d == bVar.f10658d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return j$.util.Objects.hash(java.lang.Integer.valueOf(this.f10656b), java.lang.Long.valueOf(this.f10657c), java.lang.Integer.valueOf(this.f10655a), java.lang.Long.valueOf(this.f10658d));
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final int f10659a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f10660b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f10661c;

        c(int i9, boolean z9, boolean z10) {
            this.f10659a = i9;
            this.f10661c = z10;
            this.f10660b = z9;
        }
    }

    private static long a(android.content.Context context) {
        android.content.pm.PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return android.os.Build.VERSION.SDK_INT >= 33 ? androidx.profileinstaller.o.a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static androidx.profileinstaller.o.c b(int i9, boolean z9, boolean z10) {
        androidx.profileinstaller.o.c cVar = new androidx.profileinstaller.o.c(i9, z9, z10);
        f10654c = cVar;
        f10652a.t(cVar);
        return f10654c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:14|(1:80)(1:18)|19|(1:79)(1:23)|24|25|26|(2:64|65)(1:28)|29|(8:36|(1:40)|(1:59)(1:47)|48|(2:55|56)|52|53|54)|(1:63)|(1:40)|(1:42)|59|48|(1:50)|55|56|52|53|54) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d0, code lost:
    
        r13 = 196608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00a0, code lost:
    
        r3 = 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static androidx.profileinstaller.o.c c(android.content.Context r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.o.c(android.content.Context, boolean):androidx.profileinstaller.o$c");
    }
}
