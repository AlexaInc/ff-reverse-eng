package androidx.preference;

/* loaded from: /home/user/ff_apk/classes.dex */
public class MultiSelectListPreference extends androidx.preference.DialogPreference {

    /* renamed from: m1, reason: collision with root package name */
    private java.lang.CharSequence[] f10403m1;

    /* renamed from: n1, reason: collision with root package name */
    private java.lang.CharSequence[] f10404n1;

    /* renamed from: o1, reason: collision with root package name */
    private java.util.Set f10405o1;

    private static class SavedState extends androidx.preference.Preference.BaseSavedState {
        public static final android.os.Parcelable.Creator<androidx.preference.MultiSelectListPreference.SavedState> CREATOR = new androidx.preference.MultiSelectListPreference.SavedState.a();

        /* renamed from: a, reason: collision with root package name */
        java.util.Set f10406a;

        class a implements android.os.Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public androidx.preference.MultiSelectListPreference.SavedState createFromParcel(android.os.Parcel parcel) {
                return new androidx.preference.MultiSelectListPreference.SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public androidx.preference.MultiSelectListPreference.SavedState[] newArray(int i9) {
                return new androidx.preference.MultiSelectListPreference.SavedState[i9];
            }
        }

        SavedState(android.os.Parcel parcel) {
            super(parcel);
            int readInt = parcel.readInt();
            this.f10406a = new java.util.HashSet();
            java.lang.String[] strArr = new java.lang.String[readInt];
            parcel.readStringArray(strArr);
            java.util.Collections.addAll(this.f10406a, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(android.os.Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeInt(this.f10406a.size());
            java.util.Set set = this.f10406a;
            parcel.writeStringArray((java.lang.String[]) set.toArray(new java.lang.String[set.size()]));
        }
    }

    public MultiSelectListPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.f10405o1 = new java.util.HashSet();
        android.content.res.TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.preference.g.f10498D, i9, i10);
        this.f10403m1 = L.k.q(obtainStyledAttributes, androidx.preference.g.f10504G, androidx.preference.g.f10500E);
        this.f10404n1 = L.k.q(obtainStyledAttributes, androidx.preference.g.f10506H, androidx.preference.g.f10502F);
        obtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    protected java.lang.Object z(android.content.res.TypedArray typedArray, int i9) {
        java.lang.CharSequence[] textArray = typedArray.getTextArray(i9);
        java.util.HashSet hashSet = new java.util.HashSet();
        for (java.lang.CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    public MultiSelectListPreference(android.content.Context context, android.util.AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    public MultiSelectListPreference(@androidx.annotation.NonNull android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, L.k.a(context, androidx.preference.c.f10480b, android.R.attr.dialogPreferenceStyle));
    }
}
