package com.google.android.play.core.review;

import android.app.PendingIntent;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class zza extends ReviewInfo {

    /* renamed from: a, reason: collision with root package name */
    private final PendingIntent f18232a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f18233b;

    zza(PendingIntent pendingIntent, boolean z5) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f18232a = pendingIntent;
        this.f18233b = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.f18232a.equals(reviewInfo.i()) && this.f18233b == reviewInfo.zzb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f18232a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f18233b ? 1237 : 1231);
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final PendingIntent i() {
        return this.f18232a;
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f18232a.toString() + ", isNoOp=" + this.f18233b + "}";
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    final boolean zzb() {
        return this.f18233b;
    }
}
