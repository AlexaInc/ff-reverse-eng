package com.google.android.gms.games.event;

import android.net.Uri;
import android.os.Parcel;
import com.google.android.gms.games.Player;
import com.google.android.gms.games.PlayerRef;
import y3.d;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EventRef extends d implements Event {
    @Override // com.google.android.gms.games.event.Event
    public final Player M() {
        return new PlayerRef(this.f24070a, this.f24071b, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // y3.d
    public final boolean equals(Object obj) {
        return EventEntity.K2(this, obj);
    }

    @Override // com.google.android.gms.games.event.Event
    public final String getDescription() {
        return o("description");
    }

    @Override // com.google.android.gms.games.event.Event
    public String getIconImageUrl() {
        return o("icon_image_url");
    }

    @Override // com.google.android.gms.games.event.Event
    public final String getName() {
        return o("name");
    }

    @Override // com.google.android.gms.games.event.Event
    public final long getValue() {
        return n("value");
    }

    @Override // y3.d
    public final int hashCode() {
        return EventEntity.I2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public final boolean isVisible() {
        return i("visibility");
    }

    @Override // com.google.android.gms.games.event.Event
    public final Uri j() {
        return r("icon_image_uri");
    }

    @Override // com.google.android.gms.games.event.Event
    public final String t1() {
        return o("external_event_id");
    }

    public final String toString() {
        return EventEntity.J2(this);
    }

    @Override // com.google.android.gms.games.event.Event
    public final String u2() {
        return o("formatted_value");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        new EventEntity(this).writeToParcel(parcel, i5);
    }
}
