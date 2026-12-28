package j$.util.stream;

/* renamed from: j$.util.stream.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes2.dex */
public abstract class AbstractC2164c {

    /* renamed from: a, reason: collision with root package name */
    public final int f25716a;

    /* renamed from: b, reason: collision with root package name */
    public int f25717b;

    /* renamed from: c, reason: collision with root package name */
    public int f25718c;

    /* renamed from: d, reason: collision with root package name */
    public long[] f25719d;

    public abstract void clear();

    public AbstractC2164c() {
        this.f25716a = 4;
    }

    public AbstractC2164c(int i9) {
        if (i9 < 0) {
            throw new java.lang.IllegalArgumentException("Illegal Capacity: " + i9);
        }
        this.f25716a = java.lang.Math.max(4, 32 - java.lang.Integer.numberOfLeadingZeros(i9 - 1));
    }

    public final long count() {
        int i9 = this.f25718c;
        if (i9 == 0) {
            return this.f25717b;
        }
        return this.f25719d[i9] + this.f25717b;
    }
}
