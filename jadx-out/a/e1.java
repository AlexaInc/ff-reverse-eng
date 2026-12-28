package a;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class e1 implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<a.e1> CREATOR = new c.C0954q0();

    /* renamed from: X, reason: collision with root package name */
    public float f6495X;

    /* renamed from: Y, reason: collision with root package name */
    public float f6496Y;

    /* renamed from: Z, reason: collision with root package name */
    public float f6497Z;

    /* renamed from: a, reason: collision with root package name */
    public java.lang.String f6498a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6499b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f6500c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6501d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f6502e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6503f;

    /* renamed from: g, reason: collision with root package name */
    public double f6504g;

    /* renamed from: h, reason: collision with root package name */
    public java.lang.String f6505h;

    /* renamed from: i, reason: collision with root package name */
    public final java.util.LinkedList f6506i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6507j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f6508k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6509l;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6510v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6511w;

    /* renamed from: x, reason: collision with root package name */
    public c.D0 f6512x;

    /* renamed from: y, reason: collision with root package name */
    public float f6513y;

    public e1() {
        this.f6499b = false;
        this.f6500c = false;
        this.f6501d = false;
        this.f6502e = false;
        this.f6503f = false;
        this.f6504g = 0.0d;
        this.f6506i = new java.util.LinkedList();
        this.f6508k = true;
        this.f6509l = true;
        this.f6510v = false;
        this.f6511w = false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeString(this.f6498a);
        parcel.writeByte(this.f6499b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6500c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6501d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6502e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6503f ? (byte) 1 : (byte) 0);
        parcel.writeDouble(this.f6504g);
        parcel.writeString(this.f6505h);
        parcel.writeByte(this.f6507j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6508k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6509l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6510v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6511w ? (byte) 1 : (byte) 0);
        parcel.writeFloat(this.f6513y);
        parcel.writeFloat(this.f6495X);
        parcel.writeFloat(this.f6496Y);
        parcel.writeFloat(this.f6497Z);
    }

    public e1(android.os.Parcel parcel) {
        this.f6499b = false;
        this.f6500c = false;
        this.f6501d = false;
        this.f6502e = false;
        this.f6503f = false;
        this.f6504g = 0.0d;
        this.f6506i = new java.util.LinkedList();
        this.f6508k = true;
        this.f6509l = true;
        this.f6510v = false;
        this.f6511w = false;
        this.f6498a = parcel.readString();
        this.f6499b = parcel.readByte() != 0;
        this.f6500c = parcel.readByte() != 0;
        this.f6501d = parcel.readByte() != 0;
        this.f6502e = parcel.readByte() != 0;
        this.f6503f = parcel.readByte() != 0;
        this.f6504g = parcel.readDouble();
        this.f6505h = parcel.readString();
        this.f6507j = parcel.readByte() != 0;
        this.f6508k = parcel.readByte() != 0;
        this.f6509l = parcel.readByte() != 0;
        this.f6510v = parcel.readByte() != 0;
        this.f6511w = parcel.readByte() != 0;
        this.f6513y = parcel.readFloat();
        this.f6495X = parcel.readFloat();
        this.f6496Y = parcel.readFloat();
        this.f6497Z = parcel.readFloat();
    }
}
