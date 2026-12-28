package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class DialogPreference extends androidx.preference.Preference {

    /* renamed from: g1, reason: collision with root package name */
    private java.lang.CharSequence f10382g1;

    /* renamed from: h1, reason: collision with root package name */
    private java.lang.CharSequence f10383h1;

    /* renamed from: i1, reason: collision with root package name */
    private android.graphics.drawable.Drawable f10384i1;

    /* renamed from: j1, reason: collision with root package name */
    private java.lang.CharSequence f10385j1;

    /* renamed from: k1, reason: collision with root package name */
    private java.lang.CharSequence f10386k1;

    /* renamed from: l1, reason: collision with root package name */
    private int f10387l1;

    public DialogPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10565i, i9, i10);
        java.lang.String o9 = L.k.o(obtainStyledAttributes, androidx.preference.g.f10585s, androidx.preference.g.f10567j);
        this.f10382g1 = o9;
        if (o9 == null) {
            this.f10382g1 = r();
        }
        this.f10383h1 = L.k.o(obtainStyledAttributes, androidx.preference.g.f10583r, androidx.preference.g.f10569k);
        this.f10384i1 = L.k.c(obtainStyledAttributes, androidx.preference.g.f10579p, androidx.preference.g.f10571l);
        this.f10385j1 = L.k.o(obtainStyledAttributes, androidx.preference.g.f10589u, androidx.preference.g.f10573m);
        this.f10386k1 = L.k.o(obtainStyledAttributes, androidx.preference.g.f10587t, androidx.preference.g.f10575n);
        this.f10387l1 = L.k.n(obtainStyledAttributes, androidx.preference.g.f10581q, androidx.preference.g.f10577o, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected void x() {
        l();
        throw null;
    }

    public DialogPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public DialogPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, L.k.a(context, androidx.preference.c.f10480b, android.R.attr.dialogPreferenceStyle));
    }
}
