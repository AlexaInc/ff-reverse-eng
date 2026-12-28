package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class MediaMetadataCompat implements android.os.Parcelable {
    public static final android.os.Parcelable.Creator<android.support.v4.media.MediaMetadataCompat> CREATOR;

    /* renamed from: b, reason: collision with root package name */
    static final y.C3465a f6948b;

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String[] f6949c;

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String[] f6950d;

    /* renamed from: e, reason: collision with root package name */
    private static final java.lang.String[] f6951e;

    /* renamed from: a, reason: collision with root package name */
    final android.os.Bundle f6952a;

    static class a implements android.os.Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.MediaMetadataCompat createFromParcel(android.os.Parcel parcel) {
            return new android.support.v4.media.MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public android.support.v4.media.MediaMetadataCompat[] newArray(int i9) {
            return new android.support.v4.media.MediaMetadataCompat[i9];
        }
    }

    static {
        y.C3465a c3465a = new y.C3465a();
        f6948b = c3465a;
        c3465a.put("android.media.metadata.TITLE", 1);
        c3465a.put("android.media.metadata.ARTIST", 1);
        c3465a.put("android.media.metadata.DURATION", 0);
        c3465a.put("android.media.metadata.ALBUM", 1);
        c3465a.put("android.media.metadata.AUTHOR", 1);
        c3465a.put("android.media.metadata.WRITER", 1);
        c3465a.put("android.media.metadata.COMPOSER", 1);
        c3465a.put("android.media.metadata.COMPILATION", 1);
        c3465a.put("android.media.metadata.DATE", 1);
        c3465a.put("android.media.metadata.YEAR", 0);
        c3465a.put("android.media.metadata.GENRE", 1);
        c3465a.put("android.media.metadata.TRACK_NUMBER", 0);
        c3465a.put("android.media.metadata.NUM_TRACKS", 0);
        c3465a.put("android.media.metadata.DISC_NUMBER", 0);
        c3465a.put("android.media.metadata.ALBUM_ARTIST", 1);
        c3465a.put("android.media.metadata.ART", 2);
        c3465a.put("android.media.metadata.ART_URI", 1);
        c3465a.put("android.media.metadata.ALBUM_ART", 2);
        c3465a.put("android.media.metadata.ALBUM_ART_URI", 1);
        c3465a.put("android.media.metadata.USER_RATING", 3);
        c3465a.put("android.media.metadata.RATING", 3);
        c3465a.put("android.media.metadata.DISPLAY_TITLE", 1);
        c3465a.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c3465a.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c3465a.put("android.media.metadata.DISPLAY_ICON", 2);
        c3465a.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c3465a.put("android.media.metadata.MEDIA_ID", 1);
        c3465a.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c3465a.put("android.media.metadata.MEDIA_URI", 1);
        c3465a.put("android.media.metadata.ADVERTISEMENT", 0);
        c3465a.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        f6949c = new java.lang.String[]{"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};
        f6950d = new java.lang.String[]{"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};
        f6951e = new java.lang.String[]{"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
        CREATOR = new android.support.v4.media.MediaMetadataCompat.a();
    }

    MediaMetadataCompat(android.os.Parcel parcel) {
        this.f6952a = parcel.readBundle(android.support.v4.media.session.MediaSessionCompat.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        parcel.writeBundle(this.f6952a);
    }
}
