package l4;

import java.io.OutputStream;

/* renamed from: l4.g, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2027g extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    private long f21354a = 0;

    C2027g() {
    }

    final long a() {
        return this.f21354a;
    }

    @Override // java.io.OutputStream
    public final void write(int i5) {
        this.f21354a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f21354a += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        int length;
        int i7;
        if (i5 >= 0 && i5 <= (length = bArr.length) && i6 >= 0 && (i7 = i5 + i6) <= length && i7 >= 0) {
            this.f21354a += i6;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
