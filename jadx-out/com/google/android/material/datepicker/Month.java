package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
final class Month implements java.lang.Comparable<com.google.android.material.datepicker.Month>, android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.Month> CREATOR = new com.google.android.material.datepicker.Month.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Calendar f20448a;

    /* renamed from: b, reason: collision with root package name */
    final int f20449b;

    /* renamed from: c, reason: collision with root package name */
    final int f20450c;

    /* renamed from: d, reason: collision with root package name */
    final int f20451d;

    /* renamed from: e, reason: collision with root package name */
    final int f20452e;

    /* renamed from: f, reason: collision with root package name */
    final long f20453f;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.String f20454g;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.Month createFromParcel(android.os.Parcel parcel) {
            return com.google.android.material.datepicker.Month.m(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.Month[] newArray(int i9) {
            return new com.google.android.material.datepicker.Month[i9];
        }
    }

    private Month(java.util.Calendar calendar) {
        calendar.set(5, 1);
        java.util.Calendar f9 = com.google.android.material.datepicker.A.f(calendar);
        this.f20448a = f9;
        this.f20449b = f9.get(2);
        this.f20450c = f9.get(1);
        this.f20451d = f9.getMaximum(7);
        this.f20452e = f9.getActualMaximum(5);
        this.f20453f = f9.getTimeInMillis();
    }

    static com.google.android.material.datepicker.Month m(int i9, int i10) {
        java.util.Calendar r9 = com.google.android.material.datepicker.A.r();
        r9.set(1, i9);
        r9.set(2, i10);
        return new com.google.android.material.datepicker.Month(r9);
    }

    static com.google.android.material.datepicker.Month q(long j9) {
        java.util.Calendar r9 = com.google.android.material.datepicker.A.r();
        r9.setTimeInMillis(j9);
        return new com.google.android.material.datepicker.Month(r9);
    }

    static com.google.android.material.datepicker.Month r() {
        return new com.google.android.material.datepicker.Month(com.google.android.material.datepicker.A.p());
    }

    long B() {
        return this.f20448a.getTimeInMillis();
    }

    com.google.android.material.datepicker.Month C(int i9) {
        java.util.Calendar f9 = com.google.android.material.datepicker.A.f(this.f20448a);
        f9.add(2, i9);
        return new com.google.android.material.datepicker.Month(f9);
    }

    int D(com.google.android.material.datepicker.Month month) {
        if (this.f20448a instanceof java.util.GregorianCalendar) {
            return ((month.f20450c - this.f20450c) * 12) + (month.f20449b - this.f20449b);
        }
        throw new java.lang.IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.material.datepicker.Month)) {
            return false;
        }
        com.google.android.material.datepicker.Month month = (com.google.android.material.datepicker.Month) obj;
        return this.f20449b == month.f20449b && this.f20450c == month.f20450c;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{java.lang.Integer.valueOf(this.f20449b), java.lang.Integer.valueOf(this.f20450c)});
    }

    @Override // java.lang.Comparable
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public int compareTo(com.google.android.material.datepicker.Month month) {
        return this.f20448a.compareTo(month.f20448a);
    }

    int v(int i9) {
        int i10 = this.f20448a.get(7);
        if (i9 <= 0) {
            i9 = this.f20448a.getFirstDayOfWeek();
        }
        int i11 = i10 - i9;
        return i11 < 0 ? i11 + this.f20451d : i11;
    }

    long w(int i9) {
        java.util.Calendar f9 = com.google.android.material.datepicker.A.f(this.f20448a);
        f9.set(5, i9);
        return f9.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f20450c);
        parcel.writeInt(this.f20449b);
    }

    int y(long j9) {
        java.util.Calendar f9 = com.google.android.material.datepicker.A.f(this.f20448a);
        f9.setTimeInMillis(j9);
        return f9.get(5);
    }

    java.lang.String z() {
        if (this.f20454g == null) {
            this.f20454g = com.google.android.material.datepicker.j.l(this.f20448a.getTimeInMillis());
        }
        return this.f20454g;
    }
}
