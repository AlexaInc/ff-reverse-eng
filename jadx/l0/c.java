package l0;

import java.nio.ByteBuffer;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected int f20650a;

    /* renamed from: b, reason: collision with root package name */
    protected ByteBuffer f20651b;

    /* renamed from: c, reason: collision with root package name */
    private int f20652c;

    /* renamed from: d, reason: collision with root package name */
    private int f20653d;

    /* renamed from: e, reason: collision with root package name */
    d f20654e = d.a();

    protected int a(int i5) {
        return i5 + this.f20651b.getInt(i5);
    }

    protected int b(int i5) {
        if (i5 < this.f20653d) {
            return this.f20651b.getShort(this.f20652c + i5);
        }
        return 0;
    }

    protected void c(int i5, ByteBuffer byteBuffer) {
        this.f20651b = byteBuffer;
        if (byteBuffer == null) {
            this.f20650a = 0;
            this.f20652c = 0;
            this.f20653d = 0;
        } else {
            this.f20650a = i5;
            int i6 = i5 - byteBuffer.getInt(i5);
            this.f20652c = i6;
            this.f20653d = this.f20651b.getShort(i6);
        }
    }

    protected int d(int i5) {
        int i6 = i5 + this.f20650a;
        return i6 + this.f20651b.getInt(i6) + 4;
    }

    protected int e(int i5) {
        int i6 = i5 + this.f20650a;
        return this.f20651b.getInt(i6 + this.f20651b.getInt(i6));
    }
}
