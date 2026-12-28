package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ListPreference extends androidx.preference.DialogPreference {

    /* renamed from: m1, reason: collision with root package name */
    private java.lang.CharSequence[] f10396m1;

    /* renamed from: n1, reason: collision with root package name */
    private java.lang.CharSequence[] f10397n1;

    /* renamed from: o1, reason: collision with root package name */
    private java.lang.String f10398o1;

    /* renamed from: p1, reason: collision with root package name */
    private java.lang.String f10399p1;

    /* renamed from: q1, reason: collision with root package name */
    private boolean f10400q1;

    private static class SavedState extends androidx.preference.Preference.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.preference.ListPreference.SavedState> CREATOR = new androidx.preference.ListPreference.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        java.lang.String f10401a;

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.preference.ListPreference.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.preference.ListPreference.SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.preference.ListPreference.SavedState[] newArray(int i9) {
                return new androidx.preference.ListPreference.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel) {
            super(parcel);
            this.f10401a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeString(this.f10401a);
        }
    }

    public static final class a implements androidx.preference.Preference.b {

        /* renamed from: a, reason: collision with root package name */
        private static androidx.preference.ListPreference.a f10402a;

        private a() {
        }

        public static androidx.preference.ListPreference.a b() {
            if (f10402a == null) {
                f10402a = new androidx.preference.ListPreference.a();
            }
            return f10402a;
        }

        @Override // androidx.preference.Preference.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public java.lang.CharSequence a(androidx.preference.ListPreference listPreference) {
            return android.text.TextUtils.isEmpty(listPreference.L()) ? listPreference.c().getString(androidx.preference.f.f10491a) : listPreference.L();
        }
    }

    public ListPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10595x, i9, i10);
        this.f10396m1 = L.k.q(obtainStyledAttributes, androidx.preference.g.f10492A, androidx.preference.g.f10597y);
        this.f10397n1 = L.k.q(obtainStyledAttributes, androidx.preference.g.f10494B, androidx.preference.g.f10599z);
        int i11 = androidx.preference.g.f10496C;
        if (L.k.b(obtainStyledAttributes, i11, i11, false)) {
            G(androidx.preference.ListPreference.a.b());
        }
        obtainStyledAttributes.recycle();
        android.content.res.TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10508I, i9, i10);
        this.f10399p1 = L.k.o(obtainStyledAttributes2, androidx.preference.g.f10582q0, androidx.preference.g.f10524Q);
        obtainStyledAttributes2.recycle();
    }

    private int O() {
        return J(this.f10398o1);
    }

    public int J(java.lang.String str) {
        java.lang.CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f10397n1) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (android.text.TextUtils.equals(this.f10397n1[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public java.lang.CharSequence[] K() {
        return this.f10396m1;
    }

    public java.lang.CharSequence L() {
        java.lang.CharSequence[] charSequenceArr;
        int O9 = O();
        if (O9 < 0 || (charSequenceArr = this.f10396m1) == null) {
            return null;
        }
        return charSequenceArr[O9];
    }

    public java.lang.CharSequence[] M() {
        return this.f10397n1;
    }

    public java.lang.String N() {
        return this.f10398o1;
    }

    public void P(java.lang.String str) {
        boolean equals = android.text.TextUtils.equals(this.f10398o1, str);
        if (equals && this.f10400q1) {
            return;
        }
        this.f10398o1 = str;
        this.f10400q1 = true;
        F(str);
        if (equals) {
            return;
        }
        v();
    }

    @Override // androidx.preference.Preference
    public java.lang.CharSequence m() {
        if (q() != null) {
            return q().a(this);
        }
        java.lang.CharSequence L9 = L();
        java.lang.CharSequence m9 = super.m();
        java.lang.String str = this.f10399p1;
        if (str != null) {
            if (L9 == null) {
                L9 = "";
            }
            java.lang.String format = java.lang.String.format(str, L9);
            if (!android.text.TextUtils.equals(format, m9)) {
                android.util.Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return format;
            }
        }
        return m9;
    }

    @Override // androidx.preference.Preference
    protected java.lang.Object z(android.content.res.TypedArray typedArray, int i9) {
        return typedArray.getString(i9);
    }

    public ListPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public ListPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, L.k.a(context, androidx.preference.c.f10480b, android.R.attr.dialogPreferenceStyle));
    }
}
