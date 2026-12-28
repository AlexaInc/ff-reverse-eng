package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DateValidatorPointForward implements com.google.android.material.datepicker.CalendarConstraints.DateValidator {
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.DateValidatorPointForward> CREATOR = new com.google.android.material.datepicker.DateValidatorPointForward.a();

    /* renamed from: a, reason: collision with root package name */
    private final long f20444a;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.DateValidatorPointForward createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.datepicker.DateValidatorPointForward(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.DateValidatorPointForward[] newArray(int i9) {
            return new com.google.android.material.datepicker.DateValidatorPointForward[i9];
        }
    }

    /* synthetic */ DateValidatorPointForward(long j9, com.google.android.material.datepicker.DateValidatorPointForward.a aVar) {
        this(j9);
    }

    public static com.google.android.material.datepicker.DateValidatorPointForward i(long j9) {
        return new com.google.android.material.datepicker.DateValidatorPointForward(j9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.google.android.material.datepicker.DateValidatorPointForward) && this.f20444a == ((com.google.android.material.datepicker.DateValidatorPointForward) obj).f20444a;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{java.lang.Long.valueOf(this.f20444a)});
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean v1(long j9) {
        return j9 >= this.f20444a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeLong(this.f20444a);
    }

    private DateValidatorPointForward(long j9) {
        this.f20444a = j9;
    }
}
