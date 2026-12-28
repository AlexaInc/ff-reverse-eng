package androidx.recyclerview.widget;

import X.I;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.x.b {

    /* renamed from: B, reason: collision with root package name */
    private BitSet f7964B;

    /* renamed from: G, reason: collision with root package name */
    private boolean f7969G;

    /* renamed from: H, reason: collision with root package name */
    private boolean f7970H;

    /* renamed from: I, reason: collision with root package name */
    private SavedState f7971I;

    /* renamed from: J, reason: collision with root package name */
    private int f7972J;

    /* renamed from: O, reason: collision with root package name */
    private int[] f7977O;

    /* renamed from: t, reason: collision with root package name */
    d[] f7980t;

    /* renamed from: u, reason: collision with root package name */
    i f7981u;

    /* renamed from: v, reason: collision with root package name */
    i f7982v;

    /* renamed from: w, reason: collision with root package name */
    private int f7983w;

    /* renamed from: x, reason: collision with root package name */
    private int f7984x;

    /* renamed from: y, reason: collision with root package name */
    private final f f7985y;

    /* renamed from: s, reason: collision with root package name */
    private int f7979s = -1;

    /* renamed from: z, reason: collision with root package name */
    boolean f7986z = false;

    /* renamed from: A, reason: collision with root package name */
    boolean f7963A = false;

    /* renamed from: C, reason: collision with root package name */
    int f7965C = -1;

    /* renamed from: D, reason: collision with root package name */
    int f7966D = Integer.MIN_VALUE;

    /* renamed from: E, reason: collision with root package name */
    LazySpanLookup f7967E = new LazySpanLookup();

    /* renamed from: F, reason: collision with root package name */
    private int f7968F = 2;

    /* renamed from: K, reason: collision with root package name */
    private final Rect f7973K = new Rect();

    /* renamed from: L, reason: collision with root package name */
    private final b f7974L = new b();

    /* renamed from: M, reason: collision with root package name */
    private boolean f7975M = false;

    /* renamed from: N, reason: collision with root package name */
    private boolean f7976N = true;

    /* renamed from: P, reason: collision with root package name */
    private final Runnable f7978P = new a();

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f7993a;

        /* renamed from: b, reason: collision with root package name */
        int f7994b;

        /* renamed from: c, reason: collision with root package name */
        int f7995c;

        /* renamed from: d, reason: collision with root package name */
        int[] f7996d;

        /* renamed from: e, reason: collision with root package name */
        int f7997e;

        /* renamed from: f, reason: collision with root package name */
        int[] f7998f;

        /* renamed from: g, reason: collision with root package name */
        List f7999g;

        /* renamed from: h, reason: collision with root package name */
        boolean f8000h;

        /* renamed from: i, reason: collision with root package name */
        boolean f8001i;

        /* renamed from: j, reason: collision with root package name */
        boolean f8002j;

        static class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i5) {
                return new SavedState[i5];
            }
        }

        public SavedState() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void i() {
            this.f7996d = null;
            this.f7995c = 0;
            this.f7993a = -1;
            this.f7994b = -1;
        }

        void l() {
            this.f7996d = null;
            this.f7995c = 0;
            this.f7997e = 0;
            this.f7998f = null;
            this.f7999g = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f7993a);
            parcel.writeInt(this.f7994b);
            parcel.writeInt(this.f7995c);
            if (this.f7995c > 0) {
                parcel.writeIntArray(this.f7996d);
            }
            parcel.writeInt(this.f7997e);
            if (this.f7997e > 0) {
                parcel.writeIntArray(this.f7998f);
            }
            parcel.writeInt(this.f8000h ? 1 : 0);
            parcel.writeInt(this.f8001i ? 1 : 0);
            parcel.writeInt(this.f8002j ? 1 : 0);
            parcel.writeList(this.f7999g);
        }

        SavedState(Parcel parcel) {
            this.f7993a = parcel.readInt();
            this.f7994b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f7995c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f7996d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f7997e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f7998f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f8000h = parcel.readInt() == 1;
            this.f8001i = parcel.readInt() == 1;
            this.f8002j = parcel.readInt() == 1;
            this.f7999g = parcel.readArrayList(LazySpanLookup.FullSpanItem.class.getClassLoader());
        }

        public SavedState(SavedState savedState) {
            this.f7995c = savedState.f7995c;
            this.f7993a = savedState.f7993a;
            this.f7994b = savedState.f7994b;
            this.f7996d = savedState.f7996d;
            this.f7997e = savedState.f7997e;
            this.f7998f = savedState.f7998f;
            this.f8000h = savedState.f8000h;
            this.f8001i = savedState.f8001i;
            this.f8002j = savedState.f8002j;
            this.f7999g = savedState.f7999g;
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.W1();
        }
    }

    class b {

        /* renamed from: a, reason: collision with root package name */
        int f8004a;

        /* renamed from: b, reason: collision with root package name */
        int f8005b;

        /* renamed from: c, reason: collision with root package name */
        boolean f8006c;

        /* renamed from: d, reason: collision with root package name */
        boolean f8007d;

        /* renamed from: e, reason: collision with root package name */
        boolean f8008e;

        /* renamed from: f, reason: collision with root package name */
        int[] f8009f;

        b() {
            c();
        }

        void a() {
            this.f8005b = this.f8006c ? StaggeredGridLayoutManager.this.f7981u.i() : StaggeredGridLayoutManager.this.f7981u.m();
        }

        void b(int i5) {
            if (this.f8006c) {
                this.f8005b = StaggeredGridLayoutManager.this.f7981u.i() - i5;
            } else {
                this.f8005b = StaggeredGridLayoutManager.this.f7981u.m() + i5;
            }
        }

        void c() {
            this.f8004a = -1;
            this.f8005b = Integer.MIN_VALUE;
            this.f8006c = false;
            this.f8007d = false;
            this.f8008e = false;
            int[] iArr = this.f8009f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(d[] dVarArr) {
            int length = dVarArr.length;
            int[] iArr = this.f8009f;
            if (iArr == null || iArr.length < length) {
                this.f8009f = new int[StaggeredGridLayoutManager.this.f7980t.length];
            }
            for (int i5 = 0; i5 < length; i5++) {
                this.f8009f[i5] = dVarArr[i5].p(Integer.MIN_VALUE);
            }
        }
    }

    public static class c extends RecyclerView.p {

        /* renamed from: e, reason: collision with root package name */
        d f8011e;

        /* renamed from: f, reason: collision with root package name */
        boolean f8012f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public final int e() {
            d dVar = this.f8011e;
            if (dVar == null) {
                return -1;
            }
            return dVar.f8017e;
        }

        public boolean f() {
            return this.f8012f;
        }

        public c(int i5, int i6) {
            super(i5, i6);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    class d {

        /* renamed from: a, reason: collision with root package name */
        ArrayList f8013a = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        int f8014b = Integer.MIN_VALUE;

        /* renamed from: c, reason: collision with root package name */
        int f8015c = Integer.MIN_VALUE;

        /* renamed from: d, reason: collision with root package name */
        int f8016d = 0;

        /* renamed from: e, reason: collision with root package name */
        final int f8017e;

        d(int i5) {
            this.f8017e = i5;
        }

        void a(View view) {
            c n5 = n(view);
            n5.f8011e = this;
            this.f8013a.add(view);
            this.f8015c = Integer.MIN_VALUE;
            if (this.f8013a.size() == 1) {
                this.f8014b = Integer.MIN_VALUE;
            }
            if (n5.c() || n5.b()) {
                this.f8016d += StaggeredGridLayoutManager.this.f7981u.e(view);
            }
        }

        void b(boolean z5, int i5) {
            int l5 = z5 ? l(Integer.MIN_VALUE) : p(Integer.MIN_VALUE);
            e();
            if (l5 == Integer.MIN_VALUE) {
                return;
            }
            if (!z5 || l5 >= StaggeredGridLayoutManager.this.f7981u.i()) {
                if (z5 || l5 <= StaggeredGridLayoutManager.this.f7981u.m()) {
                    if (i5 != Integer.MIN_VALUE) {
                        l5 += i5;
                    }
                    this.f8015c = l5;
                    this.f8014b = l5;
                }
            }
        }

        void c() {
            LazySpanLookup.FullSpanItem f5;
            ArrayList arrayList = this.f8013a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c n5 = n(view);
            this.f8015c = StaggeredGridLayoutManager.this.f7981u.d(view);
            if (n5.f8012f && (f5 = StaggeredGridLayoutManager.this.f7967E.f(n5.a())) != null && f5.f7990b == 1) {
                this.f8015c += f5.i(this.f8017e);
            }
        }

        void d() {
            LazySpanLookup.FullSpanItem f5;
            View view = (View) this.f8013a.get(0);
            c n5 = n(view);
            this.f8014b = StaggeredGridLayoutManager.this.f7981u.g(view);
            if (n5.f8012f && (f5 = StaggeredGridLayoutManager.this.f7967E.f(n5.a())) != null && f5.f7990b == -1) {
                this.f8014b -= f5.i(this.f8017e);
            }
        }

        void e() {
            this.f8013a.clear();
            q();
            this.f8016d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f7986z ? i(this.f8013a.size() - 1, -1, true) : i(0, this.f8013a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f7986z ? i(0, this.f8013a.size(), true) : i(this.f8013a.size() - 1, -1, true);
        }

        int h(int i5, int i6, boolean z5, boolean z6, boolean z7) {
            int m5 = StaggeredGridLayoutManager.this.f7981u.m();
            int i7 = StaggeredGridLayoutManager.this.f7981u.i();
            int i8 = i6 > i5 ? 1 : -1;
            while (i5 != i6) {
                View view = (View) this.f8013a.get(i5);
                int g5 = StaggeredGridLayoutManager.this.f7981u.g(view);
                int d5 = StaggeredGridLayoutManager.this.f7981u.d(view);
                boolean z8 = false;
                boolean z9 = !z7 ? g5 >= i7 : g5 > i7;
                if (!z7 ? d5 > m5 : d5 >= m5) {
                    z8 = true;
                }
                if (z9 && z8) {
                    if (z5 && z6) {
                        if (g5 >= m5 && d5 <= i7) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    } else {
                        if (z6) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                        if (g5 < m5 || d5 > i7) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    }
                }
                i5 += i8;
            }
            return -1;
        }

        int i(int i5, int i6, boolean z5) {
            return h(i5, i6, false, false, z5);
        }

        public int j() {
            return this.f8016d;
        }

        int k() {
            int i5 = this.f8015c;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            c();
            return this.f8015c;
        }

        int l(int i5) {
            int i6 = this.f8015c;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            if (this.f8013a.size() == 0) {
                return i5;
            }
            c();
            return this.f8015c;
        }

        public View m(int i5, int i6) {
            View view = null;
            if (i6 != -1) {
                int size = this.f8013a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f8013a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f7986z && staggeredGridLayoutManager.l0(view2) >= i5) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f7986z && staggeredGridLayoutManager2.l0(view2) <= i5) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f8013a.size();
            int i7 = 0;
            while (i7 < size2) {
                View view3 = (View) this.f8013a.get(i7);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f7986z && staggeredGridLayoutManager3.l0(view3) <= i5) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f7986z && staggeredGridLayoutManager4.l0(view3) >= i5) || !view3.hasFocusable()) {
                    break;
                }
                i7++;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i5 = this.f8014b;
            if (i5 != Integer.MIN_VALUE) {
                return i5;
            }
            d();
            return this.f8014b;
        }

        int p(int i5) {
            int i6 = this.f8014b;
            if (i6 != Integer.MIN_VALUE) {
                return i6;
            }
            if (this.f8013a.size() == 0) {
                return i5;
            }
            d();
            return this.f8014b;
        }

        void q() {
            this.f8014b = Integer.MIN_VALUE;
            this.f8015c = Integer.MIN_VALUE;
        }

        void r(int i5) {
            int i6 = this.f8014b;
            if (i6 != Integer.MIN_VALUE) {
                this.f8014b = i6 + i5;
            }
            int i7 = this.f8015c;
            if (i7 != Integer.MIN_VALUE) {
                this.f8015c = i7 + i5;
            }
        }

        void s() {
            int size = this.f8013a.size();
            View view = (View) this.f8013a.remove(size - 1);
            c n5 = n(view);
            n5.f8011e = null;
            if (n5.c() || n5.b()) {
                this.f8016d -= StaggeredGridLayoutManager.this.f7981u.e(view);
            }
            if (size == 1) {
                this.f8014b = Integer.MIN_VALUE;
            }
            this.f8015c = Integer.MIN_VALUE;
        }

        void t() {
            View view = (View) this.f8013a.remove(0);
            c n5 = n(view);
            n5.f8011e = null;
            if (this.f8013a.size() == 0) {
                this.f8015c = Integer.MIN_VALUE;
            }
            if (n5.c() || n5.b()) {
                this.f8016d -= StaggeredGridLayoutManager.this.f7981u.e(view);
            }
            this.f8014b = Integer.MIN_VALUE;
        }

        void u(View view) {
            c n5 = n(view);
            n5.f8011e = this;
            this.f8013a.add(0, view);
            this.f8014b = Integer.MIN_VALUE;
            if (this.f8013a.size() == 1) {
                this.f8015c = Integer.MIN_VALUE;
            }
            if (n5.c() || n5.b()) {
                this.f8016d += StaggeredGridLayoutManager.this.f7981u.e(view);
            }
        }

        void v(int i5) {
            this.f8014b = i5;
            this.f8015c = i5;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        RecyclerView.o.d m02 = RecyclerView.o.m0(context, attributeSet, i5, i6);
        L2(m02.f7908a);
        N2(m02.f7909b);
        M2(m02.f7910c);
        this.f7985y = new f();
        e2();
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0152, code lost:
    
        if (W1() != false) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void A2(androidx.recyclerview.widget.RecyclerView.u r9, androidx.recyclerview.widget.RecyclerView.y r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.A2(androidx.recyclerview.widget.RecyclerView$u, androidx.recyclerview.widget.RecyclerView$y, boolean):void");
    }

    private boolean B2(int i5) {
        if (this.f7983w == 0) {
            return (i5 == -1) != this.f7963A;
        }
        return ((i5 == -1) == this.f7963A) == x2();
    }

    private void D2(View view) {
        for (int i5 = this.f7979s - 1; i5 >= 0; i5--) {
            this.f7980t[i5].u(view);
        }
    }

    private void E2(RecyclerView.u uVar, f fVar) {
        if (!fVar.f8138a || fVar.f8146i) {
            return;
        }
        if (fVar.f8139b == 0) {
            if (fVar.f8142e == -1) {
                F2(uVar, fVar.f8144g);
                return;
            } else {
                G2(uVar, fVar.f8143f);
                return;
            }
        }
        if (fVar.f8142e != -1) {
            int r22 = r2(fVar.f8144g) - fVar.f8144g;
            G2(uVar, r22 < 0 ? fVar.f8143f : Math.min(r22, fVar.f8139b) + fVar.f8143f);
        } else {
            int i5 = fVar.f8143f;
            int q22 = i5 - q2(i5);
            F2(uVar, q22 < 0 ? fVar.f8144g : fVar.f8144g - Math.min(q22, fVar.f8139b));
        }
    }

    private void F2(RecyclerView.u uVar, int i5) {
        for (int O5 = O() - 1; O5 >= 0; O5--) {
            View N5 = N(O5);
            if (this.f7981u.g(N5) < i5 || this.f7981u.q(N5) < i5) {
                return;
            }
            c cVar = (c) N5.getLayoutParams();
            if (cVar.f8012f) {
                for (int i6 = 0; i6 < this.f7979s; i6++) {
                    if (this.f7980t[i6].f8013a.size() == 1) {
                        return;
                    }
                }
                for (int i7 = 0; i7 < this.f7979s; i7++) {
                    this.f7980t[i7].s();
                }
            } else if (cVar.f8011e.f8013a.size() == 1) {
                return;
            } else {
                cVar.f8011e.s();
            }
            q1(N5, uVar);
        }
    }

    private void G2(RecyclerView.u uVar, int i5) {
        while (O() > 0) {
            View N5 = N(0);
            if (this.f7981u.d(N5) > i5 || this.f7981u.p(N5) > i5) {
                return;
            }
            c cVar = (c) N5.getLayoutParams();
            if (cVar.f8012f) {
                for (int i6 = 0; i6 < this.f7979s; i6++) {
                    if (this.f7980t[i6].f8013a.size() == 1) {
                        return;
                    }
                }
                for (int i7 = 0; i7 < this.f7979s; i7++) {
                    this.f7980t[i7].t();
                }
            } else if (cVar.f8011e.f8013a.size() == 1) {
                return;
            } else {
                cVar.f8011e.t();
            }
            q1(N5, uVar);
        }
    }

    private void H2() {
        if (this.f7982v.k() == 1073741824) {
            return;
        }
        int O5 = O();
        float f5 = 0.0f;
        for (int i5 = 0; i5 < O5; i5++) {
            View N5 = N(i5);
            float e5 = this.f7982v.e(N5);
            if (e5 >= f5) {
                if (((c) N5.getLayoutParams()).f()) {
                    e5 = (e5 * 1.0f) / this.f7979s;
                }
                f5 = Math.max(f5, e5);
            }
        }
        int i6 = this.f7984x;
        int round = Math.round(f5 * this.f7979s);
        if (this.f7982v.k() == Integer.MIN_VALUE) {
            round = Math.min(round, this.f7982v.n());
        }
        T2(round);
        if (this.f7984x == i6) {
            return;
        }
        for (int i7 = 0; i7 < O5; i7++) {
            View N6 = N(i7);
            c cVar = (c) N6.getLayoutParams();
            if (!cVar.f8012f) {
                if (x2() && this.f7983w == 1) {
                    int i8 = this.f7979s;
                    int i9 = cVar.f8011e.f8017e;
                    N6.offsetLeftAndRight(((-((i8 - 1) - i9)) * this.f7984x) - ((-((i8 - 1) - i9)) * i6));
                } else {
                    int i10 = cVar.f8011e.f8017e;
                    int i11 = this.f7984x * i10;
                    int i12 = i10 * i6;
                    if (this.f7983w == 1) {
                        N6.offsetLeftAndRight(i11 - i12);
                    } else {
                        N6.offsetTopAndBottom(i11 - i12);
                    }
                }
            }
        }
    }

    private void I2() {
        if (this.f7983w == 1 || !x2()) {
            this.f7963A = this.f7986z;
        } else {
            this.f7963A = !this.f7986z;
        }
    }

    private void K2(int i5) {
        f fVar = this.f7985y;
        fVar.f8142e = i5;
        fVar.f8141d = this.f7963A != (i5 == -1) ? -1 : 1;
    }

    private void O2(int i5, int i6) {
        for (int i7 = 0; i7 < this.f7979s; i7++) {
            if (!this.f7980t[i7].f8013a.isEmpty()) {
                U2(this.f7980t[i7], i5, i6);
            }
        }
    }

    private boolean P2(RecyclerView.y yVar, b bVar) {
        bVar.f8004a = this.f7969G ? k2(yVar.b()) : g2(yVar.b());
        bVar.f8005b = Integer.MIN_VALUE;
        return true;
    }

    private void Q1(View view) {
        for (int i5 = this.f7979s - 1; i5 >= 0; i5--) {
            this.f7980t[i5].a(view);
        }
    }

    private void R1(b bVar) {
        SavedState savedState = this.f7971I;
        int i5 = savedState.f7995c;
        if (i5 > 0) {
            if (i5 == this.f7979s) {
                for (int i6 = 0; i6 < this.f7979s; i6++) {
                    this.f7980t[i6].e();
                    SavedState savedState2 = this.f7971I;
                    int i7 = savedState2.f7996d[i6];
                    if (i7 != Integer.MIN_VALUE) {
                        i7 += savedState2.f8001i ? this.f7981u.i() : this.f7981u.m();
                    }
                    this.f7980t[i6].v(i7);
                }
            } else {
                savedState.l();
                SavedState savedState3 = this.f7971I;
                savedState3.f7993a = savedState3.f7994b;
            }
        }
        SavedState savedState4 = this.f7971I;
        this.f7970H = savedState4.f8002j;
        M2(savedState4.f8000h);
        I2();
        SavedState savedState5 = this.f7971I;
        int i8 = savedState5.f7993a;
        if (i8 != -1) {
            this.f7965C = i8;
            bVar.f8006c = savedState5.f8001i;
        } else {
            bVar.f8006c = this.f7963A;
        }
        if (savedState5.f7997e > 1) {
            LazySpanLookup lazySpanLookup = this.f7967E;
            lazySpanLookup.f7987a = savedState5.f7998f;
            lazySpanLookup.f7988b = savedState5.f7999g;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void S2(int r5, androidx.recyclerview.widget.RecyclerView.y r6) {
        /*
            r4 = this;
            androidx.recyclerview.widget.f r0 = r4.f7985y
            r1 = 0
            r0.f8139b = r1
            r0.f8140c = r5
            boolean r0 = r4.B0()
            r2 = 1
            if (r0 == 0) goto L2f
            int r6 = r6.c()
            r0 = -1
            if (r6 == r0) goto L2f
            boolean r0 = r4.f7963A
            if (r6 >= r5) goto L1b
            r5 = 1
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r0 != r5) goto L26
            androidx.recyclerview.widget.i r5 = r4.f7981u
            int r5 = r5.n()
        L24:
            r6 = 0
            goto L31
        L26:
            androidx.recyclerview.widget.i r5 = r4.f7981u
            int r5 = r5.n()
            r6 = r5
            r5 = 0
            goto L31
        L2f:
            r5 = 0
            goto L24
        L31:
            boolean r0 = r4.R()
            if (r0 == 0) goto L4e
            androidx.recyclerview.widget.f r0 = r4.f7985y
            androidx.recyclerview.widget.i r3 = r4.f7981u
            int r3 = r3.m()
            int r3 = r3 - r6
            r0.f8143f = r3
            androidx.recyclerview.widget.f r6 = r4.f7985y
            androidx.recyclerview.widget.i r0 = r4.f7981u
            int r0 = r0.i()
            int r0 = r0 + r5
            r6.f8144g = r0
            goto L5e
        L4e:
            androidx.recyclerview.widget.f r0 = r4.f7985y
            androidx.recyclerview.widget.i r3 = r4.f7981u
            int r3 = r3.h()
            int r3 = r3 + r5
            r0.f8144g = r3
            androidx.recyclerview.widget.f r5 = r4.f7985y
            int r6 = -r6
            r5.f8143f = r6
        L5e:
            androidx.recyclerview.widget.f r5 = r4.f7985y
            r5.f8145h = r1
            r5.f8138a = r2
            androidx.recyclerview.widget.i r6 = r4.f7981u
            int r6 = r6.k()
            if (r6 != 0) goto L75
            androidx.recyclerview.widget.i r6 = r4.f7981u
            int r6 = r6.h()
            if (r6 != 0) goto L75
            r1 = 1
        L75:
            r5.f8146i = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.S2(int, androidx.recyclerview.widget.RecyclerView$y):void");
    }

    private void U1(View view, c cVar, f fVar) {
        if (fVar.f8142e == 1) {
            if (cVar.f8012f) {
                Q1(view);
                return;
            } else {
                cVar.f8011e.a(view);
                return;
            }
        }
        if (cVar.f8012f) {
            D2(view);
        } else {
            cVar.f8011e.u(view);
        }
    }

    private void U2(d dVar, int i5, int i6) {
        int j5 = dVar.j();
        if (i5 == -1) {
            if (dVar.o() + j5 <= i6) {
                this.f7964B.set(dVar.f8017e, false);
            }
        } else if (dVar.k() - j5 >= i6) {
            this.f7964B.set(dVar.f8017e, false);
        }
    }

    private int V1(int i5) {
        if (O() == 0) {
            return this.f7963A ? 1 : -1;
        }
        return (i5 < n2()) != this.f7963A ? -1 : 1;
    }

    private int V2(int i5, int i6, int i7) {
        int mode;
        return (!(i6 == 0 && i7 == 0) && ((mode = View.MeasureSpec.getMode(i5)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i5) - i6) - i7), mode) : i5;
    }

    private boolean X1(d dVar) {
        if (this.f7963A) {
            if (dVar.k() < this.f7981u.i()) {
                ArrayList arrayList = dVar.f8013a;
                return !dVar.n((View) arrayList.get(arrayList.size() - 1)).f8012f;
            }
        } else if (dVar.o() > this.f7981u.m()) {
            return !dVar.n((View) dVar.f8013a.get(0)).f8012f;
        }
        return false;
    }

    private int Y1(RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        return m.a(yVar, this.f7981u, i2(!this.f7976N), h2(!this.f7976N), this, this.f7976N);
    }

    private int Z1(RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        return m.b(yVar, this.f7981u, i2(!this.f7976N), h2(!this.f7976N), this, this.f7976N, this.f7963A);
    }

    private int a2(RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        return m.c(yVar, this.f7981u, i2(!this.f7976N), h2(!this.f7976N), this, this.f7976N);
    }

    private int b2(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 17 ? i5 != 33 ? i5 != 66 ? (i5 == 130 && this.f7983w == 1) ? 1 : Integer.MIN_VALUE : this.f7983w == 0 ? 1 : Integer.MIN_VALUE : this.f7983w == 1 ? -1 : Integer.MIN_VALUE : this.f7983w == 0 ? -1 : Integer.MIN_VALUE : (this.f7983w != 1 && x2()) ? -1 : 1 : (this.f7983w != 1 && x2()) ? 1 : -1;
    }

    private LazySpanLookup.FullSpanItem c2(int i5) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f7991c = new int[this.f7979s];
        for (int i6 = 0; i6 < this.f7979s; i6++) {
            fullSpanItem.f7991c[i6] = i5 - this.f7980t[i6].l(i5);
        }
        return fullSpanItem;
    }

    private LazySpanLookup.FullSpanItem d2(int i5) {
        LazySpanLookup.FullSpanItem fullSpanItem = new LazySpanLookup.FullSpanItem();
        fullSpanItem.f7991c = new int[this.f7979s];
        for (int i6 = 0; i6 < this.f7979s; i6++) {
            fullSpanItem.f7991c[i6] = this.f7980t[i6].p(i5) - i5;
        }
        return fullSpanItem;
    }

    private void e2() {
        this.f7981u = i.b(this, this.f7983w);
        this.f7982v = i.b(this, 1 - this.f7983w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int f2(RecyclerView.u uVar, f fVar, RecyclerView.y yVar) {
        int i5;
        d dVar;
        int s22;
        int e5;
        int m5;
        int e6;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        StaggeredGridLayoutManager staggeredGridLayoutManager2 = this;
        ?? r8 = 0;
        staggeredGridLayoutManager2.f7964B.set(0, staggeredGridLayoutManager2.f7979s, true);
        if (staggeredGridLayoutManager2.f7985y.f8146i) {
            i5 = fVar.f8142e == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        } else {
            i5 = fVar.f8142e == 1 ? fVar.f8144g + fVar.f8139b : fVar.f8143f - fVar.f8139b;
        }
        staggeredGridLayoutManager2.O2(fVar.f8142e, i5);
        int i6 = staggeredGridLayoutManager2.f7963A ? staggeredGridLayoutManager2.f7981u.i() : staggeredGridLayoutManager2.f7981u.m();
        boolean z5 = false;
        StaggeredGridLayoutManager staggeredGridLayoutManager3 = staggeredGridLayoutManager2;
        while (fVar.a(yVar) && (staggeredGridLayoutManager3.f7985y.f8146i || !staggeredGridLayoutManager3.f7964B.isEmpty())) {
            View b5 = fVar.b(uVar);
            c cVar = (c) b5.getLayoutParams();
            int a5 = cVar.a();
            int g5 = staggeredGridLayoutManager3.f7967E.g(a5);
            boolean z6 = g5 == -1;
            if (z6) {
                dVar = cVar.f8012f ? staggeredGridLayoutManager3.f7980t[r8] : staggeredGridLayoutManager3.t2(fVar);
                staggeredGridLayoutManager3.f7967E.n(a5, dVar);
            } else {
                dVar = staggeredGridLayoutManager3.f7980t[g5];
            }
            d dVar2 = dVar;
            cVar.f8011e = dVar2;
            if (fVar.f8142e == 1) {
                staggeredGridLayoutManager3.i(b5);
            } else {
                staggeredGridLayoutManager3.j(b5, r8);
            }
            staggeredGridLayoutManager3.z2(b5, cVar, r8);
            if (fVar.f8142e == 1) {
                e5 = cVar.f8012f ? staggeredGridLayoutManager3.p2(i6) : dVar2.l(i6);
                s22 = staggeredGridLayoutManager3.f7981u.e(b5) + e5;
                if (z6 && cVar.f8012f) {
                    LazySpanLookup.FullSpanItem c22 = staggeredGridLayoutManager3.c2(e5);
                    c22.f7990b = -1;
                    c22.f7989a = a5;
                    staggeredGridLayoutManager3.f7967E.a(c22);
                }
            } else {
                s22 = cVar.f8012f ? staggeredGridLayoutManager3.s2(i6) : dVar2.p(i6);
                e5 = s22 - staggeredGridLayoutManager3.f7981u.e(b5);
                if (z6 && cVar.f8012f) {
                    LazySpanLookup.FullSpanItem d22 = staggeredGridLayoutManager3.d2(s22);
                    d22.f7990b = 1;
                    d22.f7989a = a5;
                    staggeredGridLayoutManager3.f7967E.a(d22);
                }
            }
            if (cVar.f8012f && fVar.f8141d == -1) {
                if (z6) {
                    staggeredGridLayoutManager3.f7975M = true;
                } else {
                    if (!(fVar.f8142e == 1 ? staggeredGridLayoutManager3.S1() : staggeredGridLayoutManager3.T1())) {
                        LazySpanLookup.FullSpanItem f5 = staggeredGridLayoutManager3.f7967E.f(a5);
                        if (f5 != null) {
                            f5.f7992d = true;
                        }
                        staggeredGridLayoutManager3.f7975M = true;
                    }
                }
            }
            staggeredGridLayoutManager3.U1(b5, cVar, fVar);
            if (staggeredGridLayoutManager3.x2() && staggeredGridLayoutManager3.f7983w == 1) {
                e6 = cVar.f8012f ? staggeredGridLayoutManager3.f7982v.i() : staggeredGridLayoutManager3.f7982v.i() - (((staggeredGridLayoutManager3.f7979s - 1) - dVar2.f8017e) * staggeredGridLayoutManager3.f7984x);
                m5 = e6 - staggeredGridLayoutManager3.f7982v.e(b5);
            } else {
                m5 = cVar.f8012f ? staggeredGridLayoutManager3.f7982v.m() : (dVar2.f8017e * staggeredGridLayoutManager3.f7984x) + staggeredGridLayoutManager3.f7982v.m();
                e6 = staggeredGridLayoutManager3.f7982v.e(b5) + m5;
            }
            int i7 = e6;
            int i8 = m5;
            if (staggeredGridLayoutManager3.f7983w == 1) {
                staggeredGridLayoutManager3.D0(b5, i8, e5, i7, s22);
                staggeredGridLayoutManager = this;
            } else {
                staggeredGridLayoutManager3.D0(b5, e5, i8, s22, i7);
                staggeredGridLayoutManager = staggeredGridLayoutManager3;
            }
            if (cVar.f8012f) {
                staggeredGridLayoutManager.O2(staggeredGridLayoutManager.f7985y.f8142e, i5);
            } else {
                staggeredGridLayoutManager.U2(dVar2, staggeredGridLayoutManager.f7985y.f8142e, i5);
            }
            staggeredGridLayoutManager.E2(uVar, staggeredGridLayoutManager.f7985y);
            if (staggeredGridLayoutManager.f7985y.f8145h && b5.hasFocusable()) {
                if (cVar.f8012f) {
                    staggeredGridLayoutManager.f7964B.clear();
                } else {
                    staggeredGridLayoutManager.f7964B.set(dVar2.f8017e, false);
                }
            }
            z5 = true;
            r8 = 0;
            staggeredGridLayoutManager3 = staggeredGridLayoutManager;
        }
        if (!z5) {
            staggeredGridLayoutManager3.E2(uVar, staggeredGridLayoutManager3.f7985y);
        }
        int m6 = staggeredGridLayoutManager3.f7985y.f8142e == -1 ? staggeredGridLayoutManager3.f7981u.m() - staggeredGridLayoutManager3.s2(staggeredGridLayoutManager3.f7981u.m()) : staggeredGridLayoutManager3.p2(staggeredGridLayoutManager3.f7981u.i()) - staggeredGridLayoutManager3.f7981u.i();
        if (m6 > 0) {
            return Math.min(fVar.f8139b, m6);
        }
        return 0;
    }

    private int g2(int i5) {
        int O5 = O();
        for (int i6 = 0; i6 < O5; i6++) {
            int l02 = l0(N(i6));
            if (l02 >= 0 && l02 < i5) {
                return l02;
            }
        }
        return 0;
    }

    private int k2(int i5) {
        for (int O5 = O() - 1; O5 >= 0; O5--) {
            int l02 = l0(N(O5));
            if (l02 >= 0 && l02 < i5) {
                return l02;
            }
        }
        return 0;
    }

    private void l2(RecyclerView.u uVar, RecyclerView.y yVar, boolean z5) {
        int i5;
        int p22 = p2(Integer.MIN_VALUE);
        if (p22 != Integer.MIN_VALUE && (i5 = this.f7981u.i() - p22) > 0) {
            int i6 = i5 - (-J2(-i5, uVar, yVar));
            if (!z5 || i6 <= 0) {
                return;
            }
            this.f7981u.r(i6);
        }
    }

    private void m2(RecyclerView.u uVar, RecyclerView.y yVar, boolean z5) {
        int m5;
        int s22 = s2(Integer.MAX_VALUE);
        if (s22 != Integer.MAX_VALUE && (m5 = s22 - this.f7981u.m()) > 0) {
            int J22 = m5 - J2(m5, uVar, yVar);
            if (!z5 || J22 <= 0) {
                return;
            }
            this.f7981u.r(-J22);
        }
    }

    private int p2(int i5) {
        int l5 = this.f7980t[0].l(i5);
        for (int i6 = 1; i6 < this.f7979s; i6++) {
            int l6 = this.f7980t[i6].l(i5);
            if (l6 > l5) {
                l5 = l6;
            }
        }
        return l5;
    }

    private int q2(int i5) {
        int p5 = this.f7980t[0].p(i5);
        for (int i6 = 1; i6 < this.f7979s; i6++) {
            int p6 = this.f7980t[i6].p(i5);
            if (p6 > p5) {
                p5 = p6;
            }
        }
        return p5;
    }

    private int r2(int i5) {
        int l5 = this.f7980t[0].l(i5);
        for (int i6 = 1; i6 < this.f7979s; i6++) {
            int l6 = this.f7980t[i6].l(i5);
            if (l6 < l5) {
                l5 = l6;
            }
        }
        return l5;
    }

    private int s2(int i5) {
        int p5 = this.f7980t[0].p(i5);
        for (int i6 = 1; i6 < this.f7979s; i6++) {
            int p6 = this.f7980t[i6].p(i5);
            if (p6 < p5) {
                p5 = p6;
            }
        }
        return p5;
    }

    private d t2(f fVar) {
        int i5;
        int i6;
        int i7;
        if (B2(fVar.f8142e)) {
            i6 = this.f7979s - 1;
            i5 = -1;
            i7 = -1;
        } else {
            i5 = this.f7979s;
            i6 = 0;
            i7 = 1;
        }
        d dVar = null;
        if (fVar.f8142e == 1) {
            int m5 = this.f7981u.m();
            int i8 = Integer.MAX_VALUE;
            while (i6 != i5) {
                d dVar2 = this.f7980t[i6];
                int l5 = dVar2.l(m5);
                if (l5 < i8) {
                    dVar = dVar2;
                    i8 = l5;
                }
                i6 += i7;
            }
            return dVar;
        }
        int i9 = this.f7981u.i();
        int i10 = Integer.MIN_VALUE;
        while (i6 != i5) {
            d dVar3 = this.f7980t[i6];
            int p5 = dVar3.p(i9);
            if (p5 > i10) {
                dVar = dVar3;
                i10 = p5;
            }
            i6 += i7;
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void u2(int r7, int r8, int r9) {
        /*
            r6 = this;
            boolean r0 = r6.f7963A
            if (r0 == 0) goto L9
            int r0 = r6.o2()
            goto Ld
        L9:
            int r0 = r6.n2()
        Ld:
            r1 = 8
            if (r9 != r1) goto L1b
            if (r7 >= r8) goto L17
            int r2 = r8 + 1
        L15:
            r3 = r7
            goto L1e
        L17:
            int r2 = r7 + 1
            r3 = r8
            goto L1e
        L1b:
            int r2 = r7 + r8
            goto L15
        L1e:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r4 = r6.f7967E
            r4.h(r3)
            r4 = 1
            if (r9 == r4) goto L3d
            r5 = 2
            if (r9 == r5) goto L37
            if (r9 == r1) goto L2c
            goto L42
        L2c:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f7967E
            r9.k(r7, r4)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r7 = r6.f7967E
            r7.j(r8, r4)
            goto L42
        L37:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f7967E
            r9.k(r7, r8)
            goto L42
        L3d:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup r9 = r6.f7967E
            r9.j(r7, r8)
        L42:
            if (r2 > r0) goto L45
            goto L57
        L45:
            boolean r7 = r6.f7963A
            if (r7 == 0) goto L4e
            int r7 = r6.n2()
            goto L52
        L4e:
            int r7 = r6.o2()
        L52:
            if (r3 > r7) goto L57
            r6.x1()
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.u2(int, int, int):void");
    }

    private void y2(View view, int i5, int i6, boolean z5) {
        o(view, this.f7973K);
        c cVar = (c) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f7973K;
        int V22 = V2(i5, i7 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i8 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f7973K;
        int V23 = V2(i6, i8 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z5 ? L1(view, V22, V23, cVar) : J1(view, V22, V23, cVar)) {
            view.measure(V22, V23);
        }
    }

    private void z2(View view, c cVar, boolean z5) {
        if (cVar.f8012f) {
            if (this.f7983w == 1) {
                y2(view, this.f7972J, RecyclerView.o.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z5);
                return;
            } else {
                y2(view, RecyclerView.o.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f7972J, z5);
                return;
            }
        }
        if (this.f7983w == 1) {
            y2(view, RecyclerView.o.P(this.f7984x, t0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.o.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z5);
        } else {
            y2(view, RecyclerView.o.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.o.P(this.f7984x, c0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z5);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.y yVar) {
        return a2(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        return J2(i5, uVar, yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void B1(int i5) {
        SavedState savedState = this.f7971I;
        if (savedState != null && savedState.f7993a != i5) {
            savedState.i();
        }
        this.f7965C = i5;
        this.f7966D = Integer.MIN_VALUE;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        return J2(i5, uVar, yVar);
    }

    void C2(int i5, RecyclerView.y yVar) {
        int n22;
        int i6;
        if (i5 > 0) {
            n22 = o2();
            i6 = 1;
        } else {
            n22 = n2();
            i6 = -1;
        }
        this.f7985y.f8138a = true;
        S2(n22, yVar);
        K2(i6);
        f fVar = this.f7985y;
        fVar.f8140c = n22 + fVar.f8141d;
        fVar.f8139b = Math.abs(i5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G0(int i5) {
        super.G0(i5);
        for (int i6 = 0; i6 < this.f7979s; i6++) {
            this.f7980t[i6].r(i5);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void G1(Rect rect, int i5, int i6) {
        int s5;
        int s6;
        int i02 = i0() + j0();
        int k02 = k0() + h0();
        if (this.f7983w == 1) {
            s6 = RecyclerView.o.s(i6, rect.height() + k02, f0());
            s5 = RecyclerView.o.s(i5, (this.f7984x * this.f7979s) + i02, g0());
        } else {
            s5 = RecyclerView.o.s(i5, rect.width() + i02, g0());
            s6 = RecyclerView.o.s(i6, (this.f7984x * this.f7979s) + k02, f0());
        }
        F1(s5, s6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void H0(int i5) {
        super.H0(i5);
        for (int i6 = 0; i6 < this.f7979s; i6++) {
            this.f7980t[i6].r(i5);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return this.f7983w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p J(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    int J2(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        if (O() == 0 || i5 == 0) {
            return 0;
        }
        C2(i5, yVar);
        int f22 = f2(uVar, this.f7985y, yVar);
        if (this.f7985y.f8139b >= f22) {
            i5 = i5 < 0 ? -f22 : f22;
        }
        this.f7981u.r(-i5);
        this.f7969G = this.f7963A;
        f fVar = this.f7985y;
        fVar.f8139b = 0;
        E2(uVar, fVar);
        return i5;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public void L2(int i5) {
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        l(null);
        if (i5 == this.f7983w) {
            return;
        }
        this.f7983w = i5;
        i iVar = this.f7981u;
        this.f7981u = this.f7982v;
        this.f7982v = iVar;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(RecyclerView recyclerView, RecyclerView.u uVar) {
        super.M0(recyclerView, uVar);
        s1(this.f7978P);
        for (int i5 = 0; i5 < this.f7979s; i5++) {
            this.f7980t[i5].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M1(RecyclerView recyclerView, RecyclerView.y yVar, int i5) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i5);
        N1(gVar);
    }

    public void M2(boolean z5) {
        l(null);
        SavedState savedState = this.f7971I;
        if (savedState != null && savedState.f8000h != z5) {
            savedState.f8000h = z5;
        }
        this.f7986z = z5;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View N0(View view, int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        View G5;
        View m5;
        if (O() == 0 || (G5 = G(view)) == null) {
            return null;
        }
        I2();
        int b22 = b2(i5);
        if (b22 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) G5.getLayoutParams();
        boolean z5 = cVar.f8012f;
        d dVar = cVar.f8011e;
        int o22 = b22 == 1 ? o2() : n2();
        S2(o22, yVar);
        K2(b22);
        f fVar = this.f7985y;
        fVar.f8140c = fVar.f8141d + o22;
        fVar.f8139b = (int) (this.f7981u.n() * 0.33333334f);
        f fVar2 = this.f7985y;
        fVar2.f8145h = true;
        fVar2.f8138a = false;
        f2(uVar, fVar2, yVar);
        this.f7969G = this.f7963A;
        if (!z5 && (m5 = dVar.m(o22, b22)) != null && m5 != G5) {
            return m5;
        }
        if (B2(b22)) {
            for (int i6 = this.f7979s - 1; i6 >= 0; i6--) {
                View m6 = this.f7980t[i6].m(o22, b22);
                if (m6 != null && m6 != G5) {
                    return m6;
                }
            }
        } else {
            for (int i7 = 0; i7 < this.f7979s; i7++) {
                View m7 = this.f7980t[i7].m(o22, b22);
                if (m7 != null && m7 != G5) {
                    return m7;
                }
            }
        }
        boolean z6 = (this.f7986z ^ true) == (b22 == -1);
        if (!z5) {
            View H5 = H(z6 ? dVar.f() : dVar.g());
            if (H5 != null && H5 != G5) {
                return H5;
            }
        }
        if (B2(b22)) {
            for (int i8 = this.f7979s - 1; i8 >= 0; i8--) {
                if (i8 != dVar.f8017e) {
                    View H6 = H(z6 ? this.f7980t[i8].f() : this.f7980t[i8].g());
                    if (H6 != null && H6 != G5) {
                        return H6;
                    }
                }
            }
        } else {
            for (int i9 = 0; i9 < this.f7979s; i9++) {
                View H7 = H(z6 ? this.f7980t[i9].f() : this.f7980t[i9].g());
                if (H7 != null && H7 != G5) {
                    return H7;
                }
            }
        }
        return null;
    }

    public void N2(int i5) {
        l(null);
        if (i5 != this.f7979s) {
            w2();
            this.f7979s = i5;
            this.f7964B = new BitSet(this.f7979s);
            this.f7980t = new d[this.f7979s];
            for (int i6 = 0; i6 < this.f7979s; i6++) {
                this.f7980t[i6] = new d(i6);
            }
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            View i22 = i2(false);
            View h22 = h2(false);
            if (i22 == null || h22 == null) {
                return;
            }
            int l02 = l0(i22);
            int l03 = l0(h22);
            if (l02 < l03) {
                accessibilityEvent.setFromIndex(l02);
                accessibilityEvent.setToIndex(l03);
            } else {
                accessibilityEvent.setFromIndex(l03);
                accessibilityEvent.setToIndex(l02);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean P1() {
        return this.f7971I == null;
    }

    boolean Q2(RecyclerView.y yVar, b bVar) {
        int i5;
        if (!yVar.e() && (i5 = this.f7965C) != -1) {
            if (i5 >= 0 && i5 < yVar.b()) {
                SavedState savedState = this.f7971I;
                if (savedState == null || savedState.f7993a == -1 || savedState.f7995c < 1) {
                    View H5 = H(this.f7965C);
                    if (H5 != null) {
                        bVar.f8004a = this.f7963A ? o2() : n2();
                        if (this.f7966D != Integer.MIN_VALUE) {
                            if (bVar.f8006c) {
                                bVar.f8005b = (this.f7981u.i() - this.f7966D) - this.f7981u.d(H5);
                            } else {
                                bVar.f8005b = (this.f7981u.m() + this.f7966D) - this.f7981u.g(H5);
                            }
                            return true;
                        }
                        if (this.f7981u.e(H5) > this.f7981u.n()) {
                            bVar.f8005b = bVar.f8006c ? this.f7981u.i() : this.f7981u.m();
                            return true;
                        }
                        int g5 = this.f7981u.g(H5) - this.f7981u.m();
                        if (g5 < 0) {
                            bVar.f8005b = -g5;
                            return true;
                        }
                        int i6 = this.f7981u.i() - this.f7981u.d(H5);
                        if (i6 < 0) {
                            bVar.f8005b = i6;
                            return true;
                        }
                        bVar.f8005b = Integer.MIN_VALUE;
                    } else {
                        int i7 = this.f7965C;
                        bVar.f8004a = i7;
                        int i8 = this.f7966D;
                        if (i8 == Integer.MIN_VALUE) {
                            bVar.f8006c = V1(i7) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i8);
                        }
                        bVar.f8007d = true;
                    }
                } else {
                    bVar.f8005b = Integer.MIN_VALUE;
                    bVar.f8004a = this.f7965C;
                }
                return true;
            }
            this.f7965C = -1;
            this.f7966D = Integer.MIN_VALUE;
        }
        return false;
    }

    void R2(RecyclerView.y yVar, b bVar) {
        if (Q2(yVar, bVar) || P2(yVar, bVar)) {
            return;
        }
        bVar.a();
        bVar.f8004a = 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int S(RecyclerView.u uVar, RecyclerView.y yVar) {
        return this.f7983w == 1 ? this.f7979s : super.S(uVar, yVar);
    }

    boolean S1() {
        int l5 = this.f7980t[0].l(Integer.MIN_VALUE);
        for (int i5 = 1; i5 < this.f7979s; i5++) {
            if (this.f7980t[i5].l(Integer.MIN_VALUE) != l5) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void T0(RecyclerView.u uVar, RecyclerView.y yVar, View view, I i5) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.S0(view, i5);
            return;
        }
        c cVar = (c) layoutParams;
        if (this.f7983w == 0) {
            i5.n0(I.f.a(cVar.e(), cVar.f8012f ? this.f7979s : 1, -1, -1, false, false));
        } else {
            i5.n0(I.f.a(-1, -1, cVar.e(), cVar.f8012f ? this.f7979s : 1, false, false));
        }
    }

    boolean T1() {
        int p5 = this.f7980t[0].p(Integer.MIN_VALUE);
        for (int i5 = 1; i5 < this.f7979s; i5++) {
            if (this.f7980t[i5].p(Integer.MIN_VALUE) != p5) {
                return false;
            }
        }
        return true;
    }

    void T2(int i5) {
        this.f7984x = i5 / this.f7979s;
        this.f7972J = View.MeasureSpec.makeMeasureSpec(i5, this.f7982v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void V0(RecyclerView recyclerView, int i5, int i6) {
        u2(i5, i6, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void W0(RecyclerView recyclerView) {
        this.f7967E.b();
        x1();
    }

    boolean W1() {
        int n22;
        int o22;
        if (O() == 0 || this.f7968F == 0 || !v0()) {
            return false;
        }
        if (this.f7963A) {
            n22 = o2();
            o22 = n2();
        } else {
            n22 = n2();
            o22 = o2();
        }
        if (n22 == 0 && v2() != null) {
            this.f7967E.b();
            y1();
            x1();
            return true;
        }
        if (!this.f7975M) {
            return false;
        }
        int i5 = this.f7963A ? -1 : 1;
        int i6 = o22 + 1;
        LazySpanLookup.FullSpanItem e5 = this.f7967E.e(n22, i6, i5, true);
        if (e5 == null) {
            this.f7975M = false;
            this.f7967E.d(i6);
            return false;
        }
        LazySpanLookup.FullSpanItem e6 = this.f7967E.e(n22, e5.f7989a, i5 * (-1), true);
        if (e6 == null) {
            this.f7967E.d(e5.f7989a);
        } else {
            this.f7967E.d(e6.f7989a + 1);
        }
        y1();
        x1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView recyclerView, int i5, int i6, int i7) {
        u2(i5, i6, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView recyclerView, int i5, int i6) {
        u2(i5, i6, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void a1(RecyclerView recyclerView, int i5, int i6, Object obj) {
        u2(i5, i6, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.u uVar, RecyclerView.y yVar) {
        A2(uVar, yVar, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x.b
    public PointF c(int i5) {
        int V12 = V1(i5);
        PointF pointF = new PointF();
        if (V12 == 0) {
            return null;
        }
        if (this.f7983w == 0) {
            pointF.x = V12;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = V12;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView.y yVar) {
        super.c1(yVar);
        this.f7965C = -1;
        this.f7966D = Integer.MIN_VALUE;
        this.f7971I = null;
        this.f7974L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f7971I = (SavedState) parcelable;
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable h1() {
        int p5;
        int m5;
        int[] iArr;
        if (this.f7971I != null) {
            return new SavedState(this.f7971I);
        }
        SavedState savedState = new SavedState();
        savedState.f8000h = this.f7986z;
        savedState.f8001i = this.f7969G;
        savedState.f8002j = this.f7970H;
        LazySpanLookup lazySpanLookup = this.f7967E;
        if (lazySpanLookup == null || (iArr = lazySpanLookup.f7987a) == null) {
            savedState.f7997e = 0;
        } else {
            savedState.f7998f = iArr;
            savedState.f7997e = iArr.length;
            savedState.f7999g = lazySpanLookup.f7988b;
        }
        if (O() <= 0) {
            savedState.f7993a = -1;
            savedState.f7994b = -1;
            savedState.f7995c = 0;
            return savedState;
        }
        savedState.f7993a = this.f7969G ? o2() : n2();
        savedState.f7994b = j2();
        int i5 = this.f7979s;
        savedState.f7995c = i5;
        savedState.f7996d = new int[i5];
        for (int i6 = 0; i6 < this.f7979s; i6++) {
            if (this.f7969G) {
                p5 = this.f7980t[i6].l(Integer.MIN_VALUE);
                if (p5 != Integer.MIN_VALUE) {
                    m5 = this.f7981u.i();
                    p5 -= m5;
                    savedState.f7996d[i6] = p5;
                } else {
                    savedState.f7996d[i6] = p5;
                }
            } else {
                p5 = this.f7980t[i6].p(Integer.MIN_VALUE);
                if (p5 != Integer.MIN_VALUE) {
                    m5 = this.f7981u.m();
                    p5 -= m5;
                    savedState.f7996d[i6] = p5;
                } else {
                    savedState.f7996d[i6] = p5;
                }
            }
        }
        return savedState;
    }

    View h2(boolean z5) {
        int m5 = this.f7981u.m();
        int i5 = this.f7981u.i();
        View view = null;
        for (int O5 = O() - 1; O5 >= 0; O5--) {
            View N5 = N(O5);
            int g5 = this.f7981u.g(N5);
            int d5 = this.f7981u.d(N5);
            if (d5 > m5 && g5 < i5) {
                if (d5 <= i5 || !z5) {
                    return N5;
                }
                if (view == null) {
                    view = N5;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void i1(int i5) {
        if (i5 == 0) {
            W1();
        }
    }

    View i2(boolean z5) {
        int m5 = this.f7981u.m();
        int i5 = this.f7981u.i();
        int O5 = O();
        View view = null;
        for (int i6 = 0; i6 < O5; i6++) {
            View N5 = N(i6);
            int g5 = this.f7981u.g(N5);
            if (this.f7981u.d(N5) > m5 && g5 < i5) {
                if (g5 >= m5 || !z5) {
                    return N5;
                }
                if (view == null) {
                    view = N5;
                }
            }
        }
        return view;
    }

    int j2() {
        View h22 = this.f7963A ? h2(true) : i2(true);
        if (h22 == null) {
            return -1;
        }
        return l0(h22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void l(String str) {
        if (this.f7971I == null) {
            super.l(str);
        }
    }

    int n2() {
        if (O() == 0) {
            return 0;
        }
        return l0(N(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int o0(RecyclerView.u uVar, RecyclerView.y yVar) {
        return this.f7983w == 0 ? this.f7979s : super.o0(uVar, yVar);
    }

    int o2() {
        int O5 = O();
        if (O5 == 0) {
            return 0;
        }
        return l0(N(O5 - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean p() {
        return this.f7983w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean q() {
        return this.f7983w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean r(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void t(int i5, int i6, RecyclerView.y yVar, RecyclerView.o.c cVar) {
        int l5;
        int i7;
        if (this.f7983w != 0) {
            i5 = i6;
        }
        if (O() == 0 || i5 == 0) {
            return;
        }
        C2(i5, yVar);
        int[] iArr = this.f7977O;
        if (iArr == null || iArr.length < this.f7979s) {
            this.f7977O = new int[this.f7979s];
        }
        int i8 = 0;
        for (int i9 = 0; i9 < this.f7979s; i9++) {
            f fVar = this.f7985y;
            if (fVar.f8141d == -1) {
                l5 = fVar.f8143f;
                i7 = this.f7980t[i9].p(l5);
            } else {
                l5 = this.f7980t[i9].l(fVar.f8144g);
                i7 = this.f7985y.f8144g;
            }
            int i10 = l5 - i7;
            if (i10 >= 0) {
                this.f7977O[i8] = i10;
                i8++;
            }
        }
        Arrays.sort(this.f7977O, 0, i8);
        for (int i11 = 0; i11 < i8 && this.f7985y.a(yVar); i11++) {
            cVar.a(this.f7985y.f8140c, this.f7977O[i11]);
            f fVar2 = this.f7985y;
            fVar2.f8140c += fVar2.f8141d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.y yVar) {
        return Y1(yVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    android.view.View v2() {
        /*
            r12 = this;
            int r0 = r12.O()
            int r1 = r0 + (-1)
            java.util.BitSet r2 = new java.util.BitSet
            int r3 = r12.f7979s
            r2.<init>(r3)
            int r3 = r12.f7979s
            r4 = 0
            r5 = 1
            r2.set(r4, r3, r5)
            int r3 = r12.f7983w
            r6 = -1
            if (r3 != r5) goto L21
            boolean r3 = r12.x2()
            if (r3 == 0) goto L21
            r3 = 1
            goto L22
        L21:
            r3 = -1
        L22:
            boolean r7 = r12.f7963A
            if (r7 == 0) goto L28
            r0 = -1
            goto L29
        L28:
            r1 = 0
        L29:
            if (r1 >= r0) goto L2c
            r6 = 1
        L2c:
            if (r1 == r0) goto La4
            android.view.View r7 = r12.N(r1)
            android.view.ViewGroup$LayoutParams r8 = r7.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f8011e
            int r9 = r9.f8017e
            boolean r9 = r2.get(r9)
            if (r9 == 0) goto L52
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f8011e
            boolean r9 = r12.X1(r9)
            if (r9 == 0) goto L4b
            goto La1
        L4b:
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r8.f8011e
            int r9 = r9.f8017e
            r2.clear(r9)
        L52:
            boolean r9 = r8.f8012f
            if (r9 == 0) goto L57
            goto La2
        L57:
            int r9 = r1 + r6
            if (r9 == r0) goto La2
            android.view.View r9 = r12.N(r9)
            boolean r10 = r12.f7963A
            if (r10 == 0) goto L75
            androidx.recyclerview.widget.i r10 = r12.f7981u
            int r10 = r10.d(r7)
            androidx.recyclerview.widget.i r11 = r12.f7981u
            int r11 = r11.d(r9)
            if (r10 >= r11) goto L72
            goto La1
        L72:
            if (r10 != r11) goto La2
            goto L86
        L75:
            androidx.recyclerview.widget.i r10 = r12.f7981u
            int r10 = r10.g(r7)
            androidx.recyclerview.widget.i r11 = r12.f7981u
            int r11 = r11.g(r9)
            if (r10 <= r11) goto L84
            goto La1
        L84:
            if (r10 != r11) goto La2
        L86:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r9 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r9
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r8 = r8.f8011e
            int r8 = r8.f8017e
            androidx.recyclerview.widget.StaggeredGridLayoutManager$d r9 = r9.f8011e
            int r9 = r9.f8017e
            int r8 = r8 - r9
            if (r8 >= 0) goto L99
            r8 = 1
            goto L9a
        L99:
            r8 = 0
        L9a:
            if (r3 >= 0) goto L9e
            r9 = 1
            goto L9f
        L9e:
            r9 = 0
        L9f:
            if (r8 == r9) goto La2
        La1:
            return r7
        La2:
            int r1 = r1 + r6
            goto L2c
        La4:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.v2():android.view.View");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.y yVar) {
        return Z1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w0() {
        return this.f7968F != 0;
    }

    public void w2() {
        this.f7967E.b();
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.y yVar) {
        return a2(yVar);
    }

    boolean x2() {
        return d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y(RecyclerView.y yVar) {
        return Y1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.y yVar) {
        return Z1(yVar);
    }

    static class LazySpanLookup {

        /* renamed from: a, reason: collision with root package name */
        int[] f7987a;

        /* renamed from: b, reason: collision with root package name */
        List f7988b;

        LazySpanLookup() {
        }

        private int i(int i5) {
            if (this.f7988b == null) {
                return -1;
            }
            FullSpanItem f5 = f(i5);
            if (f5 != null) {
                this.f7988b.remove(f5);
            }
            int size = this.f7988b.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size) {
                    i6 = -1;
                    break;
                }
                if (((FullSpanItem) this.f7988b.get(i6)).f7989a >= i5) {
                    break;
                }
                i6++;
            }
            if (i6 == -1) {
                return -1;
            }
            FullSpanItem fullSpanItem = (FullSpanItem) this.f7988b.get(i6);
            this.f7988b.remove(i6);
            return fullSpanItem.f7989a;
        }

        private void l(int i5, int i6) {
            List list = this.f7988b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7988b.get(size);
                int i7 = fullSpanItem.f7989a;
                if (i7 >= i5) {
                    fullSpanItem.f7989a = i7 + i6;
                }
            }
        }

        private void m(int i5, int i6) {
            List list = this.f7988b;
            if (list == null) {
                return;
            }
            int i7 = i5 + i6;
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7988b.get(size);
                int i8 = fullSpanItem.f7989a;
                if (i8 >= i5) {
                    if (i8 < i7) {
                        this.f7988b.remove(size);
                    } else {
                        fullSpanItem.f7989a = i8 - i6;
                    }
                }
            }
        }

        public void a(FullSpanItem fullSpanItem) {
            if (this.f7988b == null) {
                this.f7988b = new ArrayList();
            }
            int size = this.f7988b.size();
            for (int i5 = 0; i5 < size; i5++) {
                FullSpanItem fullSpanItem2 = (FullSpanItem) this.f7988b.get(i5);
                if (fullSpanItem2.f7989a == fullSpanItem.f7989a) {
                    this.f7988b.remove(i5);
                }
                if (fullSpanItem2.f7989a >= fullSpanItem.f7989a) {
                    this.f7988b.add(i5, fullSpanItem);
                    return;
                }
            }
            this.f7988b.add(fullSpanItem);
        }

        void b() {
            int[] iArr = this.f7987a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f7988b = null;
        }

        void c(int i5) {
            int[] iArr = this.f7987a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i5, 10) + 1];
                this.f7987a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i5 >= iArr.length) {
                int[] iArr3 = new int[o(i5)];
                this.f7987a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f7987a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i5) {
            List list = this.f7988b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((FullSpanItem) this.f7988b.get(size)).f7989a >= i5) {
                        this.f7988b.remove(size);
                    }
                }
            }
            return h(i5);
        }

        public FullSpanItem e(int i5, int i6, int i7, boolean z5) {
            List list = this.f7988b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7988b.get(i8);
                int i9 = fullSpanItem.f7989a;
                if (i9 >= i6) {
                    return null;
                }
                if (i9 >= i5 && (i7 == 0 || fullSpanItem.f7990b == i7 || (z5 && fullSpanItem.f7992d))) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        public FullSpanItem f(int i5) {
            List list = this.f7988b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                FullSpanItem fullSpanItem = (FullSpanItem) this.f7988b.get(size);
                if (fullSpanItem.f7989a == i5) {
                    return fullSpanItem;
                }
            }
            return null;
        }

        int g(int i5) {
            int[] iArr = this.f7987a;
            if (iArr == null || i5 >= iArr.length) {
                return -1;
            }
            return iArr[i5];
        }

        int h(int i5) {
            int[] iArr = this.f7987a;
            if (iArr == null || i5 >= iArr.length) {
                return -1;
            }
            int i6 = i(i5);
            if (i6 == -1) {
                int[] iArr2 = this.f7987a;
                Arrays.fill(iArr2, i5, iArr2.length, -1);
                return this.f7987a.length;
            }
            int i7 = i6 + 1;
            Arrays.fill(this.f7987a, i5, i7, -1);
            return i7;
        }

        void j(int i5, int i6) {
            int[] iArr = this.f7987a;
            if (iArr == null || i5 >= iArr.length) {
                return;
            }
            int i7 = i5 + i6;
            c(i7);
            int[] iArr2 = this.f7987a;
            System.arraycopy(iArr2, i5, iArr2, i7, (iArr2.length - i5) - i6);
            Arrays.fill(this.f7987a, i5, i7, -1);
            l(i5, i6);
        }

        void k(int i5, int i6) {
            int[] iArr = this.f7987a;
            if (iArr == null || i5 >= iArr.length) {
                return;
            }
            int i7 = i5 + i6;
            c(i7);
            int[] iArr2 = this.f7987a;
            System.arraycopy(iArr2, i7, iArr2, i5, (iArr2.length - i5) - i6);
            int[] iArr3 = this.f7987a;
            Arrays.fill(iArr3, iArr3.length - i6, iArr3.length, -1);
            m(i5, i6);
        }

        void n(int i5, d dVar) {
            c(i5);
            this.f7987a[i5] = dVar.f8017e;
        }

        int o(int i5) {
            int length = this.f7987a.length;
            while (length <= i5) {
                length *= 2;
            }
            return length;
        }

        @SuppressLint({"BanParcelableUsage"})
        static class FullSpanItem implements Parcelable {
            public static final Parcelable.Creator<FullSpanItem> CREATOR = new a();

            /* renamed from: a, reason: collision with root package name */
            int f7989a;

            /* renamed from: b, reason: collision with root package name */
            int f7990b;

            /* renamed from: c, reason: collision with root package name */
            int[] f7991c;

            /* renamed from: d, reason: collision with root package name */
            boolean f7992d;

            static class a implements Parcelable.Creator {
                a() {
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public FullSpanItem createFromParcel(Parcel parcel) {
                    return new FullSpanItem(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public FullSpanItem[] newArray(int i5) {
                    return new FullSpanItem[i5];
                }
            }

            FullSpanItem(Parcel parcel) {
                this.f7989a = parcel.readInt();
                this.f7990b = parcel.readInt();
                this.f7992d = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f7991c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            int i(int i5) {
                int[] iArr = this.f7991c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i5];
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f7989a + ", mGapDir=" + this.f7990b + ", mHasUnwantedGapAfter=" + this.f7992d + ", mGapPerSpan=" + Arrays.toString(this.f7991c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i5) {
                parcel.writeInt(this.f7989a);
                parcel.writeInt(this.f7990b);
                parcel.writeInt(this.f7992d ? 1 : 0);
                int[] iArr = this.f7991c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f7991c);
                }
            }

            FullSpanItem() {
            }
        }
    }
}
