package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
class MediaBrowserCompat$SearchResultReceiver extends android.support.v4.os.ResultReceiver {
    @Override // android.support.v4.os.ResultReceiver
    protected void i(int i9, android.os.Bundle bundle) {
        android.support.v4.media.session.MediaSessionCompat.a(bundle);
        if (i9 != 0) {
            throw null;
        }
        if (bundle == null) {
            throw null;
        }
        if (!bundle.containsKey("search_results")) {
            throw null;
        }
        android.os.Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
        if (parcelableArray == null) {
            throw null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (android.os.Parcelable parcelable : parcelableArray) {
            arrayList.add((android.support.v4.media.MediaBrowserCompat$MediaItem) parcelable);
        }
        throw null;
    }
}
