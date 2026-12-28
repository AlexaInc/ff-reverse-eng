package M;

import L.e;
import L.h;
import S.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private static final n f1278a;

    /* renamed from: b, reason: collision with root package name */
    private static final y.h f1279b;

    public static class a extends l.c {

        /* renamed from: a, reason: collision with root package name */
        private h.e f1280a;

        public a(h.e eVar) {
            this.f1280a = eVar;
        }

        @Override // S.l.c
        public void a(int i5) {
            h.e eVar = this.f1280a;
            if (eVar != null) {
                eVar.f(i5);
            }
        }

        @Override // S.l.c
        public void b(Typeface typeface) {
            h.e eVar = this.f1280a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        K0.a.c("TypefaceCompat static init");
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 29) {
            f1278a = new m();
        } else if (i5 >= 28) {
            f1278a = new l();
        } else if (i5 >= 26) {
            f1278a = new k();
        } else if (i5 < 24 || !j.k()) {
            f1278a = new i();
        } else {
            f1278a = new j();
        }
        f1279b = new y.h(16);
        K0.a.f();
    }

    public static Typeface a(Context context, Typeface typeface, int i5) {
        if (context != null) {
            return Typeface.create(typeface, i5);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, l.b[] bVarArr, int i5) {
        K0.a.c("TypefaceCompat.createFromFontInfo");
        try {
            return f1278a.b(context, cancellationSignal, bVarArr, i5);
        } finally {
            K0.a.f();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i5) {
        K0.a.c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f1278a.c(context, cancellationSignal, list, i5);
        } finally {
            K0.a.f();
        }
    }

    public static Typeface d(Context context, e.b bVar, Resources resources, int i5, String str, int i6, int i7, h.e eVar, Handler handler, boolean z5) {
        Typeface a5;
        if (bVar instanceof e.C0031e) {
            e.C0031e c0031e = (e.C0031e) bVar;
            Typeface h5 = h(c0031e.d());
            if (h5 != null) {
                if (eVar != null) {
                    eVar.d(h5, handler);
                }
                return h5;
            }
            a5 = S.l.c(context, c0031e.a() != null ? g.a(new Object[]{c0031e.c(), c0031e.a()}) : g.a(new Object[]{c0031e.c()}), i7, !z5 ? eVar != null : c0031e.b() != 0, z5 ? c0031e.e() : -1, h.e.e(handler), new a(eVar));
        } else {
            a5 = f1278a.a(context, (e.c) bVar, resources, i7);
            if (eVar != null) {
                if (a5 != null) {
                    eVar.d(a5, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (a5 != null) {
            f1279b.d(f(resources, i5, str, i6, i7), a5);
        }
        return a5;
    }

    public static Typeface e(Context context, Resources resources, int i5, String str, int i6, int i7) {
        Typeface e5 = f1278a.e(context, resources, i5, str, i7);
        if (e5 != null) {
            f1279b.d(f(resources, i5, str, i6, i7), e5);
        }
        return e5;
    }

    private static String f(Resources resources, int i5, String str, int i6, int i7) {
        return resources.getResourcePackageName(i5) + '-' + str + '-' + i6 + '-' + i5 + '-' + i7;
    }

    public static Typeface g(Resources resources, int i5, String str, int i6, int i7) {
        return (Typeface) f1279b.c(f(resources, i5, str, i6, i7));
    }

    private static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface create = Typeface.create(str, 0);
            Typeface create2 = Typeface.create(Typeface.DEFAULT, 0);
            if (create != null && !create.equals(create2)) {
                return create;
            }
        }
        return null;
    }
}
