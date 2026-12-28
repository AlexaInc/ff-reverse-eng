package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
class MediaBrowserCompat$ItemReceiver extends android.support.v4.os.ResultReceiver {
    @Override // android.support.v4.os.ResultReceiver
    protected void i(int i9, android.os.Bundle bundle) {
        android.support.v4.media.session.MediaSessionCompat.a(bundle);
        if (i9 != 0) {
            throw null;
        }
        if (bundle == null) {
            throw null;
        }
        if (!bundle.containsKey("media_item")) {
            throw null;
        }
        android.os.Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof android.support.v4.media.MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
