package com.garena.android.vodka.model.unity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ChannelType {
    private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
    private static final /* synthetic */ com.garena.android.vodka.model.unity.ChannelType[] $VALUES;
    private final int value;
    public static final com.garena.android.vodka.model.unity.ChannelType SFU = new com.garena.android.vodka.model.unity.ChannelType("SFU", 0, 0);
    public static final com.garena.android.vodka.model.unity.ChannelType MCU = new com.garena.android.vodka.model.unity.ChannelType("MCU", 1, 1);

    private static final /* synthetic */ com.garena.android.vodka.model.unity.ChannelType[] $values() {
        return new com.garena.android.vodka.model.unity.ChannelType[]{SFU, MCU};
    }

    static {
        com.garena.android.vodka.model.unity.ChannelType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y7.AbstractC3489b.a($values);
    }

    private ChannelType(java.lang.String str, int i9, int i10) {
        this.value = i10;
    }

    @org.jetbrains.annotations.NotNull
    public static y7.InterfaceC3488a getEntries() {
        return $ENTRIES;
    }

    public static com.garena.android.vodka.model.unity.ChannelType valueOf(java.lang.String str) {
        return (com.garena.android.vodka.model.unity.ChannelType) java.lang.Enum.valueOf(com.garena.android.vodka.model.unity.ChannelType.class, str);
    }

    public static com.garena.android.vodka.model.unity.ChannelType[] values() {
        return (com.garena.android.vodka.model.unity.ChannelType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
