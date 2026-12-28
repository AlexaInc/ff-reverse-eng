package androidx.versionedparcelable;

/* loaded from: /home/user/ff_apk/classes.dex */
class b extends androidx.versionedparcelable.a {

    /* renamed from: d, reason: collision with root package name */
    private final android.util.SparseIntArray f11545d;

    /* renamed from: e, reason: collision with root package name */
    private final android.os.Parcel f11546e;

    /* renamed from: f, reason: collision with root package name */
    private final int f11547f;

    /* renamed from: g, reason: collision with root package name */
    private final int f11548g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f11549h;

    /* renamed from: i, reason: collision with root package name */
    private int f11550i;

    /* renamed from: j, reason: collision with root package name */
    private int f11551j;

    /* renamed from: k, reason: collision with root package name */
    private int f11552k;

    b(android.os.Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new y.C3465a(), new y.C3465a(), new y.C3465a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f11546e.writeInt(-1);
        } else {
            this.f11546e.writeInt(bArr.length);
            this.f11546e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(java.lang.CharSequence charSequence) {
        android.text.TextUtils.writeToParcel(charSequence, this.f11546e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i9) {
        this.f11546e.writeInt(i9);
    }

    @Override // androidx.versionedparcelable.a
    public void G(android.os.Parcelable parcelable) {
        this.f11546e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(java.lang.String str) {
        this.f11546e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i9 = this.f11550i;
        if (i9 >= 0) {
            int i10 = this.f11545d.get(i9);
            int dataPosition = this.f11546e.dataPosition();
            this.f11546e.setDataPosition(i10);
            this.f11546e.writeInt(dataPosition - i10);
            this.f11546e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected androidx.versionedparcelable.a b() {
        android.os.Parcel parcel = this.f11546e;
        int dataPosition = parcel.dataPosition();
        int i9 = this.f11551j;
        if (i9 == this.f11547f) {
            i9 = this.f11548g;
        }
        return new androidx.versionedparcelable.b(parcel, dataPosition, i9, this.f11549h + "  ", this.f11542a, this.f11543b, this.f11544c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f11546e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int readInt = this.f11546e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f11546e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected java.lang.CharSequence k() {
        return (java.lang.CharSequence) android.text.TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f11546e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i9) {
        while (this.f11551j < this.f11548g) {
            int i10 = this.f11552k;
            if (i10 == i9) {
                return true;
            }
            if (java.lang.String.valueOf(i10).compareTo(java.lang.String.valueOf(i9)) > 0) {
                return false;
            }
            this.f11546e.setDataPosition(this.f11551j);
            int readInt = this.f11546e.readInt();
            this.f11552k = this.f11546e.readInt();
            this.f11551j += readInt;
        }
        return this.f11552k == i9;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f11546e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public android.os.Parcelable q() {
        return this.f11546e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public java.lang.String s() {
        return this.f11546e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i9) {
        a();
        this.f11550i = i9;
        this.f11545d.put(i9, this.f11546e.dataPosition());
        E(0);
        E(i9);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z9) {
        this.f11546e.writeInt(z9 ? 1 : 0);
    }

    private b(android.os.Parcel parcel, int i9, int i10, java.lang.String str, y.C3465a c3465a, y.C3465a c3465a2, y.C3465a c3465a3) {
        super(c3465a, c3465a2, c3465a3);
        this.f11545d = new android.util.SparseIntArray();
        this.f11550i = -1;
        this.f11552k = -1;
        this.f11546e = parcel;
        this.f11547f = i9;
        this.f11548g = i10;
        this.f11551j = i9;
        this.f11549h = str;
    }
}
