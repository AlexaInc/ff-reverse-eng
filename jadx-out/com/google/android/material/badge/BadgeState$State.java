package com.google.android.material.badge;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class BadgeState$State implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.google.android.material.badge.BadgeState$State> CREATOR = new com.google.android.material.badge.BadgeState$State.a();

    /* renamed from: W0, reason: collision with root package name */
    private java.lang.Integer f20023W0;

    /* renamed from: X, reason: collision with root package name */
    private int f20024X;

    /* renamed from: X0, reason: collision with root package name */
    private java.lang.Integer f20025X0;

    /* renamed from: Y, reason: collision with root package name */
    private java.lang.Integer f20026Y;

    /* renamed from: Y0, reason: collision with root package name */
    private java.lang.Integer f20027Y0;

    /* renamed from: Z, reason: collision with root package name */
    private java.lang.Boolean f20028Z;

    /* renamed from: Z0, reason: collision with root package name */
    private java.lang.Integer f20029Z0;

    /* renamed from: a, reason: collision with root package name */
    private int f20030a;

    /* renamed from: a1, reason: collision with root package name */
    private java.lang.Integer f20031a1;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Integer f20032b;

    /* renamed from: b1, reason: collision with root package name */
    private java.lang.Integer f20033b1;

    /* renamed from: c, reason: collision with root package name */
    private java.lang.Integer f20034c;

    /* renamed from: c1, reason: collision with root package name */
    private java.lang.Integer f20035c1;

    /* renamed from: d, reason: collision with root package name */
    private java.lang.Integer f20036d;

    /* renamed from: d1, reason: collision with root package name */
    private java.lang.Integer f20037d1;

    /* renamed from: e, reason: collision with root package name */
    private java.lang.Integer f20038e;

    /* renamed from: e1, reason: collision with root package name */
    private java.lang.Integer f20039e1;

    /* renamed from: f, reason: collision with root package name */
    private java.lang.Integer f20040f;

    /* renamed from: f1, reason: collision with root package name */
    private java.lang.Boolean f20041f1;

    /* renamed from: g, reason: collision with root package name */
    private java.lang.Integer f20042g;

    /* renamed from: h, reason: collision with root package name */
    private java.lang.Integer f20043h;

    /* renamed from: i, reason: collision with root package name */
    private int f20044i;

    /* renamed from: j, reason: collision with root package name */
    private java.lang.String f20045j;

    /* renamed from: k, reason: collision with root package name */
    private int f20046k;

    /* renamed from: l, reason: collision with root package name */
    private int f20047l;

    /* renamed from: v, reason: collision with root package name */
    private int f20048v;

    /* renamed from: w, reason: collision with root package name */
    private java.util.Locale f20049w;

    /* renamed from: x, reason: collision with root package name */
    private java.lang.CharSequence f20050x;

    /* renamed from: y, reason: collision with root package name */
    private java.lang.CharSequence f20051y;

    class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.badge.BadgeState$State createFromParcel(android.os.Parcel parcel) {
            return new com.google.android.material.badge.BadgeState$State(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.google.android.material.badge.BadgeState$State[] newArray(int i9) {
            return new com.google.android.material.badge.BadgeState$State[i9];
        }
    }

    BadgeState$State(android.os.Parcel parcel) {
        this.f20044i = com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE;
        this.f20046k = -2;
        this.f20047l = -2;
        this.f20048v = -2;
        this.f20028Z = java.lang.Boolean.TRUE;
        this.f20030a = parcel.readInt();
        this.f20032b = (java.lang.Integer) parcel.readSerializable();
        this.f20034c = (java.lang.Integer) parcel.readSerializable();
        this.f20036d = (java.lang.Integer) parcel.readSerializable();
        this.f20038e = (java.lang.Integer) parcel.readSerializable();
        this.f20040f = (java.lang.Integer) parcel.readSerializable();
        this.f20042g = (java.lang.Integer) parcel.readSerializable();
        this.f20043h = (java.lang.Integer) parcel.readSerializable();
        this.f20044i = parcel.readInt();
        this.f20045j = parcel.readString();
        this.f20046k = parcel.readInt();
        this.f20047l = parcel.readInt();
        this.f20048v = parcel.readInt();
        this.f20050x = parcel.readString();
        this.f20051y = parcel.readString();
        this.f20024X = parcel.readInt();
        this.f20026Y = (java.lang.Integer) parcel.readSerializable();
        this.f20023W0 = (java.lang.Integer) parcel.readSerializable();
        this.f20025X0 = (java.lang.Integer) parcel.readSerializable();
        this.f20027Y0 = (java.lang.Integer) parcel.readSerializable();
        this.f20029Z0 = (java.lang.Integer) parcel.readSerializable();
        this.f20031a1 = (java.lang.Integer) parcel.readSerializable();
        this.f20033b1 = (java.lang.Integer) parcel.readSerializable();
        this.f20039e1 = (java.lang.Integer) parcel.readSerializable();
        this.f20035c1 = (java.lang.Integer) parcel.readSerializable();
        this.f20037d1 = (java.lang.Integer) parcel.readSerializable();
        this.f20028Z = (java.lang.Boolean) parcel.readSerializable();
        this.f20049w = (java.util.Locale) parcel.readSerializable();
        this.f20041f1 = (java.lang.Boolean) parcel.readSerializable();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f20030a);
        parcel.writeSerializable(this.f20032b);
        parcel.writeSerializable(this.f20034c);
        parcel.writeSerializable(this.f20036d);
        parcel.writeSerializable(this.f20038e);
        parcel.writeSerializable(this.f20040f);
        parcel.writeSerializable(this.f20042g);
        parcel.writeSerializable(this.f20043h);
        parcel.writeInt(this.f20044i);
        parcel.writeString(this.f20045j);
        parcel.writeInt(this.f20046k);
        parcel.writeInt(this.f20047l);
        parcel.writeInt(this.f20048v);
        java.lang.CharSequence charSequence = this.f20050x;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        java.lang.CharSequence charSequence2 = this.f20051y;
        parcel.writeString(charSequence2 != null ? charSequence2.toString() : null);
        parcel.writeInt(this.f20024X);
        parcel.writeSerializable(this.f20026Y);
        parcel.writeSerializable(this.f20023W0);
        parcel.writeSerializable(this.f20025X0);
        parcel.writeSerializable(this.f20027Y0);
        parcel.writeSerializable(this.f20029Z0);
        parcel.writeSerializable(this.f20031a1);
        parcel.writeSerializable(this.f20033b1);
        parcel.writeSerializable(this.f20039e1);
        parcel.writeSerializable(this.f20035c1);
        parcel.writeSerializable(this.f20037d1);
        parcel.writeSerializable(this.f20028Z);
        parcel.writeSerializable(this.f20049w);
        parcel.writeSerializable(this.f20041f1);
    }
}
