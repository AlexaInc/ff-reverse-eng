package T7;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract /* synthetic */ class J {
    public static final int a(java.lang.String str, int i9, int i10, int i11) {
        return (int) T7.H.c(str, i9, i10, i11);
    }

    public static final long b(java.lang.String str, long j9, long j10, long j11) {
        java.lang.String d9 = T7.H.d(str);
        if (d9 == null) {
            return j9;
        }
        java.lang.Long r9 = kotlin.text.StringsKt.r(d9);
        if (r9 == null) {
            throw new java.lang.IllegalStateException(("System property '" + str + "' has unrecognized value '" + d9 + '\'').toString());
        }
        long longValue = r9.longValue();
        if (j10 <= longValue && longValue <= j11) {
            return longValue;
        }
        throw new java.lang.IllegalStateException(("System property '" + str + "' should be in range " + j10 + ".." + j11 + ", but is '" + longValue + '\'').toString());
    }

    public static final java.lang.String c(java.lang.String str, java.lang.String str2) {
        java.lang.String d9 = T7.H.d(str);
        return d9 == null ? str2 : d9;
    }

    public static final boolean d(java.lang.String str, boolean z9) {
        java.lang.String d9 = T7.H.d(str);
        return d9 != null ? java.lang.Boolean.parseBoolean(d9) : z9;
    }

    public static /* synthetic */ int e(java.lang.String str, int i9, int i10, int i11, int i12, java.lang.Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 1;
        }
        if ((i12 & 8) != 0) {
            i11 = com.google.protobuf.Reader.READ_DONE;
        }
        return T7.H.b(str, i9, i10, i11);
    }

    public static /* synthetic */ long f(java.lang.String str, long j9, long j10, long j11, int i9, java.lang.Object obj) {
        if ((i9 & 4) != 0) {
            j10 = 1;
        }
        long j12 = j10;
        if ((i9 & 8) != 0) {
            j11 = Long.MAX_VALUE;
        }
        return T7.H.c(str, j9, j12, j11);
    }
}
