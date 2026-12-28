package J4;

import L.h;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final ColorStateList f1109a;

    /* renamed from: b, reason: collision with root package name */
    public final ColorStateList f1110b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f1111c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1112d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1113e;

    /* renamed from: f, reason: collision with root package name */
    public final int f1114f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f1115g;

    /* renamed from: h, reason: collision with root package name */
    public final float f1116h;

    /* renamed from: i, reason: collision with root package name */
    public final float f1117i;

    /* renamed from: j, reason: collision with root package name */
    public final float f1118j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f1119k;

    /* renamed from: l, reason: collision with root package name */
    public final float f1120l;

    /* renamed from: m, reason: collision with root package name */
    private ColorStateList f1121m;

    /* renamed from: n, reason: collision with root package name */
    private float f1122n;

    /* renamed from: o, reason: collision with root package name */
    private final int f1123o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f1124p = false;

    /* renamed from: q, reason: collision with root package name */
    private Typeface f1125q;

    class a extends h.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f1126a;

        a(f fVar) {
            this.f1126a = fVar;
        }

        @Override // L.h.e
        public void f(int i5) {
            d.this.f1124p = true;
            this.f1126a.a(i5);
        }

        @Override // L.h.e
        public void g(Typeface typeface) {
            d dVar = d.this;
            dVar.f1125q = Typeface.create(typeface, dVar.f1113e);
            d.this.f1124p = true;
            this.f1126a.b(d.this.f1125q, false);
        }
    }

    class b extends f {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f1128a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f1129b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f1130c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f1128a = context;
            this.f1129b = textPaint;
            this.f1130c = fVar;
        }

        @Override // J4.f
        public void a(int i5) {
            this.f1130c.a(i5);
        }

        @Override // J4.f
        public void b(Typeface typeface, boolean z5) {
            d.this.p(this.f1128a, this.f1129b, typeface);
            this.f1130c.b(typeface, z5);
        }
    }

    public d(Context context, int i5) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i5, w4.j.K5);
        l(obtainStyledAttributes.getDimension(w4.j.L5, 0.0f));
        k(c.a(context, obtainStyledAttributes, w4.j.O5));
        this.f1109a = c.a(context, obtainStyledAttributes, w4.j.P5);
        this.f1110b = c.a(context, obtainStyledAttributes, w4.j.Q5);
        this.f1113e = obtainStyledAttributes.getInt(w4.j.N5, 0);
        this.f1114f = obtainStyledAttributes.getInt(w4.j.M5, 1);
        int e5 = c.e(obtainStyledAttributes, w4.j.W5, w4.j.V5);
        this.f1123o = obtainStyledAttributes.getResourceId(e5, 0);
        this.f1112d = obtainStyledAttributes.getString(e5);
        this.f1115g = obtainStyledAttributes.getBoolean(w4.j.X5, false);
        this.f1111c = c.a(context, obtainStyledAttributes, w4.j.R5);
        this.f1116h = obtainStyledAttributes.getFloat(w4.j.S5, 0.0f);
        this.f1117i = obtainStyledAttributes.getFloat(w4.j.T5, 0.0f);
        this.f1118j = obtainStyledAttributes.getFloat(w4.j.U5, 0.0f);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(i5, w4.j.f23549D3);
        this.f1119k = obtainStyledAttributes2.hasValue(w4.j.f23555E3);
        this.f1120l = obtainStyledAttributes2.getFloat(w4.j.f23555E3, 0.0f);
        obtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f1125q == null && (str = this.f1112d) != null) {
            this.f1125q = Typeface.create(str, this.f1113e);
        }
        if (this.f1125q == null) {
            int i5 = this.f1114f;
            if (i5 == 1) {
                this.f1125q = Typeface.SANS_SERIF;
            } else if (i5 == 2) {
                this.f1125q = Typeface.SERIF;
            } else if (i5 != 3) {
                this.f1125q = Typeface.DEFAULT;
            } else {
                this.f1125q = Typeface.MONOSPACE;
            }
            this.f1125q = Typeface.create(this.f1125q, this.f1113e);
        }
    }

    private boolean m(Context context) {
        if (e.a()) {
            return true;
        }
        int i5 = this.f1123o;
        return (i5 != 0 ? L.h.c(context, i5) : null) != null;
    }

    public Typeface e() {
        d();
        return this.f1125q;
    }

    public Typeface f(Context context) {
        if (this.f1124p) {
            return this.f1125q;
        }
        if (!context.isRestricted()) {
            try {
                Typeface g5 = L.h.g(context, this.f1123o);
                this.f1125q = g5;
                if (g5 != null) {
                    this.f1125q = Typeface.create(g5, this.f1113e);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e5) {
                Log.d("TextAppearance", "Error loading font " + this.f1112d, e5);
            }
        }
        d();
        this.f1124p = true;
        return this.f1125q;
    }

    public void g(Context context, f fVar) {
        if (m(context)) {
            f(context);
        } else {
            d();
        }
        int i5 = this.f1123o;
        if (i5 == 0) {
            this.f1124p = true;
        }
        if (this.f1124p) {
            fVar.b(this.f1125q, true);
            return;
        }
        try {
            L.h.i(context, i5, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f1124p = true;
            fVar.a(1);
        } catch (Exception e5) {
            Log.d("TextAppearance", "Error loading font " + this.f1112d, e5);
            this.f1124p = true;
            fVar.a(-3);
        }
    }

    public void h(Context context, TextPaint textPaint, f fVar) {
        p(context, textPaint, e());
        g(context, new b(context, textPaint, fVar));
    }

    public ColorStateList i() {
        return this.f1121m;
    }

    public float j() {
        return this.f1122n;
    }

    public void k(ColorStateList colorStateList) {
        this.f1121m = colorStateList;
    }

    public void l(float f5) {
        this.f1122n = f5;
    }

    public void n(Context context, TextPaint textPaint, f fVar) {
        o(context, textPaint, fVar);
        ColorStateList colorStateList = this.f1121m;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f5 = this.f1118j;
        float f6 = this.f1116h;
        float f7 = this.f1117i;
        ColorStateList colorStateList2 = this.f1111c;
        textPaint.setShadowLayer(f5, f6, f7, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void o(Context context, TextPaint textPaint, f fVar) {
        if (m(context)) {
            p(context, textPaint, f(context));
        } else {
            h(context, textPaint, fVar);
        }
    }

    public void p(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface a5 = j.a(context, typeface);
        if (a5 != null) {
            typeface = a5;
        }
        textPaint.setTypeface(typeface);
        int i5 = this.f1113e & (~typeface.getStyle());
        textPaint.setFakeBoldText((i5 & 1) != 0);
        textPaint.setTextSkewX((i5 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f1122n);
        if (this.f1119k) {
            textPaint.setLetterSpacing(this.f1120l);
        }
    }
}
