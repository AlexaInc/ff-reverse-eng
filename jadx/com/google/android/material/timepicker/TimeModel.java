package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final c f18098a;

    /* renamed from: b, reason: collision with root package name */
    private final c f18099b;

    /* renamed from: c, reason: collision with root package name */
    final int f18100c;

    /* renamed from: d, reason: collision with root package name */
    int f18101d;

    /* renamed from: e, reason: collision with root package name */
    int f18102e;

    /* renamed from: f, reason: collision with root package name */
    int f18103f;

    /* renamed from: g, reason: collision with root package name */
    int f18104g;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i5) {
            return new TimeModel[i5];
        }
    }

    public TimeModel(int i5, int i6, int i7, int i8) {
        this.f18101d = i5;
        this.f18102e = i6;
        this.f18103f = i7;
        this.f18100c = i8;
        this.f18104g = m(i5);
        this.f18098a = new c(59);
        this.f18099b = new c(i8 == 1 ? 23 : 12);
    }

    public static String i(Resources resources, CharSequence charSequence) {
        return l(resources, charSequence, "%02d");
    }

    public static String l(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static int m(int i5) {
        return i5 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f18101d == timeModel.f18101d && this.f18102e == timeModel.f18102e && this.f18100c == timeModel.f18100c && this.f18103f == timeModel.f18103f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f18100c), Integer.valueOf(this.f18101d), Integer.valueOf(this.f18102e), Integer.valueOf(this.f18103f)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f18101d);
        parcel.writeInt(this.f18102e);
        parcel.writeInt(this.f18103f);
        parcel.writeInt(this.f18100c);
    }

    protected TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
