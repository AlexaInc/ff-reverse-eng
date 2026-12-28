package com.google.android.material.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
public class q {

    /* renamed from: c, reason: collision with root package name */
    private float f20751c;

    /* renamed from: d, reason: collision with root package name */
    private float f20752d;

    /* renamed from: g, reason: collision with root package name */
    private J4.d f20755g;

    /* renamed from: a, reason: collision with root package name */
    private final android.text.TextPaint f20749a = new android.text.TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    private final J4.f f20750b = new com.google.android.material.internal.q.a();

    /* renamed from: e, reason: collision with root package name */
    private boolean f20753e = true;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.ref.WeakReference f20754f = new java.lang.ref.WeakReference(null);

    class a extends J4.f {
        a() {
        }

        @Override // J4.f
        public void a(int i9) {
            com.google.android.material.internal.q.this.f20753e = true;
            com.google.android.material.internal.q.b bVar = (com.google.android.material.internal.q.b) com.google.android.material.internal.q.this.f20754f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // J4.f
        public void b(android.graphics.Typeface typeface, boolean z9) {
            if (z9) {
                return;
            }
            com.google.android.material.internal.q.this.f20753e = true;
            com.google.android.material.internal.q.b bVar = (com.google.android.material.internal.q.b) com.google.android.material.internal.q.this.f20754f.get();
            if (bVar != null) {
                bVar.a();
            }
        }
    }

    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public q(com.google.android.material.internal.q.b bVar) {
        i(bVar);
    }

    private float c(java.lang.String str) {
        if (str == null) {
            return 0.0f;
        }
        return java.lang.Math.abs(this.f20749a.getFontMetrics().ascent);
    }

    private float d(java.lang.CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f20749a.measureText(charSequence, 0, charSequence.length());
    }

    private void h(java.lang.String str) {
        this.f20751c = d(str);
        this.f20752d = c(str);
        this.f20753e = false;
    }

    public J4.d e() {
        return this.f20755g;
    }

    public android.text.TextPaint f() {
        return this.f20749a;
    }

    public float g(java.lang.String str) {
        if (!this.f20753e) {
            return this.f20751c;
        }
        h(str);
        return this.f20751c;
    }

    public void i(com.google.android.material.internal.q.b bVar) {
        this.f20754f = new java.lang.ref.WeakReference(bVar);
    }

    public void j(J4.d dVar, android.content.Context context) {
        if (this.f20755g != dVar) {
            this.f20755g = dVar;
            if (dVar != null) {
                dVar.o(context, this.f20749a, this.f20750b);
                com.google.android.material.internal.q.b bVar = (com.google.android.material.internal.q.b) this.f20754f.get();
                if (bVar != null) {
                    this.f20749a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f20749a, this.f20750b);
                this.f20753e = true;
            }
            com.google.android.material.internal.q.b bVar2 = (com.google.android.material.internal.q.b) this.f20754f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void k(boolean z9) {
        this.f20753e = z9;
    }

    public void l(android.content.Context context) {
        this.f20755g.n(context, this.f20749a, this.f20750b);
    }
}
