package androidx.preference;

import L.k;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.Switch;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SwitchPreference extends TwoStatePreference {

    /* renamed from: l1, reason: collision with root package name */
    private final a f7499l1;

    /* renamed from: m1, reason: collision with root package name */
    private CharSequence f7500m1;

    /* renamed from: n1, reason: collision with root package name */
    private CharSequence f7501n1;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            if (SwitchPreference.this.a(Boolean.valueOf(z5))) {
                SwitchPreference.this.K(z5);
            } else {
                compoundButton.setChecked(!z5);
            }
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f7499l1 = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f7545J0, i5, i6);
        N(k.o(obtainStyledAttributes, g.f7561R0, g.f7547K0));
        M(k.o(obtainStyledAttributes, g.f7559Q0, g.f7549L0));
        Q(k.o(obtainStyledAttributes, g.f7565T0, g.f7553N0));
        P(k.o(obtainStyledAttributes, g.f7563S0, g.f7555O0));
        L(k.b(obtainStyledAttributes, g.f7557P0, g.f7551M0, false));
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R(View view) {
        boolean z5 = view instanceof Switch;
        if (z5) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f7507g1);
        }
        if (z5) {
            Switch r42 = (Switch) view;
            r42.setTextOn(this.f7500m1);
            r42.setTextOff(this.f7501n1);
            r42.setOnCheckedChangeListener(this.f7499l1);
        }
    }

    private void S(View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            R(view.findViewById(R.id.switch_widget));
            O(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(View view) {
        super.C(view);
        S(view);
    }

    public void P(CharSequence charSequence) {
        this.f7501n1 = charSequence;
        v();
    }

    public void Q(CharSequence charSequence) {
        this.f7500m1 = charSequence;
        v();
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public SwitchPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f7522j, R.attr.switchPreferenceStyle));
    }
}
