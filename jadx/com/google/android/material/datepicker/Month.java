package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Calendar f17365a;

    /* renamed from: b, reason: collision with root package name */
    final int f17366b;

    /* renamed from: c, reason: collision with root package name */
    final int f17367c;

    /* renamed from: d, reason: collision with root package name */
    final int f17368d;

    /* renamed from: e, reason: collision with root package name */
    final int f17369e;

    /* renamed from: f, reason: collision with root package name */
    final long f17370f;

    /* renamed from: g, reason: collision with root package name */
    private String f17371g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(Parcel parcel) {
            return Month.m(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i5) {
            return new Month[i5];
        }
    }

    private Month(Calendar calendar) {
        calendar.set(5, 1);
        Calendar f5 = A.f(calendar);
        this.f17365a = f5;
        this.f17366b = f5.get(2);
        this.f17367c = f5.get(1);
        this.f17368d = f5.getMaximum(7);
        this.f17369e = f5.getActualMaximum(5);
        this.f17370f = f5.getTimeInMillis();
    }

    static Month m(int i5, int i6) {
        Calendar r5 = A.r();
        r5.set(1, i5);
        r5.set(2, i6);
        return new Month(r5);
    }

    static Month q(long j5) {
        Calendar r5 = A.r();
        r5.setTimeInMillis(j5);
        return new Month(r5);
    }

    static Month r() {
        return new Month(A.p());
    }

    long B() {
        return this.f17365a.getTimeInMillis();
    }

    Month C(int i5) {
        Calendar f5 = A.f(this.f17365a);
        f5.add(2, i5);
        return new Month(f5);
    }

    int D(Month month) {
        if (this.f17365a instanceof GregorianCalendar) {
            return ((month.f17367c - this.f17367c) * 12) + (month.f17366b - this.f17366b);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f17366b == month.f17366b && this.f17367c == month.f17367c;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f17366b), Integer.valueOf(this.f17367c)});
    }

    @Override // java.lang.Comparable
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public int compareTo(Month month) {
        return this.f17365a.compareTo(month.f17365a);
    }

    int v(int i5) {
        int i6 = this.f17365a.get(7);
        if (i5 <= 0) {
            i5 = this.f17365a.getFirstDayOfWeek();
        }
        int i7 = i6 - i5;
        return i7 < 0 ? i7 + this.f17368d : i7;
    }

    long w(int i5) {
        Calendar f5 = A.f(this.f17365a);
        f5.set(5, i5);
        return f5.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f17367c);
        parcel.writeInt(this.f17366b);
    }

    int y(long j5) {
        Calendar f5 = A.f(this.f17365a);
        f5.setTimeInMillis(j5);
        return f5.get(5);
    }

    String z() {
        if (this.f17371g == null) {
            this.f17371g = j.l(this.f17365a.getTimeInMillis());
        }
        return this.f17371g;
    }
}
