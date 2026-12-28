package b0;

import W.C0352a;
import W.X;
import X.I;
import X.J;
import X.K;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import b0.AbstractC0549b;
import com.FF.voiceengine.FFVoiceConst;
import java.util.ArrayList;
import java.util.List;
import y.j;

/* renamed from: b0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0548a extends C0352a {

    /* renamed from: n, reason: collision with root package name */
    private static final Rect f8872n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* renamed from: o, reason: collision with root package name */
    private static final AbstractC0549b.a f8873o = new C0137a();

    /* renamed from: p, reason: collision with root package name */
    private static final AbstractC0549b.InterfaceC0138b f8874p = new b();

    /* renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f8879h;

    /* renamed from: i, reason: collision with root package name */
    private final View f8880i;

    /* renamed from: j, reason: collision with root package name */
    private c f8881j;

    /* renamed from: d, reason: collision with root package name */
    private final Rect f8875d = new Rect();

    /* renamed from: e, reason: collision with root package name */
    private final Rect f8876e = new Rect();

    /* renamed from: f, reason: collision with root package name */
    private final Rect f8877f = new Rect();

    /* renamed from: g, reason: collision with root package name */
    private final int[] f8878g = new int[2];

    /* renamed from: k, reason: collision with root package name */
    int f8882k = Integer.MIN_VALUE;

    /* renamed from: l, reason: collision with root package name */
    int f8883l = Integer.MIN_VALUE;

    /* renamed from: m, reason: collision with root package name */
    private int f8884m = Integer.MIN_VALUE;

    /* renamed from: b0.a$a, reason: collision with other inner class name */
    class C0137a implements AbstractC0549b.a {
        C0137a() {
        }

        @Override // b0.AbstractC0549b.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(I i5, Rect rect) {
            i5.l(rect);
        }
    }

    /* renamed from: b0.a$b */
    class b implements AbstractC0549b.InterfaceC0138b {
        b() {
        }

        @Override // b0.AbstractC0549b.InterfaceC0138b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public I a(j jVar, int i5) {
            return (I) jVar.p(i5);
        }

        @Override // b0.AbstractC0549b.InterfaceC0138b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(j jVar) {
            return jVar.k();
        }
    }

    /* renamed from: b0.a$c */
    private class c extends J {
        c() {
        }

        @Override // X.J
        public I b(int i5) {
            return I.Z(AbstractC0548a.this.H(i5));
        }

        @Override // X.J
        public I d(int i5) {
            int i6 = i5 == 2 ? AbstractC0548a.this.f8882k : AbstractC0548a.this.f8883l;
            if (i6 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i6);
        }

        @Override // X.J
        public boolean f(int i5, int i6, Bundle bundle) {
            return AbstractC0548a.this.P(i5, i6, bundle);
        }
    }

    public AbstractC0548a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f8880i = view;
        this.f8879h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (X.A(view) == 0) {
            X.x0(view, 1);
        }
    }

    private static Rect D(View view, int i5, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i5 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i5 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i5 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i5 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f8880i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f8880i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int F(int i5) {
        if (i5 == 19) {
            return 33;
        }
        if (i5 != 21) {
            return i5 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean G(int i5, Rect rect) {
        I i6;
        j y5 = y();
        int i7 = this.f8883l;
        I i8 = i7 == Integer.MIN_VALUE ? null : (I) y5.d(i7);
        if (i5 == 1 || i5 == 2) {
            i6 = (I) AbstractC0549b.d(y5, f8874p, f8873o, i8, i5, X.C(this.f8880i) == 1, false);
        } else {
            if (i5 != 17 && i5 != 33 && i5 != 66 && i5 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i9 = this.f8883l;
            if (i9 != Integer.MIN_VALUE) {
                z(i9, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f8880i, i5, rect2);
            }
            i6 = (I) AbstractC0549b.c(y5, f8874p, f8873o, i8, rect2, i5);
        }
        return T(i6 != null ? y5.h(y5.g(i6)) : Integer.MIN_VALUE);
    }

    private boolean Q(int i5, int i6, Bundle bundle) {
        return i6 != 1 ? i6 != 2 ? i6 != 64 ? i6 != 128 ? J(i5, i6, bundle) : n(i5) : S(i5) : o(i5) : T(i5);
    }

    private boolean R(int i5, Bundle bundle) {
        return X.d0(this.f8880i, i5, bundle);
    }

    private boolean S(int i5) {
        int i6;
        if (!this.f8879h.isEnabled() || !this.f8879h.isTouchExplorationEnabled() || (i6 = this.f8882k) == i5) {
            return false;
        }
        if (i6 != Integer.MIN_VALUE) {
            n(i6);
        }
        this.f8882k = i5;
        this.f8880i.invalidate();
        U(i5, 32768);
        return true;
    }

    private void V(int i5) {
        int i6 = this.f8884m;
        if (i6 == i5) {
            return;
        }
        this.f8884m = i5;
        U(i5, 128);
        U(i6, 256);
    }

    private boolean n(int i5) {
        if (this.f8882k != i5) {
            return false;
        }
        this.f8882k = Integer.MIN_VALUE;
        this.f8880i.invalidate();
        U(i5, 65536);
        return true;
    }

    private boolean p() {
        int i5 = this.f8883l;
        return i5 != Integer.MIN_VALUE && J(i5, 16, null);
    }

    private AccessibilityEvent q(int i5, int i6) {
        return i5 != -1 ? r(i5, i6) : s(i6);
    }

    private AccessibilityEvent r(int i5, int i6) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i6);
        I H5 = H(i5);
        obtain.getText().add(H5.A());
        obtain.setContentDescription(H5.s());
        obtain.setScrollable(H5.T());
        obtain.setPassword(H5.S());
        obtain.setEnabled(H5.L());
        obtain.setChecked(H5.I());
        L(i5, obtain);
        if (obtain.getText().isEmpty() && obtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        obtain.setClassName(H5.p());
        K.c(obtain, this.f8880i, i5);
        obtain.setPackageName(this.f8880i.getContext().getPackageName());
        return obtain;
    }

    private AccessibilityEvent s(int i5) {
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i5);
        this.f8880i.onInitializeAccessibilityEvent(obtain);
        return obtain;
    }

    private I t(int i5) {
        I Y5 = I.Y();
        Y5.p0(true);
        Y5.r0(true);
        Y5.k0("android.view.View");
        Rect rect = f8872n;
        Y5.g0(rect);
        Y5.h0(rect);
        Y5.z0(this.f8880i);
        N(i5, Y5);
        if (Y5.A() == null && Y5.s() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Y5.l(this.f8876e);
        if (this.f8876e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int j5 = Y5.j();
        if ((j5 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((j5 & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        Y5.x0(this.f8880i.getContext().getPackageName());
        Y5.E0(this.f8880i, i5);
        if (this.f8882k == i5) {
            Y5.e0(true);
            Y5.a(128);
        } else {
            Y5.e0(false);
            Y5.a(64);
        }
        boolean z5 = this.f8883l == i5;
        if (z5) {
            Y5.a(2);
        } else if (Y5.N()) {
            Y5.a(1);
        }
        Y5.s0(z5);
        this.f8880i.getLocationOnScreen(this.f8878g);
        Y5.m(this.f8875d);
        if (this.f8875d.equals(rect)) {
            Y5.l(this.f8875d);
            if (Y5.f3325b != -1) {
                I Y6 = I.Y();
                for (int i6 = Y5.f3325b; i6 != -1; i6 = Y6.f3325b) {
                    Y6.A0(this.f8880i, -1);
                    Y6.g0(f8872n);
                    N(i6, Y6);
                    Y6.l(this.f8876e);
                    Rect rect2 = this.f8875d;
                    Rect rect3 = this.f8876e;
                    rect2.offset(rect3.left, rect3.top);
                }
                Y6.c0();
            }
            this.f8875d.offset(this.f8878g[0] - this.f8880i.getScrollX(), this.f8878g[1] - this.f8880i.getScrollY());
        }
        if (this.f8880i.getLocalVisibleRect(this.f8877f)) {
            this.f8877f.offset(this.f8878g[0] - this.f8880i.getScrollX(), this.f8878g[1] - this.f8880i.getScrollY());
            if (this.f8875d.intersect(this.f8877f)) {
                Y5.h0(this.f8875d);
                if (E(this.f8875d)) {
                    Y5.I0(true);
                }
            }
        }
        return Y5;
    }

    private I u() {
        I a02 = I.a0(this.f8880i);
        X.b0(this.f8880i, a02);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (a02.o() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            a02.c(this.f8880i, ((Integer) arrayList.get(i5)).intValue());
        }
        return a02;
    }

    private j y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        j jVar = new j();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            jVar.j(((Integer) arrayList.get(i5)).intValue(), t(((Integer) arrayList.get(i5)).intValue()));
        }
        return jVar;
    }

    private void z(int i5, Rect rect) {
        H(i5).l(rect);
    }

    public final int A() {
        return this.f8883l;
    }

    protected abstract int B(float f5, float f6);

    protected abstract void C(List list);

    I H(int i5) {
        return i5 == -1 ? u() : t(i5);
    }

    public final void I(boolean z5, int i5, Rect rect) {
        int i6 = this.f8883l;
        if (i6 != Integer.MIN_VALUE) {
            o(i6);
        }
        if (z5) {
            G(i5, rect);
        }
    }

    protected abstract boolean J(int i5, int i6, Bundle bundle);

    protected abstract void M(I i5);

    protected abstract void N(int i5, I i6);

    protected abstract void O(int i5, boolean z5);

    boolean P(int i5, int i6, Bundle bundle) {
        return i5 != -1 ? Q(i5, i6, bundle) : R(i6, bundle);
    }

    public final boolean T(int i5) {
        int i6;
        if ((!this.f8880i.isFocused() && !this.f8880i.requestFocus()) || (i6 = this.f8883l) == i5) {
            return false;
        }
        if (i6 != Integer.MIN_VALUE) {
            o(i6);
        }
        if (i5 == Integer.MIN_VALUE) {
            return false;
        }
        this.f8883l = i5;
        O(i5, true);
        U(i5, 8);
        return true;
    }

    public final boolean U(int i5, int i6) {
        ViewParent parent;
        if (i5 == Integer.MIN_VALUE || !this.f8879h.isEnabled() || (parent = this.f8880i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f8880i, q(i5, i6));
    }

    @Override // W.C0352a
    public J b(View view) {
        if (this.f8881j == null) {
            this.f8881j = new c();
        }
        return this.f8881j;
    }

    @Override // W.C0352a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // W.C0352a
    public void g(View view, I i5) {
        super.g(view, i5);
        M(i5);
    }

    public final boolean o(int i5) {
        if (this.f8883l != i5) {
            return false;
        }
        this.f8883l = Integer.MIN_VALUE;
        O(i5, false);
        U(i5, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f8879h.isEnabled() && this.f8879h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f8884m == Integer.MIN_VALUE) {
                    return false;
                }
                V(Integer.MIN_VALUE);
                return true;
            }
            int B5 = B(motionEvent.getX(), motionEvent.getY());
            V(B5);
            if (B5 != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final boolean w(KeyEvent keyEvent) {
        int i5 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case FFVoiceConst.FFVoiceEvent.FFVoice_EVENT_MY_MIC_LEVEL /* 22 */:
                            if (keyEvent.hasNoModifiers()) {
                                int F5 = F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z5 = false;
                                while (i5 < repeatCount && G(F5, null)) {
                                    i5++;
                                    z5 = true;
                                }
                                return z5;
                            }
                            break;
                    }
                }
                if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                    p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return G(1, null);
                }
            }
        }
        return false;
    }

    public final int x() {
        return this.f8882k;
    }

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i5, AccessibilityEvent accessibilityEvent) {
    }
}
