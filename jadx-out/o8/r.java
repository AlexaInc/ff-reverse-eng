package o8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class r extends o8.AbstractC3069i {

    /* renamed from: e, reason: collision with root package name */
    private final java.io.RandomAccessFile f30009e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(boolean z9, java.io.RandomAccessFile randomAccessFile) {
        super(z9);
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(randomAccessFile, "randomAccessFile");
        this.f30009e = randomAccessFile;
    }

    @Override // o8.AbstractC3069i
    protected synchronized void g() {
        this.f30009e.close();
    }

    @Override // o8.AbstractC3069i
    protected synchronized void h() {
        this.f30009e.getFD().sync();
    }

    @Override // o8.AbstractC3069i
    protected synchronized int i(long j9, byte[] array, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        this.f30009e.seek(j9);
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                break;
            }
            int read = this.f30009e.read(array, i9, i10 - i11);
            if (read != -1) {
                i11 += read;
            } else if (i11 == 0) {
                return -1;
            }
        }
        return i11;
    }

    @Override // o8.AbstractC3069i
    protected synchronized long j() {
        return this.f30009e.length();
    }

    @Override // o8.AbstractC3069i
    protected synchronized void k(long j9, byte[] array, int i9, int i10) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(array, "array");
        this.f30009e.seek(j9);
        this.f30009e.write(array, i9, i10);
    }
}
