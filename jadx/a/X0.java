package a;

import android.os.Parcel;
import android.os.Parcelable;
import c.C0580c0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class X0 implements Parcelable {
    public static final Parcelable.Creator<X0> CREATOR = new C0580c0();

    /* renamed from: X, reason: collision with root package name */
    public String f3678X;

    /* renamed from: Y, reason: collision with root package name */
    public String f3679Y;

    /* renamed from: a, reason: collision with root package name */
    public int f3680a;

    /* renamed from: b, reason: collision with root package name */
    public String f3681b;

    /* renamed from: c, reason: collision with root package name */
    public float f3682c;

    /* renamed from: d, reason: collision with root package name */
    public float f3683d;

    /* renamed from: e, reason: collision with root package name */
    public float f3684e;

    /* renamed from: f, reason: collision with root package name */
    public float f3685f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f3686g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3687h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f3688i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3689j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3690k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3691l;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3692v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3693w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f3694x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f3695y;

    public X0(int i5) {
        this.f3686g = false;
        this.f3687h = true;
        this.f3688i = false;
        this.f3689j = false;
        this.f3690k = true;
        this.f3691l = true;
        this.f3692v = true;
        this.f3693w = true;
        this.f3694x = false;
        this.f3695y = false;
        this.f3680a = i5;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeInt(this.f3680a);
        parcel.writeString(this.f3681b);
        parcel.writeFloat(this.f3682c);
        parcel.writeFloat(this.f3683d);
        parcel.writeFloat(this.f3684e);
        parcel.writeFloat(this.f3685f);
        parcel.writeByte(this.f3686g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3687h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3688i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3689j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3690k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3691l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3692v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3693w ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3694x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3695y ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f3678X);
        parcel.writeString(this.f3679Y);
    }

    public X0(Parcel parcel) {
        this.f3686g = false;
        this.f3687h = true;
        this.f3688i = false;
        this.f3689j = false;
        this.f3690k = true;
        this.f3691l = true;
        this.f3692v = true;
        this.f3693w = true;
        this.f3694x = false;
        this.f3695y = false;
        this.f3680a = parcel.readInt();
        this.f3681b = parcel.readString();
        this.f3682c = parcel.readFloat();
        this.f3683d = parcel.readFloat();
        this.f3684e = parcel.readFloat();
        this.f3685f = parcel.readFloat();
        this.f3686g = parcel.readByte() != 0;
        this.f3687h = parcel.readByte() != 0;
        this.f3688i = parcel.readByte() != 0;
        this.f3689j = parcel.readByte() != 0;
        this.f3690k = parcel.readByte() != 0;
        this.f3691l = parcel.readByte() != 0;
        this.f3692v = parcel.readByte() != 0;
        this.f3693w = parcel.readByte() != 0;
        this.f3694x = parcel.readByte() != 0;
        this.f3695y = parcel.readByte() != 0;
        this.f3678X = parcel.readString();
        this.f3679Y = parcel.readString();
    }
}
