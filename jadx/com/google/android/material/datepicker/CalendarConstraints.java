package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import j$.util.Objects;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Month f17342a;

    /* renamed from: b, reason: collision with root package name */
    private final Month f17343b;

    /* renamed from: c, reason: collision with root package name */
    private final DateValidator f17344c;

    /* renamed from: d, reason: collision with root package name */
    private Month f17345d;

    /* renamed from: e, reason: collision with root package name */
    private final int f17346e;

    /* renamed from: f, reason: collision with root package name */
    private final int f17347f;

    /* renamed from: g, reason: collision with root package name */
    private final int f17348g;

    public interface DateValidator extends Parcelable {
        boolean v1(long j5);
    }

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i5) {
            return new CalendarConstraints[i5];
        }
    }

    public static final class b {

        /* renamed from: f, reason: collision with root package name */
        static final long f17349f = A.a(Month.m(1900, 0).f17370f);

        /* renamed from: g, reason: collision with root package name */
        static final long f17350g = A.a(Month.m(2100, 11).f17370f);

        /* renamed from: a, reason: collision with root package name */
        private long f17351a;

        /* renamed from: b, reason: collision with root package name */
        private long f17352b;

        /* renamed from: c, reason: collision with root package name */
        private Long f17353c;

        /* renamed from: d, reason: collision with root package name */
        private int f17354d;

        /* renamed from: e, reason: collision with root package name */
        private DateValidator f17355e;

        b(CalendarConstraints calendarConstraints) {
            this.f17351a = f17349f;
            this.f17352b = f17350g;
            this.f17355e = DateValidatorPointForward.i(Long.MIN_VALUE);
            this.f17351a = calendarConstraints.f17342a.f17370f;
            this.f17352b = calendarConstraints.f17343b.f17370f;
            this.f17353c = Long.valueOf(calendarConstraints.f17345d.f17370f);
            this.f17354d = calendarConstraints.f17346e;
            this.f17355e = calendarConstraints.f17344c;
        }

        public CalendarConstraints a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f17355e);
            Month q5 = Month.q(this.f17351a);
            Month q6 = Month.q(this.f17352b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l5 = this.f17353c;
            return new CalendarConstraints(q5, q6, dateValidator, l5 == null ? null : Month.q(l5.longValue()), this.f17354d, null);
        }

        public b b(long j5) {
            this.f17353c = Long.valueOf(j5);
            return this;
        }
    }

    /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i5, a aVar) {
        this(month, month2, dateValidator, month3, i5);
    }

    int B() {
        return this.f17347f;
    }

    boolean C(long j5) {
        if (this.f17342a.w(1) > j5) {
            return false;
        }
        Month month = this.f17343b;
        return j5 <= month.w(month.f17369e);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f17342a.equals(calendarConstraints.f17342a) && this.f17343b.equals(calendarConstraints.f17343b) && V.b.a(this.f17345d, calendarConstraints.f17345d) && this.f17346e == calendarConstraints.f17346e && this.f17344c.equals(calendarConstraints.f17344c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17342a, this.f17343b, this.f17345d, Integer.valueOf(this.f17346e), this.f17344c});
    }

    Month p(Month month) {
        return month.compareTo(this.f17342a) < 0 ? this.f17342a : month.compareTo(this.f17343b) > 0 ? this.f17343b : month;
    }

    public DateValidator q() {
        return this.f17344c;
    }

    Month r() {
        return this.f17343b;
    }

    int v() {
        return this.f17346e;
    }

    int w() {
        return this.f17348g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeParcelable(this.f17342a, 0);
        parcel.writeParcelable(this.f17343b, 0);
        parcel.writeParcelable(this.f17345d, 0);
        parcel.writeParcelable(this.f17344c, 0);
        parcel.writeInt(this.f17346e);
    }

    Month y() {
        return this.f17345d;
    }

    Month z() {
        return this.f17342a;
    }

    private CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i5) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f17342a = month;
        this.f17343b = month2;
        this.f17345d = month3;
        this.f17346e = i5;
        this.f17344c = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i5 < 0 || i5 > A.r().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f17348g = month.D(month2) + 1;
        this.f17347f = (month2.f17367c - month.f17367c) + 1;
    }
}
