package android.support.v4.media;

import android.media.MediaDescription;
import android.net.Uri;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class d {

    static class a {
        public static void a(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setMediaUri(uri);
        }
    }

    public static Uri a(Object obj) {
        Uri mediaUri;
        mediaUri = ((MediaDescription) obj).getMediaUri();
        return mediaUri;
    }
}
