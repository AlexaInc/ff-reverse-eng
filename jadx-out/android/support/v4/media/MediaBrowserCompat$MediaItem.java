package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public class MediaBrowserCompat$MediaItem implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.MediaBrowserCompat$MediaItem> CREATOR = new android.support.v4.media.MediaBrowserCompat$MediaItem.a();

    /* renamed from: a, reason: collision with root package name */
    private final int f6929a;

    /* renamed from: b, reason: collision with root package name */
    private final android.support.v4.media.MediaDescriptionCompat f6930b;

    static class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.MediaBrowserCompat$MediaItem createFromParcel(android.os.Parcel parcel) {
            return new android.support.v4.media.MediaBrowserCompat$MediaItem(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.MediaBrowserCompat$MediaItem[] newArray(int i9) {
            return new android.support.v4.media.MediaBrowserCompat$MediaItem[i9];
        }
    }

    MediaBrowserCompat$MediaItem(android.os.Parcel parcel) {
        this.f6929a = parcel.readInt();
        this.f6930b = android.support.v4.media.MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public java.lang.String toString() {
        return "MediaItem{mFlags=" + this.f6929a + ", mDescription=" + this.f6930b + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeInt(this.f6929a);
        this.f6930b.writeToParcel(parcel, i9);
    }
}
