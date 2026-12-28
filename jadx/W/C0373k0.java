package W;

import W.C0398x0;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Insets;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import q0.C2285a;

/* renamed from: W.k0, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0373k0 {

    /* renamed from: a, reason: collision with root package name */
    private e f3113a;

    /* renamed from: W.k0$b */
    public static abstract class b {

        /* renamed from: a, reason: collision with root package name */
        C0398x0 f3116a;

        /* renamed from: b, reason: collision with root package name */
        private final int f3117b;

        public b(int i5) {
            this.f3117b = i5;
        }

        public final int a() {
            return this.f3117b;
        }

        public abstract void b(C0373k0 c0373k0);

        public abstract void c(C0373k0 c0373k0);

        public abstract C0398x0 d(C0398x0 c0398x0, List list);

        public abstract a e(C0373k0 c0373k0, a aVar);
    }

    /* renamed from: W.k0$c */
    private static class c extends e {

        /* renamed from: f, reason: collision with root package name */
        private static final Interpolator f3118f = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

        /* renamed from: g, reason: collision with root package name */
        private static final Interpolator f3119g = new C2285a();

        /* renamed from: h, reason: collision with root package name */
        private static final Interpolator f3120h = new DecelerateInterpolator(1.5f);

        /* renamed from: i, reason: collision with root package name */
        private static final Interpolator f3121i = new AccelerateInterpolator(1.5f);

        /* renamed from: W.k0$c$a */
        private static class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            final b f3122a;

            /* renamed from: b, reason: collision with root package name */
            private C0398x0 f3123b;

            /* renamed from: W.k0$c$a$a, reason: collision with other inner class name */
            class C0067a implements ValueAnimator.AnimatorUpdateListener {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ C0373k0 f3124a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ C0398x0 f3125b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ C0398x0 f3126c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ int f3127d;

                /* renamed from: e, reason: collision with root package name */
                final /* synthetic */ View f3128e;

                C0067a(C0373k0 c0373k0, C0398x0 c0398x0, C0398x0 c0398x02, int i5, View view) {
                    this.f3124a = c0373k0;
                    this.f3125b = c0398x0;
                    this.f3126c = c0398x02;
                    this.f3127d = i5;
                    this.f3128e = view;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f3124a.e(valueAnimator.getAnimatedFraction());
                    c.k(this.f3128e, c.o(this.f3125b, this.f3126c, this.f3124a.b(), this.f3127d), Collections.singletonList(this.f3124a));
                }
            }

            /* renamed from: W.k0$c$a$b */
            class b extends AnimatorListenerAdapter {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ C0373k0 f3130a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ View f3131b;

                b(C0373k0 c0373k0, View view) {
                    this.f3130a = c0373k0;
                    this.f3131b = view;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    this.f3130a.e(1.0f);
                    c.i(this.f3131b, this.f3130a);
                }
            }

            /* renamed from: W.k0$c$a$c, reason: collision with other inner class name */
            class RunnableC0068c implements Runnable {

                /* renamed from: a, reason: collision with root package name */
                final /* synthetic */ View f3133a;

                /* renamed from: b, reason: collision with root package name */
                final /* synthetic */ C0373k0 f3134b;

                /* renamed from: c, reason: collision with root package name */
                final /* synthetic */ a f3135c;

                /* renamed from: d, reason: collision with root package name */
                final /* synthetic */ ValueAnimator f3136d;

                RunnableC0068c(View view, C0373k0 c0373k0, a aVar, ValueAnimator valueAnimator) {
                    this.f3133a = view;
                    this.f3134b = c0373k0;
                    this.f3135c = aVar;
                    this.f3136d = valueAnimator;
                }

                @Override // java.lang.Runnable
                public void run() {
                    c.l(this.f3133a, this.f3134b, this.f3135c);
                    this.f3136d.start();
                }
            }

            a(View view, b bVar) {
                this.f3122a = bVar;
                C0398x0 I5 = X.I(view);
                this.f3123b = I5 != null ? new C0398x0.b(I5).a() : null;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                if (!view.isLaidOut()) {
                    this.f3123b = C0398x0.w(windowInsets, view);
                    return c.m(view, windowInsets);
                }
                C0398x0 w5 = C0398x0.w(windowInsets, view);
                if (this.f3123b == null) {
                    this.f3123b = X.I(view);
                }
                if (this.f3123b == null) {
                    this.f3123b = w5;
                    return c.m(view, windowInsets);
                }
                b n5 = c.n(view);
                if (n5 != null && Objects.equals(n5.f3116a, w5)) {
                    return c.m(view, windowInsets);
                }
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                c.e(w5, this.f3123b, iArr, iArr2);
                int i5 = iArr[0];
                int i6 = iArr2[0];
                int i7 = i5 | i6;
                if (i7 == 0) {
                    this.f3123b = w5;
                    return c.m(view, windowInsets);
                }
                C0398x0 c0398x0 = this.f3123b;
                C0373k0 c0373k0 = new C0373k0(i7, c.g(i5, i6), (C0398x0.o.a() & i7) != 0 ? 160L : 250L);
                c0373k0.e(0.0f);
                ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(c0373k0.a());
                a f5 = c.f(w5, c0398x0, i7);
                c.j(view, c0373k0, w5, false);
                duration.addUpdateListener(new C0067a(c0373k0, w5, c0398x0, i7, view));
                duration.addListener(new b(c0373k0, view));
                J.a(view, new RunnableC0068c(view, c0373k0, f5, duration));
                this.f3123b = w5;
                return c.m(view, windowInsets);
            }
        }

        c(int i5, Interpolator interpolator, long j5) {
            super(i5, interpolator, j5);
        }

        static void e(C0398x0 c0398x0, C0398x0 c0398x02, int[] iArr, int[] iArr2) {
            for (int i5 = 1; i5 <= 512; i5 <<= 1) {
                M.b f5 = c0398x0.f(i5);
                M.b f6 = c0398x02.f(i5);
                int i6 = f5.f1269a;
                int i7 = f6.f1269a;
                boolean z5 = i6 > i7 || f5.f1270b > f6.f1270b || f5.f1271c > f6.f1271c || f5.f1272d > f6.f1272d;
                if (z5 != (i6 < i7 || f5.f1270b < f6.f1270b || f5.f1271c < f6.f1271c || f5.f1272d < f6.f1272d)) {
                    if (z5) {
                        iArr[0] = iArr[0] | i5;
                    } else {
                        iArr2[0] = iArr2[0] | i5;
                    }
                }
            }
        }

        static a f(C0398x0 c0398x0, C0398x0 c0398x02, int i5) {
            M.b f5 = c0398x0.f(i5);
            M.b f6 = c0398x02.f(i5);
            return new a(M.b.b(Math.min(f5.f1269a, f6.f1269a), Math.min(f5.f1270b, f6.f1270b), Math.min(f5.f1271c, f6.f1271c), Math.min(f5.f1272d, f6.f1272d)), M.b.b(Math.max(f5.f1269a, f6.f1269a), Math.max(f5.f1270b, f6.f1270b), Math.max(f5.f1271c, f6.f1271c), Math.max(f5.f1272d, f6.f1272d)));
        }

        static Interpolator g(int i5, int i6) {
            if ((C0398x0.o.a() & i5) != 0) {
                return f3118f;
            }
            if ((C0398x0.o.a() & i6) != 0) {
                return f3119g;
            }
            if ((i5 & C0398x0.o.d()) != 0) {
                return f3120h;
            }
            if ((C0398x0.o.d() & i6) != 0) {
                return f3121i;
            }
            return null;
        }

        private static View.OnApplyWindowInsetsListener h(View view, b bVar) {
            return new a(view, bVar);
        }

        static void i(View view, C0373k0 c0373k0) {
            b n5 = n(view);
            if (n5 != null) {
                n5.b(c0373k0);
                if (n5.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    i(viewGroup.getChildAt(i5), c0373k0);
                }
            }
        }

        static void j(View view, C0373k0 c0373k0, C0398x0 c0398x0, boolean z5) {
            b n5 = n(view);
            if (n5 != null) {
                n5.f3116a = c0398x0;
                if (!z5) {
                    n5.c(c0373k0);
                    z5 = n5.a() == 0;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    j(viewGroup.getChildAt(i5), c0373k0, c0398x0, z5);
                }
            }
        }

        static void k(View view, C0398x0 c0398x0, List list) {
            b n5 = n(view);
            if (n5 != null) {
                c0398x0 = n5.d(c0398x0, list);
                if (n5.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    k(viewGroup.getChildAt(i5), c0398x0, list);
                }
            }
        }

        static void l(View view, C0373k0 c0373k0, a aVar) {
            b n5 = n(view);
            if (n5 != null) {
                n5.e(c0373k0, aVar);
                if (n5.a() == 0) {
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                    l(viewGroup.getChildAt(i5), c0373k0, aVar);
                }
            }
        }

        static WindowInsets m(View view, WindowInsets windowInsets) {
            return view.getTag(J.c.f986M) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }

        static b n(View view) {
            Object tag = view.getTag(J.c.f993T);
            if (tag instanceof a) {
                return ((a) tag).f3122a;
            }
            return null;
        }

        static C0398x0 o(C0398x0 c0398x0, C0398x0 c0398x02, float f5, int i5) {
            C0398x0.b bVar = new C0398x0.b(c0398x0);
            for (int i6 = 1; i6 <= 512; i6 <<= 1) {
                if ((i5 & i6) == 0) {
                    bVar.b(i6, c0398x0.f(i6));
                } else {
                    M.b f6 = c0398x0.f(i6);
                    M.b f7 = c0398x02.f(i6);
                    float f8 = 1.0f - f5;
                    bVar.b(i6, C0398x0.m(f6, (int) (((f6.f1269a - f7.f1269a) * f8) + 0.5d), (int) (((f6.f1270b - f7.f1270b) * f8) + 0.5d), (int) (((f6.f1271c - f7.f1271c) * f8) + 0.5d), (int) (((f6.f1272d - f7.f1272d) * f8) + 0.5d)));
                }
            }
            return bVar.a();
        }

        static void p(View view, b bVar) {
            View.OnApplyWindowInsetsListener h5 = bVar != null ? h(view, bVar) : null;
            view.setTag(J.c.f993T, h5);
            if (view.getTag(J.c.f985L) == null && view.getTag(J.c.f986M) == null) {
                view.setOnApplyWindowInsetsListener(h5);
            }
        }
    }

    /* renamed from: W.k0$e */
    private static class e {

        /* renamed from: a, reason: collision with root package name */
        private final int f3143a;

        /* renamed from: b, reason: collision with root package name */
        private float f3144b;

        /* renamed from: c, reason: collision with root package name */
        private final Interpolator f3145c;

        /* renamed from: d, reason: collision with root package name */
        private final long f3146d;

        /* renamed from: e, reason: collision with root package name */
        private float f3147e = 1.0f;

        e(int i5, Interpolator interpolator, long j5) {
            this.f3143a = i5;
            this.f3145c = interpolator;
            this.f3146d = j5;
        }

        public long a() {
            return this.f3146d;
        }

        public float b() {
            Interpolator interpolator = this.f3145c;
            return interpolator != null ? interpolator.getInterpolation(this.f3144b) : this.f3144b;
        }

        public int c() {
            return this.f3143a;
        }

        public void d(float f5) {
            this.f3144b = f5;
        }
    }

    public C0373k0(int i5, Interpolator interpolator, long j5) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3113a = new d(i5, interpolator, j5);
        } else {
            this.f3113a = new c(i5, interpolator, j5);
        }
    }

    static void d(View view, b bVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.h(view, bVar);
        } else {
            c.p(view, bVar);
        }
    }

    static C0373k0 f(WindowInsetsAnimation windowInsetsAnimation) {
        return new C0373k0(windowInsetsAnimation);
    }

    public long a() {
        return this.f3113a.a();
    }

    public float b() {
        return this.f3113a.b();
    }

    public int c() {
        return this.f3113a.c();
    }

    public void e(float f5) {
        this.f3113a.d(f5);
    }

    /* renamed from: W.k0$d */
    private static class d extends e {

        /* renamed from: f, reason: collision with root package name */
        private final WindowInsetsAnimation f3138f;

        /* renamed from: W.k0$d$a */
        private static class a extends WindowInsetsAnimation.Callback {

            /* renamed from: a, reason: collision with root package name */
            private final b f3139a;

            /* renamed from: b, reason: collision with root package name */
            private List f3140b;

            /* renamed from: c, reason: collision with root package name */
            private ArrayList f3141c;

            /* renamed from: d, reason: collision with root package name */
            private final HashMap f3142d;

            a(b bVar) {
                super(bVar.a());
                this.f3142d = new HashMap();
                this.f3139a = bVar;
            }

            private C0373k0 a(WindowInsetsAnimation windowInsetsAnimation) {
                C0373k0 c0373k0 = (C0373k0) this.f3142d.get(windowInsetsAnimation);
                if (c0373k0 != null) {
                    return c0373k0;
                }
                C0373k0 f5 = C0373k0.f(windowInsetsAnimation);
                this.f3142d.put(windowInsetsAnimation, f5);
                return f5;
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3139a.b(a(windowInsetsAnimation));
                this.f3142d.remove(windowInsetsAnimation);
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
                this.f3139a.c(a(windowInsetsAnimation));
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsets onProgress(WindowInsets windowInsets, List list) {
                float fraction;
                ArrayList arrayList = this.f3141c;
                if (arrayList == null) {
                    ArrayList arrayList2 = new ArrayList(list.size());
                    this.f3141c = arrayList2;
                    this.f3140b = DesugarCollections.unmodifiableList(arrayList2);
                } else {
                    arrayList.clear();
                }
                for (int size = list.size() - 1; size >= 0; size--) {
                    WindowInsetsAnimation a5 = AbstractC0394v0.a(list.get(size));
                    C0373k0 a6 = a(a5);
                    fraction = a5.getFraction();
                    a6.e(fraction);
                    this.f3141c.add(a6);
                }
                return this.f3139a.d(C0398x0.v(windowInsets), this.f3140b).u();
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
                return this.f3139a.e(a(windowInsetsAnimation), a.d(bounds)).c();
            }
        }

        d(WindowInsetsAnimation windowInsetsAnimation) {
            super(0, null, 0L);
            this.f3138f = windowInsetsAnimation;
        }

        public static WindowInsetsAnimation.Bounds e(a aVar) {
            AbstractC0388s0.a();
            return AbstractC0386r0.a(aVar.a().e(), aVar.b().e());
        }

        public static M.b f(WindowInsetsAnimation.Bounds bounds) {
            Insets upperBound;
            upperBound = bounds.getUpperBound();
            return M.b.d(upperBound);
        }

        public static M.b g(WindowInsetsAnimation.Bounds bounds) {
            Insets lowerBound;
            lowerBound = bounds.getLowerBound();
            return M.b.d(lowerBound);
        }

        public static void h(View view, b bVar) {
            view.setWindowInsetsAnimationCallback(bVar != null ? new a(bVar) : null);
        }

        @Override // W.C0373k0.e
        public long a() {
            long durationMillis;
            durationMillis = this.f3138f.getDurationMillis();
            return durationMillis;
        }

        @Override // W.C0373k0.e
        public float b() {
            float interpolatedFraction;
            interpolatedFraction = this.f3138f.getInterpolatedFraction();
            return interpolatedFraction;
        }

        @Override // W.C0373k0.e
        public int c() {
            int typeMask;
            typeMask = this.f3138f.getTypeMask();
            return typeMask;
        }

        @Override // W.C0373k0.e
        public void d(float f5) {
            this.f3138f.setFraction(f5);
        }

        d(int i5, Interpolator interpolator, long j5) {
            this(AbstractC0385q0.a(i5, interpolator, j5));
        }
    }

    /* renamed from: W.k0$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final M.b f3114a;

        /* renamed from: b, reason: collision with root package name */
        private final M.b f3115b;

        public a(M.b bVar, M.b bVar2) {
            this.f3114a = bVar;
            this.f3115b = bVar2;
        }

        public static a d(WindowInsetsAnimation.Bounds bounds) {
            return new a(bounds);
        }

        public M.b a() {
            return this.f3114a;
        }

        public M.b b() {
            return this.f3115b;
        }

        public WindowInsetsAnimation.Bounds c() {
            return d.e(this);
        }

        public String toString() {
            return "Bounds{lower=" + this.f3114a + " upper=" + this.f3115b + "}";
        }

        private a(WindowInsetsAnimation.Bounds bounds) {
            this.f3114a = d.g(bounds);
            this.f3115b = d.f(bounds);
        }
    }

    private C0373k0(WindowInsetsAnimation windowInsetsAnimation) {
        this(0, null, 0L);
        if (Build.VERSION.SDK_INT >= 30) {
            this.f3113a = new d(windowInsetsAnimation);
        }
    }
}
