package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.AbstractC0542k;
import java.util.Map;

/* renamed from: androidx.transition.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0533b extends AbstractC0542k {

    /* renamed from: q1, reason: collision with root package name */
    private static final String[] f8339q1 = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};

    /* renamed from: r1, reason: collision with root package name */
    private static final Property f8340r1 = new a(PointF.class, "topLeft");

    /* renamed from: s1, reason: collision with root package name */
    private static final Property f8341s1 = new C0129b(PointF.class, "bottomRight");

    /* renamed from: t1, reason: collision with root package name */
    private static final Property f8342t1 = new c(PointF.class, "bottomRight");

    /* renamed from: u1, reason: collision with root package name */
    private static final Property f8343u1 = new d(PointF.class, "topLeft");

    /* renamed from: v1, reason: collision with root package name */
    private static final Property f8344v1 = new e(PointF.class, "position");

    /* renamed from: w1, reason: collision with root package name */
    private static final C0540i f8345w1 = new C0540i();

    /* renamed from: p1, reason: collision with root package name */
    private boolean f8346p1 = false;

    /* renamed from: androidx.transition.b$a */
    class a extends Property {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.c(pointF);
        }
    }

    /* renamed from: androidx.transition.b$b, reason: collision with other inner class name */
    class C0129b extends Property {
        C0129b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(i iVar) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(i iVar, PointF pointF) {
            iVar.a(pointF);
        }
    }

    /* renamed from: androidx.transition.b$c */
    class c extends Property {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            A.d(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    }

    /* renamed from: androidx.transition.b$d */
    class d extends Property {
        d(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            A.d(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    }

    /* renamed from: androidx.transition.b$e */
    class e extends Property {
        e(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PointF get(View view) {
            return null;
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            A.d(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    }

    /* renamed from: androidx.transition.b$f */
    class f extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f8347a;
        private final i mViewBounds;

        f(i iVar) {
            this.f8347a = iVar;
            this.mViewBounds = iVar;
        }
    }

    /* renamed from: androidx.transition.b$g */
    private static class g extends AnimatorListenerAdapter implements AbstractC0542k.f {

        /* renamed from: a, reason: collision with root package name */
        private final View f8349a;

        /* renamed from: b, reason: collision with root package name */
        private final Rect f8350b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f8351c;

        /* renamed from: d, reason: collision with root package name */
        private final Rect f8352d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f8353e;

        /* renamed from: f, reason: collision with root package name */
        private final int f8354f;

        /* renamed from: g, reason: collision with root package name */
        private final int f8355g;

        /* renamed from: h, reason: collision with root package name */
        private final int f8356h;

        /* renamed from: i, reason: collision with root package name */
        private final int f8357i;

        /* renamed from: j, reason: collision with root package name */
        private final int f8358j;

        /* renamed from: k, reason: collision with root package name */
        private final int f8359k;

        /* renamed from: l, reason: collision with root package name */
        private final int f8360l;

        /* renamed from: m, reason: collision with root package name */
        private final int f8361m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f8362n;

        g(View view, Rect rect, boolean z5, Rect rect2, boolean z6, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
            this.f8349a = view;
            this.f8350b = rect;
            this.f8351c = z5;
            this.f8352d = rect2;
            this.f8353e = z6;
            this.f8354f = i5;
            this.f8355g = i6;
            this.f8356h = i7;
            this.f8357i = i8;
            this.f8358j = i9;
            this.f8359k = i10;
            this.f8360l = i11;
            this.f8361m = i12;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void a(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void b(AbstractC0542k abstractC0542k) {
            this.f8349a.setTag(AbstractC0539h.f8394b, this.f8349a.getClipBounds());
            this.f8349a.setClipBounds(this.f8353e ? null : this.f8352d);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void c(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.a(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void e(AbstractC0542k abstractC0542k) {
            this.f8362n = true;
        }

        @Override // androidx.transition.AbstractC0542k.f
        public /* synthetic */ void f(AbstractC0542k abstractC0542k, boolean z5) {
            AbstractC0543l.b(this, abstractC0542k, z5);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void g(AbstractC0542k abstractC0542k) {
            Rect rect = (Rect) this.f8349a.getTag(AbstractC0539h.f8394b);
            this.f8349a.setTag(AbstractC0539h.f8394b, null);
            this.f8349a.setClipBounds(rect);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z5) {
            if (this.f8362n) {
                return;
            }
            Rect rect = null;
            if (z5) {
                if (!this.f8351c) {
                    rect = this.f8350b;
                }
            } else if (!this.f8353e) {
                rect = this.f8352d;
            }
            this.f8349a.setClipBounds(rect);
            if (z5) {
                A.d(this.f8349a, this.f8354f, this.f8355g, this.f8356h, this.f8357i);
            } else {
                A.d(this.f8349a, this.f8358j, this.f8359k, this.f8360l, this.f8361m);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator, boolean z5) {
            int max = Math.max(this.f8356h - this.f8354f, this.f8360l - this.f8358j);
            int max2 = Math.max(this.f8357i - this.f8355g, this.f8361m - this.f8359k);
            int i5 = z5 ? this.f8358j : this.f8354f;
            int i6 = z5 ? this.f8359k : this.f8355g;
            A.d(this.f8349a, i5, i6, max + i5, max2 + i6);
            this.f8349a.setClipBounds(z5 ? this.f8352d : this.f8350b);
        }
    }

    /* renamed from: androidx.transition.b$h */
    private static class h extends s {

        /* renamed from: a, reason: collision with root package name */
        boolean f8363a = false;

        /* renamed from: b, reason: collision with root package name */
        final ViewGroup f8364b;

        h(ViewGroup viewGroup) {
            this.f8364b = viewGroup;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0542k.f
        public void b(AbstractC0542k abstractC0542k) {
            z.b(this.f8364b, false);
        }

        @Override // androidx.transition.AbstractC0542k.f
        public void d(AbstractC0542k abstractC0542k) {
            if (!this.f8363a) {
                z.b(this.f8364b, false);
            }
            abstractC0542k.b0(this);
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0542k.f
        public void e(AbstractC0542k abstractC0542k) {
            z.b(this.f8364b, false);
            this.f8363a = true;
        }

        @Override // androidx.transition.s, androidx.transition.AbstractC0542k.f
        public void g(AbstractC0542k abstractC0542k) {
            z.b(this.f8364b, true);
        }
    }

    /* renamed from: androidx.transition.b$i */
    private static class i {

        /* renamed from: a, reason: collision with root package name */
        private int f8365a;

        /* renamed from: b, reason: collision with root package name */
        private int f8366b;

        /* renamed from: c, reason: collision with root package name */
        private int f8367c;

        /* renamed from: d, reason: collision with root package name */
        private int f8368d;

        /* renamed from: e, reason: collision with root package name */
        private final View f8369e;

        /* renamed from: f, reason: collision with root package name */
        private int f8370f;

        /* renamed from: g, reason: collision with root package name */
        private int f8371g;

        i(View view) {
            this.f8369e = view;
        }

        private void b() {
            A.d(this.f8369e, this.f8365a, this.f8366b, this.f8367c, this.f8368d);
            this.f8370f = 0;
            this.f8371g = 0;
        }

        void a(PointF pointF) {
            this.f8367c = Math.round(pointF.x);
            this.f8368d = Math.round(pointF.y);
            int i5 = this.f8371g + 1;
            this.f8371g = i5;
            if (this.f8370f == i5) {
                b();
            }
        }

        void c(PointF pointF) {
            this.f8365a = Math.round(pointF.x);
            this.f8366b = Math.round(pointF.y);
            int i5 = this.f8370f + 1;
            this.f8370f = i5;
            if (i5 == this.f8371g) {
                b();
            }
        }
    }

    private void o0(x xVar) {
        View view = xVar.f8467b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        xVar.f8466a.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        xVar.f8466a.put("android:changeBounds:parent", xVar.f8467b.getParent());
        if (this.f8346p1) {
            xVar.f8466a.put("android:changeBounds:clip", view.getClipBounds());
        }
    }

    @Override // androidx.transition.AbstractC0542k
    public String[] N() {
        return f8339q1;
    }

    @Override // androidx.transition.AbstractC0542k
    public void g(x xVar) {
        o0(xVar);
    }

    @Override // androidx.transition.AbstractC0542k
    public void k(x xVar) {
        Rect rect;
        o0(xVar);
        if (!this.f8346p1 || (rect = (Rect) xVar.f8467b.getTag(AbstractC0539h.f8394b)) == null) {
            return;
        }
        xVar.f8466a.put("android:changeBounds:clip", rect);
    }

    @Override // androidx.transition.AbstractC0542k
    public Animator t(ViewGroup viewGroup, x xVar, x xVar2) {
        int i5;
        int i6;
        int i7;
        int i8;
        ObjectAnimator a5;
        int i9;
        Rect rect;
        ObjectAnimator objectAnimator;
        Animator c5;
        if (xVar == null || xVar2 == null) {
            return null;
        }
        Map map = xVar.f8466a;
        Map map2 = xVar2.f8466a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = xVar2.f8467b;
        Rect rect2 = (Rect) xVar.f8466a.get("android:changeBounds:bounds");
        Rect rect3 = (Rect) xVar2.f8466a.get("android:changeBounds:bounds");
        int i10 = rect2.left;
        int i11 = rect3.left;
        int i12 = rect2.top;
        int i13 = rect3.top;
        int i14 = rect2.right;
        int i15 = rect3.right;
        int i16 = rect2.bottom;
        int i17 = rect3.bottom;
        int i18 = i14 - i10;
        int i19 = i16 - i12;
        int i20 = i15 - i11;
        int i21 = i17 - i13;
        Rect rect4 = (Rect) xVar.f8466a.get("android:changeBounds:clip");
        Rect rect5 = (Rect) xVar2.f8466a.get("android:changeBounds:clip");
        if ((i18 == 0 || i19 == 0) && (i20 == 0 || i21 == 0)) {
            i5 = 0;
        } else {
            i5 = (i10 == i11 && i12 == i13) ? 0 : 1;
            if (i14 != i15 || i16 != i17) {
                i5++;
            }
        }
        if ((rect4 != null && !rect4.equals(rect5)) || (rect4 == null && rect5 != null)) {
            i5++;
        }
        if (i5 <= 0) {
            return null;
        }
        if (this.f8346p1) {
            A.d(view, i10, i12, Math.max(i18, i20) + i10, i12 + Math.max(i19, i21));
            if (i10 == i11 && i12 == i13) {
                a5 = null;
                i6 = i16;
                i7 = i17;
                i8 = i11;
            } else {
                i6 = i16;
                i7 = i17;
                i8 = i11;
                a5 = AbstractC0537f.a(view, f8344v1, D().a(i10, i12, i11, i13));
            }
            boolean z5 = rect4 == null;
            if (z5) {
                i9 = 0;
                rect = new Rect(0, 0, i18, i19);
            } else {
                i9 = 0;
                rect = rect4;
            }
            boolean z6 = rect5 == null;
            Rect rect6 = z6 ? new Rect(i9, i9, i20, i21) : rect5;
            if (rect.equals(rect6)) {
                objectAnimator = null;
            } else {
                view.setClipBounds(rect);
                C0540i c0540i = f8345w1;
                Object[] objArr = new Object[2];
                objArr[i9] = rect;
                objArr[1] = rect6;
                objectAnimator = ObjectAnimator.ofObject(view, "clipBounds", c0540i, objArr);
                g gVar = new g(view, rect, z5, rect6, z6, i10, i12, i14, i6, i8, i13, i15, i7);
                objectAnimator.addListener(gVar);
                a(gVar);
            }
            c5 = w.c(a5, objectAnimator);
        } else {
            A.d(view, i10, i12, i14, i16);
            if (i5 != 2) {
                c5 = (i10 == i11 && i12 == i13) ? AbstractC0537f.a(view, f8342t1, D().a(i14, i16, i15, i17)) : AbstractC0537f.a(view, f8343u1, D().a(i10, i12, i11, i13));
            } else if (i18 == i20 && i19 == i21) {
                c5 = AbstractC0537f.a(view, f8344v1, D().a(i10, i12, i11, i13));
            } else {
                i iVar = new i(view);
                ObjectAnimator a6 = AbstractC0537f.a(iVar, f8340r1, D().a(i10, i12, i11, i13));
                ObjectAnimator a7 = AbstractC0537f.a(iVar, f8341s1, D().a(i14, i16, i15, i17));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(a6, a7);
                animatorSet.addListener(new f(iVar));
                c5 = animatorSet;
            }
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            z.b(viewGroup4, true);
            G().a(new h(viewGroup4));
        }
        return c5;
    }
}
