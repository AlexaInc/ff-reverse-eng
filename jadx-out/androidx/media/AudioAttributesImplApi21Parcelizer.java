package androidx.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static androidx.media.AudioAttributesImplApi21 read(androidx.versionedparcelable.a aVar) {
        androidx.media.AudioAttributesImplApi21 audioAttributesImplApi21 = new androidx.media.AudioAttributesImplApi21();
        audioAttributesImplApi21.f10374a = (android.media.AudioAttributes) aVar.r(audioAttributesImplApi21.f10374a, 1);
        audioAttributesImplApi21.f10375b = aVar.p(audioAttributesImplApi21.f10375b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(androidx.media.AudioAttributesImplApi21 audioAttributesImplApi21, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.H(audioAttributesImplApi21.f10374a, 1);
        aVar.F(audioAttributesImplApi21.f10375b, 2);
    }
}
