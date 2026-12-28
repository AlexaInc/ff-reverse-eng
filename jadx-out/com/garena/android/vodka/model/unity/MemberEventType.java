package com.garena.android.vodka.model.unity;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class MemberEventType {
    private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
    private static final /* synthetic */ com.garena.android.vodka.model.unity.MemberEventType[] $VALUES;

    @org.jetbrains.annotations.NotNull
    public static final com.garena.android.vodka.model.unity.MemberEventType.Companion Companion;
    public static final com.garena.android.vodka.model.unity.MemberEventType JOIN = new com.garena.android.vodka.model.unity.MemberEventType("JOIN", 0, 0);
    public static final com.garena.android.vodka.model.unity.MemberEventType LEAVE = new com.garena.android.vodka.model.unity.MemberEventType("LEAVE", 1, 1);
    public static final com.garena.android.vodka.model.unity.MemberEventType START_SPEAKING = new com.garena.android.vodka.model.unity.MemberEventType("START_SPEAKING", 2, 2);
    public static final com.garena.android.vodka.model.unity.MemberEventType STOP_SPEAKING = new com.garena.android.vodka.model.unity.MemberEventType("STOP_SPEAKING", 3, 3);

    @org.jetbrains.annotations.NotNull
    private static final java.util.Map<java.lang.Integer, com.garena.android.vodka.model.unity.MemberEventType> map;
    private final int value;

    @kotlin.Metadata
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.garena.android.vodka.model.unity.MemberEventType fromInt(int i9) {
            return (com.garena.android.vodka.model.unity.MemberEventType) com.garena.android.vodka.model.unity.MemberEventType.map.get(java.lang.Integer.valueOf(i9));
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ com.garena.android.vodka.model.unity.MemberEventType[] $values() {
        return new com.garena.android.vodka.model.unity.MemberEventType[]{JOIN, LEAVE, START_SPEAKING, STOP_SPEAKING};
    }

    static {
        com.garena.android.vodka.model.unity.MemberEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y7.AbstractC3489b.a($values);
        Companion = new com.garena.android.vodka.model.unity.MemberEventType.Companion(null);
        y7.InterfaceC3488a entries = getEntries();
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap(kotlin.ranges.d.b(kotlin.collections.F.e(kotlin.collections.CollectionsKt.v(entries, 10)), 16));
        for (java.lang.Object obj : entries) {
            linkedHashMap.put(java.lang.Integer.valueOf(((com.garena.android.vodka.model.unity.MemberEventType) obj).value), obj);
        }
        map = linkedHashMap;
    }

    private MemberEventType(java.lang.String str, int i9, int i10) {
        this.value = i10;
    }

    @org.jetbrains.annotations.NotNull
    public static y7.InterfaceC3488a getEntries() {
        return $ENTRIES;
    }

    public static com.garena.android.vodka.model.unity.MemberEventType valueOf(java.lang.String str) {
        return (com.garena.android.vodka.model.unity.MemberEventType) java.lang.Enum.valueOf(com.garena.android.vodka.model.unity.MemberEventType.class, str);
    }

    public static com.garena.android.vodka.model.unity.MemberEventType[] values() {
        return (com.garena.android.vodka.model.unity.MemberEventType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
