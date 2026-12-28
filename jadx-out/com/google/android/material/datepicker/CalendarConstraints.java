package com.google.android.material.datepicker;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class CalendarConstraints implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.datepicker.CalendarConstraints> CREATOR = new com.google.android.material.datepicker.CalendarConstraints.a();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.material.datepicker.Month f20425a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.material.datepicker.Month f20426b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.material.datepicker.CalendarConstraints.DateValidator f20427c;

    /* renamed from: d, reason: collision with root package name */
    private com.google.android.material.datepicker.Month f20428d;

    /* renamed from: e, reason: collision with root package name */
    private final int f20429e;

    /* renamed from: f, reason: collision with root package name */
    private final int f20430f;

    /* renamed from: g, reason: collision with root package name */
    private final int f20431g;

    public interface DateValidator extends android.os.Parcelable {
        boolean v1(long j9);
    }

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.CalendarConstraints createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.datepicker.CalendarConstraints((com.google.android.material.datepicker.Month) parcel.readParcelable(com.google.android.material.datepicker.Month.class.getClassLoader()), (com.google.android.material.datepicker.Month) parcel.readParcelable(com.google.android.material.datepicker.Month.class.getClassLoader()), (com.google.android.material.datepicker.CalendarConstraints.DateValidator) parcel.readParcelable(com.google.android.material.datepicker.CalendarConstraints.DateValidator.class.getClassLoader()), (com.google.android.material.datepicker.Month) parcel.readParcelable(com.google.android.material.datepicker.Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.datepicker.CalendarConstraints[] newArray(int i9) {
            return new com.google.android.material.datepicker.CalendarConstraints[i9];
        }
    }

    public static final class b {

        /* renamed from: f, reason: collision with root package name */
        static final long f20432f = com.google.android.material.datepicker.A.a(com.google.android.material.datepicker.Month.m(1900, 0).f20453f);

        /* renamed from: g, reason: collision with root package name */
        static final long f20433g = com.google.android.material.datepicker.A.a(com.google.android.material.datepicker.Month.m(2100, 11).f20453f);

        /* renamed from: a, reason: collision with root package name */
        private long f20434a;

        /* renamed from: b, reason: collision with root package name */
        private long f20435b;

        /* renamed from: c, reason: collision with root package name */
        private java.lang.Long f20436c;

        /* renamed from: d, reason: collision with root package name */
        private int f20437d;

        /* renamed from: e, reason: collision with root package name */
        private com.google.android.material.datepicker.CalendarConstraints.DateValidator f20438e;

        b(com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
            this.f20434a = f20432f;
            this.f20435b = f20433g;
            this.f20438e = com.google.android.material.datepicker.DateValidatorPointForward.i(Long.MIN_VALUE);
            this.f20434a = calendarConstraints.f20425a.f20453f;
            this.f20435b = calendarConstraints.f20426b.f20453f;
            this.f20436c = java.lang.Long.valueOf(calendarConstraints.f20428d.f20453f);
            this.f20437d = calendarConstraints.f20429e;
            this.f20438e = calendarConstraints.f20427c;
        }

        public com.google.android.material.datepicker.CalendarConstraints a() {
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f20438e);
            com.google.android.material.datepicker.Month q9 = com.google.android.material.datepicker.Month.q(this.f20434a);
            com.google.android.material.datepicker.Month q10 = com.google.android.material.datepicker.Month.q(this.f20435b);
            com.google.android.material.datepicker.CalendarConstraints.DateValidator dateValidator = (com.google.android.material.datepicker.CalendarConstraints.DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            java.lang.Long l9 = this.f20436c;
            return new com.google.android.material.datepicker.CalendarConstraints(q9, q10, dateValidator, l9 == null ? null : com.google.android.material.datepicker.Month.q(l9.longValue()), this.f20437d, null);
        }

        public com.google.android.material.datepicker.CalendarConstraints.b b(long j9) {
            this.f20436c = java.lang.Long.valueOf(j9);
            return this;
        }
    }

    /* synthetic */ CalendarConstraints(com.google.android.material.datepicker.Month month, com.google.android.material.datepicker.Month month2, com.google.android.material.datepicker.CalendarConstraints.DateValidator dateValidator, com.google.android.material.datepicker.Month month3, int i9, com.google.android.material.datepicker.CalendarConstraints.a aVar) {
        this(month, month2, dateValidator, month3, i9);
    }

    int B() {
        return this.f20430f;
    }

    boolean C(long j9) {
        if (this.f20425a.w(1) > j9) {
            return false;
        }
        com.google.android.material.datepicker.Month month = this.f20426b;
        return j9 <= month.w(month.f20452e);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.google.android.material.datepicker.CalendarConstraints)) {
            return false;
        }
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints = (com.google.android.material.datepicker.CalendarConstraints) obj;
        return this.f20425a.equals(calendarConstraints.f20425a) && this.f20426b.equals(calendarConstraints.f20426b) && V.b.a(this.f20428d, calendarConstraints.f20428d) && this.f20429e == calendarConstraints.f20429e && this.f20427c.equals(calendarConstraints.f20427c);
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{this.f20425a, this.f20426b, this.f20428d, java.lang.Integer.valueOf(this.f20429e), this.f20427c});
    }

    com.google.android.material.datepicker.Month p(com.google.android.material.datepicker.Month month) {
        return month.compareTo(this.f20425a) < 0 ? this.f20425a : month.compareTo(this.f20426b) > 0 ? this.f20426b : month;
    }

    public com.google.android.material.datepicker.CalendarConstraints.DateValidator q() {
        return this.f20427c;
    }

    com.google.android.material.datepicker.Month r() {
        return this.f20426b;
    }

    int v() {
        return this.f20429e;
    }

    int w() {
        return this.f20431g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeParcelable(this.f20425a, 0);
        parcel.writeParcelable(this.f20426b, 0);
        parcel.writeParcelable(this.f20428d, 0);
        parcel.writeParcelable(this.f20427c, 0);
        parcel.writeInt(this.f20429e);
    }

    com.google.android.material.datepicker.Month y() {
        return this.f20428d;
    }

    com.google.android.material.datepicker.Month z() {
        return this.f20425a;
    }

    private CalendarConstraints(com.google.android.material.datepicker.Month month, com.google.android.material.datepicker.Month month2, com.google.android.material.datepicker.CalendarConstraints.DateValidator dateValidator, com.google.android.material.datepicker.Month month3, int i9) {
        j$.util.Objects.requireNonNull(month, "start cannot be null");
        j$.util.Objects.requireNonNull(month2, "end cannot be null");
        j$.util.Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f20425a = month;
        this.f20426b = month2;
        this.f20428d = month3;
        this.f20429e = i9;
        this.f20427c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new java.lang.IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new java.lang.IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i9 < 0 || i9 > com.google.android.material.datepicker.A.r().getMaximum(7)) {
            throw new java.lang.IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f20431g = month.D(month2) + 1;
        this.f20430f = (month2.f20450c - month.f20450c) + 1;
    }
}
