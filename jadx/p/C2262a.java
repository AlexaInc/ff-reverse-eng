package p;

import L.k;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.widget.M;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.b;
import p.d;
import q.AbstractC2284a;
import y.j;

/* renamed from: p.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C2262a extends p.d implements N.e {

    /* renamed from: X, reason: collision with root package name */
    private int f22719X;

    /* renamed from: Y, reason: collision with root package name */
    private int f22720Y;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f22721Z;

    /* renamed from: x, reason: collision with root package name */
    private c f22722x;

    /* renamed from: y, reason: collision with root package name */
    private g f22723y;

    /* renamed from: p.a$b */
    private static class b extends g {

        /* renamed from: a, reason: collision with root package name */
        private final Animatable f22724a;

        b(Animatable animatable) {
            super();
            this.f22724a = animatable;
        }

        @Override // p.C2262a.g
        public void c() {
            this.f22724a.start();
        }

        @Override // p.C2262a.g
        public void d() {
            this.f22724a.stop();
        }
    }

    /* renamed from: p.a$c */
    static class c extends d.a {

        /* renamed from: K, reason: collision with root package name */
        y.f f22725K;

        /* renamed from: L, reason: collision with root package name */
        j f22726L;

        c(c cVar, C2262a c2262a, Resources resources) {
            super(cVar, c2262a, resources);
            if (cVar != null) {
                this.f22725K = cVar.f22725K;
                this.f22726L = cVar.f22726L;
            } else {
                this.f22725K = new y.f();
                this.f22726L = new j();
            }
        }

        private static long D(int i5, int i6) {
            return i6 | (i5 << 32);
        }

        int B(int[] iArr, Drawable drawable, int i5) {
            int z5 = super.z(iArr, drawable);
            this.f22726L.j(z5, Integer.valueOf(i5));
            return z5;
        }

        int C(int i5, int i6, Drawable drawable, boolean z5) {
            int a5 = super.a(drawable);
            long D5 = D(i5, i6);
            long j5 = z5 ? 8589934592L : 0L;
            long j6 = a5;
            this.f22725K.a(D5, Long.valueOf(j6 | j5));
            if (z5) {
                this.f22725K.a(D(i6, i5), Long.valueOf(4294967296L | j6 | j5));
            }
            return a5;
        }

        int E(int i5) {
            if (i5 < 0) {
                return 0;
            }
            return ((Integer) this.f22726L.f(i5, 0)).intValue();
        }

        int F(int[] iArr) {
            int A5 = super.A(iArr);
            return A5 >= 0 ? A5 : super.A(StateSet.WILD_CARD);
        }

        int G(int i5, int i6) {
            return (int) ((Long) this.f22725K.f(D(i5, i6), -1L)).longValue();
        }

        boolean H(int i5, int i6) {
            return (((Long) this.f22725K.f(D(i5, i6), -1L)).longValue() & 4294967296L) != 0;
        }

        boolean I(int i5, int i6) {
            return (((Long) this.f22725K.f(D(i5, i6), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C2262a(this, null);
        }

        @Override // p.d.a, p.b.d
        void r() {
            this.f22725K = this.f22725K.clone();
            this.f22726L = this.f22726L.clone();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C2262a(this, resources);
        }
    }

    /* renamed from: p.a$d */
    private static class d extends g {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.vectordrawable.graphics.drawable.e f22727a;

        d(androidx.vectordrawable.graphics.drawable.e eVar) {
            super();
            this.f22727a = eVar;
        }

        @Override // p.C2262a.g
        public void c() {
            this.f22727a.start();
        }

        @Override // p.C2262a.g
        public void d() {
            this.f22727a.stop();
        }
    }

    /* renamed from: p.a$e */
    private static class e extends g {

        /* renamed from: a, reason: collision with root package name */
        private final ObjectAnimator f22728a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f22729b;

        e(AnimationDrawable animationDrawable, boolean z5, boolean z6) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i5 = z5 ? numberOfFrames - 1 : 0;
            int i6 = z5 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z5);
            ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i5, i6);
            ofInt.setAutoCancel(true);
            ofInt.setDuration(fVar.a());
            ofInt.setInterpolator(fVar);
            this.f22729b = z6;
            this.f22728a = ofInt;
        }

        @Override // p.C2262a.g
        public boolean a() {
            return this.f22729b;
        }

        @Override // p.C2262a.g
        public void b() {
            this.f22728a.reverse();
        }

        @Override // p.C2262a.g
        public void c() {
            this.f22728a.start();
        }

        @Override // p.C2262a.g
        public void d() {
            this.f22728a.cancel();
        }
    }

    /* renamed from: p.a$f */
    private static class f implements TimeInterpolator {

        /* renamed from: a, reason: collision with root package name */
        private int[] f22730a;

        /* renamed from: b, reason: collision with root package name */
        private int f22731b;

        /* renamed from: c, reason: collision with root package name */
        private int f22732c;

        f(AnimationDrawable animationDrawable, boolean z5) {
            b(animationDrawable, z5);
        }

        int a() {
            return this.f22732c;
        }

        int b(AnimationDrawable animationDrawable, boolean z5) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f22731b = numberOfFrames;
            int[] iArr = this.f22730a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f22730a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f22730a;
            int i5 = 0;
            for (int i6 = 0; i6 < numberOfFrames; i6++) {
                int duration = animationDrawable.getDuration(z5 ? (numberOfFrames - i6) - 1 : i6);
                iArr2[i6] = duration;
                i5 += duration;
            }
            this.f22732c = i5;
            return i5;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f5) {
            int i5 = (int) ((f5 * this.f22732c) + 0.5f);
            int i6 = this.f22731b;
            int[] iArr = this.f22730a;
            int i7 = 0;
            while (i7 < i6) {
                int i8 = iArr[i7];
                if (i5 < i8) {
                    break;
                }
                i5 -= i8;
                i7++;
            }
            return (i7 / i6) + (i7 < i6 ? i5 / this.f22732c : 0.0f);
        }
    }

    public C2262a() {
        this(null, null);
    }

    public static C2262a l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C2262a c2262a = new C2262a();
            c2262a.m(context, resources, xmlPullParser, attributeSet, theme);
            return c2262a;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    p(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    q(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void o() {
        onStateChange(getState());
    }

    private int p(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray s5 = k.s(resources, theme, attributeSet, q.c.f22850h);
        int resourceId = s5.getResourceId(q.c.f22851i, 0);
        int resourceId2 = s5.getResourceId(q.c.f22852j, -1);
        Drawable j5 = resourceId2 > 0 ? M.h().j(context, resourceId2) : null;
        s5.recycle();
        int[] j6 = j(attributeSet);
        if (j5 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j5 = xmlPullParser.getName().equals("vector") ? androidx.vectordrawable.graphics.drawable.j.c(resources, xmlPullParser, attributeSet, theme) : AbstractC2284a.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j5 != null) {
            return this.f22722x.B(j6, j5, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    private int q(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int next;
        TypedArray s5 = k.s(resources, theme, attributeSet, q.c.f22853k);
        int resourceId = s5.getResourceId(q.c.f22856n, -1);
        int resourceId2 = s5.getResourceId(q.c.f22855m, -1);
        int resourceId3 = s5.getResourceId(q.c.f22854l, -1);
        Drawable j5 = resourceId3 > 0 ? M.h().j(context, resourceId3) : null;
        boolean z5 = s5.getBoolean(q.c.f22857o, false);
        s5.recycle();
        if (j5 == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            j5 = xmlPullParser.getName().equals("animated-vector") ? androidx.vectordrawable.graphics.drawable.e.b(context, resources, xmlPullParser, attributeSet, theme) : AbstractC2284a.a(resources, xmlPullParser, attributeSet, theme);
        }
        if (j5 == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f22722x.C(resourceId, resourceId2, j5, z5);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    private boolean r(int i5) {
        int c5;
        int G5;
        g bVar;
        g gVar = this.f22723y;
        if (gVar == null) {
            c5 = c();
        } else {
            if (i5 == this.f22719X) {
                return true;
            }
            if (i5 == this.f22720Y && gVar.a()) {
                gVar.b();
                this.f22719X = this.f22720Y;
                this.f22720Y = i5;
                return true;
            }
            c5 = this.f22719X;
            gVar.d();
        }
        this.f22723y = null;
        this.f22720Y = -1;
        this.f22719X = -1;
        c cVar = this.f22722x;
        int E5 = cVar.E(c5);
        int E6 = cVar.E(i5);
        if (E6 == 0 || E5 == 0 || (G5 = cVar.G(E5, E6)) < 0) {
            return false;
        }
        boolean I5 = cVar.I(E5, E6);
        g(G5);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.H(E5, E6), I5);
        } else {
            if (!(current instanceof androidx.vectordrawable.graphics.drawable.e)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((androidx.vectordrawable.graphics.drawable.e) current);
        }
        bVar.c();
        this.f22723y = bVar;
        this.f22720Y = c5;
        this.f22719X = i5;
        return true;
    }

    private void s(TypedArray typedArray) {
        c cVar = this.f22722x;
        cVar.f22759d |= AbstractC2284a.b(typedArray);
        cVar.x(typedArray.getBoolean(q.c.f22846d, cVar.f22764i));
        cVar.t(typedArray.getBoolean(q.c.f22847e, cVar.f22767l));
        cVar.u(typedArray.getInt(q.c.f22848f, cVar.f22747A));
        cVar.v(typedArray.getInt(q.c.f22849g, cVar.f22748B));
        setDither(typedArray.getBoolean(q.c.f22844b, cVar.f22779x));
    }

    @Override // p.d, p.b
    void h(b.d dVar) {
        super.h(dVar);
        if (dVar instanceof c) {
            this.f22722x = (c) dVar;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p.b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.f22723y;
        if (gVar != null) {
            gVar.d();
            this.f22723y = null;
            g(this.f22719X);
            this.f22719X = -1;
            this.f22720Y = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p.b
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public c b() {
        return new c(this.f22722x, this, null);
    }

    public void m(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        TypedArray s5 = k.s(resources, theme, attributeSet, q.c.f22843a);
        setVisible(s5.getBoolean(q.c.f22845c, true), true);
        s(s5);
        i(resources);
        s5.recycle();
        n(context, resources, xmlPullParser, attributeSet, theme);
        o();
    }

    @Override // p.d, p.b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f22721Z && super.mutate() == this) {
            this.f22722x.r();
            this.f22721Z = true;
        }
        return this;
    }

    @Override // p.d, android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        int F5 = this.f22722x.F(iArr);
        boolean z5 = F5 != c() && (r(F5) || g(F5));
        Drawable current = getCurrent();
        return current != null ? current.setState(iArr) | z5 : z5;
    }

    @Override // p.b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z5, boolean z6) {
        boolean visible = super.setVisible(z5, z6);
        g gVar = this.f22723y;
        if (gVar != null && (visible || z6)) {
            if (z5) {
                gVar.c();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    C2262a(c cVar, Resources resources) {
        super(null);
        this.f22719X = -1;
        this.f22720Y = -1;
        h(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: p.a$g */
    private static abstract class g {
        private g() {
        }

        public boolean a() {
            return false;
        }

        public abstract void c();

        public abstract void d();

        public void b() {
        }
    }
}
