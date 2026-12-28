package o8;

/* renamed from: o8.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC3062b {

    /* renamed from: a, reason: collision with root package name */
    private static final o8.C3065e.a f29937a = new o8.C3065e.a();

    /* renamed from: b, reason: collision with root package name */
    private static final int f29938b = -1234567890;

    public static final boolean a(byte[] a9, int i9, byte[] b9, int i10, int i11) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(a9, "a");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(b9, "b");
        for (int i12 = 0; i12 < i11; i12++) {
            if (a9[i12 + i9] != b9[i12 + i10]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j9, long j10, long j11) {
        if ((j10 | j11) < 0 || j10 > j9 || j9 - j10 < j11) {
            throw new java.lang.ArrayIndexOutOfBoundsException("size=" + j9 + " offset=" + j10 + " byteCount=" + j11);
        }
    }

    public static final int c() {
        return f29938b;
    }

    public static final int d(o8.C3068h c3068h, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(c3068h, "<this>");
        return i9 == f29938b ? c3068h.D() : i9;
    }

    public static final int e(byte[] bArr, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bArr, "<this>");
        return i9 == f29938b ? bArr.length : i9;
    }

    public static final int f(int i9) {
        return ((i9 & com.appff.haptic.base.Utils.MAX_STRENGTH_VALUE) << 24) | (((-16777216) & i9) >>> 24) | ((16711680 & i9) >>> 8) | ((65280 & i9) << 8);
    }

    public static final long g(long j9) {
        return ((j9 & 255) << 56) | (((-72057594037927936L) & j9) >>> 56) | ((71776119061217280L & j9) >>> 40) | ((280375465082880L & j9) >>> 24) | ((1095216660480L & j9) >>> 8) | ((4278190080L & j9) << 8) | ((16711680 & j9) << 24) | ((65280 & j9) << 40);
    }

    public static final short h(short s9) {
        return (short) (((s9 & 255) << 8) | ((65280 & s9) >>> 8));
    }

    public static final java.lang.String i(byte b9) {
        return kotlin.text.StringsKt.t(new char[]{p8.b.f()[(b9 >> 4) & 15], p8.b.f()[b9 & 15]});
    }

    public static final java.lang.String j(int i9) {
        int i10 = 0;
        if (i9 == 0) {
            return "0";
        }
        char[] cArr = {p8.b.f()[(i9 >> 28) & 15], p8.b.f()[(i9 >> 24) & 15], p8.b.f()[(i9 >> 20) & 15], p8.b.f()[(i9 >> 16) & 15], p8.b.f()[(i9 >> 12) & 15], p8.b.f()[(i9 >> 8) & 15], p8.b.f()[(i9 >> 4) & 15], p8.b.f()[i9 & 15]};
        while (i10 < 8 && cArr[i10] == '0') {
            i10++;
        }
        return kotlin.text.StringsKt.u(cArr, i10, 8);
    }
}
