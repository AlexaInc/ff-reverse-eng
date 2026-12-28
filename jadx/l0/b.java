package l0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b extends c {
    public static b h(ByteBuffer byteBuffer) {
        return i(byteBuffer, new b());
    }

    public static b i(ByteBuffer byteBuffer, b bVar) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return bVar.f(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public b f(int i5, ByteBuffer byteBuffer) {
        g(i5, byteBuffer);
        return this;
    }

    public void g(int i5, ByteBuffer byteBuffer) {
        c(i5, byteBuffer);
    }

    public C1975a j(C1975a c1975a, int i5) {
        int b5 = b(6);
        if (b5 != 0) {
            return c1975a.f(a(d(b5) + (i5 * 4)), this.f20651b);
        }
        return null;
    }

    public int k() {
        int b5 = b(6);
        if (b5 != 0) {
            return e(b5);
        }
        return 0;
    }

    public int l() {
        int b5 = b(4);
        if (b5 != 0) {
            return this.f20651b.getInt(b5 + this.f20650a);
        }
        return 0;
    }
}
