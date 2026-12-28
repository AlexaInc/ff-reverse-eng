package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class SwitchPreference extends androidx.preference.TwoStatePreference {

    /* renamed from: l1, reason: collision with root package name */
    private final androidx.preference.SwitchPreference.a f10465l1;

    /* renamed from: m1, reason: collision with root package name */
    private java.lang.CharSequence f10466m1;

    /* renamed from: n1, reason: collision with root package name */
    private java.lang.CharSequence f10467n1;

    private class a implements android.widget.CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean z9) {
            if (androidx.preference.SwitchPreference.this.a(java.lang.Boolean.valueOf(z9))) {
                androidx.preference.SwitchPreference.this.K(z9);
            } else {
                compoundButton.setChecked(!z9);
            }
        }
    }

    public SwitchPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f10465l1 = new androidx.preference.SwitchPreference.a();
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10511J0, i9, i10);
        N(L.k.o(obtainStyledAttributes, androidx.preference.g.f10527R0, androidx.preference.g.f10513K0));
        M(L.k.o(obtainStyledAttributes, androidx.preference.g.f10525Q0, androidx.preference.g.f10515L0));
        Q(L.k.o(obtainStyledAttributes, androidx.preference.g.f10531T0, androidx.preference.g.f10519N0));
        P(L.k.o(obtainStyledAttributes, androidx.preference.g.f10529S0, androidx.preference.g.f10521O0));
        L(L.k.b(obtainStyledAttributes, androidx.preference.g.f10523P0, androidx.preference.g.f10517M0, false));
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R(android.view.View view) {
        boolean z9 = view instanceof android.widget.Switch;
        if (z9) {
            ((android.widget.Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof android.widget.Checkable) {
            ((android.widget.Checkable) view).setChecked(this.f10473g1);
        }
        if (z9) {
            android.widget.Switch r42 = (android.widget.Switch) view;
            r42.setTextOn(this.f10466m1);
            r42.setTextOff(this.f10467n1);
            r42.setOnCheckedChangeListener(this.f10465l1);
        }
    }

    private void S(android.view.View view) {
        if (((android.view.accessibility.AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            R(view.findViewById(android.R.id.switch_widget));
            O(view.findViewById(android.R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(android.view.View view) {
        super.C(view);
        S(view);
    }

    public void P(java.lang.CharSequence charSequence) {
        this.f10467n1 = charSequence;
        v();
    }

    public void Q(java.lang.CharSequence charSequence) {
        this.f10466m1 = charSequence;
        v();
    }

    public SwitchPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public SwitchPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, L.k.a(context, androidx.preference.c.f10488j, android.R.attr.switchPreferenceStyle));
    }
}
