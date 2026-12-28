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
public final class MemberEventType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ MemberEventType[] $VALUES;

    @NotNull
    public static final Companion Companion;
    public static final MemberEventType JOIN = new MemberEventType("JOIN", 0, 0);
    public static final MemberEventType LEAVE = new MemberEventType("LEAVE", 1, 1);
    public static final MemberEventType START_SPEAKING = new MemberEventType("START_SPEAKING", 2, 2);
    public static final MemberEventType STOP_SPEAKING = new MemberEventType("STOP_SPEAKING", 3, 3);

    @NotNull
    private static final Map<Integer, MemberEventType> map;
    private final int value;

    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MemberEventType fromInt(int i5) {
            return (MemberEventType) MemberEventType.map.get(Integer.valueOf(i5));
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ MemberEventType[] $values() {
        return new MemberEventType[]{JOIN, LEAVE, START_SPEAKING, STOP_SPEAKING};
    }

    static {
        MemberEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
        Companion = new Companion(null);
        a entries = getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap(d.b(F.e(CollectionsKt.v(entries, 10)), 16));
        for (Object obj : entries) {
            linkedHashMap.put(Integer.valueOf(((MemberEventType) obj).value), obj);
        }
        map = linkedHashMap;
    }

    private MemberEventType(String str, int i5, int i6) {
        this.value = i6;
    }

    @NotNull
    public static a getEntries() {
        return $ENTRIES;
    }

    public static MemberEventType valueOf(String str) {
        return (MemberEventType) Enum.valueOf(MemberEventType.class, str);
    }

    public static MemberEventType[] values() {
        return (MemberEventType[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
