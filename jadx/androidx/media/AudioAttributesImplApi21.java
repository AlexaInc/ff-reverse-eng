package androidx.media;

import android.annotation.TargetApi;
import android.media.AudioAttributes;

@TargetApi(21)
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    AudioAttributes f7408a;

    /* renamed from: b, reason: collision with root package name */
    int f7409b = -1;

    AudioAttributesImplApi21() {
    }

    public boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f7408a.equals(((AudioAttributesImplApi21) obj).f7408a);
        }
        return false;
    }

    public int hashCode() {
        return this.f7408a.hashCode();
    }

    public String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f7408a;
    }
}
