package com.garena.android.vodka.model.unity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class ChannelEnvType {
    private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
    private static final /* synthetic */ com.garena.android.vodka.model.unity.ChannelEnvType[] $VALUES;

    @org.jetbrains.annotations.NotNull
    public static final com.garena.android.vodka.model.unity.ChannelEnvType.Companion Companion;

    @org.jetbrains.annotations.NotNull
    private static final java.util.Map<java.lang.Integer, com.garena.android.vodka.model.unity.ChannelEnvType> map;
    private final int value;
    public static final com.garena.android.vodka.model.unity.ChannelEnvType SIMPLE = new com.garena.android.vodka.model.unity.ChannelEnvType("SIMPLE", 0, 0);
    public static final com.garena.android.vodka.model.unity.ChannelEnvType COMPLEX = new com.garena.android.vodka.model.unity.ChannelEnvType("COMPLEX", 1, 1);

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @org.jetbrains.annotations.NotNull
        public final com.garena.android.vodka.model.unity.ChannelEnvType fromInt(int i9) {
            com.garena.android.vodka.model.unity.ChannelEnvType channelEnvType = (com.garena.android.vodka.model.unity.ChannelEnvType) com.garena.android.vodka.model.unity.ChannelEnvType.map.get(java.lang.Integer.valueOf(i9));
            return channelEnvType == null ? com.garena.android.vodka.model.unity.ChannelEnvType.SIMPLE : channelEnvType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ com.garena.android.vodka.model.unity.ChannelEnvType[] $values() {
        return new com.garena.android.vodka.model.unity.ChannelEnvType[]{SIMPLE, COMPLEX};
    }

    static {
        com.garena.android.vodka.model.unity.ChannelEnvType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y7.AbstractC3489b.a($values);
        Companion = new com.garena.android.vodka.model.unity.ChannelEnvType.Companion(null);
        y7.InterfaceC3488a entries = getEntries();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.d.b(kotlin.collections.F.e(kotlin.collections.CollectionsKt.v(entries, 10)), 16));
        for (java.lang.Object obj : entries) {
            linkedHashMap.put(java.lang.Integer.valueOf(((com.garena.android.vodka.model.unity.ChannelEnvType) obj).value), obj);
        }
        map = linkedHashMap;
    }

    private ChannelEnvType(java.lang.String str, int i9, int i10) {
        this.value = i10;
    }

    @org.jetbrains.annotations.NotNull
    public static y7.InterfaceC3488a getEntries() {
        return $ENTRIES;
    }

    public static com.garena.android.vodka.model.unity.ChannelEnvType valueOf(java.lang.String str) {
        return (com.garena.android.vodka.model.unity.ChannelEnvType) java.lang.Enum.valueOf(com.garena.android.vodka.model.unity.ChannelEnvType.class, str);
    }

    public static com.garena.android.vodka.model.unity.ChannelEnvType[] values() {
        return (com.garena.android.vodka.model.unity.ChannelEnvType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
