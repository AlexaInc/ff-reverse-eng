package com.google.android.gms.games.event;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class EventRef extends y3.d implements com.google.android.gms.games.event.Event {
    @Override // com.google.android.gms.games.event.Event
    public final com.google.android.gms.games.Player M() {
        return new com.google.android.gms.games.PlayerRef(this.f32867a, this.f32868b, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(java.lang.Object obj) {
        return com.google.android.gms.games.event.EventEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.event.Event
    public final java.lang.String getDescription() {
        return o("description");
    }

    @Override // com.google.android.gms.games.event.Event
    public java.lang.String getIconImageUrl() {
        return o("icon_image_url");
    }

    @Override // com.google.android.gms.games.event.Event
    public final java.lang.String getName() {
        return o("name");
    }

    @Override // com.google.android.gms.games.event.Event
    public final long getValue() {
        return n("value");
    }

    @Override // y3.d
    public final int hashCode() {
        return com.google.android.gms.games.event.EventEntity.I2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public final boolean isVisible() {
        return i("visibility");
    }

    @Override // com.google.android.gms.games.event.Event
    public final android.net.Uri j() {
        return r("icon_image_uri");
    }

    @Override // com.google.android.gms.games.event.Event
    public final java.lang.String t1() {
        return o("external_event_id");
    }

    public final java.lang.String toString() {
        return com.google.android.gms.games.event.EventEntity.J2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public final java.lang.String u2() {
        return o("formatted_value");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(android.os.Parcel parcel, int i9) {
        new com.google.android.gms.games.event.EventEntity(this).writeToParcel(parcel, i9);
    }
}
