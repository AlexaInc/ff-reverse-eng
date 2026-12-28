package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class Preference implements java.lang.Comparable<androidx.preference.Preference> {

    /* renamed from: W0, reason: collision with root package name */
    private boolean f10407W0;

    /* renamed from: X, reason: collision with root package name */
    private boolean f10408X;

    /* renamed from: X0, reason: collision with root package name */
    private boolean f10409X0;

    /* renamed from: Y, reason: collision with root package name */
    private boolean f10410Y;

    /* renamed from: Y0, reason: collision with root package name */
    private boolean f10411Y0;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f10412Z;

    /* renamed from: Z0, reason: collision with root package name */
    private boolean f10413Z0;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f10414a;

    /* renamed from: a1, reason: collision with root package name */
    private boolean f10415a1;

    /* renamed from: b, reason: collision with root package name */
    private int f10416b;

    /* renamed from: b1, reason: collision with root package name */
    private int f10417b1;

    /* renamed from: c, reason: collision with root package name */
    private int f10418c;

    /* renamed from: c1, reason: collision with root package name */
    private int f10419c1;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.CharSequence f10420d;

    /* renamed from: d1, reason: collision with root package name */
    private java.util.List f10421d1;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.CharSequence f10422e;

    /* renamed from: e1, reason: collision with root package name */
    private androidx.preference.Preference.b f10423e1;

    /* renamed from: f, reason: collision with root package name */
    private int f10424f;

    /* renamed from: f1, reason: collision with root package name */
    private final android.view.View.OnClickListener f10425f1;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.String f10426g;

    /* renamed from: h, reason: collision with root package name */
    private android.content.Intent f10427h;

    /* renamed from: i, reason: collision with root package name */
    private java.lang.String f10428i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f10429j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f10430k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f10431l;

    /* renamed from: v, reason: collision with root package name */
    private java.lang.String f10432v;

    /* renamed from: w, reason: collision with root package name */
    private java.lang.Object f10433w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f10434x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f10435y;

    public static class BaseSavedState extends android.view.AbsSavedState {

        @androidx.annotation.NonNull
        public static final android.os.Parcelable.Creator<androidx.preference.Preference.BaseSavedState> CREATOR = new androidx.preference.Preference.BaseSavedState.a();

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.preference.Preference.BaseSavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.preference.Preference.BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.preference.Preference.BaseSavedState[] newArray(int i9) {
                return new androidx.preference.Preference.BaseSavedState[i9];
            }
        }

        public BaseSavedState(android.os.Parcel parcel) {
            super(parcel);
        }
    }

    class a implements android.view.View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(android.view.View view) {
            androidx.preference.Preference.this.C(view);
        }
    }

    public interface b {
        java.lang.CharSequence a(androidx.preference.Preference preference);
    }

    public Preference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        this.f10416b = com.google.protobuf.Reader.READ_DONE;
        this.f10418c = 0;
        this.f10429j = true;
        this.f10430k = true;
        this.f10431l = true;
        this.f10434x = true;
        this.f10435y = true;
        this.f10408X = true;
        this.f10410Y = true;
        this.f10412Z = true;
        this.f10409X0 = true;
        this.f10415a1 = true;
        this.f10417b1 = androidx.preference.e.f10490a;
        this.f10425f1 = new androidx.preference.Preference.a();
        this.f10414a = context;
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10508I, i9, i10);
        this.f10424f = L.k.n(obtainStyledAttributes, androidx.preference.g.f10562g0, androidx.preference.g.f10510J, 0);
        this.f10426g = L.k.o(obtainStyledAttributes, androidx.preference.g.f10568j0, androidx.preference.g.f10522P);
        this.f10420d = L.k.p(obtainStyledAttributes, androidx.preference.g.f10584r0, androidx.preference.g.f10518N);
        this.f10422e = L.k.p(obtainStyledAttributes, androidx.preference.g.f10582q0, androidx.preference.g.f10524Q);
        this.f10416b = L.k.d(obtainStyledAttributes, androidx.preference.g.f10572l0, androidx.preference.g.f10526R, com.google.protobuf.Reader.READ_DONE);
        this.f10428i = L.k.o(obtainStyledAttributes, androidx.preference.g.f10560f0, androidx.preference.g.f10536W);
        this.f10417b1 = L.k.n(obtainStyledAttributes, androidx.preference.g.f10570k0, androidx.preference.g.f10516M, androidx.preference.e.f10490a);
        this.f10419c1 = L.k.n(obtainStyledAttributes, androidx.preference.g.f10586s0, androidx.preference.g.f10528S, 0);
        this.f10429j = L.k.b(obtainStyledAttributes, androidx.preference.g.f10557e0, androidx.preference.g.f10514L, true);
        this.f10430k = L.k.b(obtainStyledAttributes, androidx.preference.g.f10576n0, androidx.preference.g.f10520O, true);
        this.f10431l = L.k.b(obtainStyledAttributes, androidx.preference.g.f10574m0, androidx.preference.g.f10512K, true);
        this.f10432v = L.k.o(obtainStyledAttributes, androidx.preference.g.f10551c0, androidx.preference.g.f10530T);
        int i11 = androidx.preference.g.f10542Z;
        this.f10410Y = L.k.b(obtainStyledAttributes, i11, i11, this.f10430k);
        int i12 = androidx.preference.g.f10545a0;
        this.f10412Z = L.k.b(obtainStyledAttributes, i12, i12, this.f10430k);
        if (obtainStyledAttributes.hasValue(androidx.preference.g.f10548b0)) {
            this.f10433w = z(obtainStyledAttributes, androidx.preference.g.f10548b0);
        } else if (obtainStyledAttributes.hasValue(androidx.preference.g.f10532U)) {
            this.f10433w = z(obtainStyledAttributes, androidx.preference.g.f10532U);
        }
        this.f10415a1 = L.k.b(obtainStyledAttributes, androidx.preference.g.f10578o0, androidx.preference.g.f10534V, true);
        boolean hasValue = obtainStyledAttributes.hasValue(androidx.preference.g.f10580p0);
        this.f10407W0 = hasValue;
        if (hasValue) {
            this.f10409X0 = L.k.b(obtainStyledAttributes, androidx.preference.g.f10580p0, androidx.preference.g.f10538X, true);
        }
        this.f10411Y0 = L.k.b(obtainStyledAttributes, androidx.preference.g.f10564h0, androidx.preference.g.f10540Y, false);
        int i13 = androidx.preference.g.f10566i0;
        this.f10408X = L.k.b(obtainStyledAttributes, i13, i13, true);
        int i14 = androidx.preference.g.f10554d0;
        this.f10413Z0 = L.k.b(obtainStyledAttributes, i14, i14, false);
        obtainStyledAttributes.recycle();
    }

    public void A(androidx.preference.Preference preference, boolean z9) {
        if (this.f10435y == z9) {
            this.f10435y = !z9;
            w(H());
            v();
        }
    }

    public void B() {
        if (t() && u()) {
            x();
            l();
            if (this.f10427h != null) {
                c().startActivity(this.f10427h);
            }
        }
    }

    protected void C(android.view.View view) {
        B();
    }

    protected boolean D(boolean z9) {
        if (!I()) {
            return false;
        }
        if (z9 == g(!z9)) {
            return true;
        }
        k();
        java.lang.Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean E(int i9) {
        if (!I()) {
            return false;
        }
        if (i9 == h(~i9)) {
            return true;
        }
        k();
        java.lang.Object obj = null;
        obj.getClass();
        throw null;
    }

    protected boolean F(java.lang.String str) {
        if (!I()) {
            return false;
        }
        java.lang.Object obj = null;
        if (android.text.TextUtils.equals(str, j(null))) {
            return true;
        }
        k();
        obj.getClass();
        throw null;
    }

    public final void G(androidx.preference.Preference.b bVar) {
        this.f10423e1 = bVar;
        v();
    }

    public boolean H() {
        return !t();
    }

    protected boolean I() {
        return false;
    }

    public boolean a(java.lang.Object obj) {
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(androidx.preference.Preference preference) {
        int i9 = this.f10416b;
        int i10 = preference.f10416b;
        if (i9 != i10) {
            return i9 - i10;
        }
        java.lang.CharSequence charSequence = this.f10420d;
        java.lang.CharSequence charSequence2 = preference.f10420d;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f10420d.toString());
    }

    public android.content.Context c() {
        return this.f10414a;
    }

    java.lang.StringBuilder d() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        java.lang.CharSequence r9 = r();
        if (!android.text.TextUtils.isEmpty(r9)) {
            sb.append(r9);
            sb.append(' ');
        }
        java.lang.CharSequence m9 = m();
        if (!android.text.TextUtils.isEmpty(m9)) {
            sb.append(m9);
            sb.append(' ');
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb;
    }

    public java.lang.String e() {
        return this.f10428i;
    }

    public android.content.Intent f() {
        return this.f10427h;
    }

    protected boolean g(boolean z9) {
        if (!I()) {
            return z9;
        }
        k();
        java.lang.Object obj = null;
        obj.getClass();
        throw null;
    }

    protected int h(int i9) {
        if (!I()) {
            return i9;
        }
        k();
        java.lang.Object obj = null;
        obj.getClass();
        throw null;
    }

    protected java.lang.String j(java.lang.String str) {
        if (!I()) {
            return str;
        }
        k();
        java.lang.Object obj = null;
        obj.getClass();
        throw null;
    }

    public androidx.preference.a k() {
        return null;
    }

    public androidx.preference.b l() {
        return null;
    }

    public java.lang.CharSequence m() {
        return q() != null ? q().a(this) : this.f10422e;
    }

    public final androidx.preference.Preference.b q() {
        return this.f10423e1;
    }

    public java.lang.CharSequence r() {
        return this.f10420d;
    }

    public boolean s() {
        return !android.text.TextUtils.isEmpty(this.f10426g);
    }

    public boolean t() {
        return this.f10429j && this.f10434x && this.f10435y;
    }

    public java.lang.String toString() {
        return d().toString();
    }

    public boolean u() {
        return this.f10430k;
    }

    protected void v() {
    }

    public void w(boolean z9) {
        java.util.List list = this.f10421d1;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((androidx.preference.Preference) list.get(i9)).y(this, z9);
        }
    }

    protected void x() {
    }

    public void y(androidx.preference.Preference preference, boolean z9) {
        if (this.f10434x == z9) {
            this.f10434x = !z9;
            w(H());
            v();
        }
    }

    protected java.lang.Object z(android.content.res.TypedArray typedArray, int i9) {
        return null;
    }

    public Preference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public Preference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, L.k.a(context, androidx.preference.c.f10485g, android.R.attr.preferenceStyle));
    }
}
