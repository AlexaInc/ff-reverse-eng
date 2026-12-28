package com.garena.android.vodka.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class EventType {
    private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
    private static final /* synthetic */ com.garena.android.vodka.model.EventType[] $VALUES;
    public static final com.garena.android.vodka.model.EventType VodkaSignalingLogin = new com.garena.android.vodka.model.EventType("VodkaSignalingLogin", 0);
    public static final com.garena.android.vodka.model.EventType VodkaVoiceConnect = new com.garena.android.vodka.model.EventType("VodkaVoiceConnect", 1);
    public static final com.garena.android.vodka.model.EventType VodkaVoiceQuality = new com.garena.android.vodka.model.EventType("VodkaVoiceQuality", 2);
    public static final com.garena.android.vodka.model.EventType VodkaAuth = new com.garena.android.vodka.model.EventType("VodkaAuth", 3);
    public static final com.garena.android.vodka.model.EventType VodkaJoin = new com.garena.android.vodka.model.EventType("VodkaJoin", 4);

    private static final /* synthetic */ com.garena.android.vodka.model.EventType[] $values() {
        return new com.garena.android.vodka.model.EventType[]{VodkaSignalingLogin, VodkaVoiceConnect, VodkaVoiceQuality, VodkaAuth, VodkaJoin};
    }

    static {
        com.garena.android.vodka.model.EventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y7.AbstractC3489b.a($values);
    }

    private EventType(java.lang.String str, int i9) {
    }

    @org.jetbrains.annotations.NotNull
    public static y7.InterfaceC3488a getEntries() {
        return $ENTRIES;
    }

    public static com.garena.android.vodka.model.EventType valueOf(java.lang.String str) {
        return (com.garena.android.vodka.model.EventType) java.lang.Enum.valueOf(com.garena.android.vodka.model.EventType.class, str);
    }

    public static com.garena.android.vodka.model.EventType[] values() {
        return (com.garena.android.vodka.model.EventType[]) $VALUES.clone();
    }
}
