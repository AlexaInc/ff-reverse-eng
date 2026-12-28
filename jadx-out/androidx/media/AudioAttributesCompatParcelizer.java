package androidx.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static androidx.media.AudioAttributesCompat read(androidx.versionedparcelable.a aVar) {
        androidx.media.AudioAttributesCompat audioAttributesCompat = new androidx.media.AudioAttributesCompat();
        audioAttributesCompat.f10373a = (androidx.media.AudioAttributesImpl) aVar.v(audioAttributesCompat.f10373a, 1);
        return audioAttributesCompat;
    }

    public static void write(androidx.media.AudioAttributesCompat audioAttributesCompat, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.M(audioAttributesCompat.f10373a, 1);
    }
}
