package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.C2262a;
import q.AbstractC2284a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class M {

    /* renamed from: i, reason: collision with root package name */
    private static M f4945i;

    /* renamed from: a, reason: collision with root package name */
    private WeakHashMap f4947a;

    /* renamed from: b, reason: collision with root package name */
    private y.i f4948b;

    /* renamed from: c, reason: collision with root package name */
    private y.j f4949c;

    /* renamed from: d, reason: collision with root package name */
    private final WeakHashMap f4950d = new WeakHashMap(0);

    /* renamed from: e, reason: collision with root package name */
    private TypedValue f4951e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f4952f;

    /* renamed from: g, reason: collision with root package name */
    private f f4953g;

    /* renamed from: h, reason: collision with root package name */
    private static final PorterDuff.Mode f4944h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j, reason: collision with root package name */
    private static final c f4946j = new c(6);

    static class a implements e {
        a() {
        }

        @Override // androidx.appcompat.widget.M.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C2262a.l(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e5) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e5);
                return null;
            }
        }
    }

    private static class b implements e {
        b() {
        }

        @Override // androidx.appcompat.widget.M.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.e.b(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e5) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e5);
                return null;
            }
        }
    }

    private static class c extends y.h {
        public c(int i5) {
            super(i5);
        }

        private static int j(int i5, PorterDuff.Mode mode) {
            return ((i5 + 31) * 31) + mode.hashCode();
        }

        PorterDuffColorFilter k(int i5, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) c(Integer.valueOf(j(i5, mode)));
        }

        PorterDuffColorFilter l(int i5, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) d(Integer.valueOf(j(i5, mode)), porterDuffColorFilter);
        }
    }

    static class d implements e {
        d() {
        }

        @Override // androidx.appcompat.widget.M.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    AbstractC2284a.c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e5) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e5);
                }
            }
            return null;
        }
    }

    private interface e {
        Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface f {
        boolean a(Context context, int i5, Drawable drawable);

        PorterDuff.Mode b(int i5);

        Drawable c(M m5, Context context, int i5);

        ColorStateList d(Context context, int i5);

        boolean e(Context context, int i5, Drawable drawable);
    }

    private static class g implements e {
        g() {
        }

        @Override // androidx.appcompat.widget.M.e
        public Drawable a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return androidx.vectordrawable.graphics.drawable.j.c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e5) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e5);
                return null;
            }
        }
    }

    private void a(String str, e eVar) {
        if (this.f4948b == null) {
            this.f4948b = new y.i();
        }
        this.f4948b.put(str, eVar);
    }

    private synchronized boolean b(Context context, long j5, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            y.f fVar = (y.f) this.f4950d.get(context);
            if (fVar == null) {
                fVar = new y.f();
                this.f4950d.put(context, fVar);
            }
            fVar.j(j5, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void c(Context context, int i5, ColorStateList colorStateList) {
        if (this.f4947a == null) {
            this.f4947a = new WeakHashMap();
        }
        y.j jVar = (y.j) this.f4947a.get(context);
        if (jVar == null) {
            jVar = new y.j();
            this.f4947a.put(context, jVar);
        }
        jVar.a(i5, colorStateList);
    }

    private void d(Context context) {
        if (this.f4952f) {
            return;
        }
        this.f4952f = true;
        Drawable j5 = j(context, q.b.f22842a);
        if (j5 == null || !q(j5)) {
            this.f4952f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    private Drawable f(Context context, int i5) {
        if (this.f4951e == null) {
            this.f4951e = new TypedValue();
        }
        TypedValue typedValue = this.f4951e;
        context.getResources().getValue(i5, typedValue, true);
        long e5 = e(typedValue);
        Drawable i6 = i(context, e5);
        if (i6 != null) {
            return i6;
        }
        f fVar = this.f4953g;
        Drawable c5 = fVar == null ? null : fVar.c(this, context, i5);
        if (c5 != null) {
            c5.setChangingConfigurations(typedValue.changingConfigurations);
            b(context, e5, c5);
        }
        return c5;
    }

    private static PorterDuffColorFilter g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return l(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static synchronized M h() {
        M m5;
        synchronized (M.class) {
            try {
                if (f4945i == null) {
                    M m6 = new M();
                    f4945i = m6;
                    p(m6);
                }
                m5 = f4945i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m5;
    }

    private synchronized Drawable i(Context context, long j5) {
        y.f fVar = (y.f) this.f4950d.get(context);
        if (fVar == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) fVar.d(j5);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            fVar.k(j5);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter l(int i5, PorterDuff.Mode mode) {
        PorterDuffColorFilter k5;
        synchronized (M.class) {
            c cVar = f4946j;
            k5 = cVar.k(i5, mode);
            if (k5 == null) {
                k5 = new PorterDuffColorFilter(i5, mode);
                cVar.l(i5, mode, k5);
            }
        }
        return k5;
    }

    private ColorStateList n(Context context, int i5) {
        y.j jVar;
        WeakHashMap weakHashMap = this.f4947a;
        if (weakHashMap == null || (jVar = (y.j) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) jVar.d(i5);
    }

    private static void p(M m5) {
        if (Build.VERSION.SDK_INT < 24) {
            m5.a("vector", new g());
            m5.a("animated-vector", new b());
            m5.a("animated-selector", new a());
            m5.a("drawable", new d());
        }
    }

    private static boolean q(Drawable drawable) {
        return (drawable instanceof androidx.vectordrawable.graphics.drawable.j) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    private Drawable r(Context context, int i5) {
        int next;
        y.i iVar = this.f4948b;
        if (iVar == null || iVar.isEmpty()) {
            return null;
        }
        y.j jVar = this.f4949c;
        if (jVar != null) {
            String str = (String) jVar.d(i5);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f4948b.get(str) == null)) {
                return null;
            }
        } else {
            this.f4949c = new y.j();
        }
        if (this.f4951e == null) {
            this.f4951e = new TypedValue();
        }
        TypedValue typedValue = this.f4951e;
        Resources resources = context.getResources();
        resources.getValue(i5, typedValue, true);
        long e5 = e(typedValue);
        Drawable i6 = i(context, e5);
        if (i6 != null) {
            return i6;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i5);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f4949c.a(i5, name);
                e eVar = (e) this.f4948b.get(name);
                if (eVar != null) {
                    i6 = eVar.a(context, xml, asAttributeSet, context.getTheme());
                }
                if (i6 != null) {
                    i6.setChangingConfigurations(typedValue.changingConfigurations);
                    b(context, e5, i6);
                }
            } catch (Exception e6) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e6);
            }
        }
        if (i6 == null) {
            this.f4949c.a(i5, "appcompat_skip_skip");
        }
        return i6;
    }

    private Drawable v(Context context, int i5, boolean z5, Drawable drawable) {
        ColorStateList m5 = m(context, i5);
        if (m5 != null) {
            Drawable r5 = N.a.r(drawable.mutate());
            N.a.o(r5, m5);
            PorterDuff.Mode o5 = o(i5);
            if (o5 != null) {
                N.a.p(r5, o5);
            }
            return r5;
        }
        f fVar = this.f4953g;
        if ((fVar == null || !fVar.e(context, i5, drawable)) && !x(context, i5, drawable) && z5) {
            return null;
        }
        return drawable;
    }

    static void w(Drawable drawable, U u5, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z5 = u5.f5174d;
        if (z5 || u5.f5173c) {
            drawable.setColorFilter(g(z5 ? u5.f5171a : null, u5.f5173c ? u5.f5172b : f4944h, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    public synchronized Drawable j(Context context, int i5) {
        return k(context, i5, false);
    }

    synchronized Drawable k(Context context, int i5, boolean z5) {
        Drawable r5;
        try {
            d(context);
            r5 = r(context, i5);
            if (r5 == null) {
                r5 = f(context, i5);
            }
            if (r5 == null) {
                r5 = androidx.core.content.b.f(context, i5);
            }
            if (r5 != null) {
                r5 = v(context, i5, z5, r5);
            }
            if (r5 != null) {
                E.b(r5);
            }
        } catch (Throwable th) {
            throw th;
        }
        return r5;
    }

    synchronized ColorStateList m(Context context, int i5) {
        ColorStateList n5;
        n5 = n(context, i5);
        if (n5 == null) {
            f fVar = this.f4953g;
            n5 = fVar == null ? null : fVar.d(context, i5);
            if (n5 != null) {
                c(context, i5, n5);
            }
        }
        return n5;
    }

    PorterDuff.Mode o(int i5) {
        f fVar = this.f4953g;
        if (fVar == null) {
            return null;
        }
        return fVar.b(i5);
    }

    public synchronized void s(Context context) {
        y.f fVar = (y.f) this.f4950d.get(context);
        if (fVar != null) {
            fVar.b();
        }
    }

    synchronized Drawable t(Context context, g0 g0Var, int i5) {
        try {
            Drawable r5 = r(context, i5);
            if (r5 == null) {
                r5 = g0Var.a(i5);
            }
            if (r5 == null) {
                return null;
            }
            return v(context, i5, false, r5);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void u(f fVar) {
        this.f4953g = fVar;
    }

    boolean x(Context context, int i5, Drawable drawable) {
        f fVar = this.f4953g;
        return fVar != null && fVar.a(context, i5, drawable);
    }
}
