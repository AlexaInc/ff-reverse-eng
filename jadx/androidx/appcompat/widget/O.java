package androidx.appcompat.widget;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class O {

    /* renamed from: a, reason: collision with root package name */
    private int f4955a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f4956b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f4957c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    private int f4958d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f4959e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f4960f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f4961g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f4962h = false;

    O() {
    }

    public int a() {
        return this.f4961g ? this.f4955a : this.f4956b;
    }

    public int b() {
        return this.f4955a;
    }

    public int c() {
        return this.f4956b;
    }

    public int d() {
        return this.f4961g ? this.f4956b : this.f4955a;
    }

    public void e(int i5, int i6) {
        this.f4962h = false;
        if (i5 != Integer.MIN_VALUE) {
            this.f4959e = i5;
            this.f4955a = i5;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f4960f = i6;
            this.f4956b = i6;
        }
    }

    public void f(boolean z5) {
        if (z5 == this.f4961g) {
            return;
        }
        this.f4961g = z5;
        if (!this.f4962h) {
            this.f4955a = this.f4959e;
            this.f4956b = this.f4960f;
            return;
        }
        if (z5) {
            int i5 = this.f4958d;
            if (i5 == Integer.MIN_VALUE) {
                i5 = this.f4959e;
            }
            this.f4955a = i5;
            int i6 = this.f4957c;
            if (i6 == Integer.MIN_VALUE) {
                i6 = this.f4960f;
            }
            this.f4956b = i6;
            return;
        }
        int i7 = this.f4957c;
        if (i7 == Integer.MIN_VALUE) {
            i7 = this.f4959e;
        }
        this.f4955a = i7;
        int i8 = this.f4958d;
        if (i8 == Integer.MIN_VALUE) {
            i8 = this.f4960f;
        }
        this.f4956b = i8;
    }

    public void g(int i5, int i6) {
        this.f4957c = i5;
        this.f4958d = i6;
        this.f4962h = true;
        if (this.f4961g) {
            if (i6 != Integer.MIN_VALUE) {
                this.f4955a = i6;
            }
            if (i5 != Integer.MIN_VALUE) {
                this.f4956b = i5;
                return;
            }
            return;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f4955a = i5;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f4956b = i6;
        }
    }
}
