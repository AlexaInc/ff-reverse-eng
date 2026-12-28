package androidx.media;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class AudioAttributesImplBase implements AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    int f7410a = 0;

    /* renamed from: b, reason: collision with root package name */
    int f7411b = 0;

    /* renamed from: c, reason: collision with root package name */
    int f7412c = 0;

    /* renamed from: d, reason: collision with root package name */
    int f7413d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f7411b;
    }

    public int b() {
        int i5 = this.f7412c;
        int c5 = c();
        if (c5 == 6) {
            i5 |= 4;
        } else if (c5 == 7) {
            i5 |= 1;
        }
        return i5 & 273;
    }

    public int c() {
        int i5 = this.f7413d;
        return i5 != -1 ? i5 : AudioAttributesCompat.a(false, this.f7412c, this.f7410a);
    }

    public int d() {
        return this.f7410a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesImplBase)) {
            return false;
        }
        AudioAttributesImplBase audioAttributesImplBase = (AudioAttributesImplBase) obj;
        return this.f7411b == audioAttributesImplBase.a() && this.f7412c == audioAttributesImplBase.b() && this.f7410a == audioAttributesImplBase.d() && this.f7413d == audioAttributesImplBase.f7413d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7411b), Integer.valueOf(this.f7412c), Integer.valueOf(this.f7410a), Integer.valueOf(this.f7413d)});
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioAttributesCompat:");
        if (this.f7413d != -1) {
            sb.append(" stream=");
            sb.append(this.f7413d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(AudioAttributesCompat.b(this.f7410a));
        sb.append(" content=");
        sb.append(this.f7411b);
        sb.append(" flags=0x");
        sb.append(Integer.toHexString(this.f7412c).toUpperCase());
        return sb.toString();
    }
}
