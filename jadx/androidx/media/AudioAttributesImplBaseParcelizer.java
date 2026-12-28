package androidx.media;

import androidx.versionedparcelable.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f7410a = aVar.p(audioAttributesImplBase.f7410a, 1);
        audioAttributesImplBase.f7411b = aVar.p(audioAttributesImplBase.f7411b, 2);
        audioAttributesImplBase.f7412c = aVar.p(audioAttributesImplBase.f7412c, 3);
        audioAttributesImplBase.f7413d = aVar.p(audioAttributesImplBase.f7413d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.x(false, false);
        aVar.F(audioAttributesImplBase.f7410a, 1);
        aVar.F(audioAttributesImplBase.f7411b, 2);
        aVar.F(audioAttributesImplBase.f7412c, 3);
        aVar.F(audioAttributesImplBase.f7413d, 4);
    }
}
