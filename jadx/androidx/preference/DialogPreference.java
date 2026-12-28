package androidx.preference;

import L.k;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class DialogPreference extends Preference {

    /* renamed from: g1, reason: collision with root package name */
    private CharSequence f7416g1;

    /* renamed from: h1, reason: collision with root package name */
    private CharSequence f7417h1;

    /* renamed from: i1, reason: collision with root package name */
    private Drawable f7418i1;

    /* renamed from: j1, reason: collision with root package name */
    private CharSequence f7419j1;

    /* renamed from: k1, reason: collision with root package name */
    private CharSequence f7420k1;

    /* renamed from: l1, reason: collision with root package name */
    private int f7421l1;

    public DialogPreference(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f7599i, i5, i6);
        String o5 = k.o(obtainStyledAttributes, g.f7619s, g.f7601j);
        this.f7416g1 = o5;
        if (o5 == null) {
            this.f7416g1 = r();
        }
        this.f7417h1 = k.o(obtainStyledAttributes, g.f7617r, g.f7603k);
        this.f7418i1 = k.c(obtainStyledAttributes, g.f7613p, g.f7605l);
        this.f7419j1 = k.o(obtainStyledAttributes, g.f7623u, g.f7607m);
        this.f7420k1 = k.o(obtainStyledAttributes, g.f7621t, g.f7609n);
        this.f7421l1 = k.n(obtainStyledAttributes, g.f7615q, g.f7611o, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected void x() {
        l();
        throw null;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public DialogPreference(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, k.a(context, c.f7514b, R.attr.dialogPreferenceStyle));
    }
}
