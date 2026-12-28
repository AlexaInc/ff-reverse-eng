package C8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {
    public static boolean a(C8.c cVar) {
        return b(cVar.o());
    }

    public static boolean b(H8.a aVar) {
        return aVar.b() > 1 && aVar.c().equals(C8.b.f482c) && (aVar instanceof H8.f);
    }

    public static boolean c(C8.c cVar) {
        return d(cVar.o());
    }

    public static boolean d(H8.a aVar) {
        return aVar.b() == 1;
    }

    public static void e(C8.d[] dVarArr, int i9, int i10, C8.d dVar) {
        C8.d[] dVarArr2 = new C8.d[i10];
        int i11 = 0;
        dVarArr2[0] = dVarArr[i9];
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= i10) {
                break;
            }
            dVarArr2[i12] = dVarArr2[i11].i(dVarArr[i9 + i12]);
            i11 = i12;
        }
        if (dVar != null) {
            dVarArr2[i11] = dVarArr2[i11].i(dVar);
        }
        C8.d f9 = dVarArr2[i11].f();
        while (i11 > 0) {
            int i13 = i11 - 1;
            int i14 = i11 + i9;
            C8.d dVar2 = dVarArr[i14];
            dVarArr[i14] = dVarArr2[i13].i(f9);
            f9 = f9.i(dVar2);
            i11 = i13;
        }
        dVarArr[i9] = f9;
    }

    public static C8.f f(C8.f fVar, java.math.BigInteger bigInteger) {
        java.math.BigInteger abs = bigInteger.abs();
        C8.f q9 = fVar.g().q();
        int bitLength = abs.bitLength();
        if (bitLength > 0) {
            if (abs.testBit(0)) {
                q9 = fVar;
            }
            for (int i9 = 1; i9 < bitLength; i9++) {
                fVar = fVar.w();
                if (abs.testBit(i9)) {
                    q9 = q9.a(fVar);
                }
            }
        }
        return bigInteger.signum() < 0 ? q9.r() : q9;
    }
}
