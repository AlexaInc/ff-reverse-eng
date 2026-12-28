package com.google.android.gms.games.internal.game;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ScreenshotEntity extends com.google.android.gms.games.internal.zzh implements android.os.Parcelable, y3.e {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.internal.game.ScreenshotEntity> CREATOR = new V3.a();

    /* renamed from: a, reason: collision with root package name */
    private final android.net.Uri f16632a;

    /* renamed from: b, reason: collision with root package name */
    private final int f16633b;

    /* renamed from: c, reason: collision with root package name */
    private final int f16634c;

    public ScreenshotEntity(android.net.Uri uri, int i9, int i10) {
        this.f16632a = uri;
        this.f16633b = i9;
        this.f16634c = i10;
    }

    public final boolean equals(java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.internal.game.ScreenshotEntity)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        com.google.android.gms.games.internal.game.ScreenshotEntity screenshotEntity = (com.google.android.gms.games.internal.game.ScreenshotEntity) obj;
        return z3.AbstractC3517i.a(screenshotEntity.f16632a, this.f16632a) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(screenshotEntity.f16633b), java.lang.Integer.valueOf(this.f16633b)) && z3.AbstractC3517i.a(java.lang.Integer.valueOf(screenshotEntity.f16634c), java.lang.Integer.valueOf(this.f16634c));
    }

    public final int hashCode() {
        return z3.AbstractC3517i.b(this.f16632a, java.lang.Integer.valueOf(this.f16633b), java.lang.Integer.valueOf(this.f16634c));
    }

    public final java.lang.String toString() {
        return z3.AbstractC3517i.c(this).a("Uri", this.f16632a).a("Width", java.lang.Integer.valueOf(this.f16633b)).a("Height", java.lang.Integer.valueOf(this.f16634c)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        android.net.Uri uri = this.f16632a;
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, uri, i9, false);
        A3.b.n(parcel, 2, this.f16633b);
        A3.b.n(parcel, 3, this.f16634c);
        A3.b.b(parcel, a9);
    }
}
