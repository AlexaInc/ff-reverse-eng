package androidx.media;

import androidx.versionedparcelable.a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(a aVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.f7407a = (AudioAttributesImpl) aVar.v(audioAttributesCompat.f7407a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, a aVar) {
        aVar.x(false, false);
        aVar.M(audioAttributesCompat.f7407a, 1);
    }
}
