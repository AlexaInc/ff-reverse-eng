package com.google.android.gms.common.stats;

import A3.b;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;

@Deprecated
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class WakeLockEvent extends StatsEvent {

    @NonNull
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    final int f13020a;

    /* renamed from: b, reason: collision with root package name */
    private final long f13021b;

    /* renamed from: c, reason: collision with root package name */
    private final int f13022c;

    /* renamed from: d, reason: collision with root package name */
    private final String f13023d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13024e;

    /* renamed from: f, reason: collision with root package name */
    private final String f13025f;

    /* renamed from: g, reason: collision with root package name */
    private final int f13026g;

    /* renamed from: h, reason: collision with root package name */
    private final List f13027h;

    /* renamed from: i, reason: collision with root package name */
    private final String f13028i;

    /* renamed from: j, reason: collision with root package name */
    private final long f13029j;

    /* renamed from: k, reason: collision with root package name */
    private final int f13030k;

    /* renamed from: l, reason: collision with root package name */
    private final String f13031l;

    /* renamed from: v, reason: collision with root package name */
    private final float f13032v;

    /* renamed from: w, reason: collision with root package name */
    private final long f13033w;

    /* renamed from: x, reason: collision with root package name */
    private final boolean f13034x;

    WakeLockEvent(int i5, long j5, int i6, String str, int i7, List list, String str2, long j6, int i8, String str3, String str4, float f5, long j7, String str5, boolean z5) {
        this.f13020a = i5;
        this.f13021b = j5;
        this.f13022c = i6;
        this.f13023d = str;
        this.f13024e = str3;
        this.f13025f = str5;
        this.f13026g = i7;
        this.f13027h = list;
        this.f13028i = str2;
        this.f13029j = j6;
        this.f13030k = i8;
        this.f13031l = str4;
        this.f13032v = f5;
        this.f13033w = j7;
        this.f13034x = z5;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String a() {
        List list = this.f13027h;
        String join = list == null ? "" : TextUtils.join(",", list);
        int i5 = this.f13030k;
        String str = this.f13024e;
        String str2 = this.f13031l;
        float f5 = this.f13032v;
        String str3 = this.f13025f;
        int i6 = this.f13026g;
        String str4 = this.f13023d;
        boolean z5 = this.f13034x;
        int length = String.valueOf(str4).length() + 2 + String.valueOf(i6).length() + 1 + String.valueOf(join).length() + 1 + String.valueOf(i5).length();
        if (str == null) {
            str = "";
        }
        int length2 = length + 1 + str.length() + 1;
        if (str2 == null) {
            str2 = "";
        }
        int length3 = length2 + str2.length() + 1 + String.valueOf(f5).length() + 1;
        String str5 = str3 != null ? str3 : "";
        StringBuilder sb = new StringBuilder(length3 + str5.length() + 1 + String.valueOf(z5).length());
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(i6);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i5);
        sb.append("\t");
        sb.append(str);
        sb.append("\t");
        sb.append(str2);
        sb.append("\t");
        sb.append(f5);
        sb.append("\t");
        sb.append(str5);
        sb.append("\t");
        sb.append(z5);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.n(parcel, 1, this.f13020a);
        b.r(parcel, 2, this.f13021b);
        b.w(parcel, 4, this.f13023d, false);
        b.n(parcel, 5, this.f13026g);
        b.y(parcel, 6, this.f13027h, false);
        b.r(parcel, 8, this.f13029j);
        b.w(parcel, 10, this.f13024e, false);
        b.n(parcel, 11, this.f13022c);
        b.w(parcel, 12, this.f13028i, false);
        b.w(parcel, 13, this.f13031l, false);
        b.n(parcel, 14, this.f13030k);
        b.k(parcel, 15, this.f13032v);
        b.r(parcel, 16, this.f13033w);
        b.w(parcel, 17, this.f13025f, false);
        b.c(parcel, 18, this.f13034x);
        b.b(parcel, a5);
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long zza() {
        return this.f13021b;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int zzb() {
        return this.f13022c;
    }
}
