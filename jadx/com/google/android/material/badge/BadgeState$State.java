package com.google.android.material.badge;

import android.os.Parcel;
import android.os.Parcelable;
import com.appff.haptic.base.Utils;
import java.util.Locale;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class BadgeState$State implements Parcelable {
    public static final Parcelable.Creator<BadgeState$State> CREATOR = new a();

    /* renamed from: W0, reason: collision with root package name */
    private Integer f16940W0;

    /* renamed from: X, reason: collision with root package name */
    private int f16941X;

    /* renamed from: X0, reason: collision with root package name */
    private Integer f16942X0;

    /* renamed from: Y, reason: collision with root package name */
    private Integer f16943Y;

    /* renamed from: Y0, reason: collision with root package name */
    private Integer f16944Y0;

    /* renamed from: Z, reason: collision with root package name */
    private Boolean f16945Z;

    /* renamed from: Z0, reason: collision with root package name */
    private Integer f16946Z0;

    /* renamed from: a, reason: collision with root package name */
    private int f16947a;

    /* renamed from: a1, reason: collision with root package name */
    private Integer f16948a1;

    /* renamed from: b, reason: collision with root package name */
    private Integer f16949b;

    /* renamed from: b1, reason: collision with root package name */
    private Integer f16950b1;

    /* renamed from: c, reason: collision with root package name */
    private Integer f16951c;

    /* renamed from: c1, reason: collision with root package name */
    private Integer f16952c1;

    /* renamed from: d, reason: collision with root package name */
    private Integer f16953d;

    /* renamed from: d1, reason: collision with root package name */
    private Integer f16954d1;

    /* renamed from: e, reason: collision with root package name */
    private Integer f16955e;

    /* renamed from: e1, reason: collision with root package name */
    private Integer f16956e1;

    /* renamed from: f, reason: collision with root package name */
    private Integer f16957f;

    /* renamed from: f1, reason: collision with root package name */
    private Boolean f16958f1;

    /* renamed from: g, reason: collision with root package name */
    private Integer f16959g;

    /* renamed from: h, reason: collision with root package name */
    private Integer f16960h;

    /* renamed from: i, reason: collision with root package name */
    private int f16961i;

    /* renamed from: j, reason: collision with root package name */
    private String f16962j;

    /* renamed from: k, reason: collision with root package name */
    private int f16963k;

    /* renamed from: l, reason: collision with root package name */
    private int f16964l;

    /* renamed from: v, reason: collision with root package name */
    private int f16965v;

    /* renamed from: w, reason: collision with root package name */
    private Locale f16966w;

    /* renamed from: x, reason: collision with root package name */
    private CharSequence f16967x;

    /* renamed from: y, reason: collision with root package name */
    private CharSequence f16968y;

    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BadgeState$State createFromParcel(Parcel parcel) {
            return new BadgeState$State(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BadgeState$State[] newArray(int i5) {
            return new BadgeState$State[i5];
        }
    }

    BadgeState$State(Parcel parcel) {
        this.f16961i = Utils.MAX_STRENGTH_VALUE;
        this.f16963k = -2;
        this.f16964l = -2;
        this.f16965v = -2;
        this.f16945Z = Boolean.TRUE;
        this.f16947a = parcel.readInt();
        this.f16949b = (Integer) parcel.readSerializable();
        this.f16951c = (Integer) parcel.readSerializable();
        this.f16953d = (Integer) parcel.readSerializable();
        this.f16955e = (Integer) parcel.readSerializable();
        this.f16957f = (Integer) parcel.readSerializable();
        this.f16959g = (Integer) parcel.readSerializable();
        this.f16960h = (Integer) parcel.readSerializable();
        this.f16961i = parcel.readInt();
        this.f16962j = parcel.readString();
        this.f16963k = parcel.readInt();
        this.f16964l = parcel.readInt();
        this.f16965v = parcel.readInt();
        this.f16967x = parcel.readString();
        this.f16968y = parcel.readString();
        this.f16941X = parcel.readInt();
        this.f16943Y = (Integer) parcel.readSerializable();
        this.f16940W0 = (Integer) parcel.readSerializable();
        this.f16942X0 = (Integer) parcel.readSerializable();
        this.f16944Y0 = (Integer) parcel.readSerializable();
        this.f16946Z0 = (Integer) parcel.readSerializable();
        this.f16948a1 = (Integer) parcel.readSerializable();
        this.f16950b1 = (Integer) parcel.readSerializable();
        this.f16956e1 = (Integer) parcel.readSerializable();
        this.f16952c1 = (Integer) parcel.readSerializable();
        this.f16954d1 = (Integer) parcel.readSerializable();
        this.f16945Z = (Boolean) parcel.readSerializable();
        this.f16966w = (Locale) parcel.readSerializable();
        this.f16958f1 = (Boolean) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f16947a);
        parcel.writeSerializable(this.f16949b);
        parcel.writeSerializable(this.f16951c);
        parcel.writeSerializable(this.f16953d);
        parcel.writeSerializable(this.f16955e);
        parcel.writeSerializable(this.f16957f);
        parcel.writeSerializable(this.f16959g);
        parcel.writeSerializable(this.f16960h);
        parcel.writeInt(this.f16961i);
        parcel.writeString(this.f16962j);
        parcel.writeInt(this.f16963k);
        parcel.writeInt(this.f16964l);
        parcel.writeInt(this.f16965v);
        CharSequence charSequence = this.f16967x;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        CharSequence charSequence2 = this.f16968y;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f16941X);
        parcel.writeSerializable(this.f16943Y);
        parcel.writeSerializable(this.f16940W0);
        parcel.writeSerializable(this.f16942X0);
        parcel.writeSerializable(this.f16944Y0);
        parcel.writeSerializable(this.f16946Z0);
        parcel.writeSerializable(this.f16948a1);
        parcel.writeSerializable(this.f16950b1);
        parcel.writeSerializable(this.f16956e1);
        parcel.writeSerializable(this.f16952c1);
        parcel.writeSerializable(this.f16954d1);
        parcel.writeSerializable(this.f16945Z);
        parcel.writeSerializable(this.f16966w);
        parcel.writeSerializable(this.f16958f1);
    }
}
