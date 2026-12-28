package com.google.android.play.core.review;

/* loaded from: /home/user/ff_apk/classes.dex */
final class zza extends com.google.android.play.core.review.ReviewInfo {

    /* renamed from: a, reason: collision with root package name */
    private final android.app.PendingIntent f21315a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f21316b;

    zza(android.app.PendingIntent pendingIntent, boolean z9) {
        if (pendingIntent == null) {
            throw new java.lang.NullPointerException("Null pendingIntent");
        }
        this.f21315a = pendingIntent;
        this.f21316b = z9;
    }

    public final boolean equals(java.lang.Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof com.google.android.play.core.review.ReviewInfo) {
            com.google.android.play.core.review.ReviewInfo reviewInfo = (com.google.android.play.core.review.ReviewInfo) obj;
            if (this.f21315a.equals(reviewInfo.i()) && this.f21316b == reviewInfo.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f21315a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f21316b ? 1237 : 1231);
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final android.app.PendingIntent i() {
        return this.f21315a;
    }

    public final java.lang.String toString() {
        return "ReviewInfo{pendingIntent=" + this.f21315a.toString() + ", isNoOp=" + this.f21316b + "}";
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final boolean zzb() {
        return this.f21316b;
    }
}
