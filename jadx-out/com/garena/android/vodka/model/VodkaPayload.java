package com.garena.android.vodka.model;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaPayload {

    @com.google.gson.annotations.SerializedName("event_type")
    @org.jetbrains.annotations.NotNull
    private final com.garena.android.vodka.model.EventType eventType;

    @com.google.gson.annotations.SerializedName("event_payload")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String payload;

    public VodkaPayload(@org.jetbrains.annotations.NotNull com.garena.android.vodka.model.EventType eventType, @org.jetbrains.annotations.NotNull java.lang.String payload) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(eventType, "eventType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        this.eventType = eventType;
        this.payload = payload;
    }

    public static /* synthetic */ com.garena.android.vodka.model.VodkaPayload copy$default(com.garena.android.vodka.model.VodkaPayload vodkaPayload, com.garena.android.vodka.model.EventType eventType, java.lang.String str, int i9, java.lang.Object obj) {
        if ((i9 & 1) != 0) {
            eventType = vodkaPayload.eventType;
        }
        if ((i9 & 2) != 0) {
            str = vodkaPayload.payload;
        }
        return vodkaPayload.copy(eventType, str);
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.EventType component1() {
        return this.eventType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return this.payload;
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.VodkaPayload copy(@org.jetbrains.annotations.NotNull com.garena.android.vodka.model.EventType eventType, @org.jetbrains.annotations.NotNull java.lang.String payload) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(eventType, "eventType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(payload, "payload");
        return new com.garena.android.vodka.model.VodkaPayload(eventType, payload);
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof com.garena.android.vodka.model.VodkaPayload)) {
            return false;
        }
        com.garena.android.vodka.model.VodkaPayload vodkaPayload = (com.garena.android.vodka.model.VodkaPayload) obj;
        return this.eventType == vodkaPayload.eventType && kotlin.jvm.internal.Intrinsics.a(this.payload, vodkaPayload.payload);
    }

    @org.jetbrains.annotations.NotNull
    public final com.garena.android.vodka.model.EventType getEventType() {
        return this.eventType;
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getPayload() {
        return this.payload;
    }

    public int hashCode() {
        return (this.eventType.hashCode() * 31) + this.payload.hashCode();
    }

    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return "VodkaPayload(eventType=" + this.eventType + ", payload=" + this.payload + ")";
    }
}
