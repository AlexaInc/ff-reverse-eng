package l0;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b extends l0.c {
    public static l0.b h(java.nio.ByteBuffer byteBuffer) {
        return i(byteBuffer, new l0.b());
    }

    public static l0.b i(java.nio.ByteBuffer byteBuffer, l0.b bVar) {
        byteBuffer.order(java.nio.ByteOrder.LITTLE_ENDIAN);
        return bVar.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public l0.b f(int i9, java.nio.ByteBuffer byteBuffer) {
        g(i9, byteBuffer);
        return this;
    }

    public void g(int i9, java.nio.ByteBuffer byteBuffer) {
        c(i9, byteBuffer);
    }

    public l0.C2708a j(l0.C2708a c2708a, int i9) {
        int b9 = b(6);
        if (b9 != 0) {
            return c2708a.f(a(d(b9) + (i9 * 4)), this.f27466b);
        }
        return null;
    }

    public int k() {
        int b9 = b(6);
        if (b9 != 0) {
            return e(b9);
        }
        return 0;
    }

    public int l() {
        int b9 = b(4);
        if (b9 != 0) {
            return this.f27466b.getInt(b9 + this.f27465a);
        }
        return 0;
    }
}
