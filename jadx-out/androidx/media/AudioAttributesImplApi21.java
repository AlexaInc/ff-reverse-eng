package androidx.media;

@android.annotation.TargetApi(21)
/* loaded from: /home/user/ff_apk/classes.dex */
class AudioAttributesImplApi21 implements androidx.media.AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    android.media.AudioAttributes f10374a;

    /* renamed from: b, reason: collision with root package name */
    int f10375b = -1;

    AudioAttributesImplApi21() {
    }

    public boolean equals(java.lang.Object obj) {
        if (obj instanceof androidx.media.AudioAttributesImplApi21) {
            return this.f10374a.equals(((androidx.media.AudioAttributesImplApi21) obj).f10374a);
        }
        return false;
    }

    public int hashCode() {
        return this.f10374a.hashCode();
    }

    public java.lang.String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f10374a;
    }
}
