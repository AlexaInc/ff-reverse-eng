package j$.time.temporal;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class u implements java.io.Serializable {
    private static final long serialVersionUID = -7317881728594519368L;

    /* renamed from: a, reason: collision with root package name */
    public final long f25222a;

    /* renamed from: b, reason: collision with root package name */
    public final long f25223b;

    /* renamed from: c, reason: collision with root package name */
    public final long f25224c;

    /* renamed from: d, reason: collision with root package name */
    public final long f25225d;

    public static j$.time.temporal.u f(long j9, long j10) {
        if (j9 > j10) {
            throw new java.lang.IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new j$.time.temporal.u(j9, j9, j10, j10);
    }

    public static j$.time.temporal.u g(long j9, long j10, long j11) {
        if (j9 > 1) {
            throw new java.lang.IllegalArgumentException("Smallest minimum value must be less than largest minimum value");
        }
        if (j10 > j11) {
            throw new java.lang.IllegalArgumentException("Smallest maximum value must be less than largest maximum value");
        }
        if (1 > j11) {
            throw new java.lang.IllegalArgumentException("Minimum value must be less than maximum value");
        }
        return new j$.time.temporal.u(j9, 1L, j10, j11);
    }

    public u(long j9, long j10, long j11, long j12) {
        this.f25222a = j9;
        this.f25223b = j10;
        this.f25224c = j11;
        this.f25225d = j12;
    }

    public final boolean d() {
        return this.f25222a >= -2147483648L && this.f25225d <= 2147483647L;
    }

    public final boolean e(long j9) {
        return j9 >= this.f25222a && j9 <= this.f25225d;
    }

    public final int a(long j9, j$.time.temporal.q qVar) {
        if (d() && e(j9)) {
            return (int) j9;
        }
        throw new j$.time.b(c(j9, qVar));
    }

    public final void b(long j9, j$.time.temporal.q qVar) {
        if (!e(j9)) {
            throw new j$.time.b(c(j9, qVar));
        }
    }

    public final java.lang.String c(long j9, j$.time.temporal.q qVar) {
        if (qVar != null) {
            return "Invalid value for " + qVar + " (valid values " + this + "): " + j9;
        }
        return "Invalid value (valid values " + this + "): " + j9;
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) {
        objectInputStream.defaultReadObject();
        long j9 = this.f25222a;
        long j10 = this.f25223b;
        if (j9 > j10) {
            throw new java.io.InvalidObjectException("Smallest minimum value must be less than largest minimum value");
        }
        long j11 = this.f25224c;
        long j12 = this.f25225d;
        if (j11 > j12) {
            throw new java.io.InvalidObjectException("Smallest maximum value must be less than largest maximum value");
        }
        if (j10 > j12) {
            throw new java.io.InvalidObjectException("Minimum value must be less than maximum value");
        }
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j$.time.temporal.u) {
            j$.time.temporal.u uVar = (j$.time.temporal.u) obj;
            if (this.f25222a == uVar.f25222a && this.f25223b == uVar.f25223b && this.f25224c == uVar.f25224c && this.f25225d == uVar.f25225d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j9 = this.f25223b;
        long j10 = this.f25222a + (j9 << 16) + (j9 >> 48);
        long j11 = this.f25224c;
        long j12 = j10 + (j11 << 32) + (j11 >> 32);
        long j13 = this.f25225d;
        long j14 = j12 + (j13 << 48) + (j13 >> 16);
        return (int) ((j14 >>> 32) ^ j14);
    }

    public final java.lang.String toString() {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        long j9 = this.f25222a;
        sb.append(j9);
        long j10 = this.f25223b;
        if (j9 != j10) {
            sb.append('/');
            sb.append(j10);
        }
        sb.append(" - ");
        long j11 = this.f25224c;
        sb.append(j11);
        long j12 = this.f25225d;
        if (j11 != j12) {
            sb.append('/');
            sb.append(j12);
        }
        return sb.toString();
    }
}
