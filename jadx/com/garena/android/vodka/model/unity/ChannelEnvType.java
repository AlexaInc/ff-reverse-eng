package com.garena.android.vodka.model.unity;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.d;
import org.jetbrains.annotations.NotNull;
import y7.a;
import y7.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class ChannelEnvType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ChannelEnvType[] $VALUES;

    @NotNull
    public static final Companion Companion;

    @NotNull
    private static final Map<Integer, ChannelEnvType> map;
    private final int value;
    public static final ChannelEnvType SIMPLE = new ChannelEnvType("SIMPLE", 0, 0);
    public static final ChannelEnvType COMPLEX = new ChannelEnvType("COMPLEX", 1, 1);

    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final ChannelEnvType fromInt(int i5) {
            ChannelEnvType channelEnvType = (ChannelEnvType) ChannelEnvType.map.get(Integer.valueOf(i5));
            return channelEnvType == null ? ChannelEnvType.SIMPLE : channelEnvType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ ChannelEnvType[] $values() {
        return new ChannelEnvType[]{SIMPLE, COMPLEX};
    }

    static {
        ChannelEnvType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
        Companion = new Companion(null);
        a entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.b(F.e(CollectionsKt.v(entries, 10)), 16));
        for (Object obj : entries) {
            linkedHashMap.put(Integer.valueOf(((ChannelEnvType) obj).value), obj);
        }
        map = linkedHashMap;
    }

    private ChannelEnvType(String str, int i5, int i6) {
        this.value = i6;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static ChannelEnvType valueOf(String str) {
        return (ChannelEnvType) Enum.valueOf(ChannelEnvType.class, str);
    }

    public static ChannelEnvType[] values() {
        return (ChannelEnvType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
