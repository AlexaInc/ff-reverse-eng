package com.google.android.material.timepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
class TimeModel implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.timepicker.TimeModel> CREATOR = new com.google.android.material.timepicker.TimeModel.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.material.timepicker.c f21181a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.material.timepicker.c f21182b;

    /* renamed from: c, reason: collision with root package name */
    final int f21183c;

    /* renamed from: d, reason: collision with root package name */
    int f21184d;

    /* renamed from: e, reason: collision with root package name */
    int f21185e;

    /* renamed from: f, reason: collision with root package name */
    int f21186f;

    /* renamed from: g, reason: collision with root package name */
    int f21187g;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.timepicker.TimeModel createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.timepicker.TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.timepicker.TimeModel[] newArray(int i9) {
            return new com.google.android.material.timepicker.TimeModel[i9];
        }
    }

    public TimeModel(int i9, int i10, int i11, int i12) {
        this.f21184d = i9;
        this.f21185e = i10;
        this.f21186f = i11;
        this.f21183c = i12;
        this.f21187g = m(i9);
        this.f21181a = new com.google.android.material.timepicker.c(59);
        this.f21182b = new com.google.android.material.timepicker.c(i12 == 1 ? 23 : 12);
    }

    public static java.lang.String i(android.content.res.Resources resources, java.lang.CharSequence charSequence) {
        return l(resources, charSequence, "%02d");
    }

    public static java.lang.String l(android.content.res.Resources resources, java.lang.CharSequence charSequence, java.lang.String str) {
        try {
            return java.lang.String.format(resources.getConfiguration().locale, str, java.lang.Integer.valueOf(java.lang.Integer.parseInt(java.lang.String.valueOf(charSequence))));
        } catch (java.lang.NumberFormatException unused) {
            return null;
        }
    }

    private static int m(int i9) {
        return i9 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.material.timepicker.TimeModel)) {
            return false;
        }
        com.google.android.material.timepicker.TimeModel timeModel = (com.google.android.material.timepicker.TimeModel) obj;
        return this.f21184d == timeModel.f21184d && this.f21185e == timeModel.f21185e && this.f21183c == timeModel.f21183c && this.f21186f == timeModel.f21186f;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{java.lang.Integer.valueOf(this.f21183c), java.lang.Integer.valueOf(this.f21184d), java.lang.Integer.valueOf(this.f21185e), java.lang.Integer.valueOf(this.f21186f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f21184d);
        parcel.writeInt(this.f21185e);
        parcel.writeInt(this.f21186f);
        parcel.writeInt(this.f21183c);
    }

    protected TimeModel(android.os.Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
