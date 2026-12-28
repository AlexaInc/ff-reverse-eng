package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SwitchPreferenceCompat extends androidx.preference.TwoStatePreference {

    /* renamed from: l1, reason: collision with root package name */
    private final androidx.preference.SwitchPreferenceCompat.a f10469l1;

    /* renamed from: m1, reason: collision with root package name */
    private java.lang.CharSequence f10470m1;

    /* renamed from: n1, reason: collision with root package name */
    private java.lang.CharSequence f10471n1;

    private class a implements android.widget.CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean z9) {
            if (androidx.preference.SwitchPreferenceCompat.this.a(java.lang.Boolean.valueOf(z9))) {
                androidx.preference.SwitchPreferenceCompat.this.K(z9);
            } else {
                compoundButton.setChecked(!z9);
            }
        }
    }

    public SwitchPreferenceCompat(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f10469l1 = new androidx.preference.SwitchPreferenceCompat.a();
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10533U0, i9, i10);
        N(L.k.o(obtainStyledAttributes, androidx.preference.g.f10552c1, androidx.preference.g.f10535V0));
        M(L.k.o(obtainStyledAttributes, androidx.preference.g.f10549b1, androidx.preference.g.f10537W0));
        Q(L.k.o(obtainStyledAttributes, androidx.preference.g.f10558e1, androidx.preference.g.f10541Y0));
        P(L.k.o(obtainStyledAttributes, androidx.preference.g.f10555d1, androidx.preference.g.f10543Z0));
        L(L.k.b(obtainStyledAttributes, androidx.preference.g.f10546a1, androidx.preference.g.f10539X0, false));
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R(android.view.View view) {
        boolean z9 = view instanceof androidx.appcompat.widget.SwitchCompat;
        if (z9) {
            ((androidx.appcompat.widget.SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof android.widget.Checkable) {
            ((android.widget.Checkable) view).setChecked(this.f10473g1);
        }
        if (z9) {
            androidx.appcompat.widget.SwitchCompat switchCompat = (androidx.appcompat.widget.SwitchCompat) view;
            switchCompat.setTextOn(this.f10470m1);
            switchCompat.setTextOff(this.f10471n1);
            switchCompat.setOnCheckedChangeListener(this.f10469l1);
        }
    }

    private void S(android.view.View view) {
        if (((android.view.accessibility.AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            R(view.findViewById(androidx.preference.d.f10489a));
            O(view.findViewById(android.R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(android.view.View view) {
        super.C(view);
        S(view);
    }

    public void P(java.lang.CharSequence charSequence) {
        this.f10471n1 = charSequence;
        v();
    }

    public void Q(java.lang.CharSequence charSequence) {
        this.f10470m1 = charSequence;
        v();
    }

    public SwitchPreferenceCompat(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public SwitchPreferenceCompat(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, androidx.preference.c.f10487i);
    }
}
