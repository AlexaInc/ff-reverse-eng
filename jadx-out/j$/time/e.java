package j$.time;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class e implements j$.time.temporal.p, java.lang.Comparable, java.io.Serializable {

    /* renamed from: c, reason: collision with root package name */
    public static final j$.time.e f25049c = new j$.time.e(0, 0);
    private static final long serialVersionUID = 3078945930695997490L;

    /* renamed from: a, reason: collision with root package name */
    public final long f25050a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25051b;

    @Override // java.lang.Comparable
    public final int compareTo(java.lang.Object obj) {
        j$.time.e eVar = (j$.time.e) obj;
        int compare = java.lang.Long.compare(this.f25050a, eVar.f25050a);
        return compare != 0 ? compare : this.f25051b - eVar.f25051b;
    }

    static {
        java.math.BigInteger.valueOf(1000000000L);
    }

    public static j$.time.e o(long j9, int i9) {
        if ((i9 | j9) == 0) {
            return f25049c;
        }
        return new j$.time.e(j9, i9);
    }

    public e(long j9, int i9) {
        this.f25050a = j9;
        this.f25051b = i9;
    }

    @Override // j$.time.temporal.p
    public final j$.time.temporal.m m(j$.time.temporal.m mVar) {
        long j9 = this.f25050a;
        if (j9 != 0) {
            mVar = mVar.e(j9, j$.time.temporal.b.SECONDS);
        }
        int i9 = this.f25051b;
        return i9 != 0 ? mVar.e(i9, j$.time.temporal.b.NANOS) : mVar;
    }

    public final boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j$.time.e) {
            j$.time.e eVar = (j$.time.e) obj;
            if (this.f25050a == eVar.f25050a && this.f25051b == eVar.f25051b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f25050a;
        return (this.f25051b * 51) + ((int) (j9 ^ (j9 >>> 32)));
    }

    public final java.lang.String toString() {
        if (this == f25049c) {
            return "PT0S";
        }
        long j9 = this.f25050a;
        int i9 = this.f25051b;
        long j10 = (j9 >= 0 || i9 <= 0) ? j9 : 1 + j9;
        long j11 = j10 / 3600;
        int i10 = (int) ((j10 % 3600) / 60);
        int i11 = (int) (j10 % 60);
        java.lang.StringBuilder sb = new java.lang.StringBuilder(24);
        sb.append("PT");
        if (j11 != 0) {
            sb.append(j11);
            sb.append('H');
        }
        if (i10 != 0) {
            sb.append(i10);
            sb.append('M');
        }
        if (i11 == 0 && i9 == 0 && sb.length() > 2) {
            return sb.toString();
        }
        if (j9 >= 0 || i9 <= 0) {
            sb.append(i11);
        } else if (i11 == 0) {
            sb.append("-0");
        } else {
            sb.append(i11);
        }
        if (i9 > 0) {
            int length = sb.length();
            if (j9 < 0) {
                sb.append(2000000000 - i9);
            } else {
                sb.append(i9 + 1000000000);
            }
            while (sb.charAt(sb.length() - 1) == '0') {
                sb.setLength(sb.length() - 1);
            }
            sb.setCharAt(length, io.jsonwebtoken.JwtParser.SEPARATOR_CHAR);
        }
        sb.append('S');
        return sb.toString();
    }

    private java.lang.Object writeReplace() {
        return new j$.time.s((byte) 1, this);
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) {
        throw new java.io.InvalidObjectException("Deserialization via serialization delegate");
    }
}
