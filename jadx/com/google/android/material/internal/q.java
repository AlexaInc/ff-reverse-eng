package com.google.android.material.internal;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class q {

    /* renamed from: c, reason: collision with root package name */
    private float f17668c;

    /* renamed from: d, reason: collision with root package name */
    private float f17669d;

    /* renamed from: g, reason: collision with root package name */
    private J4.d f17672g;

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f17666a = new TextPaint(1);

    /* renamed from: b, reason: collision with root package name */
    private final J4.f f17667b = new a();

    /* renamed from: e, reason: collision with root package name */
    private boolean f17670e = true;

    /* renamed from: f, reason: collision with root package name */
    private WeakReference f17671f = new WeakReference(null);

    class a extends J4.f {
        a() {
        }

        @Override // J4.f
        public void a(int i5) {
            q.this.f17670e = true;
            b bVar = (b) q.this.f17671f.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // J4.f
        public void b(Typeface typeface, boolean z5) {
            if (z5) {
                return;
            }
            q.this.f17670e = true;
            b bVar = (b) q.this.f17671f.get();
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

    public q(b bVar) {
        i(bVar);
    }

    private float c(String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.f17666a.getFontMetrics().ascent);
    }

    private float d(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.f17666a.measureText(charSequence, 0, charSequence.length());
    }

    private void h(String str) {
        this.f17668c = d(str);
        this.f17669d = c(str);
        this.f17670e = false;
    }

    public J4.d e() {
        return this.f17672g;
    }

    public TextPaint f() {
        return this.f17666a;
    }

    public float g(String str) {
        if (!this.f17670e) {
            return this.f17668c;
        }
        h(str);
        return this.f17668c;
    }

    public void i(b bVar) {
        this.f17671f = new WeakReference(bVar);
    }

    public void j(J4.d dVar, Context context) {
        if (this.f17672g != dVar) {
            this.f17672g = dVar;
            if (dVar != null) {
                dVar.o(context, this.f17666a, this.f17667b);
                b bVar = (b) this.f17671f.get();
                if (bVar != null) {
                    this.f17666a.drawableState = bVar.getState();
                }
                dVar.n(context, this.f17666a, this.f17667b);
                this.f17670e = true;
            }
            b bVar2 = (b) this.f17671f.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void k(boolean z5) {
        this.f17670e = z5;
    }

    public void l(Context context) {
        this.f17672g.n(context, this.f17666a, this.f17667b);
    }
}
