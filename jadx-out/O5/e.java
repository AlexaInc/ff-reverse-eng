package O5;

/* loaded from: /home/user/ff_apk/classes3.dex */
class e {

    /* renamed from: d, reason: collision with root package name */
    private static final long f3050d = java.util.concurrent.TimeUnit.HOURS.toMillis(24);

    /* renamed from: e, reason: collision with root package name */
    private static final long f3051e = java.util.concurrent.TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.installations.i f3052a = com.google.firebase.installations.i.c();

    /* renamed from: b, reason: collision with root package name */
    private long f3053b;

    /* renamed from: c, reason: collision with root package name */
    private int f3054c;

    e() {
    }

    private synchronized long a(int i9) {
        if (c(i9)) {
            return (long) java.lang.Math.min(java.lang.Math.pow(2.0d, this.f3054c) + this.f3052a.e(), f3051e);
        }
        return f3050d;
    }

    private static boolean c(int i9) {
        if (i9 != 429) {
            return i9 >= 500 && i9 < 600;
        }
        return true;
    }

    private static boolean d(int i9) {
        return (i9 >= 200 && i9 < 300) || i9 == 401 || i9 == 404;
    }

    private synchronized void e() {
        this.f3054c = 0;
    }

    public synchronized boolean b() {
        boolean z9;
        if (this.f3054c != 0) {
            z9 = this.f3052a.a() > this.f3053b;
        }
        return z9;
    }

    public synchronized void f(int i9) {
        if (d(i9)) {
            e();
            return;
        }
        this.f3054c++;
        this.f3053b = this.f3052a.a() + a(i9);
    }
}
