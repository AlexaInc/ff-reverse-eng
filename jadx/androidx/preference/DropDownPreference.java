package androidx.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class DropDownPreference extends ListPreference {

    /* renamed from: r1, reason: collision with root package name */
    private final Context f7422r1;

    /* renamed from: s1, reason: collision with root package name */
    private final ArrayAdapter f7423s1;

    /* renamed from: t1, reason: collision with root package name */
    private Spinner f7424t1;

    /* renamed from: u1, reason: collision with root package name */
    private final AdapterView.OnItemSelectedListener f7425u1;

    class a implements AdapterView.OnItemSelectedListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i5, long j5) {
            if (i5 >= 0) {
                String charSequence = DropDownPreference.this.M()[i5].toString();
                if (charSequence.equals(DropDownPreference.this.N()) || !DropDownPreference.this.a(charSequence)) {
                    return;
                }
                DropDownPreference.this.P(charSequence);
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    public DropDownPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, c.f7515c);
    }

    private void R() {
        this.f7423s1.clear();
        if (K() != null) {
            for (CharSequence charSequence : K()) {
                this.f7423s1.add(charSequence.toString());
            }
        }
    }

    protected ArrayAdapter Q() {
        return new ArrayAdapter(this.f7422r1, R.layout.simple_spinner_dropdown_item);
    }

    @Override // androidx.preference.Preference
    protected void v() {
        super.v();
        ArrayAdapter arrayAdapter = this.f7423s1;
        if (arrayAdapter != null) {
            arrayAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    protected void x() {
        this.f7424t1.performClick();
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f7425u1 = new a();
        this.f7422r1 = context;
        this.f7423s1 = Q();
        R();
    }
}
