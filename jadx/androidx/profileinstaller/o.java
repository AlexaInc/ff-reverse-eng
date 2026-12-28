package androidx.profileinstaller;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import j$.util.Objects;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final androidx.concurrent.futures.f f7686a = androidx.concurrent.futures.f.x();

    /* renamed from: b, reason: collision with root package name */
    private static final Object f7687b = new Object();

    /* renamed from: c, reason: collision with root package name */
    private static c f7688c = null;

    private static class a {
        static PackageInfo a(PackageManager packageManager, Context context) throws PackageManager.NameNotFoundException {
            return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
        }
    }

    static class b {

        /* renamed from: a, reason: collision with root package name */
        final int f7689a;

        /* renamed from: b, reason: collision with root package name */
        final int f7690b;

        /* renamed from: c, reason: collision with root package name */
        final long f7691c;

        /* renamed from: d, reason: collision with root package name */
        final long f7692d;

        b(int i5, int i6, long j5, long j6) {
            this.f7689a = i5;
            this.f7690b = i6;
            this.f7691c = j5;
            this.f7692d = j6;
        }

        static b a(File file) {
            DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
            try {
                b bVar = new b(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
                dataInputStream.close();
                return bVar;
            } finally {
            }
        }

        void b(File file) {
            file.delete();
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
            try {
                dataOutputStream.writeInt(this.f7689a);
                dataOutputStream.writeInt(this.f7690b);
                dataOutputStream.writeLong(this.f7691c);
                dataOutputStream.writeLong(this.f7692d);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b)) {
                b bVar = (b) obj;
                if (this.f7690b == bVar.f7690b && this.f7691c == bVar.f7691c && this.f7689a == bVar.f7689a && this.f7692d == bVar.f7692d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(new Object[]{Integer.valueOf(this.f7690b), Long.valueOf(this.f7691c), Integer.valueOf(this.f7689a), Long.valueOf(this.f7692d)});
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final int f7693a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f7694b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f7695c;

        c(int i5, boolean z5, boolean z6) {
            this.f7693a = i5;
            this.f7695c = z6;
            this.f7694b = z5;
        }
    }

    private static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? a.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    private static c b(int i5, boolean z5, boolean z6) {
        c cVar = new c(i5, z5, z6);
        f7688c = cVar;
        f7686a.t(cVar);
        return f7688c;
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
