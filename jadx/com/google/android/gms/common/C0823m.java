package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import z3.AbstractC2546k;

/* renamed from: com.google.android.gms.common.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0823m {

    /* renamed from: c, reason: collision with root package name */
    private static C0823m f12949c;

    /* renamed from: a, reason: collision with root package name */
    private final Context f12950a;

    /* renamed from: b, reason: collision with root package name */
    private volatile String f12951b;

    public C0823m(Context context) {
        this.f12950a = context.getApplicationContext();
    }

    public static C0823m a(Context context) {
        AbstractC2546k.l(context);
        synchronized (C0823m.class) {
            try {
                if (f12949c == null) {
                    I.a(context);
                    f12949c = new C0823m(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f12949c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c2, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static final boolean d(android.content.pm.PackageInfo r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.C0823m.d(android.content.pm.PackageInfo, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00bd  */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.common.P e(java.lang.String r6, boolean r7, boolean r8) {
        /*
            r5 = this;
            java.lang.String r7 = "null pkg"
            if (r6 != 0) goto L9
            com.google.android.gms.common.P r6 = com.google.android.gms.common.P.c(r7)
            return r6
        L9:
            java.lang.String r8 = r5.f12951b
            boolean r8 = r6.equals(r8)
            if (r8 != 0) goto Ld0
            com.google.android.gms.common.G r8 = com.google.android.gms.common.I.f12659a
            android.os.StrictMode$ThreadPolicy r8 = android.os.StrictMode.allowThreadDiskReads()
            r0 = 1
            com.google.android.gms.common.I.b()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48 com.google.android.gms.dynamite.DynamiteModule.a -> L4a
            z3.C r1 = com.google.android.gms.common.I.f12665g     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48 com.google.android.gms.dynamite.DynamiteModule.a -> L4a
            boolean r1 = r1.e()     // Catch: java.lang.Throwable -> L45 android.os.RemoteException -> L48 com.google.android.gms.dynamite.DynamiteModule.a -> L4a
            android.os.StrictMode.setThreadPolicy(r8)
            if (r1 == 0) goto L55
            com.google.android.gms.common.M r7 = new com.google.android.gms.common.M
            r8 = 0
            r7.<init>(r8)
            r7.a(r6)
            android.content.Context r8 = r5.f12950a
            boolean r8 = com.google.android.gms.common.AbstractC0820j.g(r8)
            r7.b(r8)
            r7.c(r0)
            com.google.android.gms.common.N r7 = r7.d()
            com.google.android.gms.common.P r7 = com.google.android.gms.common.I.c(r7)
            goto Lb9
        L45:
            r6 = move-exception
            goto Lcc
        L48:
            r1 = move-exception
            goto L4b
        L4a:
            r1 = move-exception
        L4b:
            java.lang.String r2 = "GoogleCertificates"
            java.lang.String r3 = "Failed to get Google certificates from remote"
            android.util.Log.e(r2, r3, r1)     // Catch: java.lang.Throwable -> L45
            android.os.StrictMode.setThreadPolicy(r8)
        L55:
            int r8 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r8 < r1) goto L5f
            r8 = 134217792(0x8000040, float:3.8518893E-34)
            goto L61
        L5f:
            r8 = 64
        L61:
            android.content.Context r1 = r5.f12950a     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc0
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc0
            android.content.pm.PackageInfo r8 = r1.getPackageInfo(r6, r8)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> Lc0
            android.content.Context r1 = r5.f12950a
            boolean r1 = com.google.android.gms.common.AbstractC0820j.g(r1)
            if (r8 != 0) goto L78
            com.google.android.gms.common.P r7 = com.google.android.gms.common.P.c(r7)
            goto Lb9
        L78:
            android.content.pm.Signature[] r7 = r8.signatures
            if (r7 == 0) goto Lb3
            int r7 = r7.length
            if (r7 == r0) goto L80
            goto Lb3
        L80:
            com.google.android.gms.common.E r7 = new com.google.android.gms.common.E
            android.content.pm.Signature[] r2 = r8.signatures
            r3 = 0
            r2 = r2[r3]
            byte[] r2 = r2.toByteArray()
            r7.<init>(r2)
            java.lang.String r2 = r8.packageName
            com.google.android.gms.common.P r1 = com.google.android.gms.common.I.d(r2, r7, r1, r3)
            boolean r4 = r1.f12676a
            if (r4 == 0) goto Lb1
            android.content.pm.ApplicationInfo r8 = r8.applicationInfo
            if (r8 == 0) goto Lb1
            int r8 = r8.flags
            r8 = r8 & 2
            if (r8 == 0) goto Lb1
            com.google.android.gms.common.P r7 = com.google.android.gms.common.I.d(r2, r7, r3, r0)
            boolean r7 = r7.f12676a
            if (r7 == 0) goto Lb1
            java.lang.String r7 = "debuggable release cert app rejected"
            com.google.android.gms.common.P r7 = com.google.android.gms.common.P.c(r7)
            goto Lb9
        Lb1:
            r7 = r1
            goto Lb9
        Lb3:
            java.lang.String r7 = "single cert required"
            com.google.android.gms.common.P r7 = com.google.android.gms.common.P.c(r7)
        Lb9:
            boolean r8 = r7.f12676a
            if (r8 == 0) goto Lbf
            r5.f12951b = r6
        Lbf:
            return r7
        Lc0:
            r7 = move-exception
            java.lang.String r8 = "no pkg "
            java.lang.String r6 = r8.concat(r6)
            com.google.android.gms.common.P r6 = com.google.android.gms.common.P.d(r6, r7)
            return r6
        Lcc:
            android.os.StrictMode.setThreadPolicy(r8)
            throw r6
        Ld0:
            com.google.android.gms.common.P r6 = com.google.android.gms.common.P.b()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.common.C0823m.e(java.lang.String, boolean, boolean):com.google.android.gms.common.P");
    }

    private static D f(PackageInfo packageInfo, D... dArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            E e5 = new E(packageInfo.signatures[0].toByteArray());
            for (int i5 = 0; i5 < dArr.length; i5++) {
                if (dArr[i5].equals(e5)) {
                    return dArr[i5];
                }
            }
        }
        return null;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (d(packageInfo, false)) {
            return true;
        }
        if (d(packageInfo, true)) {
            if (AbstractC0820j.g(this.f12950a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    public boolean c(int i5) {
        P c5;
        int length;
        String[] packagesForUid = this.f12950a.getPackageManager().getPackagesForUid(i5);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            c5 = null;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    AbstractC2546k.l(c5);
                    break;
                }
                c5 = e(packagesForUid[i6], false, false);
                if (c5.f12676a) {
                    break;
                }
                i6++;
            }
        } else {
            c5 = P.c("no pkgs");
        }
        c5.e();
        return c5.f12676a;
    }
}
