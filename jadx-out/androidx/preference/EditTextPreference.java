package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class EditTextPreference extends androidx.preference.DialogPreference {

    /* renamed from: m1, reason: collision with root package name */
    private java.lang.String f10393m1;

    private static class SavedState extends androidx.preference.Preference.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.preference.EditTextPreference.SavedState> CREATOR = new androidx.preference.EditTextPreference.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        java.lang.String f10394a;

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.preference.EditTextPreference.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.preference.EditTextPreference.SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.preference.EditTextPreference.SavedState[] newArray(int i9) {
                return new androidx.preference.EditTextPreference.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel) {
            super(parcel);
            this.f10394a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f10394a);
        }
    }

    public static final class a implements androidx.preference.Preference.b {

        /* renamed from: a, reason: collision with root package name */
        private static androidx.preference.EditTextPreference.a f10395a;

        private a() {
        }

        public static androidx.preference.EditTextPreference.a b() {
            if (f10395a == null) {
                f10395a = new androidx.preference.EditTextPreference.a();
            }
            return f10395a;
        }

        @Override // androidx.preference.Preference.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.lang.CharSequence a(androidx.preference.EditTextPreference editTextPreference) {
            return android.text.TextUtils.isEmpty(editTextPreference.J()) ? editTextPreference.c().getString(androidx.preference.f.f10491a) : editTextPreference.J();
        }
    }

    public EditTextPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10591v, i9, i10);
        int i11 = androidx.preference.g.f10593w;
        if (L.k.b(obtainStyledAttributes, i11, i11, false)) {
            G(androidx.preference.EditTextPreference.a.b());
        }
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public boolean H() {
        return android.text.TextUtils.isEmpty(this.f10393m1) || super.H();
    }

    public java.lang.String J() {
        return this.f10393m1;
    }

    @Override // androidx.preference.Preference
    protected java.lang.Object z(android.content.res.TypedArray typedArray, int i9) {
        return typedArray.getString(i9);
    }

    public EditTextPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public EditTextPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, L.k.a(context, androidx.preference.c.f10482d, android.R.attr.editTextPreferenceStyle));
    }
}
