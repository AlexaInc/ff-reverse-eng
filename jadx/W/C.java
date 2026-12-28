package W;

import android.view.View;
import android.view.ViewParent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C {

    /* renamed from: a, reason: collision with root package name */
    private ViewParent f3028a;

    /* renamed from: b, reason: collision with root package name */
    private ViewParent f3029b;

    /* renamed from: c, reason: collision with root package name */
    private final View f3030c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3031d;

    /* renamed from: e, reason: collision with root package name */
    private int[] f3032e;

    public C(View view) {
        this.f3030c = view;
    }

    private boolean g(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        ViewParent h5;
        int i10;
        int i11;
        int[] iArr3;
        if (!l() || (h5 = h(i9)) == null) {
            return false;
        }
        if (i5 == 0 && i6 == 0 && i7 == 0 && i8 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f3030c.getLocationInWindow(iArr);
            i10 = iArr[0];
            i11 = iArr[1];
        } else {
            i10 = 0;
            i11 = 0;
        }
        if (iArr2 == null) {
            int[] i12 = i();
            i12[0] = 0;
            i12[1] = 0;
            iArr3 = i12;
        } else {
            iArr3 = iArr2;
        }
        AbstractC0359d0.d(h5, this.f3030c, i5, i6, i7, i8, i9, iArr3);
        if (iArr != null) {
            this.f3030c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i10;
            iArr[1] = iArr[1] - i11;
        }
        return true;
    }

    private ViewParent h(int i5) {
        if (i5 == 0) {
            return this.f3028a;
        }
        if (i5 != 1) {
            return null;
        }
        return this.f3029b;
    }

    private int[] i() {
        if (this.f3032e == null) {
            this.f3032e = new int[2];
        }
        return this.f3032e;
    }

    private void n(int i5, ViewParent viewParent) {
        if (i5 == 0) {
            this.f3028a = viewParent;
        } else {
            if (i5 != 1) {
                return;
            }
            this.f3029b = viewParent;
        }
    }

    public boolean a(float f5, float f6, boolean z5) {
        ViewParent h5;
        if (!l() || (h5 = h(0)) == null) {
            return false;
        }
        return AbstractC0359d0.a(h5, this.f3030c, f5, f6, z5);
    }

    public boolean b(float f5, float f6) {
        ViewParent h5;
        if (!l() || (h5 = h(0)) == null) {
            return false;
        }
        return AbstractC0359d0.b(h5, this.f3030c, f5, f6);
    }

    public boolean c(int i5, int i6, int[] iArr, int[] iArr2) {
        return d(i5, i6, iArr, iArr2, 0);
    }

    public boolean d(int i5, int i6, int[] iArr, int[] iArr2, int i7) {
        ViewParent h5;
        int i8;
        int i9;
        if (!l() || (h5 = h(i7)) == null) {
            return false;
        }
        if (i5 == 0 && i6 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f3030c.getLocationInWindow(iArr2);
            i8 = iArr2[0];
            i9 = iArr2[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr == null) {
            iArr = i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        AbstractC0359d0.c(h5, this.f3030c, i5, i6, iArr3, i7);
        if (iArr2 != null) {
            this.f3030c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i8;
            iArr2[1] = iArr2[1] - i9;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public void e(int i5, int i6, int i7, int i8, int[] iArr, int i9, int[] iArr2) {
        g(i5, i6, i7, i8, iArr, i9, iArr2);
    }

    public boolean f(int i5, int i6, int i7, int i8, int[] iArr) {
        return g(i5, i6, i7, i8, iArr, 0, null);
    }

    public boolean j() {
        return k(0);
    }

    public boolean k(int i5) {
        return h(i5) != null;
    }

    public boolean l() {
        return this.f3031d;
    }

    public void m(boolean z5) {
        if (this.f3031d) {
            X.J0(this.f3030c);
        }
        this.f3031d = z5;
    }

    public boolean o(int i5) {
        return p(i5, 0);
    }

    public boolean p(int i5, int i6) {
        if (k(i6)) {
            return true;
        }
        if (!l()) {
            return false;
        }
        View view = this.f3030c;
        for (ViewParent parent = this.f3030c.getParent(); parent != null; parent = parent.getParent()) {
            if (AbstractC0359d0.f(parent, view, this.f3030c, i5, i6)) {
                n(i6, parent);
                AbstractC0359d0.e(parent, view, this.f3030c, i5, i6);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void q() {
        r(0);
    }

    public void r(int i5) {
        ViewParent h5 = h(i5);
        if (h5 != null) {
            AbstractC0359d0.g(h5, this.f3030c, i5);
            n(i5, null);
        }
    }
}
