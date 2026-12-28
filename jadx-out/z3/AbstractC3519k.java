package z3;

/* renamed from: z3.k, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3519k {
    public static void a(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException();
        }
    }

    public static void b(boolean z9, java.lang.Object obj) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.valueOf(obj));
        }
    }

    public static void c(boolean z9, java.lang.String str, java.lang.Object... objArr) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format(str, objArr));
        }
    }

    public static void d(android.os.Handler handler) {
        android.os.Looper myLooper = android.os.Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            java.lang.String name = myLooper != null ? myLooper.getThread().getName() : "null current looper";
            java.lang.String name2 = handler.getLooper().getThread().getName();
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(name2).length() + 35 + java.lang.String.valueOf(name).length() + 1);
            sb.append("Must be called on ");
            sb.append(name2);
            sb.append(" thread, but got ");
            sb.append(name);
            sb.append(".");
            throw new java.lang.IllegalStateException(sb.toString());
        }
    }

    public static void e(java.lang.String str) {
        if (!com.google.android.gms.common.util.y.a()) {
            throw new java.lang.IllegalStateException(str);
        }
    }

    public static java.lang.String f(java.lang.String str) {
        if (android.text.TextUtils.isEmpty(str)) {
            throw new java.lang.IllegalArgumentException("Given String is empty or null");
        }
        return str;
    }

    public static java.lang.String g(java.lang.String str, java.lang.Object obj) {
        if (android.text.TextUtils.isEmpty(str)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.valueOf(obj));
        }
        return str;
    }

    public static void h() {
        i("Must not be called on GoogleApiHandler thread.");
    }

    public static void i(java.lang.String str) {
        android.os.Looper myLooper = android.os.Looper.myLooper();
        if (myLooper != null && j$.util.Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new java.lang.IllegalStateException(str);
        }
    }

    public static void j() {
        k("Must not be called on the main application thread");
    }

    public static void k(java.lang.String str) {
        if (com.google.android.gms.common.util.y.a()) {
            throw new java.lang.IllegalStateException(str);
        }
    }

    public static java.lang.Object l(java.lang.Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException("null reference");
    }

    public static java.lang.Object m(java.lang.Object obj, java.lang.Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new java.lang.NullPointerException(java.lang.String.valueOf(obj2));
    }

    public static int n(int i9) {
        if (i9 != 0) {
            return i9;
        }
        throw new java.lang.IllegalArgumentException("Given Integer is zero");
    }

    public static long o(long j9) {
        if (j9 != 0) {
            return j9;
        }
        throw new java.lang.IllegalArgumentException("Given Long is zero");
    }

    public static void p(boolean z9) {
        if (!z9) {
            throw new java.lang.IllegalStateException();
        }
    }

    public static void q(boolean z9, java.lang.Object obj) {
        if (!z9) {
            throw new java.lang.IllegalStateException(java.lang.String.valueOf(obj));
        }
    }

    public static void r(boolean z9, java.lang.String str, java.lang.Object... objArr) {
        if (!z9) {
            throw new java.lang.IllegalStateException(java.lang.String.format(str, objArr));
        }
    }
}
