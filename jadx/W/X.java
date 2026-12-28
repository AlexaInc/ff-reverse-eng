package W;

import W.C0352a;
import W.C0373k0;
import W.C0398x0;
import X.I;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class X {

    /* renamed from: a, reason: collision with root package name */
    private static WeakHashMap f3060a;

    /* renamed from: b, reason: collision with root package name */
    private static Field f3061b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f3062c;

    /* renamed from: d, reason: collision with root package name */
    private static ThreadLocal f3063d;

    /* renamed from: e, reason: collision with root package name */
    private static final int[] f3064e = {J.c.f995b, J.c.f996c, J.c.f1007n, J.c.f1018y, J.c.f975B, J.c.f976C, J.c.f977D, J.c.f978E, J.c.f979F, J.c.f980G, J.c.f997d, J.c.f998e, J.c.f999f, J.c.f1000g, J.c.f1001h, J.c.f1002i, J.c.f1003j, J.c.f1004k, J.c.f1005l, J.c.f1006m, J.c.f1008o, J.c.f1009p, J.c.f1010q, J.c.f1011r, J.c.f1012s, J.c.f1013t, J.c.f1014u, J.c.f1015v, J.c.f1016w, J.c.f1017x, J.c.f1019z, J.c.f974A};

    /* renamed from: f, reason: collision with root package name */
    private static final I f3065f = new I() { // from class: W.W
        @Override // W.I
        public final C0358d a(C0358d c0358d) {
            return X.a(c0358d);
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private static final e f3066g = new e();

    class a extends f {
        a(int i5, Class cls, int i6) {
            super(i5, cls, i6);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class b extends f {
        b(int i5, Class cls, int i6, int i7) {
            super(i5, cls, i6, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return k.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            k.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class c extends f {
        c(int i5, Class cls, int i6, int i7) {
            super(i5, cls, i6, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return m.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            m.d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends f {
        d(int i5, Class cls, int i6) {
            super(i5, cls, i6);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(k.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            k.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // W.X.f
        /* renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static abstract class f {

        /* renamed from: a, reason: collision with root package name */
        private final int f3068a;

        /* renamed from: b, reason: collision with root package name */
        private final Class f3069b;

        /* renamed from: c, reason: collision with root package name */
        private final int f3070c;

        /* renamed from: d, reason: collision with root package name */
        private final int f3071d;

        f(int i5, Class cls, int i6) {
            this(i5, cls, 0, i6);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f3070c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract Object c(View view);

        abstract void d(View view, Object obj);

        Object e(View view) {
            if (b()) {
                return c(view);
            }
            Object tag = view.getTag(this.f3068a);
            if (this.f3069b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        void f(View view, Object obj) {
            if (b()) {
                d(view, obj);
            } else if (g(e(view), obj)) {
                X.l(view);
                view.setTag(this.f3068a, obj);
                X.X(view, this.f3071d);
            }
        }

        abstract boolean g(Object obj, Object obj2);

        f(int i5, Class cls, int i6, int i7) {
            this.f3068a = i5;
            this.f3069b = cls;
            this.f3071d = i6;
            this.f3070c = i7;
        }
    }

    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return AbstractC0357c0.f3092b ? AbstractC0357c0.b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    private static class h {

        class a implements View.OnApplyWindowInsetsListener {

            /* renamed from: a, reason: collision with root package name */
            C0398x0 f3072a = null;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f3073b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ G f3074c;

            a(View view, G g5) {
                this.f3073b = view;
                this.f3074c = g5;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C0398x0 w5 = C0398x0.w(windowInsets, view);
                int i5 = Build.VERSION.SDK_INT;
                if (i5 < 30) {
                    h.a(windowInsets, this.f3073b);
                    if (w5.equals(this.f3072a)) {
                        return this.f3074c.a(view, w5).u();
                    }
                }
                this.f3072a = w5;
                C0398x0 a5 = this.f3074c.a(view, w5);
                if (i5 >= 30) {
                    return a5.u();
                }
                X.l0(view);
                return a5.u();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(J.c.f993T);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static C0398x0 b(View view, C0398x0 c0398x0, Rect rect) {
            WindowInsets u5 = c0398x0.u();
            if (u5 != null) {
                return C0398x0.w(view.computeSystemWindowInsets(u5, rect), view);
            }
            rect.setEmpty();
            return c0398x0;
        }

        static ColorStateList c(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode d(View view) {
            return view.getBackgroundTintMode();
        }

        static float e(View view) {
            return view.getElevation();
        }

        public static C0398x0 f(View view) {
            return C0398x0.a.a(view);
        }

        static String g(View view) {
            return view.getTransitionName();
        }

        static float h(View view) {
            return view.getZ();
        }

        static boolean i(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void j(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void k(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void l(View view, float f5) {
            view.setElevation(f5);
        }

        static void m(View view, G g5) {
            a aVar = g5 != null ? new a(view, g5) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(J.c.f986M, aVar);
            }
            if (view.getTag(J.c.f985L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(J.c.f993T));
            }
        }

        static void n(View view, String str) {
            view.setTransitionName(str);
        }

        static void o(View view) {
            view.stopNestedScroll();
        }
    }

    private static class i {
        public static C0398x0 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C0398x0 v5 = C0398x0.v(rootWindowInsets);
            v5.r(v5);
            v5.d(view.getRootView());
            return v5;
        }

        static void b(View view, int i5, int i6) {
            view.setScrollIndicators(i5, i6);
        }
    }

    static class j {
        static int a(View view) {
            return view.getImportantForAutofill();
        }

        static void b(View view, int i5) {
            view.setImportantForAutofill(i5);
        }
    }

    static class k {
        static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(View view, boolean z5) {
            view.setAccessibilityHeading(z5);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z5) {
            view.setScreenReaderFocusable(z5);
        }
    }

    private static class l {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i5, int i6) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i5, i6);
        }
    }

    private static class m {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static V0 c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return V0.e(windowInsetsController);
            }
            return null;
        }

        static void d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    private static final class n {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C0358d b(View view, C0358d c0358d) {
            ContentInfo f5 = c0358d.f();
            ContentInfo performReceiveContent = view.performReceiveContent(f5);
            if (performReceiveContent == null) {
                return null;
            }
            return performReceiveContent == f5 ? c0358d : C0358d.g(performReceiveContent);
        }
    }

    static class o {

        /* renamed from: d, reason: collision with root package name */
        private static final ArrayList f3075d = new ArrayList();

        /* renamed from: a, reason: collision with root package name */
        private WeakHashMap f3076a = null;

        /* renamed from: b, reason: collision with root package name */
        private SparseArray f3077b = null;

        /* renamed from: c, reason: collision with root package name */
        private WeakReference f3078c = null;

        o() {
        }

        static o a(View view) {
            o oVar = (o) view.getTag(J.c.f991R);
            if (oVar != null) {
                return oVar;
            }
            o oVar2 = new o();
            view.setTag(J.c.f991R, oVar2);
            return oVar2;
        }

        private View c(View view, KeyEvent keyEvent) {
            WeakHashMap weakHashMap = this.f3076a;
            if (weakHashMap != null && weakHashMap.containsKey(view)) {
                if (view instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view;
                    for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                        View c5 = c(viewGroup.getChildAt(childCount), keyEvent);
                        if (c5 != null) {
                            return c5;
                        }
                    }
                }
                if (e(view, keyEvent)) {
                    return view;
                }
            }
            return null;
        }

        private SparseArray d() {
            if (this.f3077b == null) {
                this.f3077b = new SparseArray();
            }
            return this.f3077b;
        }

        private boolean e(View view, KeyEvent keyEvent) {
            int size;
            ArrayList arrayList = (ArrayList) view.getTag(J.c.f992S);
            if (arrayList == null || arrayList.size() - 1 < 0) {
                return false;
            }
            android.support.v4.media.session.b.a(arrayList.get(size));
            throw null;
        }

        private void g() {
            WeakHashMap weakHashMap = this.f3076a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList = f3075d;
            if (arrayList.isEmpty()) {
                return;
            }
            synchronized (arrayList) {
                try {
                    if (this.f3076a == null) {
                        this.f3076a = new WeakHashMap();
                    }
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        ArrayList arrayList2 = f3075d;
                        View view = (View) ((WeakReference) arrayList2.get(size)).get();
                        if (view == null) {
                            arrayList2.remove(size);
                        } else {
                            this.f3076a.put(view, Boolean.TRUE);
                            for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                                this.f3076a.put((View) parent, Boolean.TRUE);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        boolean b(View view, KeyEvent keyEvent) {
            if (keyEvent.getAction() == 0) {
                g();
            }
            View c5 = c(view, keyEvent);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (c5 != null && !KeyEvent.isModifierKey(keyCode)) {
                    d().put(keyCode, new WeakReference(c5));
                }
            }
            return c5 != null;
        }

        boolean f(KeyEvent keyEvent) {
            WeakReference weakReference;
            int indexOfKey;
            WeakReference weakReference2 = this.f3078c;
            if (weakReference2 != null && weakReference2.get() == keyEvent) {
                return false;
            }
            this.f3078c = new WeakReference(keyEvent);
            SparseArray d5 = d();
            if (keyEvent.getAction() != 1 || (indexOfKey = d5.indexOfKey(keyEvent.getKeyCode())) < 0) {
                weakReference = null;
            } else {
                weakReference = (WeakReference) d5.valueAt(indexOfKey);
                d5.removeAt(indexOfKey);
            }
            if (weakReference == null) {
                weakReference = (WeakReference) d5.get(keyEvent.getKeyCode());
            }
            if (weakReference == null) {
                return false;
            }
            View view = (View) weakReference.get();
            if (view != null && view.isAttachedToWindow()) {
                e(view, keyEvent);
            }
            return true;
        }
    }

    public static int A(View view) {
        return view.getImportantForAccessibility();
    }

    public static void A0(View view, int i5) {
        view.setLabelFor(i5);
    }

    public static int B(View view) {
        if (Build.VERSION.SDK_INT >= 26) {
            return j.a(view);
        }
        return 0;
    }

    public static void B0(View view, G g5) {
        h.m(view, g5);
    }

    public static int C(View view) {
        return view.getLayoutDirection();
    }

    public static void C0(View view, int i5, int i6, int i7, int i8) {
        view.setPaddingRelative(i5, i6, i7, i8);
    }

    public static int D(View view) {
        return view.getMinimumHeight();
    }

    public static void D0(View view, boolean z5) {
        n0().f(view, Boolean.valueOf(z5));
    }

    public static int E(View view) {
        return view.getMinimumWidth();
    }

    public static void E0(View view, int i5, int i6) {
        if (Build.VERSION.SDK_INT >= 23) {
            i.b(view, i5, i6);
        }
    }

    public static String[] F(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.a(view) : (String[]) view.getTag(J.c.f988O);
    }

    public static void F0(View view, CharSequence charSequence) {
        I0().f(view, charSequence);
    }

    public static int G(View view) {
        return view.getPaddingEnd();
    }

    public static void G0(View view, String str) {
        h.n(view, str);
    }

    public static int H(View view) {
        return view.getPaddingStart();
    }

    public static void H0(View view, C0373k0.b bVar) {
        C0373k0.d(view, bVar);
    }

    public static C0398x0 I(View view) {
        return Build.VERSION.SDK_INT >= 23 ? i.a(view) : h.f(view);
    }

    private static f I0() {
        return new c(J.c.f990Q, CharSequence.class, 64, 30);
    }

    public static CharSequence J(View view) {
        return (CharSequence) I0().e(view);
    }

    public static void J0(View view) {
        h.o(view);
    }

    public static String K(View view) {
        return h.g(view);
    }

    private static void K0(View view) {
        float translationY = view.getTranslationY();
        view.setTranslationY(1.0f + translationY);
        view.setTranslationY(translationY);
    }

    public static V0 L(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return AbstractC0371j0.a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static int M(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float N(View view) {
        return h.h(view);
    }

    public static boolean O(View view) {
        return o(view) != null;
    }

    public static boolean P(View view) {
        return view.hasOnClickListeners();
    }

    public static boolean Q(View view) {
        return view.hasTransientState();
    }

    public static boolean R(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean S(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean T(View view) {
        return view.isLaidOut();
    }

    public static boolean U(View view) {
        return h.i(view);
    }

    public static boolean V(View view) {
        return view.isPaddingRelative();
    }

    public static boolean W(View view) {
        Boolean bool = (Boolean) n0().e(view);
        return bool != null && bool.booleanValue();
    }

    static void X(View view, int i5) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z5 = q(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z5) {
                AccessibilityEvent obtain = AccessibilityEvent.obtain();
                obtain.setEventType(z5 ? 32 : 2048);
                obtain.setContentChangeTypes(i5);
                if (z5) {
                    obtain.getText().add(q(view));
                    y0(view);
                }
                view.sendAccessibilityEventUnchecked(obtain);
                return;
            }
            if (i5 == 32) {
                AccessibilityEvent obtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(obtain2);
                obtain2.setEventType(32);
                obtain2.setContentChangeTypes(i5);
                obtain2.setSource(view);
                view.onPopulateAccessibilityEvent(obtain2);
                obtain2.getText().add(q(view));
                accessibilityManager.sendAccessibilityEvent(obtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i5);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e5);
                }
            }
        }
    }

    public static void Y(View view, int i5) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetLeftAndRight(i5);
            return;
        }
        Rect x5 = x();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            x5.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !x5.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        f(view, i5);
        if (z5 && x5.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(x5);
        }
    }

    public static void Z(View view, int i5) {
        boolean z5;
        if (Build.VERSION.SDK_INT >= 23) {
            view.offsetTopAndBottom(i5);
            return;
        }
        Rect x5 = x();
        Object parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View) parent;
            x5.set(view2.getLeft(), view2.getTop(), view2.getRight(), view2.getBottom());
            z5 = !x5.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        } else {
            z5 = false;
        }
        g(view, i5);
        if (z5 && x5.intersect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
            ((View) parent).invalidate(x5);
        }
    }

    public static /* synthetic */ C0358d a(C0358d c0358d) {
        return c0358d;
    }

    public static C0398x0 a0(View view, C0398x0 c0398x0) {
        WindowInsets u5 = c0398x0.u();
        if (u5 != null) {
            WindowInsets b5 = g.b(view, u5);
            if (!b5.equals(u5)) {
                return C0398x0.w(b5, view);
            }
        }
        return c0398x0;
    }

    private static f b() {
        return new d(J.c.f983J, Boolean.class, 28);
    }

    public static void b0(View view, X.I i5) {
        view.onInitializeAccessibilityNodeInfo(i5.J0());
    }

    public static int c(View view, CharSequence charSequence, X.L l5) {
        int s5 = s(view, charSequence);
        if (s5 != -1) {
            d(view, new I.a(s5, charSequence, l5));
        }
        return s5;
    }

    private static f c0() {
        return new b(J.c.f984K, CharSequence.class, 8, 28);
    }

    private static void d(View view, I.a aVar) {
        l(view);
        j0(aVar.b(), view);
        r(view).add(aVar);
        X(view, 0);
    }

    public static boolean d0(View view, int i5, Bundle bundle) {
        return view.performAccessibilityAction(i5, bundle);
    }

    public static C0363f0 e(View view) {
        if (f3060a == null) {
            f3060a = new WeakHashMap();
        }
        C0363f0 c0363f0 = (C0363f0) f3060a.get(view);
        if (c0363f0 != null) {
            return c0363f0;
        }
        C0363f0 c0363f02 = new C0363f0(view);
        f3060a.put(view, c0363f02);
        return c0363f02;
    }

    public static C0358d e0(View view, C0358d c0358d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c0358d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.b(view, c0358d);
        }
        H h5 = (H) view.getTag(J.c.f987N);
        if (h5 == null) {
            return y(view).a(c0358d);
        }
        C0358d a5 = h5.a(view, c0358d);
        if (a5 == null) {
            return null;
        }
        return y(view).a(a5);
    }

    private static void f(View view, int i5) {
        view.offsetLeftAndRight(i5);
        if (view.getVisibility() == 0) {
            K0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                K0((View) parent);
            }
        }
    }

    public static void f0(View view) {
        view.postInvalidateOnAnimation();
    }

    private static void g(View view, int i5) {
        view.offsetTopAndBottom(i5);
        if (view.getVisibility() == 0) {
            K0(view);
            Object parent = view.getParent();
            if (parent instanceof View) {
                K0((View) parent);
            }
        }
    }

    public static void g0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static C0398x0 h(View view, C0398x0 c0398x0, Rect rect) {
        return h.b(view, c0398x0, rect);
    }

    public static void h0(View view, Runnable runnable, long j5) {
        view.postOnAnimationDelayed(runnable, j5);
    }

    public static C0398x0 i(View view, C0398x0 c0398x0) {
        int i5 = Build.VERSION.SDK_INT;
        WindowInsets u5 = c0398x0.u();
        if (u5 != null) {
            WindowInsets a5 = i5 >= 30 ? m.a(view, u5) : g.a(view, u5);
            if (!a5.equals(u5)) {
                return C0398x0.w(a5, view);
            }
        }
        return c0398x0;
    }

    public static void i0(View view, int i5) {
        j0(i5, view);
        X(view, 0);
    }

    static boolean j(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).b(view, keyEvent);
    }

    private static void j0(int i5, View view) {
        List r5 = r(view);
        for (int i6 = 0; i6 < r5.size(); i6++) {
            if (((I.a) r5.get(i6)).b() == i5) {
                r5.remove(i6);
                return;
            }
        }
    }

    static boolean k(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        return o.a(view).f(keyEvent);
    }

    public static void k0(View view, I.a aVar, CharSequence charSequence, X.L l5) {
        if (l5 == null && charSequence == null) {
            i0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, l5));
        }
    }

    static void l(View view) {
        C0352a n5 = n(view);
        if (n5 == null) {
            n5 = new C0352a();
        }
        o0(view, n5);
    }

    public static void l0(View view) {
        g.c(view);
    }

    public static int m() {
        return View.generateViewId();
    }

    public static void m0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i5, int i6) {
        if (Build.VERSION.SDK_INT >= 29) {
            l.b(view, context, iArr, attributeSet, typedArray, i5, i6);
        }
    }

    public static C0352a n(View view) {
        View.AccessibilityDelegate o5 = o(view);
        if (o5 == null) {
            return null;
        }
        return o5 instanceof C0352a.C0064a ? ((C0352a.C0064a) o5).f3084a : new C0352a(o5);
    }

    private static f n0() {
        return new a(J.c.f989P, Boolean.class, 28);
    }

    private static View.AccessibilityDelegate o(View view) {
        return Build.VERSION.SDK_INT >= 29 ? l.a(view) : p(view);
    }

    public static void o0(View view, C0352a c0352a) {
        if (c0352a == null && (o(view) instanceof C0352a.C0064a)) {
            c0352a = new C0352a();
        }
        y0(view);
        view.setAccessibilityDelegate(c0352a == null ? null : c0352a.d());
    }

    private static View.AccessibilityDelegate p(View view) {
        if (f3062c) {
            return null;
        }
        if (f3061b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f3061b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f3062c = true;
                return null;
            }
        }
        try {
            Object obj = f3061b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f3062c = true;
            return null;
        }
    }

    public static void p0(View view, boolean z5) {
        b().f(view, Boolean.valueOf(z5));
    }

    public static CharSequence q(View view) {
        return (CharSequence) c0().e(view);
    }

    public static void q0(View view, int i5) {
        view.setAccessibilityLiveRegion(i5);
    }

    private static List r(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(J.c.f981H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(J.c.f981H, arrayList2);
        return arrayList2;
    }

    public static void r0(View view, CharSequence charSequence) {
        c0().f(view, charSequence);
        if (charSequence != null) {
            f3066g.a(view);
        } else {
            f3066g.d(view);
        }
    }

    private static int s(View view, CharSequence charSequence) {
        List r5 = r(view);
        for (int i5 = 0; i5 < r5.size(); i5++) {
            if (TextUtils.equals(charSequence, ((I.a) r5.get(i5)).c())) {
                return ((I.a) r5.get(i5)).b();
            }
        }
        int i6 = 0;
        int i7 = -1;
        while (true) {
            int[] iArr = f3064e;
            if (i6 >= iArr.length || i7 != -1) {
                break;
            }
            int i8 = iArr[i6];
            boolean z5 = true;
            for (int i9 = 0; i9 < r5.size(); i9++) {
                z5 &= ((I.a) r5.get(i9)).b() != i8;
            }
            if (z5) {
                i7 = i8;
            }
            i6++;
        }
        return i7;
    }

    public static void s0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static ColorStateList t(View view) {
        return h.c(view);
    }

    public static void t0(View view, ColorStateList colorStateList) {
        int i5 = Build.VERSION.SDK_INT;
        h.j(view, colorStateList);
        if (i5 == 21) {
            Drawable background = view.getBackground();
            boolean z5 = (h.c(view) == null && h.d(view) == null) ? false : true;
            if (background == null || !z5) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    public static PorterDuff.Mode u(View view) {
        return h.d(view);
    }

    public static void u0(View view, PorterDuff.Mode mode) {
        int i5 = Build.VERSION.SDK_INT;
        h.k(view, mode);
        if (i5 == 21) {
            Drawable background = view.getBackground();
            boolean z5 = (h.c(view) == null && h.d(view) == null) ? false : true;
            if (background == null || !z5) {
                return;
            }
            if (background.isStateful()) {
                background.setState(view.getDrawableState());
            }
            view.setBackground(background);
        }
    }

    public static Display v(View view) {
        return view.getDisplay();
    }

    public static void v0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static float w(View view) {
        return h.e(view);
    }

    public static void w0(View view, float f5) {
        h.l(view, f5);
    }

    private static Rect x() {
        if (f3063d == null) {
            f3063d = new ThreadLocal();
        }
        Rect rect = (Rect) f3063d.get();
        if (rect == null) {
            rect = new Rect();
            f3063d.set(rect);
        }
        rect.setEmpty();
        return rect;
    }

    public static void x0(View view, int i5) {
        view.setImportantForAccessibility(i5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static I y(View view) {
        return view instanceof I ? (I) view : f3065f;
    }

    private static void y0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static boolean z(View view) {
        return view.getFitsSystemWindows();
    }

    public static void z0(View view, int i5) {
        if (Build.VERSION.SDK_INT >= 26) {
            j.b(view, i5);
        }
    }

    static class e implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a, reason: collision with root package name */
        private final WeakHashMap f3067a = new WeakHashMap();

        e() {
        }

        private void b(Map.Entry entry) {
            View view = (View) entry.getKey();
            boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
            boolean z5 = view.isShown() && view.getWindowVisibility() == 0;
            if (booleanValue != z5) {
                X.X(view, z5 ? 16 : 32);
                entry.setValue(Boolean.valueOf(z5));
            }
        }

        private void c(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void e(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f3067a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                c(view);
            }
        }

        void d(View view) {
            this.f3067a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            e(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 28) {
                Iterator it = this.f3067a.entrySet().iterator();
                while (it.hasNext()) {
                    b((Map.Entry) it.next());
                }
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            c(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
