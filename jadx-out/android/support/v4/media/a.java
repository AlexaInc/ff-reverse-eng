package android.support.v4.media;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class a {

    /* renamed from: android.support.v4.media.a$a, reason: collision with other inner class name */
    static class C0140a {
        public static java.lang.Object a(java.lang.Object obj) {
            return ((android.media.MediaDescription.Builder) obj).build();
        }

        public static java.lang.Object b() {
            return new android.media.MediaDescription.Builder();
        }

        public static void c(java.lang.Object obj, java.lang.CharSequence charSequence) {
            ((android.media.MediaDescription.Builder) obj).setDescription(charSequence);
        }

        public static void d(java.lang.Object obj, android.os.Bundle bundle) {
            ((android.media.MediaDescription.Builder) obj).setExtras(bundle);
        }

        public static void e(java.lang.Object obj, android.graphics.Bitmap bitmap) {
            ((android.media.MediaDescription.Builder) obj).setIconBitmap(bitmap);
        }

        public static void f(java.lang.Object obj, android.net.Uri uri) {
            ((android.media.MediaDescription.Builder) obj).setIconUri(uri);
        }

        public static void g(java.lang.Object obj, java.lang.String str) {
            ((android.media.MediaDescription.Builder) obj).setMediaId(str);
        }

        public static void h(java.lang.Object obj, java.lang.CharSequence charSequence) {
            ((android.media.MediaDescription.Builder) obj).setSubtitle(charSequence);
        }

        public static void i(java.lang.Object obj, java.lang.CharSequence charSequence) {
            ((android.media.MediaDescription.Builder) obj).setTitle(charSequence);
        }
    }

    public static java.lang.Object a(android.os.Parcel parcel) {
        return android.media.MediaDescription.CREATOR.createFromParcel(parcel);
    }

    public static java.lang.CharSequence b(java.lang.Object obj) {
        return ((android.media.MediaDescription) obj).getDescription();
    }

    public static android.os.Bundle c(java.lang.Object obj) {
        return ((android.media.MediaDescription) obj).getExtras();
    }

    public static android.graphics.Bitmap d(java.lang.Object obj) {
        return ((android.media.MediaDescription) obj).getIconBitmap();
    }

    public static android.net.Uri e(java.lang.Object obj) {
        return ((android.media.MediaDescription) obj).getIconUri();
    }

    public static java.lang.String f(java.lang.Object obj) {
        return ((android.media.MediaDescription) obj).getMediaId();
    }

    public static java.lang.CharSequence g(java.lang.Object obj) {
        return ((android.media.MediaDescription) obj).getSubtitle();
    }

    public static java.lang.CharSequence h(java.lang.Object obj) {
        return ((android.media.MediaDescription) obj).getTitle();
    }

    public static void i(java.lang.Object obj, android.os.Parcel parcel, int i9) {
        ((android.media.MediaDescription) obj).writeToParcel(parcel, i9);
    }
}
