package a;

import android.os.Parcel;
import android.os.Parcelable;
import c.C0608q0;
import c.D0;
import java.util.LinkedList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e1 implements Parcelable {
    public static final Parcelable.Creator<e1> CREATOR = new C0608q0();

    /* renamed from: X, reason: collision with root package name */
    public float f3696X;

    /* renamed from: Y, reason: collision with root package name */
    public float f3697Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f3698Z;

    /* renamed from: a, reason: collision with root package name */
    public String f3699a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3700b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3701c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3702d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f3703e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f3704f;

    /* renamed from: g, reason: collision with root package name */
    public double f3705g;

    /* renamed from: h, reason: collision with root package name */
    public String f3706h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f3707i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3708j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f3709k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3710l;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3711v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3712w;

    /* renamed from: x, reason: collision with root package name */
    public D0 f3713x;

    /* renamed from: y, reason: collision with root package name */
    public float f3714y;

    public e1() {
        this.f3700b = false;
        this.f3701c = false;
        this.f3702d = false;
        this.f3703e = false;
        this.f3704f = false;
        this.f3705g = 0.0d;
        this.f3707i = new LinkedList();
        this.f3709k = true;
        this.f3710l = true;
        this.f3711v = false;
        this.f3712w = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        parcel.writeString(this.f3699a);
        parcel.writeByte(this.f3700b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3701c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3702d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3703e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3704f ? (byte) 1 : (byte) 0);
        parcel.writeDouble(this.f3705g);
        parcel.writeString(this.f3706h);
        parcel.writeByte(this.f3708j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3709k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3710l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3711v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f3712w ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.f3714y);
        parcel.writeFloat(this.f3696X);
        parcel.writeFloat(this.f3697Y);
        parcel.writeFloat(this.f3698Z);
    }

    public e1(Parcel parcel) {
        this.f3700b = false;
        this.f3701c = false;
        this.f3702d = false;
        this.f3703e = false;
        this.f3704f = false;
        this.f3705g = 0.0d;
        this.f3707i = new LinkedList();
        this.f3709k = true;
        this.f3710l = true;
        this.f3711v = false;
        this.f3712w = false;
        this.f3699a = parcel.readString();
        this.f3700b = parcel.readByte() != 0;
        this.f3701c = parcel.readByte() != 0;
        this.f3702d = parcel.readByte() != 0;
        this.f3703e = parcel.readByte() != 0;
        this.f3704f = parcel.readByte() != 0;
        this.f3705g = parcel.readDouble();
        this.f3706h = parcel.readString();
        this.f3708j = parcel.readByte() != 0;
        this.f3709k = parcel.readByte() != 0;
        this.f3710l = parcel.readByte() != 0;
        this.f3711v = parcel.readByte() != 0;
        this.f3712w = parcel.readByte() != 0;
        this.f3714y = parcel.readFloat();
        this.f3696X = parcel.readFloat();
        this.f3697Y = parcel.readFloat();
        this.f3698Z = parcel.readFloat();
    }
}
