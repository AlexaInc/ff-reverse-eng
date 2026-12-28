package com.garena.android.vodka.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaPayload {

    @SerializedName("event_type")
    @NotNull
    private final EventType eventType;

    @SerializedName("event_payload")
    @NotNull
    private final String payload;

    public VodkaPayload(@NotNull EventType eventType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(str, "payload");
        this.eventType = eventType;
        this.payload = str;
    }

    public static /* synthetic */ VodkaPayload copy$default(VodkaPayload vodkaPayload, EventType eventType, String str, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            eventType = vodkaPayload.eventType;
        }
        if ((i5 & 2) != 0) {
            str = vodkaPayload.payload;
        }
        return vodkaPayload.copy(eventType, str);
    }

    @NotNull
    public final EventType component1() {
        return this.eventType;
    }

    @NotNull
    public final String component2() {
        return this.payload;
    }

    @NotNull
    public final VodkaPayload copy(@NotNull EventType eventType, @NotNull String str) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(str, "payload");
        return new VodkaPayload(eventType, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VodkaPayload)) {
            return false;
        }
        VodkaPayload vodkaPayload = (VodkaPayload) obj;
        return this.eventType == vodkaPayload.eventType && Intrinsics.a(this.payload, vodkaPayload.payload);
    }

    @NotNull
    public final EventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return (this.eventType.hashCode() * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "VodkaPayload(eventType=" + this.eventType + ", payload=" + this.payload + ")";
    }
}
