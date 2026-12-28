package l0;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2708a extends l0.c {
    public l0.C2708a f(int i9, java.nio.ByteBuffer byteBuffer) {
        g(i9, byteBuffer);
        return this;
    }

    public void g(int i9, java.nio.ByteBuffer byteBuffer) {
        c(i9, byteBuffer);
    }

    public int h(int i9) {
        int b9 = b(16);
        if (b9 != 0) {
            return this.f27466b.getInt(d(b9) + (i9 * 4));
        }
        return 0;
    }

    public int i() {
        int b9 = b(16);
        if (b9 != 0) {
            return e(b9);
        }
        return 0;
    }

    public boolean j() {
        int b9 = b(6);
        return (b9 == 0 || this.f27466b.get(b9 + this.f27465a) == 0) ? false : true;
    }

    public short k() {
        int b9 = b(14);
        if (b9 != 0) {
            return this.f27466b.getShort(b9 + this.f27465a);
        }
        return (short) 0;
    }

    public int l() {
        int b9 = b(4);
        if (b9 != 0) {
            return this.f27466b.getInt(b9 + this.f27465a);
        }
        return 0;
    }

    public short m() {
        int b9 = b(8);
        if (b9 != 0) {
            return this.f27466b.getShort(b9 + this.f27465a);
        }
        return (short) 0;
    }

    public short n() {
        int b9 = b(12);
        if (b9 != 0) {
            return this.f27466b.getShort(b9 + this.f27465a);
        }
        return (short) 0;
    }
}
