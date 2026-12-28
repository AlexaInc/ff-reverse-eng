package com.google.android.gms.games.snapshot;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.Game;
import com.google.android.gms.games.GameEntity;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class SnapshotMetadataEntity extends zzh implements SnapshotMetadata {

    @NonNull
    public static final Parcelable.Creator<SnapshotMetadataEntity> CREATOR = new d();

    /* renamed from: a, reason: collision with root package name */
    private final GameEntity f13658a;

    /* renamed from: b, reason: collision with root package name */
    private final PlayerEntity f13659b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13660c;

    /* renamed from: d, reason: collision with root package name */
    private final Uri f13661d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13662e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13663f;

    /* renamed from: g, reason: collision with root package name */
    private final String f13664g;

    /* renamed from: h, reason: collision with root package name */
    private final long f13665h;

    /* renamed from: i, reason: collision with root package name */
    private final long f13666i;

    /* renamed from: j, reason: collision with root package name */
    private final float f13667j;

    /* renamed from: k, reason: collision with root package name */
    private final String f13668k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f13669l;

    /* renamed from: v, reason: collision with root package name */
    private final long f13670v;

    /* renamed from: w, reason: collision with root package name */
    private final String f13671w;

    SnapshotMetadataEntity(GameEntity gameEntity, PlayerEntity playerEntity, String str, Uri uri, String str2, String str3, String str4, long j5, long j6, float f5, String str5, boolean z5, long j7, String str6) {
        this.f13658a = gameEntity;
        this.f13659b = playerEntity;
        this.f13660c = str;
        this.f13661d = uri;
        this.f13662e = str2;
        this.f13667j = f5;
        this.f13663f = str3;
        this.f13664g = str4;
        this.f13665h = j5;
        this.f13666i = j6;
        this.f13668k = str5;
        this.f13669l = z5;
        this.f13670v = j7;
        this.f13671w = str6;
    }

    static int I2(SnapshotMetadata snapshotMetadata) {
        return AbstractC2544i.b(snapshotMetadata.H2(), snapshotMetadata.x1(), snapshotMetadata.E2(), snapshotMetadata.o1(), Float.valueOf(snapshotMetadata.s2()), snapshotMetadata.zza(), snapshotMetadata.getDescription(), Long.valueOf(snapshotMetadata.k0()), Long.valueOf(snapshotMetadata.V()), snapshotMetadata.A2(), Boolean.valueOf(snapshotMetadata.K1()), Long.valueOf(snapshotMetadata.N0()), snapshotMetadata.d1());
    }

    static String J2(SnapshotMetadata snapshotMetadata) {
        return AbstractC2544i.c(snapshotMetadata).a("Game", snapshotMetadata.H2()).a("Owner", snapshotMetadata.x1()).a("SnapshotId", snapshotMetadata.E2()).a("CoverImageUri", snapshotMetadata.o1()).a("CoverImageUrl", snapshotMetadata.getCoverImageUrl()).a("CoverImageAspectRatio", Float.valueOf(snapshotMetadata.s2())).a("Description", snapshotMetadata.getDescription()).a("LastModifiedTimestamp", Long.valueOf(snapshotMetadata.k0())).a("PlayedTime", Long.valueOf(snapshotMetadata.V())).a("UniqueName", snapshotMetadata.A2()).a("ChangePending", Boolean.valueOf(snapshotMetadata.K1())).a("ProgressValue", Long.valueOf(snapshotMetadata.N0())).a("DeviceName", snapshotMetadata.d1()).toString();
    }

    static boolean K2(SnapshotMetadata snapshotMetadata, Object obj) {
        if (!(obj instanceof SnapshotMetadata)) {
            return false;
        }
        if (snapshotMetadata == obj) {
            return true;
        }
        SnapshotMetadata snapshotMetadata2 = (SnapshotMetadata) obj;
        return AbstractC2544i.a(snapshotMetadata2.H2(), snapshotMetadata.H2()) && AbstractC2544i.a(snapshotMetadata2.x1(), snapshotMetadata.x1()) && AbstractC2544i.a(snapshotMetadata2.E2(), snapshotMetadata.E2()) && AbstractC2544i.a(snapshotMetadata2.o1(), snapshotMetadata.o1()) && AbstractC2544i.a(Float.valueOf(snapshotMetadata2.s2()), Float.valueOf(snapshotMetadata.s2())) && AbstractC2544i.a(snapshotMetadata2.zza(), snapshotMetadata.zza()) && AbstractC2544i.a(snapshotMetadata2.getDescription(), snapshotMetadata.getDescription()) && AbstractC2544i.a(Long.valueOf(snapshotMetadata2.k0()), Long.valueOf(snapshotMetadata.k0())) && AbstractC2544i.a(Long.valueOf(snapshotMetadata2.V()), Long.valueOf(snapshotMetadata.V())) && AbstractC2544i.a(snapshotMetadata2.A2(), snapshotMetadata.A2()) && AbstractC2544i.a(Boolean.valueOf(snapshotMetadata2.K1()), Boolean.valueOf(snapshotMetadata.K1())) && AbstractC2544i.a(Long.valueOf(snapshotMetadata2.N0()), Long.valueOf(snapshotMetadata.N0())) && AbstractC2544i.a(snapshotMetadata2.d1(), snapshotMetadata.d1());
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public String A2() {
        return this.f13668k;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public String E2() {
        return this.f13660c;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public Game H2() {
        return this.f13658a;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public boolean K1() {
        return this.f13669l;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public long N0() {
        return this.f13670v;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public long V() {
        return this.f13666i;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public String d1() {
        return this.f13671w;
    }

    public boolean equals(Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public String getCoverImageUrl() {
        return this.f13662e;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public String getDescription() {
        return this.f13664g;
    }

    public int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public long k0() {
        return this.f13665h;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public Uri o1() {
        return this.f13661d;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public float s2() {
        return this.f13667j;
    }

    public String toString() {
        return J2(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = A3.b.a(parcel);
        A3.b.u(parcel, 1, H2(), i5, false);
        A3.b.u(parcel, 2, x1(), i5, false);
        A3.b.w(parcel, 3, E2(), false);
        A3.b.u(parcel, 5, o1(), i5, false);
        A3.b.w(parcel, 6, getCoverImageUrl(), false);
        A3.b.w(parcel, 7, this.f13663f, false);
        A3.b.w(parcel, 8, getDescription(), false);
        A3.b.r(parcel, 9, k0());
        A3.b.r(parcel, 10, V());
        A3.b.k(parcel, 11, s2());
        A3.b.w(parcel, 12, A2(), false);
        A3.b.c(parcel, 13, K1());
        A3.b.r(parcel, 14, N0());
        A3.b.w(parcel, 15, d1(), false);
        A3.b.b(parcel, a5);
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public Player x1() {
        return this.f13659b;
    }

    @Override // com.google.android.gms.games.snapshot.SnapshotMetadata
    public final String zza() {
        return this.f13663f;
    }

    public SnapshotMetadataEntity(SnapshotMetadata snapshotMetadata) {
        PlayerEntity playerEntity = new PlayerEntity(snapshotMetadata.x1());
        this.f13658a = new GameEntity(snapshotMetadata.H2());
        this.f13659b = playerEntity;
        this.f13660c = snapshotMetadata.E2();
        this.f13661d = snapshotMetadata.o1();
        this.f13662e = snapshotMetadata.getCoverImageUrl();
        this.f13667j = snapshotMetadata.s2();
        this.f13663f = snapshotMetadata.zza();
        this.f13664g = snapshotMetadata.getDescription();
        this.f13665h = snapshotMetadata.k0();
        this.f13666i = snapshotMetadata.V();
        this.f13668k = snapshotMetadata.A2();
        this.f13669l = snapshotMetadata.K1();
        this.f13670v = snapshotMetadata.N0();
        this.f13671w = snapshotMetadata.d1();
    }
}
