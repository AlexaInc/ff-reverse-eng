package com.google.firebase;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class a extends com.google.firebase.m {

    /* renamed from: a, reason: collision with root package name */
    private final long f21815a;

    /* renamed from: b, reason: collision with root package name */
    private final long f21816b;

    /* renamed from: c, reason: collision with root package name */
    private final long f21817c;

    a(long j9, long j10, long j11) {
        this.f21815a = j9;
        this.f21816b = j10;
        this.f21817c = j11;
    }

    @Override // com.google.firebase.m
    public long b() {
        return this.f21816b;
    }

    @Override // com.google.firebase.m
    public long c() {
        return this.f21815a;
    }

    @Override // com.google.firebase.m
    public long d() {
        return this.f21817c;
    }

    public boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.firebase.m) {
            com.google.firebase.m mVar = (com.google.firebase.m) obj;
            if (this.f21815a == mVar.c() && this.f21816b == mVar.b() && this.f21817c == mVar.d()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        long j9 = this.f21815a;
        long j10 = this.f21816b;
        int i9 = (((((int) (j9 ^ (j9 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f21817c;
        return ((int) (j11 ^ (j11 >>> 32))) ^ i9;
    }

    public java.lang.String toString() {
        return "StartupTime{epochMillis=" + this.f21815a + ", elapsedRealtime=" + this.f21816b + ", uptimeMillis=" + this.f21817c + "}";
    }
}
