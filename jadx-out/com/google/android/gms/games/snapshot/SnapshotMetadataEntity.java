package com.google.android.gms.games.snapshot;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class SnapshotMetadataEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.snapshot.SnapshotMetadata {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.snapshot.SnapshotMetadataEntity> CREATOR = new com.google.android.gms.games.snapshot.d();

    /* renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.games.GameEntity f16741a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerEntity f16742b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16743c;

    /* renamed from: d, reason: collision with root package name */
    private final android.net.Uri f16744d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16745e;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f16746f;

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.String f16747g;

    /* renamed from: h, reason: collision with root package name */
    private final long f16748h;

    /* renamed from: i, reason: collision with root package name */
    private final long f16749i;

    /* renamed from: j, reason: collision with root package name */
    private final float f16750j;

    /* renamed from: k, reason: collision with root package name */
    private final java.lang.String f16751k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f16752l;

    /* renamed from: v, reason: collision with root package name */
    private final long f16753v;

    /* renamed from: w, reason: collision with root package name */
    private final java.lang.String f16754w;

    SnapshotMetadataEntity(com.google.android.gms.games.GameEntity gameEntity, com.google.android.gms.games.PlayerEntity playerEntity, java.lang.String str, android.net.Uri uri, java.lang.String str2, java.lang.String str3, java.lang.String str4, long j9, long j10, float f9, java.lang.String str5, boolean z9, long j11, java.lang.String str6) {
        this.f16741a = gameEntity;
        this.f16742b = playerEntity;
        this.f16743c = str;
        this.f16744d = uri;
        this.f16745e = str2;
        this.f16750j = f9;
        this.f16746f = str3;
        this.f16747g = str4;
        this.f16748h = j9;
        this.f16749i = j10;
        this.f16751k = str5;
        this.f16752l = z9;
        this.f16753v = j11;
        this.f16754w = str6;
    }

    static int I2(com.google.android.gms.games.snapshot.SnapshotMetadata snapshotMetadata) {
        return z3.AbstractC3517i.b(snapshotMetadata.H2(), snapshotMetadata.x1(), snapshotMetadata.E2(), snapshotMetadata.o1(), java.lang.Float.valueOf(snapshotMetadata.s2()), snapshotMetadata.zza(), snapshotMetadata.getDescription(), java.lang.Long.valueOf(snapshotMetadata.k0()), java.lang.Long.valueOf(snapshotMetadata.V()), snapshotMetadata.A2(), java.lang.Boolean.valueOf(snapshotMetadata.K1()), java.lang.Long.valueOf(snapshotMetadata.N0()), snapshotMetadata.d1());
    }

    static java.lang.String J2(com.google.android.gms.games.snapshot.SnapshotMetadata snapshotMetadata) {
        return z3.AbstractC3517i.c(snapshotMetadata).a("Game", snapshotMetadata.H2()).a("Owner", snapshotMetadata.x1()).a("SnapshotId", snapshotMetadata.E2()).a("CoverImageUri", snapshotMetadata.o1()).a("CoverImageUrl", snapshotMetadata.getCoverImageUrl()).a("CoverImageAspectRatio", java.lang.Float.valueOf(snapshotMetadata.s2())).a("Description", snapshotMetadata.getDescription()).a("LastModifiedTimestamp", java.lang.Long.valueOf(snapshotMetadata.k0())).a("PlayedTime", java.lang.Long.valueOf(snapshotMetadata.V())).a("UniqueName", snapshotMetadata.A2()).a("ChangePending", java.lang.Boolean.valueOf(snapshotMetadata.K1())).a("ProgressValue", java.lang.Long.valueOf(snapshotMetadata.N0())).a("DeviceName", snapshotMetadata.d1()).toString();
    }

    static boolean K2(com.google.android.gms.games.snapshot.SnapshotMetadata snapshotMetadata, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.snapshot.SnapshotMetadata)) {
            return false;
        }
        if (snapshotMetadata == obj) {
            return true;
        }
        com.google.android.gms.games.snapshot.SnapshotMetadata snapshotMetadata2 = (com.google.android.gms.games.snapshot.SnapshotMetadata) obj;
        return z3.AbstractC3517i.a(snapshotMetadata2.H2(), snapshotMetadata.H2()) && z3.AbstractC3517i.a(snapshotMetadata2.x1(), snapshotMetadata.x1()) && z3.AbstractC3517i.a(snapshotMetadata2.E2(), snapshotMetadata.E2()) && z3.AbstractC3517i.a(snapshotMetadata2.o1(), snapshotMetadata.o1()) && z3.AbstractC3517i.a(java.lang.Float.valueOf(snapshotMetadata2.s2()), java.lang.Float.valueOf(snapshotMetadata.s2())) && z3.AbstractC3517i.a(snapshotMetadata2.zza(), snapshotMetadata.zza()) && z3.AbstractC3517i.a(snapshotMetadata2.getDescription(), snapshotMetadata.getDescription()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(snapshotMetadata2.k0()), java.lang.Long.valueOf(snapshotMetadata.k0())) && z3.AbstractC3517i.a(java.lang.Long.valueOf(snapshotMetadata2.V()), java.lang.Long.valueOf(snapshotMetadata.V())) && z3.AbstractC3517i.a(snapshotMetadata2.A2(), snapshotMetadata.A2()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(snapshotMetadata2.K1()), java.lang.Boolean.valueOf(snapshotMetadata.K1())) && z3.AbstractC3517i.a(java.lang.Long.valueOf(snapshotMetadata2.N0()), java.lang.Long.valueOf(snapshotMetadata.N0())) && z3.AbstractC3517i.a(snapshotMetadata2.d1(), snapshotMetadata.d1());
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public java.lang.String A2() {
        return this.f16751k;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public java.lang.String E2() {
        return this.f16743c;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public com.google.android.gms.games.Game H2() {
        return this.f16741a;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public boolean K1() {
        return this.f16752l;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public long N0() {
        return this.f16753v;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public long V() {
        return this.f16749i;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public java.lang.String d1() {
        return this.f16754w;
    }

    public boolean equals(java.lang.Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public java.lang.String getCoverImageUrl() {
        return this.f16745e;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public java.lang.String getDescription() {
        return this.f16747g;
    }

    public int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public long k0() {
        return this.f16748h;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public android.net.Uri o1() {
        return this.f16744d;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public float s2() {
        return this.f16750j;
    }

    public java.lang.String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.u(parcel, 1, H2(), i9, false);
        A3.b.u(parcel, 2, x1(), i9, false);
        A3.b.w(parcel, 3, E2(), false);
        A3.b.u(parcel, 5, o1(), i9, false);
        A3.b.w(parcel, 6, getCoverImageUrl(), false);
        A3.b.w(parcel, 7, this.f16746f, false);
        A3.b.w(parcel, 8, getDescription(), false);
        A3.b.r(parcel, 9, k0());
        A3.b.r(parcel, 10, V());
        A3.b.k(parcel, 11, s2());
        A3.b.w(parcel, 12, A2(), false);
        A3.b.c(parcel, 13, K1());
        A3.b.r(parcel, 14, N0());
        A3.b.w(parcel, 15, d1(), false);
        A3.b.b(parcel, a9);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public com.google.android.gms.games.Player x1() {
        return this.f16742b;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final java.lang.String zza() {
        return this.f16746f;
    }

    public SnapshotMetadataEntity(com.google.android.gms.games.snapshot.SnapshotMetadata snapshotMetadata) {
        com.google.android.gms.games.PlayerEntity playerEntity = new com.google.android.gms.games.PlayerEntity(snapshotMetadata.x1());
        this.f16741a = new com.google.android.gms.games.GameEntity(snapshotMetadata.H2());
        this.f16742b = playerEntity;
        this.f16743c = snapshotMetadata.E2();
        this.f16744d = snapshotMetadata.o1();
        this.f16745e = snapshotMetadata.getCoverImageUrl();
        this.f16750j = snapshotMetadata.s2();
        this.f16746f = snapshotMetadata.zza();
        this.f16747g = snapshotMetadata.getDescription();
        this.f16748h = snapshotMetadata.k0();
        this.f16749i = snapshotMetadata.V();
        this.f16751k = snapshotMetadata.A2();
        this.f16752l = snapshotMetadata.K1();
        this.f16753v = snapshotMetadata.N0();
        this.f16754w = snapshotMetadata.d1();
    }
}
