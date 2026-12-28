package a;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class X0 implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<a.X0> CREATOR = new c.C0926c0();

    /* renamed from: X, reason: collision with root package name */
    public java.lang.String f6477X;

    /* renamed from: Y, reason: collision with root package name */
    public java.lang.String f6478Y;

    /* renamed from: a, reason: collision with root package name */
    public int f6479a;

    /* renamed from: b, reason: collision with root package name */
    public java.lang.String f6480b;

    /* renamed from: c, reason: collision with root package name */
    public float f6481c;

    /* renamed from: d, reason: collision with root package name */
    public float f6482d;

    /* renamed from: e, reason: collision with root package name */
    public float f6483e;

    /* renamed from: f, reason: collision with root package name */
    public float f6484f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6485g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6486h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f6487i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6488j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f6489k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6490l;

    /* renamed from: v, reason: collision with root package name */
    public boolean f6491v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f6492w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f6493x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f6494y;

    public X0(int i9) {
        this.f6485g = false;
        this.f6486h = true;
        this.f6487i = false;
        this.f6488j = false;
        this.f6489k = true;
        this.f6490l = true;
        this.f6491v = true;
        this.f6492w = true;
        this.f6493x = false;
        this.f6494y = false;
        this.f6479a = i9;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f6479a);
        parcel.writeString(this.f6480b);
        parcel.writeFloat(this.f6481c);
        parcel.writeFloat(this.f6482d);
        parcel.writeFloat(this.f6483e);
        parcel.writeFloat(this.f6484f);
        parcel.writeByte(this.f6485g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6486h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6487i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6488j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6489k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6490l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6491v ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6492w ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6493x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f6494y ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f6477X);
        parcel.writeString(this.f6478Y);
    }

    public X0(android.os.Parcel parcel) {
        this.f6485g = false;
        this.f6486h = true;
        this.f6487i = false;
        this.f6488j = false;
        this.f6489k = true;
        this.f6490l = true;
        this.f6491v = true;
        this.f6492w = true;
        this.f6493x = false;
        this.f6494y = false;
        this.f6479a = parcel.readInt();
        this.f6480b = parcel.readString();
        this.f6481c = parcel.readFloat();
        this.f6482d = parcel.readFloat();
        this.f6483e = parcel.readFloat();
        this.f6484f = parcel.readFloat();
        this.f6485g = parcel.readByte() != 0;
        this.f6486h = parcel.readByte() != 0;
        this.f6487i = parcel.readByte() != 0;
        this.f6488j = parcel.readByte() != 0;
        this.f6489k = parcel.readByte() != 0;
        this.f6490l = parcel.readByte() != 0;
        this.f6491v = parcel.readByte() != 0;
        this.f6492w = parcel.readByte() != 0;
        this.f6493x = parcel.readByte() != 0;
        this.f6494y = parcel.readByte() != 0;
        this.f6477X = parcel.readString();
        this.f6478Y = parcel.readString();
    }
}
