package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
public class DateValidatorPointBackward implements com.google.android.material.datepicker.CalendarConstraints.DateValidator {
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.DateValidatorPointBackward> CREATOR = new com.google.android.material.datepicker.DateValidatorPointBackward.a();

    /* renamed from: a, reason: collision with root package name */
    private final long f20443a;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.DateValidatorPointBackward createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.datepicker.DateValidatorPointBackward(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.DateValidatorPointBackward[] newArray(int i9) {
            return new com.google.android.material.datepicker.DateValidatorPointBackward[i9];
        }
    }

    /* synthetic */ DateValidatorPointBackward(long j9, com.google.android.material.datepicker.DateValidatorPointBackward.a aVar) {
        this(j9);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof com.google.android.material.datepicker.DateValidatorPointBackward) && this.f20443a == ((com.google.android.material.datepicker.DateValidatorPointBackward) obj).f20443a;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{java.lang.Long.valueOf(this.f20443a)});
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean v1(long j9) {
        return j9 <= this.f20443a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeLong(this.f20443a);
    }

    private DateValidatorPointBackward(long j9) {
        this.f20443a = j9;
    }
}
