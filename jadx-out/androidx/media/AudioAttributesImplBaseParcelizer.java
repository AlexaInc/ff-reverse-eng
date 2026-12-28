package androidx.media;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static androidx.media.AudioAttributesImplBase read(androidx.versionedparcelable.a aVar) {
        androidx.media.AudioAttributesImplBase audioAttributesImplBase = new androidx.media.AudioAttributesImplBase();
        audioAttributesImplBase.f10376a = aVar.p(audioAttributesImplBase.f10376a, 1);
        audioAttributesImplBase.f10377b = aVar.p(audioAttributesImplBase.f10377b, 2);
        audioAttributesImplBase.f10378c = aVar.p(audioAttributesImplBase.f10378c, 3);
        audioAttributesImplBase.f10379d = aVar.p(audioAttributesImplBase.f10379d, 4);
        return audioAttributesImplBase;
    }

    public static void write(androidx.media.AudioAttributesImplBase audioAttributesImplBase, androidx.versionedparcelable.a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f10376a, 1);
        aVar.F(audioAttributesImplBase.f10377b, 2);
        aVar.F(audioAttributesImplBase.f10378c, 3);
        aVar.F(audioAttributesImplBase.f10379d, 4);
    }
}
