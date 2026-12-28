package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.util.concurrent.Callable;
import z3.AbstractBinderC2535B;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class I {

    /* renamed from: g, reason: collision with root package name */
    static volatile z3.C f12665g;

    /* renamed from: i, reason: collision with root package name */
    private static Context f12667i;

    /* renamed from: a, reason: collision with root package name */
    static final G f12659a = new x(D.M1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u007f¢fú§p\u0085xb±"));

    /* renamed from: b, reason: collision with root package name */
    static final G f12660b = new y(D.M1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014QÕÛ\u0004÷XçB\u0086<"));

    /* renamed from: c, reason: collision with root package name */
    static final G f12661c = new z(D.M1("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));

    /* renamed from: d, reason: collision with root package name */
    static final G f12662d = new A(D.M1("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));

    /* renamed from: e, reason: collision with root package name */
    static final G f12663e = new B(D.M1("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));

    /* renamed from: f, reason: collision with root package name */
    static final G f12664f = new C(D.M1("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));

    /* renamed from: h, reason: collision with root package name */
    private static final Object f12666h = new Object();

    static synchronized void a(Context context) {
        synchronized (I.class) {
            if (f12667i != null) {
                Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            } else if (context != null) {
                f12667i = context.getApplicationContext();
            }
        }
    }

    static void b() {
        if (f12665g != null) {
            return;
        }
        AbstractC2546k.l(f12667i);
        synchronized (f12666h) {
            try {
                if (f12665g == null) {
                    f12665g = AbstractBinderC2535B.g(DynamiteModule.d(f12667i, DynamiteModule.f13203f, "com.google.android.gms.googlecertificates").c("com.google.android.gms.common.GoogleCertificatesImpl"));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static P c(N n5) {
        P d5;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            AbstractC2546k.l(f12667i);
            try {
                b();
                AbstractC2546k.l(f12667i);
                zzp b5 = n5.b(f12667i);
                try {
                    zzr P02 = n5.a() ? f12665g.P0(b5) : f12665g.n1(b5);
                    if (P02.I2()) {
                        d5 = P.f(P02.K2(), P02.a());
                    } else {
                        String zzb = P02.zzb();
                        PackageManager.NameNotFoundException nameNotFoundException = P02.J2() == 4 ? new PackageManager.NameNotFoundException() : null;
                        if (zzb == null) {
                            zzb = "error checking package certificate";
                        }
                        d5 = P.g(P02.K2(), P02.J2(), zzb, nameNotFoundException);
                    }
                } catch (RemoteException e5) {
                    Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e5);
                    d5 = P.d("module call", e5);
                }
            } catch (DynamiteModule.a e6) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
                d5 = P.d("module init: ".concat(String.valueOf(e6.getMessage())), e6);
            }
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            return d5;
        } catch (Throwable th) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th;
        }
    }

    static P d(String str, D d5, boolean z5, boolean z6) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return f(str, d5, z5, z6);
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }

    static /* synthetic */ String e(boolean z5, String str, D d5) {
        String str2 = (z5 || !f(str, d5, true, false).f12676a) ? "not allowed" : "debug cert rejected";
        MessageDigest b5 = com.google.android.gms.common.util.a.b("SHA-256");
        AbstractC2546k.l(b5);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", str2, str, com.google.android.gms.common.util.k.a(b5.digest(d5.k())), Boolean.valueOf(z5), "12451000.false");
    }

    private static P f(final String str, final D d5, final boolean z5, boolean z6) {
        try {
            b();
            AbstractC2546k.l(f12667i);
            try {
                return f12665g.p(new zzt(str, d5, z5, z6), P3.b.M1(f12667i.getPackageManager())) ? P.b() : new O(new Callable() { // from class: com.google.android.gms.common.F
                    @Override // java.util.concurrent.Callable
                    public final /* synthetic */ Object call() {
                        return I.e(z5, str, d5);
                    }
                }, null);
            } catch (RemoteException e5) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e5);
                return P.d("module call", e5);
            }
        } catch (DynamiteModule.a e6) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e6);
            return P.d("module init: ".concat(String.valueOf(e6.getMessage())), e6);
        }
    }
}
