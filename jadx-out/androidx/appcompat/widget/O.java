package androidx.appcompat.widget;

/* loaded from: /home/user/ff_apk/classes.dex */
class O {

    /* renamed from: a, reason: collision with root package name */
    private int f7898a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f7899b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f7900c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    private int f7901d = Integer.MIN_VALUE;

    /* renamed from: e, reason: collision with root package name */
    private int f7902e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f7903f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7904g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7905h = false;

    O() {
    }

    public int a() {
        return this.f7904g ? this.f7898a : this.f7899b;
    }

    public int b() {
        return this.f7898a;
    }

    public int c() {
        return this.f7899b;
    }

    public int d() {
        return this.f7904g ? this.f7899b : this.f7898a;
    }

    public void e(int i9, int i10) {
        this.f7905h = false;
        if (i9 != Integer.MIN_VALUE) {
            this.f7902e = i9;
            this.f7898a = i9;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f7903f = i10;
            this.f7899b = i10;
        }
    }

    public void f(boolean z9) {
        if (z9 == this.f7904g) {
            return;
        }
        this.f7904g = z9;
        if (!this.f7905h) {
            this.f7898a = this.f7902e;
            this.f7899b = this.f7903f;
            return;
        }
        if (z9) {
            int i9 = this.f7901d;
            if (i9 == Integer.MIN_VALUE) {
                i9 = this.f7902e;
            }
            this.f7898a = i9;
            int i10 = this.f7900c;
            if (i10 == Integer.MIN_VALUE) {
                i10 = this.f7903f;
            }
            this.f7899b = i10;
            return;
        }
        int i11 = this.f7900c;
        if (i11 == Integer.MIN_VALUE) {
            i11 = this.f7902e;
        }
        this.f7898a = i11;
        int i12 = this.f7901d;
        if (i12 == Integer.MIN_VALUE) {
            i12 = this.f7903f;
        }
        this.f7899b = i12;
    }

    public void g(int i9, int i10) {
        this.f7900c = i9;
        this.f7901d = i10;
        this.f7905h = true;
        if (this.f7904g) {
            if (i10 != Integer.MIN_VALUE) {
                this.f7898a = i10;
            }
            if (i9 != Integer.MIN_VALUE) {
                this.f7899b = i9;
                return;
            }
            return;
        }
        if (i9 != Integer.MIN_VALUE) {
            this.f7898a = i9;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f7899b = i10;
        }
    }
}
