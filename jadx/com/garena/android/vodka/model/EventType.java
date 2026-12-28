package com.garena.android.vodka.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import y7.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EventType {
    private static final /* synthetic */ y7.a $ENTRIES;
    private static final /* synthetic */ EventType[] $VALUES;
    public static final EventType VodkaSignalingLogin = new EventType("VodkaSignalingLogin", 0);
    public static final EventType VodkaVoiceConnect = new EventType("VodkaVoiceConnect", 1);
    public static final EventType VodkaVoiceQuality = new EventType("VodkaVoiceQuality", 2);
    public static final EventType VodkaAuth = new EventType("VodkaAuth", 3);
    public static final EventType VodkaJoin = new EventType("VodkaJoin", 4);

    private static final /* synthetic */ EventType[] $values() {
        return new EventType[]{VodkaSignalingLogin, VodkaVoiceConnect, VodkaVoiceQuality, VodkaAuth, VodkaJoin};
    }

    static {
        EventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
    }

    private EventType(String str, int i5) {
    }

    @NotNull
    public static y7.a getEntries() {
        return $ENTRIES;
    }

    public static EventType valueOf(String str) {
        return (EventType) Enum.valueOf(EventType.class, str);
    }

    public static EventType[] values() {
        return (EventType[]) $VALUES.clone();
    }
}
