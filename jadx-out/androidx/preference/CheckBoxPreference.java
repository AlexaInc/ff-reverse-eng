package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class CheckBoxPreference extends androidx.preference.TwoStatePreference {

    /* renamed from: l1, reason: collision with root package name */
    private final androidx.preference.CheckBoxPreference.a f10380l1;

    private class a implements android.widget.CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(android.widget.CompoundButton compoundButton, boolean z9) {
            if (androidx.preference.CheckBoxPreference.this.a(java.lang.Boolean.valueOf(z9))) {
                androidx.preference.CheckBoxPreference.this.K(z9);
            } else {
                compoundButton.setChecked(!z9);
            }
        }
    }

    public CheckBoxPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void P(android.view.View view) {
        boolean z9 = view instanceof android.widget.CompoundButton;
        if (z9) {
            ((android.widget.CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof android.widget.Checkable) {
            ((android.widget.Checkable) view).setChecked(this.f10473g1);
        }
        if (z9) {
            ((android.widget.CompoundButton) view).setOnCheckedChangeListener(this.f10380l1);
        }
    }

    private void Q(android.view.View view) {
        if (((android.view.accessibility.AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            P(view.findViewById(android.R.id.checkbox));
            O(view.findViewById(android.R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(android.view.View view) {
        super.C(view);
        Q(view);
    }

    public CheckBoxPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f10380l1 = new androidx.preference.CheckBoxPreference.a();
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10547b, i9, i10);
        N(L.k.o(obtainStyledAttributes, androidx.preference.g.f10563h, androidx.preference.g.f10550c));
        M(L.k.o(obtainStyledAttributes, androidx.preference.g.f10561g, androidx.preference.g.f10553d));
        L(L.k.b(obtainStyledAttributes, androidx.preference.g.f10559f, androidx.preference.g.f10556e, false));
        obtainStyledAttributes.recycle();
    }

    public CheckBoxPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, L.k.a(context, androidx.preference.c.f10479a, android.R.attr.checkBoxPreferenceStyle));
    }
}
