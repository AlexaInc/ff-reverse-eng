package androidx.media;

/* loaded from: /home/user/ff_apk/classes.dex */
class AudioAttributesImplBase implements androidx.media.AudioAttributesImpl {

    /* renamed from: a, reason: collision with root package name */
    int f10376a = 0;

    /* renamed from: b, reason: collision with root package name */
    int f10377b = 0;

    /* renamed from: c, reason: collision with root package name */
    int f10378c = 0;

    /* renamed from: d, reason: collision with root package name */
    int f10379d = -1;

    AudioAttributesImplBase() {
    }

    public int a() {
        return this.f10377b;
    }

    public int b() {
        int i9 = this.f10378c;
        int c9 = c();
        if (c9 == 6) {
            i9 |= 4;
        } else if (c9 == 7) {
            i9 |= 1;
        }
        return i9 & 273;
    }

    public int c() {
        int i9 = this.f10379d;
        return i9 != -1 ? i9 : androidx.media.AudioAttributesCompat.a(false, this.f10378c, this.f10376a);
    }

    public int d() {
        return this.f10376a;
    }

    public boolean equals(java.lang.Object obj) {
        if (!(obj instanceof androidx.media.AudioAttributesImplBase)) {
            return false;
        }
        androidx.media.AudioAttributesImplBase audioAttributesImplBase = (androidx.media.AudioAttributesImplBase) obj;
        return this.f10377b == audioAttributesImplBase.a() && this.f10378c == audioAttributesImplBase.b() && this.f10376a == audioAttributesImplBase.d() && this.f10379d == audioAttributesImplBase.f10379d;
    }

    public int hashCode() {
        return java.util.Arrays.hashCode(new java.lang.Object[]{java.lang.Integer.valueOf(this.f10377b), java.lang.Integer.valueOf(this.f10378c), java.lang.Integer.valueOf(this.f10376a), java.lang.Integer.valueOf(this.f10379d)});
    }

    public java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("AudioAttributesCompat:");
        if (this.f10379d != -1) {
            sb.append(" stream=");
            sb.append(this.f10379d);
            sb.append(" derived");
        }
        sb.append(" usage=");
        sb.append(androidx.media.AudioAttributesCompat.b(this.f10376a));
        sb.append(" content=");
        sb.append(this.f10377b);
        sb.append(" flags=0x");
        sb.append(java.lang.Integer.toHexString(this.f10378c).toUpperCase());
        return sb.toString();
    }
}
