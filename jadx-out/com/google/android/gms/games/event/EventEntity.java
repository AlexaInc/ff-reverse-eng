package com.google.android.gms.games.event;

@com.google.android.apps.common.proguard.UsedByReflection("GamesGmsClientImpl.java")
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EventEntity extends com.google.android.gms.games.internal.zzh implements com.google.android.gms.games.event.Event {

    @androidx.annotation.NonNull
    public static final android.os.Parcelable.Creator<com.google.android.gms.games.event.EventEntity> CREATOR = new com.google.android.gms.games.event.a();

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f16608a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f16609b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f16610c;

    /* renamed from: d, reason: collision with root package name */
    private final android.net.Uri f16611d;

    /* renamed from: e, reason: collision with root package name */
    private final java.lang.String f16612e;

    /* renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.games.PlayerEntity f16613f;

    /* renamed from: g, reason: collision with root package name */
    private final long f16614g;

    /* renamed from: h, reason: collision with root package name */
    private final java.lang.String f16615h;

    /* renamed from: i, reason: collision with root package name */
    private final boolean f16616i;

    public EventEntity(com.google.android.gms.games.event.Event event) {
        this.f16608a = event.t1();
        this.f16609b = event.getName();
        this.f16610c = event.getDescription();
        this.f16611d = event.j();
        this.f16612e = event.getIconImageUrl();
        this.f16613f = (com.google.android.gms.games.PlayerEntity) event.M().k2();
        this.f16614g = event.getValue();
        this.f16615h = event.u2();
        this.f16616i = event.isVisible();
    }

    static int I2(com.google.android.gms.games.event.Event event) {
        return z3.AbstractC3517i.b(event.t1(), event.getName(), event.getDescription(), event.j(), event.getIconImageUrl(), event.M(), java.lang.Long.valueOf(event.getValue()), event.u2(), java.lang.Boolean.valueOf(event.isVisible()));
    }

    static java.lang.String J2(com.google.android.gms.games.event.Event event) {
        return z3.AbstractC3517i.c(event).a("Id", event.t1()).a("Name", event.getName()).a("Description", event.getDescription()).a("IconImageUri", event.j()).a("IconImageUrl", event.getIconImageUrl()).a("Player", event.M()).a("Value", java.lang.Long.valueOf(event.getValue())).a("FormattedValue", event.u2()).a("isVisible", java.lang.Boolean.valueOf(event.isVisible())).toString();
    }

    static boolean K2(com.google.android.gms.games.event.Event event, java.lang.Object obj) {
        if (!(obj instanceof com.google.android.gms.games.event.Event)) {
            return false;
        }
        if (event == obj) {
            return true;
        }
        com.google.android.gms.games.event.Event event2 = (com.google.android.gms.games.event.Event) obj;
        return z3.AbstractC3517i.a(event2.t1(), event.t1()) && z3.AbstractC3517i.a(event2.getName(), event.getName()) && z3.AbstractC3517i.a(event2.getDescription(), event.getDescription()) && z3.AbstractC3517i.a(event2.j(), event.j()) && z3.AbstractC3517i.a(event2.getIconImageUrl(), event.getIconImageUrl()) && z3.AbstractC3517i.a(event2.M(), event.M()) && z3.AbstractC3517i.a(java.lang.Long.valueOf(event2.getValue()), java.lang.Long.valueOf(event.getValue())) && z3.AbstractC3517i.a(event2.u2(), event.u2()) && z3.AbstractC3517i.a(java.lang.Boolean.valueOf(event2.isVisible()), java.lang.Boolean.valueOf(event.isVisible()));
    }

    @Override // com.google.android.gms.games.event.Event
    public com.google.android.gms.games.Player M() {
        return this.f16613f;
    }

    public boolean equals(java.lang.Object obj) {
        return K2(this, obj);
    }

    @Override // com.google.android.gms.games.event.Event
    public java.lang.String getDescription() {
        return this.f16610c;
    }

    @Override // com.google.android.gms.games.event.Event
    public java.lang.String getIconImageUrl() {
        return this.f16612e;
    }

    @Override // com.google.android.gms.games.event.Event
    public java.lang.String getName() {
        return this.f16609b;
    }

    @Override // com.google.android.gms.games.event.Event
    public long getValue() {
        return this.f16614g;
    }

    public int hashCode() {
        return I2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public boolean isVisible() {
        return this.f16616i;
    }

    @Override // com.google.android.gms.games.event.Event
    public android.net.Uri j() {
        return this.f16611d;
    }

    @Override // com.google.android.gms.games.event.Event
    public java.lang.String t1() {
        return this.f16608a;
    }

    public java.lang.String toString() {
        return J2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public java.lang.String u2() {
        return this.f16615h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel parcel, int i9) {
        int a9 = A3.b.a(parcel);
        A3.b.w(parcel, 1, t1(), false);
        A3.b.w(parcel, 2, getName(), false);
        A3.b.w(parcel, 3, getDescription(), false);
        A3.b.u(parcel, 4, j(), i9, false);
        A3.b.w(parcel, 5, getIconImageUrl(), false);
        A3.b.u(parcel, 6, M(), i9, false);
        A3.b.r(parcel, 7, getValue());
        A3.b.w(parcel, 8, u2(), false);
        A3.b.c(parcel, 9, isVisible());
        A3.b.b(parcel, a9);
    }

    EventEntity(java.lang.String str, java.lang.String str2, java.lang.String str3, android.net.Uri uri, java.lang.String str4, com.google.android.gms.games.Player player, long j9, java.lang.String str5, boolean z9) {
        this.f16608a = str;
        this.f16609b = str2;
        this.f16610c = str3;
        this.f16611d = uri;
        this.f16612e = str4;
        this.f16613f = new com.google.android.gms.games.PlayerEntity(player);
        this.f16614g = j9;
        this.f16615h = str5;
        this.f16616i = z9;
    }
}
