package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class j<T extends com.twitter.sdk.android.core.a> {

    @com.google.gson.annotations.SerializedName("auth_token")
    private final T authToken;

    @com.google.gson.annotations.SerializedName("id")
    private final long id;

    /* JADX WARN: Multi-variable type inference failed */
    public j(com.twitter.sdk.android.core.a aVar, long j9) {
        if (aVar == 0) {
            throw new java.lang.IllegalArgumentException("AuthToken must not be null.");
        }
        this.authToken = aVar;
        this.id = j9;
    }

    public com.twitter.sdk.android.core.a a() {
        return this.authToken;
    }

    public long b() {
        return this.id;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        com.twitter.sdk.android.core.j jVar = (com.twitter.sdk.android.core.j) obj;
        if (this.id != jVar.id) {
            return false;
        }
        return j$.util.Objects.equals(this.authToken, jVar.authToken);
    }

    public int hashCode() {
        T t9 = this.authToken;
        int hashCode = t9 != null ? t9.hashCode() : 0;
        long j9 = this.id;
        return (hashCode * 31) + ((int) (j9 ^ (j9 >>> 32)));
    }
}
