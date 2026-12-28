package l0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f27465a;

    /* renamed from: b, reason: collision with root package name */
    protected java.nio.ByteBuffer f27466b;

    /* renamed from: c, reason: collision with root package name */
    private int f27467c;

    /* renamed from: d, reason: collision with root package name */
    private int f27468d;

    /* renamed from: e, reason: collision with root package name */
    l0.d f27469e = l0.d.a();

    protected int a(int i9) {
        return i9 + this.f27466b.getInt(i9);
    }

    protected int b(int i9) {
        if (i9 < this.f27468d) {
            return this.f27466b.getShort(this.f27467c + i9);
        }
        return 0;
    }

    protected void c(int i9, java.nio.ByteBuffer byteBuffer) {
        this.f27466b = byteBuffer;
        if (byteBuffer == null) {
            this.f27465a = 0;
            this.f27467c = 0;
            this.f27468d = 0;
        } else {
            this.f27465a = i9;
            int i10 = i9 - byteBuffer.getInt(i9);
            this.f27467c = i10;
            this.f27468d = this.f27466b.getShort(i10);
        }
    }

    protected int d(int i9) {
        int i10 = i9 + this.f27465a;
        return i10 + this.f27466b.getInt(i10) + 4;
    }

    protected int e(int i9) {
        int i10 = i9 + this.f27465a;
        return this.f27466b.getInt(i10 + this.f27466b.getInt(i10));
    }
}
