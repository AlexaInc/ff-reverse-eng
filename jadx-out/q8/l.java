package q8;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class l {

    /* renamed from: d, reason: collision with root package name */
    static final q8.l[] f30423d = {new q8.l("", 0, ""), new q8.l("", 0, " "), new q8.l(" ", 0, " "), new q8.l("", 12, ""), new q8.l("", 10, " "), new q8.l("", 0, " the "), new q8.l(" ", 0, ""), new q8.l("s ", 0, " "), new q8.l("", 0, " of "), new q8.l("", 10, ""), new q8.l("", 0, " and "), new q8.l("", 13, ""), new q8.l("", 1, ""), new q8.l(", ", 0, " "), new q8.l("", 0, ", "), new q8.l(" ", 10, " "), new q8.l("", 0, " in "), new q8.l("", 0, " to "), new q8.l("e ", 0, " "), new q8.l("", 0, "\""), new q8.l("", 0, "."), new q8.l("", 0, "\">"), new q8.l("", 0, "\n"), new q8.l("", 3, ""), new q8.l("", 0, "]"), new q8.l("", 0, " for "), new q8.l("", 14, ""), new q8.l("", 2, ""), new q8.l("", 0, " a "), new q8.l("", 0, " that "), new q8.l(" ", 10, ""), new q8.l("", 0, ". "), new q8.l(".", 0, ""), new q8.l(" ", 0, ", "), new q8.l("", 15, ""), new q8.l("", 0, " with "), new q8.l("", 0, "'"), new q8.l("", 0, " from "), new q8.l("", 0, " by "), new q8.l("", 16, ""), new q8.l("", 17, ""), new q8.l(" the ", 0, ""), new q8.l("", 4, ""), new q8.l("", 0, ". The "), new q8.l("", 11, ""), new q8.l("", 0, " on "), new q8.l("", 0, " as "), new q8.l("", 0, " is "), new q8.l("", 7, ""), new q8.l("", 1, "ing "), new q8.l("", 0, "\n\t"), new q8.l("", 0, ":"), new q8.l(" ", 0, ". "), new q8.l("", 0, "ed "), new q8.l("", 20, ""), new q8.l("", 18, ""), new q8.l("", 6, ""), new q8.l("", 0, "("), new q8.l("", 10, ", "), new q8.l("", 8, ""), new q8.l("", 0, " at "), new q8.l("", 0, "ly "), new q8.l(" the ", 0, " of "), new q8.l("", 5, ""), new q8.l("", 9, ""), new q8.l(" ", 10, ", "), new q8.l("", 10, "\""), new q8.l(".", 0, "("), new q8.l("", 11, " "), new q8.l("", 10, "\">"), new q8.l("", 0, "=\""), new q8.l(" ", 0, "."), new q8.l(".com/", 0, ""), new q8.l(" the ", 0, " of the "), new q8.l("", 10, "'"), new q8.l("", 0, ". This "), new q8.l("", 0, ","), new q8.l(".", 0, " "), new q8.l("", 10, "("), new q8.l("", 10, "."), new q8.l("", 0, " not "), new q8.l(" ", 0, "=\""), new q8.l("", 0, "er "), new q8.l(" ", 11, " "), new q8.l("", 0, "al "), new q8.l(" ", 11, ""), new q8.l("", 0, "='"), new q8.l("", 11, "\""), new q8.l("", 10, ". "), new q8.l(" ", 0, "("), new q8.l("", 0, "ful "), new q8.l(" ", 10, ". "), new q8.l("", 0, "ive "), new q8.l("", 0, "less "), new q8.l("", 11, "'"), new q8.l("", 0, "est "), new q8.l(" ", 10, "."), new q8.l("", 11, "\">"), new q8.l(" ", 0, "='"), new q8.l("", 10, ","), new q8.l("", 0, "ize "), new q8.l("", 11, "."), new q8.l("Â ", 0, ""), new q8.l(" ", 0, ","), new q8.l("", 10, "=\""), new q8.l("", 11, "=\""), new q8.l("", 0, "ous "), new q8.l("", 11, ", "), new q8.l("", 10, "='"), new q8.l(" ", 10, ","), new q8.l(" ", 11, "=\""), new q8.l(" ", 11, ", "), new q8.l("", 11, ","), new q8.l("", 11, "("), new q8.l("", 11, ". "), new q8.l(" ", 11, "."), new q8.l("", 11, "='"), new q8.l(" ", 11, ". "), new q8.l(" ", 10, "=\""), new q8.l(" ", 11, "='"), new q8.l(" ", 10, "='")};

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f30424a;

    /* renamed from: b, reason: collision with root package name */
    private final int f30425b;

    /* renamed from: c, reason: collision with root package name */
    private final byte[] f30426c;

    l(java.lang.String str, int i9, java.lang.String str2) {
        this.f30424a = a(str);
        this.f30425b = i9;
        this.f30426c = a(str2);
    }

    static byte[] a(java.lang.String str) {
        int length = str.length();
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            bArr[i9] = (byte) str.charAt(i9);
        }
        return bArr;
    }

    static int b(byte[] bArr, int i9, byte[] bArr2, int i10, int i11, q8.l lVar) {
        int i12 = i9;
        for (byte b9 : lVar.f30424a) {
            bArr[i12] = b9;
            i12++;
        }
        int i13 = lVar.f30425b;
        int a9 = q8.n.a(i13);
        if (a9 > i11) {
            a9 = i11;
        }
        int i14 = i10 + a9;
        int b10 = (i11 - a9) - q8.n.b(i13);
        int i15 = b10;
        while (i15 > 0) {
            bArr[i12] = bArr2[i14];
            i15--;
            i12++;
            i14++;
        }
        if (i13 == 11 || i13 == 10) {
            int i16 = i12 - b10;
            if (i13 == 10) {
                b10 = 1;
            }
            while (b10 > 0) {
                byte b11 = bArr[i16];
                int i17 = b11 & 255;
                if (i17 < 192) {
                    if (i17 >= 97 && i17 <= 122) {
                        bArr[i16] = (byte) (b11 ^ 32);
                    }
                    i16++;
                    b10--;
                } else if (i17 < 224) {
                    int i18 = i16 + 1;
                    bArr[i18] = (byte) (bArr[i18] ^ 32);
                    i16 += 2;
                    b10 -= 2;
                } else {
                    int i19 = i16 + 2;
                    bArr[i19] = (byte) (bArr[i19] ^ 5);
                    i16 += 3;
                    b10 -= 3;
                }
            }
        }
        for (byte b12 : lVar.f30426c) {
            bArr[i12] = b12;
            i12++;
        }
        return i12 - i9;
    }
}
