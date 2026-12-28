package com.garena.android.vodka.model.unity;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import y7.a;
import y7.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ChannelType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ChannelType[] $VALUES;
    private final int value;
    public static final ChannelType SFU = new ChannelType("SFU", 0, 0);
    public static final ChannelType MCU = new ChannelType("MCU", 1, 1);

    private static final /* synthetic */ ChannelType[] $values() {
        return new ChannelType[]{SFU, MCU};
    }

    static {
        ChannelType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
    }

    private ChannelType(String str, int i5, int i6) {
        this.value = i6;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static ChannelType valueOf(String str) {
        return (ChannelType) Enum.valueOf(ChannelType.class, str);
    }

    public static ChannelType[] values() {
        return (ChannelType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
