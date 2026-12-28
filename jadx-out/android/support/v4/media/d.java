package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class d {

    static class a {
        public static void a(java.lang.Object obj, android.net.Uri uri) {
            ((android.media.MediaDescription.Builder) obj).setMediaUri(uri);
        }
    }

    public static android.net.Uri a(java.lang.Object obj) {
        android.net.Uri mediaUri;
        mediaUri = ((android.media.MediaDescription) obj).getMediaUri();
        return mediaUri;
    }
}
