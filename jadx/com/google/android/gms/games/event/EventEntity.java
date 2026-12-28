package com.google.android.gms.games.event;

import A3.b;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.internal.zzh;
import z3.AbstractC2544i;

@UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EventEntity extends zzh implements Event {

    @NonNull
    public static final Parcelable.Creator<EventEntity> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f13525a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13526b;

    /* renamed from: c, reason: collision with root package name */
    private final String f13527c;

    /* renamed from: d, reason: collision with root package name */
    private final Uri f13528d;

    /* renamed from: e, reason: collision with root package name */
    private final String f13529e;

    /* renamed from: f, reason: collision with root package name */
    private final PlayerEntity f13530f;

    /* renamed from: g, reason: collision with root package name */
    private final long f13531g;

    /* renamed from: h, reason: collision with root package name */
    private final String f13532h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f13533i;

    public EventEntity(Event event) {
        this.f13525a = event.t1();
        this.f13526b = event.getName();
        this.f13527c = event.getDescription();
        this.f13528d = event.j();
        this.f13529e = event.getIconImageUrl();
        this.f13530f = (PlayerEntity) event.M().k2();
        this.f13531g = event.getValue();
        this.f13532h = event.u2();
        this.f13533i = event.isVisible();
    }

    static int I2(Event event) {
        return AbstractC2544i.b(event.t1(), event.getName(), event.getDescription(), event.j(), event.getIconImageUrl(), event.M(), Long.valueOf(event.getValue()), event.u2(), Boolean.valueOf(event.isVisible()));
    }

    static String J2(Event event) {
        return AbstractC2544i.c(event).a("Id", event.t1()).a("Name", event.getName()).a("Description", event.getDescription()).a("IconImageUri", event.j()).a("IconImageUrl", event.getIconImageUrl()).a("Player", event.M()).a("Value", Long.valueOf(event.getValue())).a("FormattedValue", event.u2()).a("isVisible", Boolean.valueOf(event.isVisible())).toString();
    }

    static boolean K2(Event event, Object obj) {
        if (!(obj instanceof Event)) {
            return false;
        }
        if (event == obj) {
            return true;
        }
        Event event2 = (Event) obj;
        return AbstractC2544i.a(event2.t1(), event.t1()) && AbstractC2544i.a(event2.getName(), event.getName()) && AbstractC2544i.a(event2.getDescription(), event.getDescription()) && AbstractC2544i.a(event2.j(), event.j()) && AbstractC2544i.a(event2.getIconImageUrl(), event.getIconImageUrl()) && AbstractC2544i.a(event2.M(), event.M()) && AbstractC2544i.a(Long.valueOf(event2.getValue()), Long.valueOf(event.getValue())) && AbstractC2544i.a(event2.u2(), event.u2()) && AbstractC2544i.a(Boolean.valueOf(event2.isVisible()), Boolean.valueOf(event.isVisible()));
    }

    @Override // com.google.android.gms.games.event.Event
    public Player M() {
        return this.f13530f;
    }

    public boolean equals(Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.event.Event
    public String getDescription() {
        return this.f13527c;
    }

    @Override // com.google.android.gms.games.event.Event
    public String getIconImageUrl() {
        return this.f13529e;
    }

    @Override // com.google.android.gms.games.event.Event
    public String getName() {
        return this.f13526b;
    }

    @Override // com.google.android.gms.games.event.Event
    public long getValue() {
        return this.f13531g;
    }

    public int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public boolean isVisible() {
        return this.f13533i;
    }

    @Override // com.google.android.gms.games.event.Event
    public Uri j() {
        return this.f13528d;
    }

    @Override // com.google.android.gms.games.event.Event
    public String t1() {
        return this.f13525a;
    }

    public String toString() {
        return J2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public String u2() {
        return this.f13532h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i5) {
        int a5 = b.a(parcel);
        b.w(parcel, 1, t1(), false);
        b.w(parcel, 2, getName(), false);
        b.w(parcel, 3, getDescription(), false);
        b.u(parcel, 4, j(), i5, false);
        b.w(parcel, 5, getIconImageUrl(), false);
        b.u(parcel, 6, M(), i5, false);
        b.r(parcel, 7, getValue());
        b.w(parcel, 8, u2(), false);
        b.c(parcel, 9, isVisible());
        b.b(parcel, a5);
    }

    EventEntity(String str, String str2, String str3, Uri uri, String str4, Player player, long j5, String str5, boolean z5) {
        this.f13525a = str;
        this.f13526b = str2;
        this.f13527c = str3;
        this.f13528d = uri;
        this.f13529e = str4;
        this.f13530f = new PlayerEntity(player);
        this.f13531g = j5;
        this.f13532h = str5;
        this.f13533i = z5;
    }
}
