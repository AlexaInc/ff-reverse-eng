package com.google.android.gms.games.internal.player;

import A3.b;
import T3.z;
import W3.c;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.api.Status;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class ProfileSettingsEntity extends com.google.android.gms.games.internal.zzh implements z {

    @NonNull
    public static final Parcelable.Creator<ProfileSettingsEntity> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    private final Status f13558a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13559b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f13560c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f13561d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f13562e;

    /* renamed from: f, reason: collision with root package name */
    private final StockProfileImageEntity f13563f;

    /* renamed from: g, reason: collision with root package name */
    private final boolean f13564g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean f13565h;

    /* renamed from: i, reason: collision with root package name */
    private final int f13566i;

    /* renamed from: j, reason: collision with root package name */
    private final boolean f13567j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f13568k;

    /* renamed from: l, reason: collision with root package name */
    private final int f13569l;

    /* renamed from: v, reason: collision with root package name */
    private final int f13570v;

    /* renamed from: w, reason: collision with root package name */
    private final boolean f13571w;

    /* renamed from: x, reason: collision with root package name */
    private final zzh f13572x;

    public ProfileSettingsEntity(Status status, String str, boolean z5, boolean z6, boolean z7, StockProfileImageEntity stockProfileImageEntity, boolean z8, boolean z9, int i5, boolean z10, boolean z11, int i6, int i7, boolean z12, zzh zzhVar) {
        this.f13558a = status;
        this.f13559b = str;
        this.f13560c = z5;
        this.f13561d = z6;
        this.f13562e = z7;
        this.f13563f = stockProfileImageEntity;
        this.f13564g = z8;
        this.f13565h = z9;
        this.f13566i = i5;
        this.f13567j = z10;
        this.f13568k = z11;
        this.f13569l = i6;
        this.f13570v = i7;
        this.f13571w = z12;
        this.f13572x = zzhVar;
    }

    @Override // T3.z
    public final int a() {
        return this.f13569l;
    }

    @Override // T3.z
    public final StockProfileImage b() {
        return this.f13563f;
    }

    @Override // T3.z
    public final zzh c() {
        return this.f13572x;
    }

    @Override // T3.z
    public final boolean d() {
        return this.f13571w;
    }

    @Override // T3.z
    public final boolean e() {
        return this.f13568k;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        z zVar = (z) obj;
        return AbstractC2544i.a(this.f13559b, zVar.f()) && AbstractC2544i.a(Boolean.valueOf(this.f13560c), Boolean.valueOf(zVar.h())) && AbstractC2544i.a(Boolean.valueOf(this.f13561d), Boolean.valueOf(zVar.l())) && AbstractC2544i.a(Boolean.valueOf(this.f13562e), Boolean.valueOf(zVar.r())) && AbstractC2544i.a(this.f13558a, zVar.getStatus()) && AbstractC2544i.a(this.f13563f, zVar.b()) && AbstractC2544i.a(Boolean.valueOf(this.f13564g), Boolean.valueOf(zVar.n())) && AbstractC2544i.a(Boolean.valueOf(this.f13565h), Boolean.valueOf(zVar.g())) && this.f13566i == zVar.zzb() && this.f13567j == zVar.m() && this.f13568k == zVar.e() && this.f13569l == zVar.a() && this.f13570v == zVar.zza() && this.f13571w == zVar.d() && AbstractC2544i.a(this.f13572x, zVar.c());
    }

    @Override // T3.z
    public final String f() {
        return this.f13559b;
    }

    @Override // T3.z
    public final boolean g() {
        return this.f13565h;
    }

    @Override // w3.i
    public final Status getStatus() {
        return this.f13558a;
    }

    @Override // T3.z
    public final boolean h() {
        return this.f13560c;
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f13559b, Boolean.valueOf(this.f13560c), Boolean.valueOf(this.f13561d), Boolean.valueOf(this.f13562e), this.f13558a, this.f13563f, Boolean.valueOf(this.f13564g), Boolean.valueOf(this.f13565h), Integer.valueOf(this.f13566i), Boolean.valueOf(this.f13567j), Boolean.valueOf(this.f13568k), Integer.valueOf(this.f13569l), Integer.valueOf(this.f13570v), Boolean.valueOf(this.f13571w), this.f13572x);
    }

    @Override // T3.z
    public final boolean l() {
        return this.f13561d;
    }

    @Override // T3.z
    public final boolean m() {
        return this.f13567j;
    }

    @Override // T3.z
    public final boolean n() {
        return this.f13564g;
    }

    @Override // T3.z
    public final boolean r() {
        return this.f13562e;
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("GamerTag", this.f13559b).a("IsGamerTagExplicitlySet", Boolean.valueOf(this.f13560c)).a("IsProfileVisible", Boolean.valueOf(this.f13561d)).a("IsVisibilityExplicitlySet", Boolean.valueOf(this.f13562e)).a("Status", this.f13558a).a("StockProfileImage", this.f13563f).a("IsProfileDiscoverable", Boolean.valueOf(this.f13564g)).a("AutoSignIn", Boolean.valueOf(this.f13565h)).a("httpErrorCode", Integer.valueOf(this.f13566i)).a("IsSettingsChangesProhibited", Boolean.valueOf(this.f13567j)).a("AllowFriendInvites", Boolean.valueOf(this.f13568k)).a("ProfileVisibility", Integer.valueOf(this.f13569l)).a("global_friends_list_visibility", Integer.valueOf(this.f13570v)).a("always_auto_sign_in", Boolean.valueOf(this.f13571w)).a("profileless_recall_summary", this.f13572x).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.u(parcel, 1, this.f13558a, i5, false);
        b.w(parcel, 2, this.f13559b, false);
        b.c(parcel, 3, this.f13560c);
        b.c(parcel, 4, this.f13561d);
        b.c(parcel, 5, this.f13562e);
        b.u(parcel, 6, this.f13563f, i5, false);
        b.c(parcel, 7, this.f13564g);
        b.c(parcel, 8, this.f13565h);
        b.n(parcel, 9, this.f13566i);
        b.c(parcel, 10, this.f13567j);
        b.c(parcel, 11, this.f13568k);
        b.n(parcel, 12, this.f13569l);
        b.n(parcel, 13, this.f13570v);
        b.c(parcel, 14, this.f13571w);
        b.u(parcel, 15, this.f13572x, i5, false);
        b.b(parcel, a5);
    }

    @Override // T3.z
    public final int zza() {
        return this.f13570v;
    }

    @Override // T3.z
    public final int zzb() {
        return this.f13566i;
    }
}
