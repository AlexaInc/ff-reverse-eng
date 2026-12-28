package androidx.appcompat.widget;

/* renamed from: androidx.appcompat.widget.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
class C0788f {

    /* renamed from: a, reason: collision with root package name */
    private final android.widget.CheckedTextView f8189a;

    /* renamed from: b, reason: collision with root package name */
    private android.content.res.ColorStateList f8190b = null;

    /* renamed from: c, reason: collision with root package name */
    private android.graphics.PorterDuff.Mode f8191c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f8192d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f8193e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f8194f;

    C0788f(android.widget.CheckedTextView checkedTextView) {
        this.f8189a = checkedTextView;
    }

    void a() {
        android.graphics.drawable.Drawable a9 = androidx.core.widget.b.a(this.f8189a);
        if (a9 != null) {
            if (this.f8192d || this.f8193e) {
                android.graphics.drawable.Drawable mutate = N.a.r(a9).mutate();
                if (this.f8192d) {
                    N.a.o(mutate, this.f8190b);
                }
                if (this.f8193e) {
                    N.a.p(mutate, this.f8191c);
                }
                if (mutate.isStateful()) {
                    mutate.setState(this.f8189a.getDrawableState());
                }
                this.f8189a.setCheckMarkDrawable(mutate);
            }
        }
    }

    android.content.res.ColorStateList b() {
        return this.f8190b;
    }

    android.graphics.PorterDuff.Mode c() {
        return this.f8191c;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0065 A[Catch: all -> 0x003d, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x001f, B:5:0x0027, B:8:0x002f, B:9:0x005d, B:11:0x0065, B:12:0x0070, B:14:0x0078, B:21:0x0040, B:23:0x0048, B:25:0x0050), top: B:2:0x001f }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0078 A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:3:0x001f, B:5:0x0027, B:8:0x002f, B:9:0x005d, B:11:0x0065, B:12:0x0070, B:14:0x0078, B:21:0x0040, B:23:0x0048, B:25:0x0050), top: B:2:0x001f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void d(android.util.AttributeSet r11, int r12) {
        /*
            r10 = this;
            android.widget.CheckedTextView r0 = r10.f8189a
            android.content.Context r0 = r0.getContext()
            int[] r1 = n.j.f29175P0
            r2 = 0
            androidx.appcompat.widget.W r1 = androidx.appcompat.widget.W.v(r0, r11, r1, r12, r2)
            android.widget.CheckedTextView r3 = r10.f8189a
            android.content.Context r4 = r3.getContext()
            int[] r5 = n.j.f29175P0
            android.content.res.TypedArray r7 = r1.r()
            r9 = 0
            r6 = r11
            r8 = r12
            W.X.m0(r3, r4, r5, r6, r7, r8, r9)
            int r11 = n.j.f29185R0     // Catch: java.lang.Throwable -> L3d
            boolean r11 = r1.s(r11)     // Catch: java.lang.Throwable -> L3d
            if (r11 == 0) goto L40
            int r11 = n.j.f29185R0     // Catch: java.lang.Throwable -> L3d
            int r11 = r1.n(r11, r2)     // Catch: java.lang.Throwable -> L3d
            if (r11 == 0) goto L40
            android.widget.CheckedTextView r12 = r10.f8189a     // Catch: java.lang.Throwable -> L3d android.content.res.Resources.NotFoundException -> L40
            android.content.Context r0 = r12.getContext()     // Catch: java.lang.Throwable -> L3d android.content.res.Resources.NotFoundException -> L40
            android.graphics.drawable.Drawable r11 = o.AbstractC3024a.b(r0, r11)     // Catch: java.lang.Throwable -> L3d android.content.res.Resources.NotFoundException -> L40
            r12.setCheckMarkDrawable(r11)     // Catch: java.lang.Throwable -> L3d android.content.res.Resources.NotFoundException -> L40
            goto L5d
        L3d:
            r0 = move-exception
            r11 = r0
            goto L8d
        L40:
            int r11 = n.j.f29180Q0     // Catch: java.lang.Throwable -> L3d
            boolean r11 = r1.s(r11)     // Catch: java.lang.Throwable -> L3d
            if (r11 == 0) goto L5d
            int r11 = n.j.f29180Q0     // Catch: java.lang.Throwable -> L3d
            int r11 = r1.n(r11, r2)     // Catch: java.lang.Throwable -> L3d
            if (r11 == 0) goto L5d
            android.widget.CheckedTextView r12 = r10.f8189a     // Catch: java.lang.Throwable -> L3d
            android.content.Context r0 = r12.getContext()     // Catch: java.lang.Throwable -> L3d
            android.graphics.drawable.Drawable r11 = o.AbstractC3024a.b(r0, r11)     // Catch: java.lang.Throwable -> L3d
            r12.setCheckMarkDrawable(r11)     // Catch: java.lang.Throwable -> L3d
        L5d:
            int r11 = n.j.f29190S0     // Catch: java.lang.Throwable -> L3d
            boolean r11 = r1.s(r11)     // Catch: java.lang.Throwable -> L3d
            if (r11 == 0) goto L70
            android.widget.CheckedTextView r11 = r10.f8189a     // Catch: java.lang.Throwable -> L3d
            int r12 = n.j.f29190S0     // Catch: java.lang.Throwable -> L3d
            android.content.res.ColorStateList r12 = r1.c(r12)     // Catch: java.lang.Throwable -> L3d
            androidx.core.widget.b.b(r11, r12)     // Catch: java.lang.Throwable -> L3d
        L70:
            int r11 = n.j.f29195T0     // Catch: java.lang.Throwable -> L3d
            boolean r11 = r1.s(r11)     // Catch: java.lang.Throwable -> L3d
            if (r11 == 0) goto L89
            android.widget.CheckedTextView r11 = r10.f8189a     // Catch: java.lang.Throwable -> L3d
            int r12 = n.j.f29195T0     // Catch: java.lang.Throwable -> L3d
            r0 = -1
            int r12 = r1.k(r12, r0)     // Catch: java.lang.Throwable -> L3d
            r0 = 0
            android.graphics.PorterDuff$Mode r12 = androidx.appcompat.widget.E.e(r12, r0)     // Catch: java.lang.Throwable -> L3d
            androidx.core.widget.b.c(r11, r12)     // Catch: java.lang.Throwable -> L3d
        L89:
            r1.x()
            return
        L8d:
            r1.x()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0788f.d(android.util.AttributeSet, int):void");
    }

    void e() {
        if (this.f8194f) {
            this.f8194f = false;
        } else {
            this.f8194f = true;
            a();
        }
    }

    void f(android.content.res.ColorStateList colorStateList) {
        this.f8190b = colorStateList;
        this.f8192d = true;
        a();
    }

    void g(android.graphics.PorterDuff.Mode mode) {
        this.f8191c = mode;
        this.f8193e = true;
        a();
    }
}
