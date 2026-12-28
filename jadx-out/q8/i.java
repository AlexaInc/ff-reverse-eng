package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f30361a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f30362b;

    i() {
    }

    static void a(q8.i iVar, int i9) {
        for (int i10 = 0; i10 < i9; i10++) {
            int[] iArr = iVar.f30362b;
            byte[] bArr = iVar.f30361a;
            int i11 = i10 * 4;
            iArr[i10] = ((bArr[i11 + 3] & 255) << 24) | (bArr[i11] & 255) | ((bArr[i11 + 1] & 255) << 8) | ((bArr[i11 + 2] & 255) << 16);
        }
    }

    static void b(q8.i iVar, byte[] bArr, int[] iArr) {
        iVar.f30361a = bArr;
        iVar.f30362b = iArr;
    }
}
