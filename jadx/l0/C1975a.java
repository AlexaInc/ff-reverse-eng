package l0;

import java.nio.ByteBuffer;

/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1975a extends c {
    public C1975a f(int i5, ByteBuffer byteBuffer) {
        g(i5, byteBuffer);
        return this;
    }

    public void g(int i5, ByteBuffer byteBuffer) {
        c(i5, byteBuffer);
    }

    public int h(int i5) {
        int b5 = b(16);
        if (b5 != 0) {
            return this.f20651b.getInt(d(b5) + (i5 * 4));
        }
        return 0;
    }

    public int i() {
        int b5 = b(16);
        if (b5 != 0) {
            return e(b5);
        }
        return 0;
    }

    public boolean j() {
        int b5 = b(6);
        return (b5 == 0 || this.f20651b.get(b5 + this.f20650a) == 0) ? false : true;
    }

    public short k() {
        int b5 = b(14);
        if (b5 != 0) {
            return this.f20651b.getShort(b5 + this.f20650a);
        }
        return (short) 0;
    }

    public int l() {
        int b5 = b(4);
        if (b5 != 0) {
            return this.f20651b.getInt(b5 + this.f20650a);
        }
        return 0;
    }

    public short m() {
        int b5 = b(8);
        if (b5 != 0) {
            return this.f20651b.getShort(b5 + this.f20650a);
        }
        return (short) 0;
    }

    public short n() {
        int b5 = b(12);
        if (b5 != 0) {
            return this.f20651b.getShort(b5 + this.f20650a);
        }
        return (short) 0;
    }
}
