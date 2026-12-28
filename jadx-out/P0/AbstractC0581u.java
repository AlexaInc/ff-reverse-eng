package P0;

/* renamed from: P0.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0581u {

    /* renamed from: a, reason: collision with root package name */
    private static final java.lang.Object f3276a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile P0.AbstractC0581u f3277b = null;

    /* renamed from: c, reason: collision with root package name */
    private static final int f3278c = 20;

    /* renamed from: P0.u$a */
    public static class a extends P0.AbstractC0581u {

        /* renamed from: d, reason: collision with root package name */
        private final int f3279d;

        public a(int i9) {
            super(i9);
            this.f3279d = i9;
        }

        @Override // P0.AbstractC0581u
        public void a(java.lang.String str, java.lang.String str2) {
            if (this.f3279d <= 3) {
                android.util.Log.d(str, str2);
            }
        }

        @Override // P0.AbstractC0581u
        public void b(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            if (this.f3279d <= 3) {
                android.util.Log.d(str, str2, th);
            }
        }

        @Override // P0.AbstractC0581u
        public void c(java.lang.String str, java.lang.String str2) {
            if (this.f3279d <= 6) {
                android.util.Log.e(str, str2);
            }
        }

        @Override // P0.AbstractC0581u
        public void d(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            if (this.f3279d <= 6) {
                android.util.Log.e(str, str2, th);
            }
        }

        @Override // P0.AbstractC0581u
        public void f(java.lang.String str, java.lang.String str2) {
            if (this.f3279d <= 4) {
                android.util.Log.i(str, str2);
            }
        }

        @Override // P0.AbstractC0581u
        public void g(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            if (this.f3279d <= 4) {
                android.util.Log.i(str, str2, th);
            }
        }

        @Override // P0.AbstractC0581u
        public void j(java.lang.String str, java.lang.String str2) {
            if (this.f3279d <= 2) {
                android.util.Log.v(str, str2);
            }
        }

        @Override // P0.AbstractC0581u
        public void k(java.lang.String str, java.lang.String str2) {
            if (this.f3279d <= 5) {
                android.util.Log.w(str, str2);
            }
        }

        @Override // P0.AbstractC0581u
        public void l(java.lang.String str, java.lang.String str2, java.lang.Throwable th) {
            if (this.f3279d <= 5) {
                android.util.Log.w(str, str2, th);
            }
        }
    }

    public AbstractC0581u(int i9) {
    }

    public static P0.AbstractC0581u e() {
        P0.AbstractC0581u abstractC0581u;
        synchronized (f3276a) {
            try {
                if (f3277b == null) {
                    f3277b = new P0.AbstractC0581u.a(3);
                }
                abstractC0581u = f3277b;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return abstractC0581u;
    }

    public static void h(P0.AbstractC0581u abstractC0581u) {
        synchronized (f3276a) {
            try {
                if (f3277b == null) {
                    f3277b = abstractC0581u;
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public static java.lang.String i(java.lang.String str) {
        int length = str.length();
        java.lang.StringBuilder sb = new java.lang.StringBuilder(23);
        sb.append("WM-");
        int i9 = f3278c;
        if (length >= i9) {
            sb.append(str.substring(0, i9));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(java.lang.String str, java.lang.String str2);

    public abstract void b(java.lang.String str, java.lang.String str2, java.lang.Throwable th);

    public abstract void c(java.lang.String str, java.lang.String str2);

    public abstract void d(java.lang.String str, java.lang.String str2, java.lang.Throwable th);

    public abstract void f(java.lang.String str, java.lang.String str2);

    public abstract void g(java.lang.String str, java.lang.String str2, java.lang.Throwable th);

    public abstract void j(java.lang.String str, java.lang.String str2);

    public abstract void k(java.lang.String str, java.lang.String str2);

    public abstract void l(java.lang.String str, java.lang.String str2, java.lang.Throwable th);
}
