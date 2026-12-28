package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DropDownPreference extends androidx.preference.ListPreference {

    /* renamed from: r1, reason: collision with root package name */
    private final android.content.Context f10388r1;

    /* renamed from: s1, reason: collision with root package name */
    private final android.widget.ArrayAdapter f10389s1;

    /* renamed from: t1, reason: collision with root package name */
    private android.widget.Spinner f10390t1;

    /* renamed from: u1, reason: collision with root package name */
    private final android.widget.AdapterView.OnItemSelectedListener f10391u1;

    class a implements android.widget.AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(android.widget.AdapterView adapterView, android.view.View view, int i9, long j9) {
            if (i9 >= 0) {
                java.lang.String charSequence = androidx.preference.DropDownPreference.this.M()[i9].toString();
                if (charSequence.equals(androidx.preference.DropDownPreference.this.N()) || !androidx.preference.DropDownPreference.this.a(charSequence)) {
                    return;
                }
                androidx.preference.DropDownPreference.this.P(charSequence);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(android.widget.AdapterView adapterView) {
        }
    }

    public DropDownPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, androidx.preference.c.f10481c);
    }

    private void R() {
        this.f10389s1.clear();
        if (K() != null) {
            for (java.lang.CharSequence charSequence : K()) {
                this.f10389s1.add(charSequence.toString());
            }
        }
    }

    protected android.widget.ArrayAdapter Q() {
        return new android.widget.ArrayAdapter(this.f10388r1, android.R.layout.simple_spinner_dropdown_item);
    }

    @Override // androidx.preference.Preference
    protected void v() {
        super.v();
        android.widget.ArrayAdapter arrayAdapter = this.f10389s1;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected void x() {
        this.f10390t1.performClick();
    }

    public DropDownPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public DropDownPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f10391u1 = new androidx.preference.DropDownPreference.a();
        this.f10388r1 = context;
        this.f10389s1 = Q();
        R();
    }
}
