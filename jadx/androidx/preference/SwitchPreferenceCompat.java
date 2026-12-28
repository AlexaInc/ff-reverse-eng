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
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {

    /* renamed from: l1, reason: collision with root package name */
    private final a f7503l1;

    /* renamed from: m1, reason: collision with root package name */
    private CharSequence f7504m1;

    /* renamed from: n1, reason: collision with root package name */
    private CharSequence f7505n1;

    private class a implements CompoundButton.OnCheckedChangeListener {
        a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z5) {
            if (SwitchPreferenceCompat.this.a(Boolean.valueOf(z5))) {
                SwitchPreferenceCompat.this.K(z5);
            } else {
                compoundButton.setChecked(!z5);
            }
        }
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f7503l1 = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f7567U0, i5, i6);
        N(k.o(obtainStyledAttributes, g.f7586c1, g.f7569V0));
        M(k.o(obtainStyledAttributes, g.f7583b1, g.f7571W0));
        Q(k.o(obtainStyledAttributes, g.f7592e1, g.f7575Y0));
        P(k.o(obtainStyledAttributes, g.f7589d1, g.f7577Z0));
        L(k.b(obtainStyledAttributes, g.f7580a1, g.f7573X0, false));
        obtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void R(View view) {
        boolean z5 = view instanceof SwitchCompat;
        if (z5) {
            ((SwitchCompat) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.f7507g1);
        }
        if (z5) {
            SwitchCompat switchCompat = (SwitchCompat) view;
            switchCompat.setTextOn(this.f7504m1);
            switchCompat.setTextOff(this.f7505n1);
            switchCompat.setOnCheckedChangeListener(this.f7503l1);
        }
    }

    private void S(View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            R(view.findViewById(d.f7523a));
            O(view.findViewById(R.id.summary));
        }
    }

    @Override // androidx.preference.Preference
    protected void C(View view) {
        super.C(view);
        S(view);
    }

    public void P(CharSequence charSequence) {
        this.f7505n1 = charSequence;
        v();
    }

    public void Q(CharSequence charSequence) {
        this.f7504m1 = charSequence;
        v();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public SwitchPreferenceCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f7521i);
    }
}
