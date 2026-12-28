package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class o {

    /* renamed from: n, reason: collision with root package name */
    static final int f20732n;

    /* renamed from: o, reason: collision with root package name */
    private static boolean f20733o;

    /* renamed from: p, reason: collision with root package name */
    private static java.lang.reflect.Constructor f20734p;

    /* renamed from: q, reason: collision with root package name */
    private static java.lang.Object f20735q;

    /* renamed from: a, reason: collision with root package name */
    private java.lang.CharSequence f20736a;

    /* renamed from: b, reason: collision with root package name */
    private final android.text.TextPaint f20737b;

    /* renamed from: c, reason: collision with root package name */
    private final int f20738c;

    /* renamed from: e, reason: collision with root package name */
    private int f20740e;

    /* renamed from: l, reason: collision with root package name */
    private boolean f20747l;

    /* renamed from: d, reason: collision with root package name */
    private int f20739d = 0;

    /* renamed from: f, reason: collision with root package name */
    private android.text.Layout.Alignment f20741f = android.text.Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g, reason: collision with root package name */
    private int f20742g = com.google.protobuf.Reader.READ_DONE;

    /* renamed from: h, reason: collision with root package name */
    private float f20743h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    private float f20744i = 1.0f;

    /* renamed from: j, reason: collision with root package name */
    private int f20745j = f20732n;

    /* renamed from: k, reason: collision with root package name */
    private boolean f20746k = true;

    /* renamed from: m, reason: collision with root package name */
    private android.text.TextUtils.TruncateAt f20748m = null;

    static class a extends java.lang.Exception {
        a(java.lang.Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f20732n = android.os.Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private o(java.lang.CharSequence charSequence, android.text.TextPaint textPaint, int i9) {
        this.f20736a = charSequence;
        this.f20737b = textPaint;
        this.f20738c = i9;
        this.f20740e = charSequence.length();
    }

    private void b() {
        if (f20733o) {
            return;
        }
        try {
            f20735q = this.f20747l && android.os.Build.VERSION.SDK_INT >= 23 ? android.text.TextDirectionHeuristics.RTL : android.text.TextDirectionHeuristics.LTR;
            java.lang.Class cls = java.lang.Integer.TYPE;
            java.lang.Class cls2 = java.lang.Float.TYPE;
            java.lang.reflect.Constructor declaredConstructor = android.text.StaticLayout.class.getDeclaredConstructor(java.lang.CharSequence.class, cls, cls, android.text.TextPaint.class, cls, android.text.Layout.Alignment.class, android.text.TextDirectionHeuristic.class, cls2, cls2, java.lang.Boolean.TYPE, android.text.TextUtils.TruncateAt.class, cls, cls);
            f20734p = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f20733o = true;
        } catch (java.lang.Exception e9) {
            throw new com.google.android.material.internal.o.a(e9);
        }
    }

    public static com.google.android.material.internal.o c(java.lang.CharSequence charSequence, android.text.TextPaint textPaint, int i9) {
        return new com.google.android.material.internal.o(charSequence, textPaint, i9);
    }

    public android.text.StaticLayout a() {
        android.text.StaticLayout.Builder obtain;
        android.text.StaticLayout build;
        if (this.f20736a == null) {
            this.f20736a = "";
        }
        int max = java.lang.Math.max(0, this.f20738c);
        java.lang.CharSequence charSequence = this.f20736a;
        if (this.f20742g == 1) {
            charSequence = android.text.TextUtils.ellipsize(charSequence, this.f20737b, max, this.f20748m);
        }
        int min = java.lang.Math.min(charSequence.length(), this.f20740e);
        this.f20740e = min;
        if (android.os.Build.VERSION.SDK_INT < 23) {
            b();
            try {
                return (android.text.StaticLayout) ((java.lang.reflect.Constructor) V.g.g(f20734p)).newInstance(charSequence, java.lang.Integer.valueOf(this.f20739d), java.lang.Integer.valueOf(this.f20740e), this.f20737b, java.lang.Integer.valueOf(max), this.f20741f, V.g.g(f20735q), java.lang.Float.valueOf(1.0f), java.lang.Float.valueOf(0.0f), java.lang.Boolean.valueOf(this.f20746k), null, java.lang.Integer.valueOf(max), java.lang.Integer.valueOf(this.f20742g));
            } catch (java.lang.Exception e9) {
                throw new com.google.android.material.internal.o.a(e9);
            }
        }
        if (this.f20747l && this.f20742g == 1) {
            this.f20741f = android.text.Layout.Alignment.ALIGN_OPPOSITE;
        }
        obtain = android.text.StaticLayout.Builder.obtain(charSequence, this.f20739d, min, this.f20737b, max);
        obtain.setAlignment(this.f20741f);
        obtain.setIncludePad(this.f20746k);
        obtain.setTextDirection(this.f20747l ? android.text.TextDirectionHeuristics.RTL : android.text.TextDirectionHeuristics.LTR);
        android.text.TextUtils.TruncateAt truncateAt = this.f20748m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f20742g);
        float f9 = this.f20743h;
        if (f9 != 0.0f || this.f20744i != 1.0f) {
            obtain.setLineSpacing(f9, this.f20744i);
        }
        if (this.f20742g > 1) {
            obtain.setHyphenationFrequency(this.f20745j);
        }
        build = obtain.build();
        return build;
    }

    public com.google.android.material.internal.o d(android.text.Layout.Alignment alignment) {
        this.f20741f = alignment;
        return this;
    }

    public com.google.android.material.internal.o e(android.text.TextUtils.TruncateAt truncateAt) {
        this.f20748m = truncateAt;
        return this;
    }

    public com.google.android.material.internal.o f(int i9) {
        this.f20745j = i9;
        return this;
    }

    public com.google.android.material.internal.o g(boolean z9) {
        this.f20746k = z9;
        return this;
    }

    public com.google.android.material.internal.o h(boolean z9) {
        this.f20747l = z9;
        return this;
    }

    public com.google.android.material.internal.o i(float f9, float f10) {
        this.f20743h = f9;
        this.f20744i = f10;
        return this;
    }

    public com.google.android.material.internal.o j(int i9) {
        this.f20742g = i9;
        return this;
    }

    public com.google.android.material.internal.o k(com.google.android.material.internal.p pVar) {
        return this;
    }
}
