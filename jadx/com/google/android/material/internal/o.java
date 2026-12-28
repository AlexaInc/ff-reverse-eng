package com.google.android.material.internal;

import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class o {

    /* renamed from: n, reason: collision with root package name */
    static final int f17649n;

    /* renamed from: o, reason: collision with root package name */
    private static boolean f17650o;

    /* renamed from: p, reason: collision with root package name */
    private static Constructor f17651p;

    /* renamed from: q, reason: collision with root package name */
    private static Object f17652q;

    /* renamed from: a, reason: collision with root package name */
    private CharSequence f17653a;

    /* renamed from: b, reason: collision with root package name */
    private final TextPaint f17654b;

    /* renamed from: c, reason: collision with root package name */
    private final int f17655c;

    /* renamed from: e, reason: collision with root package name */
    private int f17657e;

    /* renamed from: l, reason: collision with root package name */
    private boolean f17664l;

    /* renamed from: d, reason: collision with root package name */
    private int f17656d = 0;

    /* renamed from: f, reason: collision with root package name */
    private Layout.Alignment f17658f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g, reason: collision with root package name */
    private int f17659g = Integer.MAX_VALUE;

    /* renamed from: h, reason: collision with root package name */
    private float f17660h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    private float f17661i = 1.0f;

    /* renamed from: j, reason: collision with root package name */
    private int f17662j = f17649n;

    /* renamed from: k, reason: collision with root package name */
    private boolean f17663k = true;

    /* renamed from: m, reason: collision with root package name */
    private TextUtils.TruncateAt f17665m = null;

    static class a extends Exception {
        a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    static {
        f17649n = Build.VERSION.SDK_INT >= 23 ? 1 : 0;
    }

    private o(CharSequence charSequence, TextPaint textPaint, int i5) {
        this.f17653a = charSequence;
        this.f17654b = textPaint;
        this.f17655c = i5;
        this.f17657e = charSequence.length();
    }

    private void b() {
        if (f17650o) {
            return;
        }
        try {
            f17652q = this.f17664l && Build.VERSION.SDK_INT >= 23 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            f17651p = declaredConstructor;
            declaredConstructor.setAccessible(true);
            f17650o = true;
        } catch (Exception e5) {
            throw new a(e5);
        }
    }

    public static o c(CharSequence charSequence, TextPaint textPaint, int i5) {
        return new o(charSequence, textPaint, i5);
    }

    public StaticLayout a() {
        StaticLayout.Builder obtain;
        StaticLayout build;
        if (this.f17653a == null) {
            this.f17653a = "";
        }
        int max = Math.max(0, this.f17655c);
        CharSequence charSequence = this.f17653a;
        if (this.f17659g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f17654b, max, this.f17665m);
        }
        int min = Math.min(charSequence.length(), this.f17657e);
        this.f17657e = min;
        if (Build.VERSION.SDK_INT < 23) {
            b();
            try {
                return (StaticLayout) ((Constructor) V.g.g(f17651p)).newInstance(charSequence, Integer.valueOf(this.f17656d), Integer.valueOf(this.f17657e), this.f17654b, Integer.valueOf(max), this.f17658f, V.g.g(f17652q), Float.valueOf(1.0f), Float.valueOf(0.0f), Boolean.valueOf(this.f17663k), null, Integer.valueOf(max), Integer.valueOf(this.f17659g));
            } catch (Exception e5) {
                throw new a(e5);
            }
        }
        if (this.f17664l && this.f17659g == 1) {
            this.f17658f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        obtain = StaticLayout.Builder.obtain(charSequence, this.f17656d, min, this.f17654b, max);
        obtain.setAlignment(this.f17658f);
        obtain.setIncludePad(this.f17663k);
        obtain.setTextDirection(this.f17664l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f17665m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f17659g);
        float f5 = this.f17660h;
        if (f5 != 0.0f || this.f17661i != 1.0f) {
            obtain.setLineSpacing(f5, this.f17661i);
        }
        if (this.f17659g > 1) {
            obtain.setHyphenationFrequency(this.f17662j);
        }
        build = obtain.build();
        return build;
    }

    public o d(Layout.Alignment alignment) {
        this.f17658f = alignment;
        return this;
    }

    public o e(TextUtils.TruncateAt truncateAt) {
        this.f17665m = truncateAt;
        return this;
    }

    public o f(int i5) {
        this.f17662j = i5;
        return this;
    }

    public o g(boolean z5) {
        this.f17663k = z5;
        return this;
    }

    public o h(boolean z5) {
        this.f17664l = z5;
        return this;
    }

    public o i(float f5, float f6) {
        this.f17660h = f5;
        this.f17661i = f6;
        return this;
    }

    public o j(int i5) {
        this.f17659g = i5;
        return this;
    }

    public o k(p pVar) {
        return this;
    }
}
