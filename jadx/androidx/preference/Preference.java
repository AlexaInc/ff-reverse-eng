package androidx.preference;

import L.k;
import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class Preference implements Comparable<Preference> {

    /* renamed from: W0, reason: collision with root package name */
    private boolean f7441W0;

    /* renamed from: X, reason: collision with root package name */
    private boolean f7442X;

    /* renamed from: X0, reason: collision with root package name */
    private boolean f7443X0;

    /* renamed from: Y, reason: collision with root package name */
    private boolean f7444Y;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f7445Y0;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f7446Z;

    /* renamed from: Z0, reason: collision with root package name */
    private boolean f7447Z0;

    /* renamed from: a, reason: collision with root package name */
    private final Context f7448a;

    /* renamed from: a1, reason: collision with root package name */
    private boolean f7449a1;

    /* renamed from: b, reason: collision with root package name */
    private int f7450b;

    /* renamed from: b1, reason: collision with root package name */
    private int f7451b1;

    /* renamed from: c, reason: collision with root package name */
    private int f7452c;

    /* renamed from: c1, reason: collision with root package name */
    private int f7453c1;

    /* renamed from: d, reason: collision with root package name */
    private CharSequence f7454d;

    /* renamed from: d1, reason: collision with root package name */
    private List f7455d1;

    /* renamed from: e, reason: collision with root package name */
    private CharSequence f7456e;

    /* renamed from: e1, reason: collision with root package name */
    private b f7457e1;

    /* renamed from: f, reason: collision with root package name */
    private int f7458f;

    /* renamed from: f1, reason: collision with root package name */
    private final View.OnClickListener f7459f1;

    /* renamed from: g, reason: collision with root package name */
    private String f7460g;

    /* renamed from: h, reason: collision with root package name */
    private Intent f7461h;

    /* renamed from: i, reason: collision with root package name */
    private String f7462i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7463j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7464k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f7465l;

    /* renamed from: v, reason: collision with root package name */
    private String f7466v;

    /* renamed from: w, reason: collision with root package name */
    private Object f7467w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f7468x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f7469y;

    public static class BaseSavedState extends AbsSavedState {

        @NonNull
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new a();

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public BaseSavedState[] newArray(int i5) {
                return new BaseSavedState[i5];
            }
        }

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.C(view);
        }
    }

    public interface b {
        CharSequence a(Preference preference);
    }

    public Preference(Context context, AttributeSet attributeSet, int i5, int i6) {
        this.f7450b = Integer.MAX_VALUE;
        this.f7452c = 0;
        this.f7463j = true;
        this.f7464k = true;
        this.f7465l = true;
        this.f7468x = true;
        this.f7469y = true;
        this.f7442X = true;
        this.f7444Y = true;
        this.f7446Z = true;
        this.f7443X0 = true;
        this.f7449a1 = true;
        this.f7451b1 = e.f7524a;
        this.f7459f1 = new a();
        this.f7448a = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f7542I, i5, i6);
        this.f7458f = k.n(obtainStyledAttributes, g.f7596g0, g.f7544J, 0);
        this.f7460g = k.o(obtainStyledAttributes, g.f7602j0, g.f7556P);
        this.f7454d = k.p(obtainStyledAttributes, g.f7618r0, g.f7552N);
        this.f7456e = k.p(obtainStyledAttributes, g.f7616q0, g.f7558Q);
        this.f7450b = k.d(obtainStyledAttributes, g.f7606l0, g.f7560R, Integer.MAX_VALUE);
        this.f7462i = k.o(obtainStyledAttributes, g.f7594f0, g.f7570W);
        this.f7451b1 = k.n(obtainStyledAttributes, g.f7604k0, g.f7550M, e.f7524a);
        this.f7453c1 = k.n(obtainStyledAttributes, g.f7620s0, g.f7562S, 0);
        this.f7463j = k.b(obtainStyledAttributes, g.f7591e0, g.f7548L, true);
        this.f7464k = k.b(obtainStyledAttributes, g.f7610n0, g.f7554O, true);
        this.f7465l = k.b(obtainStyledAttributes, g.f7608m0, g.f7546K, true);
        this.f7466v = k.o(obtainStyledAttributes, g.f7585c0, g.f7564T);
        int i7 = g.f7576Z;
        this.f7444Y = k.b(obtainStyledAttributes, i7, i7, this.f7464k);
        int i8 = g.f7579a0;
        this.f7446Z = k.b(obtainStyledAttributes, i8, i8, this.f7464k);
        if (obtainStyledAttributes.hasValue(g.f7582b0)) {
            this.f7467w = z(obtainStyledAttributes, g.f7582b0);
        } else if (obtainStyledAttributes.hasValue(g.f7566U)) {
            this.f7467w = z(obtainStyledAttributes, g.f7566U);
        }
        this.f7449a1 = k.b(obtainStyledAttributes, g.f7612o0, g.f7568V, true);
        boolean hasValue = obtainStyledAttributes.hasValue(g.f7614p0);
        this.f7441W0 = hasValue;
        if (hasValue) {
            this.f7443X0 = k.b(obtainStyledAttributes, g.f7614p0, g.f7572X, true);
        }
        this.f7445Y0 = k.b(obtainStyledAttributes, g.f7598h0, g.f7574Y, false);
        int i9 = g.f7600i0;
        this.f7442X = k.b(obtainStyledAttributes, i9, i9, true);
        int i10 = g.f7588d0;
        this.f7447Z0 = k.b(obtainStyledAttributes, i10, i10, false);
        obtainStyledAttributes.recycle();
    }

    public void A(Preference preference, boolean z5) {
        if (this.f7469y == z5) {
            this.f7469y = !z5;
            w(H());
            v();
        }
    }

    public void B() {
        if (t() && u()) {
            x();
            l();
            if (this.f7461h != null) {
                c().startActivity(this.f7461h);
            }
        }
    }

    protected void C(View view) {
        B();
    }

    protected boolean D(boolean z5) {
        if (!I()) {
            return false;
        }
        if (z5 == g(!z5)) {
            return true;
        }
        k();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean E(int i5) {
        if (!I()) {
            return false;
        }
        if (i5 == h(~i5)) {
            return true;
        }
        k();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean F(String str) {
        if (!I()) {
            return false;
        }
        Object obj = null;
        if (TextUtils.equals(str, j(null))) {
            return true;
        }
        k();
        obj.getClass();
        throw null;
    }

    public final void G(b bVar) {
        this.f7457e1 = bVar;
        v();
    }

    public boolean H() {
        return !t();
    }

    protected boolean I() {
        return false;
    }

    public boolean a(Object obj) {
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(Preference preference) {
        int i5 = this.f7450b;
        int i6 = preference.f7450b;
        if (i5 != i6) {
            return i5 - i6;
        }
        CharSequence charSequence = this.f7454d;
        CharSequence charSequence2 = preference.f7454d;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f7454d.toString());
    }

    public Context c() {
        return this.f7448a;
    }

    StringBuilder d() {
        StringBuilder sb = new StringBuilder();
        CharSequence r5 = r();
        if (!TextUtils.isEmpty(r5)) {
            sb.append(r5);
            sb.append(' ');
        }
        CharSequence m5 = m();
        if (!TextUtils.isEmpty(m5)) {
            sb.append(m5);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    public String e() {
        return this.f7462i;
    }

    public Intent f() {
        return this.f7461h;
    }

    protected boolean g(boolean z5) {
        if (!I()) {
            return z5;
        }
        k();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected int h(int i5) {
        if (!I()) {
            return i5;
        }
        k();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    protected String j(String str) {
        if (!I()) {
            return str;
        }
        k();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    public androidx.preference.a k() {
        return null;
    }

    public androidx.preference.b l() {
        return null;
    }

    public CharSequence m() {
        return q() != null ? q().a(this) : this.f7456e;
    }

    public final b q() {
        return this.f7457e1;
    }

    public CharSequence r() {
        return this.f7454d;
    }

    public boolean s() {
        return !TextUtils.isEmpty(this.f7460g);
    }

    public boolean t() {
        return this.f7463j && this.f7468x && this.f7469y;
    }

    public String toString() {
        return d().toString();
    }

    public boolean u() {
        return this.f7464k;
    }

    protected void v() {
    }

    public void w(boolean z5) {
        List list = this.f7455d1;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            ((Preference) list.get(i5)).y(this, z5);
        }
    }

    protected void x() {
    }

    public void y(Preference preference, boolean z5) {
        if (this.f7468x == z5) {
            this.f7468x = !z5;
            w(H());
            v();
        }
    }

    protected Object z(TypedArray typedArray, int i5) {
        return null;
    }

    public Preference(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public Preference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f7519g, R.attr.preferenceStyle));
    }
}
