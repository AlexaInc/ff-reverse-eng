package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class b extends a {

    /* renamed from: d, reason: collision with root package name */
    private final SparseIntArray f8579d;

    /* renamed from: e, reason: collision with root package name */
    private final Parcel f8580e;

    /* renamed from: f, reason: collision with root package name */
    private final int f8581f;

    /* renamed from: g, reason: collision with root package name */
    private final int f8582g;

    /* renamed from: h, reason: collision with root package name */
    private final String f8583h;

    /* renamed from: i, reason: collision with root package name */
    private int f8584i;

    /* renamed from: j, reason: collision with root package name */
    private int f8585j;

    /* renamed from: k, reason: collision with root package name */
    private int f8586k;

    b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C2504a(), new C2504a(), new C2504a());
    }

    @Override // androidx.versionedparcelable.a
    public void A(byte[] bArr) {
        if (bArr == null) {
            this.f8580e.writeInt(-1);
        } else {
            this.f8580e.writeInt(bArr.length);
            this.f8580e.writeByteArray(bArr);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected void C(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.f8580e, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void E(int i5) {
        this.f8580e.writeInt(i5);
    }

    @Override // androidx.versionedparcelable.a
    public void G(Parcelable parcelable) {
        this.f8580e.writeParcelable(parcelable, 0);
    }

    @Override // androidx.versionedparcelable.a
    public void I(String str) {
        this.f8580e.writeString(str);
    }

    @Override // androidx.versionedparcelable.a
    public void a() {
        int i5 = this.f8584i;
        if (i5 >= 0) {
            int i6 = this.f8579d.get(i5);
            int dataPosition = this.f8580e.dataPosition();
            this.f8580e.setDataPosition(i6);
            this.f8580e.writeInt(dataPosition - i6);
            this.f8580e.setDataPosition(dataPosition);
        }
    }

    @Override // androidx.versionedparcelable.a
    protected a b() {
        Parcel parcel = this.f8580e;
        int dataPosition = parcel.dataPosition();
        int i5 = this.f8585j;
        if (i5 == this.f8581f) {
            i5 = this.f8582g;
        }
        return new b(parcel, dataPosition, i5, this.f8583h + "  ", this.f8576a, this.f8577b, this.f8578c);
    }

    @Override // androidx.versionedparcelable.a
    public boolean g() {
        return this.f8580e.readInt() != 0;
    }

    @Override // androidx.versionedparcelable.a
    public byte[] i() {
        int readInt = this.f8580e.readInt();
        if (readInt < 0) {
            return null;
        }
        byte[] bArr = new byte[readInt];
        this.f8580e.readByteArray(bArr);
        return bArr;
    }

    @Override // androidx.versionedparcelable.a
    protected CharSequence k() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.f8580e);
    }

    @Override // androidx.versionedparcelable.a
    public boolean m(int i5) {
        while (this.f8585j < this.f8582g) {
            int i6 = this.f8586k;
            if (i6 == i5) {
                return true;
            }
            if (String.valueOf(i6).compareTo(String.valueOf(i5)) > 0) {
                return false;
            }
            this.f8580e.setDataPosition(this.f8585j);
            int readInt = this.f8580e.readInt();
            this.f8586k = this.f8580e.readInt();
            this.f8585j += readInt;
        }
        return this.f8586k == i5;
    }

    @Override // androidx.versionedparcelable.a
    public int o() {
        return this.f8580e.readInt();
    }

    @Override // androidx.versionedparcelable.a
    public Parcelable q() {
        return this.f8580e.readParcelable(getClass().getClassLoader());
    }

    @Override // androidx.versionedparcelable.a
    public String s() {
        return this.f8580e.readString();
    }

    @Override // androidx.versionedparcelable.a
    public void w(int i5) {
        a();
        this.f8584i = i5;
        this.f8579d.put(i5, this.f8580e.dataPosition());
        E(0);
        E(i5);
    }

    @Override // androidx.versionedparcelable.a
    public void y(boolean z5) {
        this.f8580e.writeInt(z5 ? 1 : 0);
    }

    private b(Parcel parcel, int i5, int i6, String str, C2504a c2504a, C2504a c2504a2, C2504a c2504a3) {
        super(c2504a, c2504a2, c2504a3);
        this.f8579d = new SparseIntArray();
        this.f8584i = -1;
        this.f8586k = -1;
        this.f8580e = parcel;
        this.f8581f = i5;
        this.f8582g = i6;
        this.f8585j = i5;
        this.f8583h = str;
    }
}
