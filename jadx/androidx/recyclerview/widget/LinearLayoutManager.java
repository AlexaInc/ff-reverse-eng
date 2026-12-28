package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.appff.haptic.base.Utils;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.x.b {

    /* renamed from: A, reason: collision with root package name */
    int f7722A;

    /* renamed from: B, reason: collision with root package name */
    int f7723B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f7724C;

    /* renamed from: D, reason: collision with root package name */
    SavedState f7725D;

    /* renamed from: E, reason: collision with root package name */
    final a f7726E;

    /* renamed from: F, reason: collision with root package name */
    private final b f7727F;

    /* renamed from: G, reason: collision with root package name */
    private int f7728G;

    /* renamed from: H, reason: collision with root package name */
    private int[] f7729H;

    /* renamed from: s, reason: collision with root package name */
    int f7730s;

    /* renamed from: t, reason: collision with root package name */
    private c f7731t;

    /* renamed from: u, reason: collision with root package name */
    i f7732u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f7733v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f7734w;

    /* renamed from: x, reason: collision with root package name */
    boolean f7735x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f7736y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f7737z;

    @SuppressLint({"BanParcelableUsage"})
    public static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        int f7738a;

        /* renamed from: b, reason: collision with root package name */
        int f7739b;

        /* renamed from: c, reason: collision with root package name */
        boolean f7740c;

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

        boolean i() {
            return this.f7738a >= 0;
        }

        void l() {
            this.f7738a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i5) {
            parcel.writeInt(this.f7738a);
            parcel.writeInt(this.f7739b);
            parcel.writeInt(this.f7740c ? 1 : 0);
        }

        SavedState(Parcel parcel) {
            this.f7738a = parcel.readInt();
            this.f7739b = parcel.readInt();
            this.f7740c = parcel.readInt() == 1;
        }

        public SavedState(SavedState savedState) {
            this.f7738a = savedState.f7738a;
            this.f7739b = savedState.f7739b;
            this.f7740c = savedState.f7740c;
        }
    }

    static class a {

        /* renamed from: a, reason: collision with root package name */
        i f7741a;

        /* renamed from: b, reason: collision with root package name */
        int f7742b;

        /* renamed from: c, reason: collision with root package name */
        int f7743c;

        /* renamed from: d, reason: collision with root package name */
        boolean f7744d;

        /* renamed from: e, reason: collision with root package name */
        boolean f7745e;

        a() {
            e();
        }

        void a() {
            this.f7743c = this.f7744d ? this.f7741a.i() : this.f7741a.m();
        }

        public void b(View view, int i5) {
            if (this.f7744d) {
                this.f7743c = this.f7741a.d(view) + this.f7741a.o();
            } else {
                this.f7743c = this.f7741a.g(view);
            }
            this.f7742b = i5;
        }

        public void c(View view, int i5) {
            int o5 = this.f7741a.o();
            if (o5 >= 0) {
                b(view, i5);
                return;
            }
            this.f7742b = i5;
            if (this.f7744d) {
                int i6 = (this.f7741a.i() - o5) - this.f7741a.d(view);
                this.f7743c = this.f7741a.i() - i6;
                if (i6 > 0) {
                    int e5 = this.f7743c - this.f7741a.e(view);
                    int m5 = this.f7741a.m();
                    int min = e5 - (m5 + Math.min(this.f7741a.g(view) - m5, 0));
                    if (min < 0) {
                        this.f7743c += Math.min(i6, -min);
                        return;
                    }
                    return;
                }
                return;
            }
            int g5 = this.f7741a.g(view);
            int m6 = g5 - this.f7741a.m();
            this.f7743c = g5;
            if (m6 > 0) {
                int i7 = (this.f7741a.i() - Math.min(0, (this.f7741a.i() - o5) - this.f7741a.d(view))) - (g5 + this.f7741a.e(view));
                if (i7 < 0) {
                    this.f7743c -= Math.min(m6, -i7);
                }
            }
        }

        boolean d(View view, RecyclerView.y yVar) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return !pVar.c() && pVar.a() >= 0 && pVar.a() < yVar.b();
        }

        void e() {
            this.f7742b = -1;
            this.f7743c = Integer.MIN_VALUE;
            this.f7744d = false;
            this.f7745e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f7742b + ", mCoordinate=" + this.f7743c + ", mLayoutFromEnd=" + this.f7744d + ", mValid=" + this.f7745e + '}';
        }
    }

    protected static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f7746a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f7747b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f7748c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f7749d;

        protected b() {
        }

        void a() {
            this.f7746a = 0;
            this.f7747b = false;
            this.f7748c = false;
            this.f7749d = false;
        }
    }

    static class c {

        /* renamed from: b, reason: collision with root package name */
        int f7751b;

        /* renamed from: c, reason: collision with root package name */
        int f7752c;

        /* renamed from: d, reason: collision with root package name */
        int f7753d;

        /* renamed from: e, reason: collision with root package name */
        int f7754e;

        /* renamed from: f, reason: collision with root package name */
        int f7755f;

        /* renamed from: g, reason: collision with root package name */
        int f7756g;

        /* renamed from: k, reason: collision with root package name */
        int f7760k;

        /* renamed from: m, reason: collision with root package name */
        boolean f7762m;

        /* renamed from: a, reason: collision with root package name */
        boolean f7750a = true;

        /* renamed from: h, reason: collision with root package name */
        int f7757h = 0;

        /* renamed from: i, reason: collision with root package name */
        int f7758i = 0;

        /* renamed from: j, reason: collision with root package name */
        boolean f7759j = false;

        /* renamed from: l, reason: collision with root package name */
        List f7761l = null;

        c() {
        }

        private View e() {
            int size = this.f7761l.size();
            for (int i5 = 0; i5 < size; i5++) {
                View view = ((RecyclerView.B) this.f7761l.get(i5)).f7851a;
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                if (!pVar.c() && this.f7753d == pVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View f5 = f(view);
            if (f5 == null) {
                this.f7753d = -1;
            } else {
                this.f7753d = ((RecyclerView.p) f5.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.y yVar) {
            int i5 = this.f7753d;
            return i5 >= 0 && i5 < yVar.b();
        }

        View d(RecyclerView.u uVar) {
            if (this.f7761l != null) {
                return e();
            }
            View o5 = uVar.o(this.f7753d);
            this.f7753d += this.f7754e;
            return o5;
        }

        public View f(View view) {
            int a5;
            int size = this.f7761l.size();
            View view2 = null;
            int i5 = Integer.MAX_VALUE;
            for (int i6 = 0; i6 < size; i6++) {
                View view3 = ((RecyclerView.B) this.f7761l.get(i6)).f7851a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (a5 = (pVar.a() - this.f7753d) * this.f7754e) >= 0 && a5 < i5) {
                    if (a5 == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i5 = a5;
                }
            }
            return view2;
        }
    }

    public LinearLayoutManager(Context context, int i5, boolean z5) {
        this.f7730s = 1;
        this.f7734w = false;
        this.f7735x = false;
        this.f7736y = false;
        this.f7737z = true;
        this.f7722A = -1;
        this.f7723B = Integer.MIN_VALUE;
        this.f7725D = null;
        this.f7726E = new a();
        this.f7727F = new b();
        this.f7728G = 2;
        this.f7729H = new int[2];
        G2(i5);
        H2(z5);
    }

    private void A2(RecyclerView.u uVar, int i5, int i6) {
        if (i5 == i6) {
            return;
        }
        if (i6 <= i5) {
            while (i5 > i6) {
                r1(i5, uVar);
                i5--;
            }
        } else {
            for (int i7 = i6 - 1; i7 >= i5; i7--) {
                r1(i7, uVar);
            }
        }
    }

    private void B2(RecyclerView.u uVar, int i5, int i6) {
        int O5 = O();
        if (i5 < 0) {
            return;
        }
        int h5 = (this.f7732u.h() - i5) + i6;
        if (this.f7735x) {
            for (int i7 = 0; i7 < O5; i7++) {
                View N5 = N(i7);
                if (this.f7732u.g(N5) < h5 || this.f7732u.q(N5) < h5) {
                    A2(uVar, 0, i7);
                    return;
                }
            }
            return;
        }
        int i8 = O5 - 1;
        for (int i9 = i8; i9 >= 0; i9--) {
            View N6 = N(i9);
            if (this.f7732u.g(N6) < h5 || this.f7732u.q(N6) < h5) {
                A2(uVar, i8, i9);
                return;
            }
        }
    }

    private void C2(RecyclerView.u uVar, int i5, int i6) {
        if (i5 < 0) {
            return;
        }
        int i7 = i5 - i6;
        int O5 = O();
        if (!this.f7735x) {
            for (int i8 = 0; i8 < O5; i8++) {
                View N5 = N(i8);
                if (this.f7732u.d(N5) > i7 || this.f7732u.p(N5) > i7) {
                    A2(uVar, 0, i8);
                    return;
                }
            }
            return;
        }
        int i9 = O5 - 1;
        for (int i10 = i9; i10 >= 0; i10--) {
            View N6 = N(i10);
            if (this.f7732u.d(N6) > i7 || this.f7732u.p(N6) > i7) {
                A2(uVar, i9, i10);
                return;
            }
        }
    }

    private void E2() {
        if (this.f7730s == 1 || !u2()) {
            this.f7735x = this.f7734w;
        } else {
            this.f7735x = !this.f7734w;
        }
    }

    private boolean J2(RecyclerView.u uVar, RecyclerView.y yVar, a aVar) {
        if (O() == 0) {
            return false;
        }
        View a02 = a0();
        if (a02 != null && aVar.d(a02, yVar)) {
            aVar.c(a02, l0(a02));
            return true;
        }
        if (this.f7733v != this.f7736y) {
            return false;
        }
        View m22 = aVar.f7744d ? m2(uVar, yVar) : n2(uVar, yVar);
        if (m22 == null) {
            return false;
        }
        aVar.b(m22, l0(m22));
        if (!yVar.e() && P1() && (this.f7732u.g(m22) >= this.f7732u.i() || this.f7732u.d(m22) < this.f7732u.m())) {
            aVar.f7743c = aVar.f7744d ? this.f7732u.i() : this.f7732u.m();
        }
        return true;
    }

    private boolean K2(RecyclerView.y yVar, a aVar) {
        int i5;
        if (!yVar.e() && (i5 = this.f7722A) != -1) {
            if (i5 >= 0 && i5 < yVar.b()) {
                aVar.f7742b = this.f7722A;
                SavedState savedState = this.f7725D;
                if (savedState != null && savedState.i()) {
                    boolean z5 = this.f7725D.f7740c;
                    aVar.f7744d = z5;
                    if (z5) {
                        aVar.f7743c = this.f7732u.i() - this.f7725D.f7739b;
                    } else {
                        aVar.f7743c = this.f7732u.m() + this.f7725D.f7739b;
                    }
                    return true;
                }
                if (this.f7723B != Integer.MIN_VALUE) {
                    boolean z6 = this.f7735x;
                    aVar.f7744d = z6;
                    if (z6) {
                        aVar.f7743c = this.f7732u.i() - this.f7723B;
                    } else {
                        aVar.f7743c = this.f7732u.m() + this.f7723B;
                    }
                    return true;
                }
                View H5 = H(this.f7722A);
                if (H5 == null) {
                    if (O() > 0) {
                        aVar.f7744d = (this.f7722A < l0(N(0))) == this.f7735x;
                    }
                    aVar.a();
                } else {
                    if (this.f7732u.e(H5) > this.f7732u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f7732u.g(H5) - this.f7732u.m() < 0) {
                        aVar.f7743c = this.f7732u.m();
                        aVar.f7744d = false;
                        return true;
                    }
                    if (this.f7732u.i() - this.f7732u.d(H5) < 0) {
                        aVar.f7743c = this.f7732u.i();
                        aVar.f7744d = true;
                        return true;
                    }
                    aVar.f7743c = aVar.f7744d ? this.f7732u.d(H5) + this.f7732u.o() : this.f7732u.g(H5);
                }
                return true;
            }
            this.f7722A = -1;
            this.f7723B = Integer.MIN_VALUE;
        }
        return false;
    }

    private void L2(RecyclerView.u uVar, RecyclerView.y yVar, a aVar) {
        if (K2(yVar, aVar) || J2(uVar, yVar, aVar)) {
            return;
        }
        aVar.a();
        aVar.f7742b = this.f7736y ? yVar.b() - 1 : 0;
    }

    private void M2(int i5, int i6, boolean z5, RecyclerView.y yVar) {
        int m5;
        this.f7731t.f7762m = D2();
        this.f7731t.f7755f = i5;
        int[] iArr = this.f7729H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(yVar, iArr);
        int max = Math.max(0, this.f7729H[0]);
        int max2 = Math.max(0, this.f7729H[1]);
        boolean z6 = i5 == 1;
        c cVar = this.f7731t;
        int i7 = z6 ? max2 : max;
        cVar.f7757h = i7;
        if (!z6) {
            max = max2;
        }
        cVar.f7758i = max;
        if (z6) {
            cVar.f7757h = i7 + this.f7732u.j();
            View q22 = q2();
            c cVar2 = this.f7731t;
            cVar2.f7754e = this.f7735x ? -1 : 1;
            int l02 = l0(q22);
            c cVar3 = this.f7731t;
            cVar2.f7753d = l02 + cVar3.f7754e;
            cVar3.f7751b = this.f7732u.d(q22);
            m5 = this.f7732u.d(q22) - this.f7732u.i();
        } else {
            View r22 = r2();
            this.f7731t.f7757h += this.f7732u.m();
            c cVar4 = this.f7731t;
            cVar4.f7754e = this.f7735x ? 1 : -1;
            int l03 = l0(r22);
            c cVar5 = this.f7731t;
            cVar4.f7753d = l03 + cVar5.f7754e;
            cVar5.f7751b = this.f7732u.g(r22);
            m5 = (-this.f7732u.g(r22)) + this.f7732u.m();
        }
        c cVar6 = this.f7731t;
        cVar6.f7752c = i6;
        if (z5) {
            cVar6.f7752c = i6 - m5;
        }
        cVar6.f7756g = m5;
    }

    private void N2(int i5, int i6) {
        this.f7731t.f7752c = this.f7732u.i() - i6;
        c cVar = this.f7731t;
        cVar.f7754e = this.f7735x ? -1 : 1;
        cVar.f7753d = i5;
        cVar.f7755f = 1;
        cVar.f7751b = i6;
        cVar.f7756g = Integer.MIN_VALUE;
    }

    private void O2(a aVar) {
        N2(aVar.f7742b, aVar.f7743c);
    }

    private void P2(int i5, int i6) {
        this.f7731t.f7752c = i6 - this.f7732u.m();
        c cVar = this.f7731t;
        cVar.f7753d = i5;
        cVar.f7754e = this.f7735x ? 1 : -1;
        cVar.f7755f = -1;
        cVar.f7751b = i6;
        cVar.f7756g = Integer.MIN_VALUE;
    }

    private void Q2(a aVar) {
        P2(aVar.f7742b, aVar.f7743c);
    }

    private int S1(RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return m.a(yVar, this.f7732u, c2(!this.f7737z, true), b2(!this.f7737z, true), this, this.f7737z);
    }

    private int T1(RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return m.b(yVar, this.f7732u, c2(!this.f7737z, true), b2(!this.f7737z, true), this, this.f7737z, this.f7735x);
    }

    private int U1(RecyclerView.y yVar) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return m.c(yVar, this.f7732u, c2(!this.f7737z, true), b2(!this.f7737z, true), this, this.f7737z);
    }

    private View Z1() {
        return h2(0, O());
    }

    private View a2(RecyclerView.u uVar, RecyclerView.y yVar) {
        return l2(uVar, yVar, 0, O(), yVar.b());
    }

    private View e2() {
        return h2(O() - 1, -1);
    }

    private View f2(RecyclerView.u uVar, RecyclerView.y yVar) {
        return l2(uVar, yVar, O() - 1, -1, yVar.b());
    }

    private View j2() {
        return this.f7735x ? Z1() : e2();
    }

    private View k2() {
        return this.f7735x ? e2() : Z1();
    }

    private View m2(RecyclerView.u uVar, RecyclerView.y yVar) {
        return this.f7735x ? a2(uVar, yVar) : f2(uVar, yVar);
    }

    private View n2(RecyclerView.u uVar, RecyclerView.y yVar) {
        return this.f7735x ? f2(uVar, yVar) : a2(uVar, yVar);
    }

    private int o2(int i5, RecyclerView.u uVar, RecyclerView.y yVar, boolean z5) {
        int i6;
        int i7 = this.f7732u.i() - i5;
        if (i7 <= 0) {
            return 0;
        }
        int i8 = -F2(-i7, uVar, yVar);
        int i9 = i5 + i8;
        if (!z5 || (i6 = this.f7732u.i() - i9) <= 0) {
            return i8;
        }
        this.f7732u.r(i6);
        return i6 + i8;
    }

    private int p2(int i5, RecyclerView.u uVar, RecyclerView.y yVar, boolean z5) {
        int m5;
        int m6 = i5 - this.f7732u.m();
        if (m6 <= 0) {
            return 0;
        }
        int i6 = -F2(m6, uVar, yVar);
        int i7 = i5 + i6;
        if (!z5 || (m5 = i7 - this.f7732u.m()) <= 0) {
            return i6;
        }
        this.f7732u.r(-m5);
        return i6 - m5;
    }

    private View q2() {
        return N(this.f7735x ? 0 : O() - 1);
    }

    private View r2() {
        return N(this.f7735x ? O() - 1 : 0);
    }

    private void x2(RecyclerView.u uVar, RecyclerView.y yVar, int i5, int i6) {
        if (!yVar.g() || O() == 0 || yVar.e() || !P1()) {
            return;
        }
        List k5 = uVar.k();
        int size = k5.size();
        int l02 = l0(N(0));
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            RecyclerView.B b5 = (RecyclerView.B) k5.get(i9);
            if (!b5.v()) {
                if ((b5.m() < l02) != this.f7735x) {
                    i7 += this.f7732u.e(b5.f7851a);
                } else {
                    i8 += this.f7732u.e(b5.f7851a);
                }
            }
        }
        this.f7731t.f7761l = k5;
        if (i7 > 0) {
            P2(l0(r2()), i5);
            c cVar = this.f7731t;
            cVar.f7757h = i7;
            cVar.f7752c = 0;
            cVar.a();
            Y1(uVar, this.f7731t, yVar, false);
        }
        if (i8 > 0) {
            N2(l0(q2()), i6);
            c cVar2 = this.f7731t;
            cVar2.f7757h = i8;
            cVar2.f7752c = 0;
            cVar2.a();
            Y1(uVar, this.f7731t, yVar, false);
        }
        this.f7731t.f7761l = null;
    }

    private void z2(RecyclerView.u uVar, c cVar) {
        if (!cVar.f7750a || cVar.f7762m) {
            return;
        }
        int i5 = cVar.f7756g;
        int i6 = cVar.f7758i;
        if (cVar.f7755f == -1) {
            B2(uVar, i5, i6);
        } else {
            C2(uVar, i5, i6);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A(RecyclerView.y yVar) {
        return U1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int A1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        if (this.f7730s == 1) {
            return 0;
        }
        return F2(i5, uVar, yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void B1(int i5) {
        this.f7722A = i5;
        this.f7723B = Integer.MIN_VALUE;
        SavedState savedState = this.f7725D;
        if (savedState != null) {
            savedState.l();
        }
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int C1(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        if (this.f7730s == 0) {
            return 0;
        }
        return F2(i5, uVar, yVar);
    }

    boolean D2() {
        return this.f7732u.k() == 0 && this.f7732u.h() == 0;
    }

    int F2(int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        if (O() == 0 || i5 == 0) {
            return 0;
        }
        X1();
        this.f7731t.f7750a = true;
        int i6 = i5 > 0 ? 1 : -1;
        int abs = Math.abs(i5);
        M2(i6, abs, true, yVar);
        c cVar = this.f7731t;
        int Y12 = cVar.f7756g + Y1(uVar, cVar, yVar, false);
        if (Y12 < 0) {
            return 0;
        }
        if (abs > Y12) {
            i5 = i6 * Y12;
        }
        this.f7732u.r(-i5);
        this.f7731t.f7760k = i5;
        return i5;
    }

    public void G2(int i5) {
        if (i5 != 0 && i5 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i5);
        }
        l(null);
        if (i5 != this.f7730s || this.f7732u == null) {
            i b5 = i.b(this, i5);
            this.f7732u = b5;
            this.f7726E.f7741a = b5;
            this.f7730s = i5;
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View H(int i5) {
        int O5 = O();
        if (O5 == 0) {
            return null;
        }
        int l02 = i5 - l0(N(0));
        if (l02 >= 0 && l02 < O5) {
            View N5 = N(l02);
            if (l0(N5) == i5) {
                return N5;
            }
        }
        return super.H(i5);
    }

    public void H2(boolean z5) {
        l(null);
        if (z5 == this.f7734w) {
            return;
        }
        this.f7734w = z5;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p I() {
        return new RecyclerView.p(-2, -2);
    }

    public void I2(boolean z5) {
        l(null);
        if (this.f7736y == z5) {
            return;
        }
        this.f7736y = z5;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    boolean K1() {
        return (c0() == 1073741824 || t0() == 1073741824 || !u0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M0(RecyclerView recyclerView, RecyclerView.u uVar) {
        super.M0(recyclerView, uVar);
        if (this.f7724C) {
            o1(uVar);
            uVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void M1(RecyclerView recyclerView, RecyclerView.y yVar, int i5) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i5);
        N1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View N0(View view, int i5, RecyclerView.u uVar, RecyclerView.y yVar) {
        int V12;
        E2();
        if (O() == 0 || (V12 = V1(i5)) == Integer.MIN_VALUE) {
            return null;
        }
        X1();
        M2(V12, (int) (this.f7732u.n() * 0.33333334f), false, yVar);
        c cVar = this.f7731t;
        cVar.f7756g = Integer.MIN_VALUE;
        cVar.f7750a = false;
        Y1(uVar, cVar, yVar, true);
        View k22 = V12 == -1 ? k2() : j2();
        View r22 = V12 == -1 ? r2() : q2();
        if (!r22.hasFocusable()) {
            return k22;
        }
        if (k22 == null) {
            return null;
        }
        return r22;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(d2());
            accessibilityEvent.setToIndex(g2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean P1() {
        return this.f7725D == null && this.f7733v == this.f7736y;
    }

    protected void Q1(RecyclerView.y yVar, int[] iArr) {
        int i5;
        int s22 = s2(yVar);
        if (this.f7731t.f7755f == -1) {
            i5 = 0;
        } else {
            i5 = s22;
            s22 = 0;
        }
        iArr[0] = s22;
        iArr[1] = i5;
    }

    void R1(RecyclerView.y yVar, c cVar, RecyclerView.o.c cVar2) {
        int i5 = cVar.f7753d;
        if (i5 < 0 || i5 >= yVar.b()) {
            return;
        }
        cVar2.a(i5, Math.max(0, cVar.f7756g));
    }

    int V1(int i5) {
        return i5 != 1 ? i5 != 2 ? i5 != 17 ? i5 != 33 ? i5 != 66 ? (i5 == 130 && this.f7730s == 1) ? 1 : Integer.MIN_VALUE : this.f7730s == 0 ? 1 : Integer.MIN_VALUE : this.f7730s == 1 ? -1 : Integer.MIN_VALUE : this.f7730s == 0 ? -1 : Integer.MIN_VALUE : (this.f7730s != 1 && u2()) ? -1 : 1 : (this.f7730s != 1 && u2()) ? 1 : -1;
    }

    c W1() {
        return new c();
    }

    void X1() {
        if (this.f7731t == null) {
            this.f7731t = W1();
        }
    }

    int Y1(RecyclerView.u uVar, c cVar, RecyclerView.y yVar, boolean z5) {
        int i5 = cVar.f7752c;
        int i6 = cVar.f7756g;
        if (i6 != Integer.MIN_VALUE) {
            if (i5 < 0) {
                cVar.f7756g = i6 + i5;
            }
            z2(uVar, cVar);
        }
        int i7 = cVar.f7752c + cVar.f7757h;
        b bVar = this.f7727F;
        while (true) {
            if ((!cVar.f7762m && i7 <= 0) || !cVar.c(yVar)) {
                break;
            }
            bVar.a();
            w2(uVar, yVar, cVar, bVar);
            if (!bVar.f7747b) {
                cVar.f7751b += bVar.f7746a * cVar.f7755f;
                if (!bVar.f7748c || cVar.f7761l != null || !yVar.e()) {
                    int i8 = cVar.f7752c;
                    int i9 = bVar.f7746a;
                    cVar.f7752c = i8 - i9;
                    i7 -= i9;
                }
                int i10 = cVar.f7756g;
                if (i10 != Integer.MIN_VALUE) {
                    int i11 = i10 + bVar.f7746a;
                    cVar.f7756g = i11;
                    int i12 = cVar.f7752c;
                    if (i12 < 0) {
                        cVar.f7756g = i11 + i12;
                    }
                    z2(uVar, cVar);
                }
                if (z5 && bVar.f7749d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i5 - cVar.f7752c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void b1(RecyclerView.u uVar, RecyclerView.y yVar) {
        int i5;
        int i6;
        int i7;
        int i8;
        int o22;
        int i9;
        View H5;
        int g5;
        int i10;
        int i11 = -1;
        if (!(this.f7725D == null && this.f7722A == -1) && yVar.b() == 0) {
            o1(uVar);
            return;
        }
        SavedState savedState = this.f7725D;
        if (savedState != null && savedState.i()) {
            this.f7722A = this.f7725D.f7738a;
        }
        X1();
        this.f7731t.f7750a = false;
        E2();
        View a02 = a0();
        a aVar = this.f7726E;
        if (!aVar.f7745e || this.f7722A != -1 || this.f7725D != null) {
            aVar.e();
            a aVar2 = this.f7726E;
            aVar2.f7744d = this.f7735x ^ this.f7736y;
            L2(uVar, yVar, aVar2);
            this.f7726E.f7745e = true;
        } else if (a02 != null && (this.f7732u.g(a02) >= this.f7732u.i() || this.f7732u.d(a02) <= this.f7732u.m())) {
            this.f7726E.c(a02, l0(a02));
        }
        c cVar = this.f7731t;
        cVar.f7755f = cVar.f7760k >= 0 ? 1 : -1;
        int[] iArr = this.f7729H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(yVar, iArr);
        int max = Math.max(0, this.f7729H[0]) + this.f7732u.m();
        int max2 = Math.max(0, this.f7729H[1]) + this.f7732u.j();
        if (yVar.e() && (i9 = this.f7722A) != -1 && this.f7723B != Integer.MIN_VALUE && (H5 = H(i9)) != null) {
            if (this.f7735x) {
                i10 = this.f7732u.i() - this.f7732u.d(H5);
                g5 = this.f7723B;
            } else {
                g5 = this.f7732u.g(H5) - this.f7732u.m();
                i10 = this.f7723B;
            }
            int i12 = i10 - g5;
            if (i12 > 0) {
                max += i12;
            } else {
                max2 -= i12;
            }
        }
        a aVar3 = this.f7726E;
        if (!aVar3.f7744d ? !this.f7735x : this.f7735x) {
            i11 = 1;
        }
        y2(uVar, yVar, aVar3, i11);
        B(uVar);
        this.f7731t.f7762m = D2();
        this.f7731t.f7759j = yVar.e();
        this.f7731t.f7758i = 0;
        a aVar4 = this.f7726E;
        if (aVar4.f7744d) {
            Q2(aVar4);
            c cVar2 = this.f7731t;
            cVar2.f7757h = max;
            Y1(uVar, cVar2, yVar, false);
            c cVar3 = this.f7731t;
            i6 = cVar3.f7751b;
            int i13 = cVar3.f7753d;
            int i14 = cVar3.f7752c;
            if (i14 > 0) {
                max2 += i14;
            }
            O2(this.f7726E);
            c cVar4 = this.f7731t;
            cVar4.f7757h = max2;
            cVar4.f7753d += cVar4.f7754e;
            Y1(uVar, cVar4, yVar, false);
            c cVar5 = this.f7731t;
            i5 = cVar5.f7751b;
            int i15 = cVar5.f7752c;
            if (i15 > 0) {
                P2(i13, i6);
                c cVar6 = this.f7731t;
                cVar6.f7757h = i15;
                Y1(uVar, cVar6, yVar, false);
                i6 = this.f7731t.f7751b;
            }
        } else {
            O2(aVar4);
            c cVar7 = this.f7731t;
            cVar7.f7757h = max2;
            Y1(uVar, cVar7, yVar, false);
            c cVar8 = this.f7731t;
            i5 = cVar8.f7751b;
            int i16 = cVar8.f7753d;
            int i17 = cVar8.f7752c;
            if (i17 > 0) {
                max += i17;
            }
            Q2(this.f7726E);
            c cVar9 = this.f7731t;
            cVar9.f7757h = max;
            cVar9.f7753d += cVar9.f7754e;
            Y1(uVar, cVar9, yVar, false);
            c cVar10 = this.f7731t;
            i6 = cVar10.f7751b;
            int i18 = cVar10.f7752c;
            if (i18 > 0) {
                N2(i16, i5);
                c cVar11 = this.f7731t;
                cVar11.f7757h = i18;
                Y1(uVar, cVar11, yVar, false);
                i5 = this.f7731t.f7751b;
            }
        }
        if (O() > 0) {
            if (this.f7735x ^ this.f7736y) {
                int o23 = o2(i5, uVar, yVar, true);
                i7 = i6 + o23;
                i8 = i5 + o23;
                o22 = p2(i7, uVar, yVar, false);
            } else {
                int p22 = p2(i6, uVar, yVar, true);
                i7 = i6 + p22;
                i8 = i5 + p22;
                o22 = o2(i8, uVar, yVar, false);
            }
            i6 = i7 + o22;
            i5 = i8 + o22;
        }
        x2(uVar, yVar, i6, i5);
        if (yVar.e()) {
            this.f7726E.e();
        } else {
            this.f7732u.s();
        }
        this.f7733v = this.f7736y;
    }

    View b2(boolean z5, boolean z6) {
        return this.f7735x ? i2(0, O(), z5, z6) : i2(O() - 1, -1, z5, z6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.x.b
    public PointF c(int i5) {
        if (O() == 0) {
            return null;
        }
        int i6 = (i5 < l0(N(0))) != this.f7735x ? -1 : 1;
        return this.f7730s == 0 ? new PointF(i6, 0.0f) : new PointF(0.0f, i6);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(RecyclerView.y yVar) {
        super.c1(yVar);
        this.f7725D = null;
        this.f7722A = -1;
        this.f7723B = Integer.MIN_VALUE;
        this.f7726E.e();
    }

    View c2(boolean z5, boolean z6) {
        return this.f7735x ? i2(O() - 1, -1, z5, z6) : i2(0, O(), z5, z6);
    }

    public int d2() {
        View i22 = i2(0, O(), false, true);
        if (i22 == null) {
            return -1;
        }
        return l0(i22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof SavedState) {
            this.f7725D = (SavedState) parcelable;
            x1();
        }
    }

    public int g2() {
        View i22 = i2(O() - 1, -1, false, true);
        if (i22 == null) {
            return -1;
        }
        return l0(i22);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable h1() {
        if (this.f7725D != null) {
            return new SavedState(this.f7725D);
        }
        SavedState savedState = new SavedState();
        if (O() <= 0) {
            savedState.l();
            return savedState;
        }
        X1();
        boolean z5 = this.f7733v ^ this.f7735x;
        savedState.f7740c = z5;
        if (z5) {
            View q22 = q2();
            savedState.f7739b = this.f7732u.i() - this.f7732u.d(q22);
            savedState.f7738a = l0(q22);
            return savedState;
        }
        View r22 = r2();
        savedState.f7738a = l0(r22);
        savedState.f7739b = this.f7732u.g(r22) - this.f7732u.m();
        return savedState;
    }

    View h2(int i5, int i6) {
        int i7;
        int i8;
        X1();
        if (i6 <= i5 && i6 >= i5) {
            return N(i5);
        }
        if (this.f7732u.g(N(i5)) < this.f7732u.m()) {
            i7 = 16644;
            i8 = 16388;
        } else {
            i7 = 4161;
            i8 = Utils.TRANSIENT_EVENT;
        }
        return this.f7730s == 0 ? this.f7892e.a(i5, i6, i7, i8) : this.f7893f.a(i5, i6, i7, i8);
    }

    View i2(int i5, int i6, boolean z5, boolean z6) {
        X1();
        int i7 = z5 ? 24579 : 320;
        int i8 = z6 ? 320 : 0;
        return this.f7730s == 0 ? this.f7892e.a(i5, i6, i7, i8) : this.f7893f.a(i5, i6, i7, i8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void l(String str) {
        if (this.f7725D == null) {
            super.l(str);
        }
    }

    View l2(RecyclerView.u uVar, RecyclerView.y yVar, int i5, int i6, int i7) {
        X1();
        int m5 = this.f7732u.m();
        int i8 = this.f7732u.i();
        int i9 = i6 > i5 ? 1 : -1;
        View view = null;
        View view2 = null;
        while (i5 != i6) {
            View N5 = N(i5);
            int l02 = l0(N5);
            if (l02 >= 0 && l02 < i7) {
                if (((RecyclerView.p) N5.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = N5;
                    }
                } else {
                    if (this.f7732u.g(N5) < i8 && this.f7732u.d(N5) >= m5) {
                        return N5;
                    }
                    if (view == null) {
                        view = N5;
                    }
                }
            }
            i5 += i9;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean p() {
        return this.f7730s == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean q() {
        return this.f7730s == 1;
    }

    protected int s2(RecyclerView.y yVar) {
        if (yVar.d()) {
            return this.f7732u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void t(int i5, int i6, RecyclerView.y yVar, RecyclerView.o.c cVar) {
        if (this.f7730s != 0) {
            i5 = i6;
        }
        if (O() == 0 || i5 == 0) {
            return;
        }
        X1();
        M2(i5 > 0 ? 1 : -1, Math.abs(i5), true, yVar);
        R1(yVar, this.f7731t, cVar);
    }

    public int t2() {
        return this.f7730s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void u(int i5, RecyclerView.o.c cVar) {
        boolean z5;
        int i6;
        SavedState savedState = this.f7725D;
        if (savedState == null || !savedState.i()) {
            E2();
            z5 = this.f7735x;
            i6 = this.f7722A;
            if (i6 == -1) {
                i6 = z5 ? i5 - 1 : 0;
            }
        } else {
            SavedState savedState2 = this.f7725D;
            z5 = savedState2.f7740c;
            i6 = savedState2.f7738a;
        }
        int i7 = z5 ? -1 : 1;
        for (int i8 = 0; i8 < this.f7728G && i6 >= 0 && i6 < i5; i8++) {
            cVar.a(i6, 0);
            i6 += i7;
        }
    }

    protected boolean u2() {
        return d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.y yVar) {
        return S1(yVar);
    }

    public boolean v2() {
        return this.f7737z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w(RecyclerView.y yVar) {
        return T1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean w0() {
        return true;
    }

    void w2(RecyclerView.u uVar, RecyclerView.y yVar, c cVar, b bVar) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i02;
        int f5;
        int i9;
        int i10;
        View d5 = cVar.d(uVar);
        if (d5 == null) {
            bVar.f7747b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) d5.getLayoutParams();
        if (cVar.f7761l == null) {
            if (this.f7735x == (cVar.f7755f == -1)) {
                i(d5);
            } else {
                j(d5, 0);
            }
        } else {
            if (this.f7735x == (cVar.f7755f == -1)) {
                g(d5);
            } else {
                h(d5, 0);
            }
        }
        E0(d5, 0, 0);
        bVar.f7746a = this.f7732u.e(d5);
        if (this.f7730s == 1) {
            if (u2()) {
                f5 = s0() - j0();
                i02 = f5 - this.f7732u.f(d5);
            } else {
                i02 = i0();
                f5 = this.f7732u.f(d5) + i02;
            }
            if (cVar.f7755f == -1) {
                i10 = cVar.f7751b;
                i9 = i10 - bVar.f7746a;
            } else {
                i9 = cVar.f7751b;
                i10 = bVar.f7746a + i9;
            }
            int i11 = i02;
            i8 = i9;
            i7 = i11;
            i6 = i10;
            i5 = f5;
        } else {
            int k02 = k0();
            int f6 = this.f7732u.f(d5) + k02;
            if (cVar.f7755f == -1) {
                int i12 = cVar.f7751b;
                i7 = i12 - bVar.f7746a;
                i5 = i12;
                i6 = f6;
            } else {
                int i13 = cVar.f7751b;
                i5 = bVar.f7746a + i13;
                i6 = f6;
                i7 = i13;
            }
            i8 = k02;
        }
        D0(d5, i7, i8, i5, i6);
        if (pVar.c() || pVar.b()) {
            bVar.f7748c = true;
        }
        bVar.f7749d = d5.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int x(RecyclerView.y yVar) {
        return U1(yVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y(RecyclerView.y yVar) {
        return S1(yVar);
    }

    void y2(RecyclerView.u uVar, RecyclerView.y yVar, a aVar, int i5) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int z(RecyclerView.y yVar) {
        return T1(yVar);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f7730s = 1;
        this.f7734w = false;
        this.f7735x = false;
        this.f7736y = false;
        this.f7737z = true;
        this.f7722A = -1;
        this.f7723B = Integer.MIN_VALUE;
        this.f7725D = null;
        this.f7726E = new a();
        this.f7727F = new b();
        this.f7728G = 2;
        this.f7729H = new int[2];
        RecyclerView.o.d m02 = RecyclerView.o.m0(context, attributeSet, i5, i6);
        G2(m02.f7908a);
        H2(m02.f7910c);
        I2(m02.f7911d);
    }
}
