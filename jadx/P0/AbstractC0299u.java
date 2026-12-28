package P0;

import android.util.Log;

/* renamed from: P0.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0299u {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f1888a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private static volatile AbstractC0299u f1889b = null;

    /* renamed from: c, reason: collision with root package name */
    private static final int f1890c = 20;

    /* renamed from: P0.u$a */
    public static class a extends AbstractC0299u {

        /* renamed from: d, reason: collision with root package name */
        private final int f1891d;

        public a(int i5) {
            super(i5);
            this.f1891d = i5;
        }

        @Override // P0.AbstractC0299u
        public void a(String str, String str2) {
            if (this.f1891d <= 3) {
                Log.d(str, str2);
            }
        }

        @Override // P0.AbstractC0299u
        public void b(String str, String str2, Throwable th) {
            if (this.f1891d <= 3) {
                Log.d(str, str2, th);
            }
        }

        @Override // P0.AbstractC0299u
        public void c(String str, String str2) {
            if (this.f1891d <= 6) {
                Log.e(str, str2);
            }
        }

        @Override // P0.AbstractC0299u
        public void d(String str, String str2, Throwable th) {
            if (this.f1891d <= 6) {
                Log.e(str, str2, th);
            }
        }

        @Override // P0.AbstractC0299u
        public void f(String str, String str2) {
            if (this.f1891d <= 4) {
                Log.i(str, str2);
            }
        }

        @Override // P0.AbstractC0299u
        public void g(String str, String str2, Throwable th) {
            if (this.f1891d <= 4) {
                Log.i(str, str2, th);
            }
        }

        @Override // P0.AbstractC0299u
        public void j(String str, String str2) {
            if (this.f1891d <= 2) {
                Log.v(str, str2);
            }
        }

        @Override // P0.AbstractC0299u
        public void k(String str, String str2) {
            if (this.f1891d <= 5) {
                Log.w(str, str2);
            }
        }

        @Override // P0.AbstractC0299u
        public void l(String str, String str2, Throwable th) {
            if (this.f1891d <= 5) {
                Log.w(str, str2, th);
            }
        }
    }

    public AbstractC0299u(int i5) {
    }

    public static AbstractC0299u e() {
        AbstractC0299u abstractC0299u;
        synchronized (f1888a) {
            try {
                if (f1889b == null) {
                    f1889b = new a(3);
                }
                abstractC0299u = f1889b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC0299u;
    }

    public static void h(AbstractC0299u abstractC0299u) {
        synchronized (f1888a) {
            try {
                if (f1889b == null) {
                    f1889b = abstractC0299u;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String i(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i5 = f1890c;
        if (length >= i5) {
            sb.append(str.substring(0, i5));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(String str, String str2);

    public abstract void b(String str, String str2, Throwable th);

    public abstract void c(String str, String str2);

    public abstract void d(String str, String str2, Throwable th);

    public abstract void f(String str, String str2);

    public abstract void g(String str, String str2, Throwable th);

    public abstract void j(String str, String str2);

    public abstract void k(String str, String str2);

    public abstract void l(String str, String str2, Throwable th);
}
