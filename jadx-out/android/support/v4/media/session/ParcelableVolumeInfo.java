package android.support.v4.media.session;

/* loaded from: /home/user/ff_apk/classes.dex */
public class ParcelableVolumeInfo implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.session.ParcelableVolumeInfo> CREATOR = new android.support.v4.media.session.ParcelableVolumeInfo.a();

    /* renamed from: a, reason: collision with root package name */
    public int f6962a;

    /* renamed from: b, reason: collision with root package name */
    public int f6963b;

    /* renamed from: c, reason: collision with root package name */
    public int f6964c;

    /* renamed from: d, reason: collision with root package name */
    public int f6965d;

    /* renamed from: e, reason: collision with root package name */
    public int f6966e;

    static class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.session.ParcelableVolumeInfo createFromParcel(android.os.Parcel parcel) {
            return new android.support.v4.media.session.ParcelableVolumeInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.session.ParcelableVolumeInfo[] newArray(int i9) {
            return new android.support.v4.media.session.ParcelableVolumeInfo[i9];
        }
    }

    public ParcelableVolumeInfo(android.os.Parcel parcel) {
        this.f6962a = parcel.readInt();
        this.f6964c = parcel.readInt();
        this.f6965d = parcel.readInt();
        this.f6966e = parcel.readInt();
        this.f6963b = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f6962a);
        parcel.writeInt(this.f6964c);
        parcel.writeInt(this.f6965d);
        parcel.writeInt(this.f6966e);
        parcel.writeInt(this.f6963b);
    }
}
