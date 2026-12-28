package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class PreferenceScreen extends androidx.preference.PreferenceGroup {

    /* renamed from: o1, reason: collision with root package name */
    private boolean f10447o1;

    public PreferenceScreen(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        super(context, attributeSet, L.k.a(context, androidx.preference.c.f10484f, android.R.attr.preferenceScreenStyle));
        this.f10447o1 = true;
    }

    @Override // androidx.preference.Preference
    protected void x() {
        if (f() == null && e() == null && K() != 0) {
            l();
            throw null;
        }
    }
}
