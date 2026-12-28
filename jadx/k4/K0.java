package k4;

import java.io.OutputStream;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class K0 extends OutputStream {

    /* renamed from: a, reason: collision with root package name */
    private long f19849a = 0;

    K0() {
    }

    final long a() {
        return this.f19849a;
    }

    @Override // java.io.OutputStream
    public final void write(int i5) {
        this.f19849a++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.f19849a += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i5, int i6) {
        int length;
        int i7;
        if (i5 >= 0 && i5 <= (length = bArr.length) && i6 >= 0 && (i7 = i5 + i6) <= length && i7 >= 0) {
            this.f19849a += i6;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
