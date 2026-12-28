package com.garena.android.vodka.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import s7.n;
import y7.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class VodkaLogLevel {
    private static final /* synthetic */ y7.a $ENTRIES;
    private static final /* synthetic */ VodkaLogLevel[] $VALUES;

    @NotNull
    public static final Companion Companion;
    private final int value;
    public static final VodkaLogLevel Verbose = new VodkaLogLevel("Verbose", 0, 0);
    public static final VodkaLogLevel Debug = new VodkaLogLevel("Debug", 1, 1);
    public static final VodkaLogLevel Info = new VodkaLogLevel("Info", 2, 2);
    public static final VodkaLogLevel Warning = new VodkaLogLevel("Warning", 3, 3);
    public static final VodkaLogLevel Error = new VodkaLogLevel("Error", 4, 4);
    public static final VodkaLogLevel Fatal = new VodkaLogLevel("Fatal", 5, 5);

    @Metadata
    public static final class Companion {

        @Metadata
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[VodkaLogLevel.values().length];
                try {
                    iArr[VodkaLogLevel.Fatal.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VodkaLogLevel.Error.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VodkaLogLevel.Warning.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[VodkaLogLevel.Info.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[VodkaLogLevel.Debug.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[VodkaLogLevel.Verbose.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final VodkaLogLevel fromValue(int i5) {
            Object obj;
            Iterator it = VodkaLogLevel.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((VodkaLogLevel) obj).getValue() == i5) {
                    break;
                }
            }
            VodkaLogLevel vodkaLogLevel = (VodkaLogLevel) obj;
            return vodkaLogLevel == null ? VodkaLogLevel.Warning : vodkaLogLevel;
        }

        public final int mapVodkaLogLevelToAndroid(int i5) {
            switch (WhenMappings.$EnumSwitchMapping$0[fromValue(i5).ordinal()]) {
                case 1:
                    return 7;
                case 2:
                    return 6;
                case 3:
                    return 5;
                case 4:
                    return 4;
                case 5:
                    return 3;
                case 6:
                    return 2;
                default:
                    throw new n();
            }
        }

        public final int normalize(int i5) {
            return fromValue(i5).getValue();
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ VodkaLogLevel[] $values() {
        return new VodkaLogLevel[]{Verbose, Debug, Info, Warning, Error, Fatal};
    }

    static {
        VodkaLogLevel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
        Companion = new Companion(null);
    }

    private VodkaLogLevel(String str, int i5, int i6) {
        this.value = i6;
    }

    @NotNull
    public static y7.a getEntries() {
        return $ENTRIES;
    }

    public static VodkaLogLevel valueOf(String str) {
        return (VodkaLogLevel) Enum.valueOf(VodkaLogLevel.class, str);
    }

    public static VodkaLogLevel[] values() {
        return (VodkaLogLevel[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
