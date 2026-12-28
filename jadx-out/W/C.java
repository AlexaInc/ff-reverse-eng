package W;

/* loaded from: /home/user/ff_apk/classes.dex */
public class C {

    /* renamed from: a, reason: collision with root package name */
    private android.view.ViewParent f5172a;

    /* renamed from: b, reason: collision with root package name */
    private android.view.ViewParent f5173b;

    /* renamed from: c, reason: collision with root package name */
    private final android.view.View f5174c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f5175d;

    /* renamed from: e, reason: collision with root package name */
    private int[] f5176e;

    public C(android.view.View view) {
        this.f5174c = view;
    }

    private boolean g(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        android.view.ViewParent h9;
        int i14;
        int i15;
        int[] iArr3;
        if (!l() || (h9 = h(i13)) == null) {
            return false;
        }
        if (i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f5174c.getLocationInWindow(iArr);
            i14 = iArr[0];
            i15 = iArr[1];
        } else {
            i14 = 0;
            i15 = 0;
        }
        if (iArr2 == null) {
            int[] i16 = i();
            i16[0] = 0;
            i16[1] = 0;
            iArr3 = i16;
        } else {
            iArr3 = iArr2;
        }
        W.AbstractC0667d0.d(h9, this.f5174c, i9, i10, i11, i12, i13, iArr3);
        if (iArr != null) {
            this.f5174c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i14;
            iArr[1] = iArr[1] - i15;
        }
        return true;
    }

    private android.view.ViewParent h(int i9) {
        if (i9 == 0) {
            return this.f5172a;
        }
        if (i9 != 1) {
            return null;
        }
        return this.f5173b;
    }

    private int[] i() {
        if (this.f5176e == null) {
            this.f5176e = new int[2];
        }
        return this.f5176e;
    }

    private void n(int i9, android.view.ViewParent viewParent) {
        if (i9 == 0) {
            this.f5172a = viewParent;
        } else {
            if (i9 != 1) {
                return;
            }
            this.f5173b = viewParent;
        }
    }

    public boolean a(float f9, float f10, boolean z9) {
        android.view.ViewParent h9;
        if (!l() || (h9 = h(0)) == null) {
            return false;
        }
        return W.AbstractC0667d0.a(h9, this.f5174c, f9, f10, z9);
    }

    public boolean b(float f9, float f10) {
        android.view.ViewParent h9;
        if (!l() || (h9 = h(0)) == null) {
            return false;
        }
        return W.AbstractC0667d0.b(h9, this.f5174c, f9, f10);
    }

    public boolean c(int i9, int i10, int[] iArr, int[] iArr2) {
        return d(i9, i10, iArr, iArr2, 0);
    }

    public boolean d(int i9, int i10, int[] iArr, int[] iArr2, int i11) {
        android.view.ViewParent h9;
        int i12;
        int i13;
        if (!l() || (h9 = h(i11)) == null) {
            return false;
        }
        if (i9 == 0 && i10 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f5174c.getLocationInWindow(iArr2);
            i12 = iArr2[0];
            i13 = iArr2[1];
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (iArr == null) {
            iArr = i();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        W.AbstractC0667d0.c(h9, this.f5174c, i9, i10, iArr3, i11);
        if (iArr2 != null) {
            this.f5174c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i12;
            iArr2[1] = iArr2[1] - i13;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public void e(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        g(i9, i10, i11, i12, iArr, i13, iArr2);
    }

    public boolean f(int i9, int i10, int i11, int i12, int[] iArr) {
        return g(i9, i10, i11, i12, iArr, 0, null);
    }

    public boolean j() {
        return k(0);
    }

    public boolean k(int i9) {
        return h(i9) != null;
    }

    public boolean l() {
        return this.f5175d;
    }

    public void m(boolean z9) {
        if (this.f5175d) {
            W.X.J0(this.f5174c);
        }
        this.f5175d = z9;
    }

    public boolean o(int i9) {
        return p(i9, 0);
    }

    public boolean p(int i9, int i10) {
        if (k(i10)) {
            return true;
        }
        if (!l()) {
            return false;
        }
        android.view.View view = this.f5174c;
        for (android.view.ViewParent parent = this.f5174c.getParent(); parent != null; parent = parent.getParent()) {
            if (W.AbstractC0667d0.f(parent, view, this.f5174c, i9, i10)) {
                n(i10, parent);
                W.AbstractC0667d0.e(parent, view, this.f5174c, i9, i10);
                return true;
            }
            if (parent instanceof android.view.View) {
                view = (android.view.View) parent;
            }
        }
        return false;
    }

    public void q() {
        r(0);
    }

    public void r(int i9) {
        android.view.ViewParent h9 = h(i9);
        if (h9 != null) {
            W.AbstractC0667d0.g(h9, this.f5174c, i9);
            n(i9, null);
        }
    }
}
