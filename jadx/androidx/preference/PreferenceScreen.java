package androidx.preference;

import L.k;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PreferenceScreen extends PreferenceGroup {

    /* renamed from: o1, reason: collision with root package name */
    private boolean f7481o1;

    public PreferenceScreen(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, k.a(context, c.f7518f, R.attr.preferenceScreenStyle));
        this.f7481o1 = true;
    }

    @Override // androidx.preference.Preference
    protected void x() {
        if (f() == null && e() == null && K() != 0) {
            l();
            throw null;
        }
    }
}
