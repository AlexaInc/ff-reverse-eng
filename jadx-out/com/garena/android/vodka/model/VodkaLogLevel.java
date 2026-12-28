package com.garena.android.vodka.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class VodkaLogLevel {
    private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
    private static final /* synthetic */ com.garena.android.vodka.model.VodkaLogLevel[] $VALUES;

    @org.jetbrains.annotations.NotNull
    public static final com.garena.android.vodka.model.VodkaLogLevel.Companion Companion;
    private final int value;
    public static final com.garena.android.vodka.model.VodkaLogLevel Verbose = new com.garena.android.vodka.model.VodkaLogLevel("Verbose", 0, 0);
    public static final com.garena.android.vodka.model.VodkaLogLevel Debug = new com.garena.android.vodka.model.VodkaLogLevel("Debug", 1, 1);
    public static final com.garena.android.vodka.model.VodkaLogLevel Info = new com.garena.android.vodka.model.VodkaLogLevel("Info", 2, 2);
    public static final com.garena.android.vodka.model.VodkaLogLevel Warning = new com.garena.android.vodka.model.VodkaLogLevel("Warning", 3, 3);
    public static final com.garena.android.vodka.model.VodkaLogLevel Error = new com.garena.android.vodka.model.VodkaLogLevel("Error", 4, 4);
    public static final com.garena.android.vodka.model.VodkaLogLevel Fatal = new com.garena.android.vodka.model.VodkaLogLevel("Fatal", 5, 5);

    @kotlin.Metadata
    public static final class Companion {

        @kotlin.Metadata
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[com.garena.android.vodka.model.VodkaLogLevel.values().length];
                try {
                    iArr[com.garena.android.vodka.model.VodkaLogLevel.Fatal.ordinal()] = 1;
                } catch (java.lang.NoSuchFieldError unused) {
                }
                try {
                    iArr[com.garena.android.vodka.model.VodkaLogLevel.Error.ordinal()] = 2;
                } catch (java.lang.NoSuchFieldError unused2) {
                }
                try {
                    iArr[com.garena.android.vodka.model.VodkaLogLevel.Warning.ordinal()] = 3;
                } catch (java.lang.NoSuchFieldError unused3) {
                }
                try {
                    iArr[com.garena.android.vodka.model.VodkaLogLevel.Info.ordinal()] = 4;
                } catch (java.lang.NoSuchFieldError unused4) {
                }
                try {
                    iArr[com.garena.android.vodka.model.VodkaLogLevel.Debug.ordinal()] = 5;
                } catch (java.lang.NoSuchFieldError unused5) {
                }
                try {
                    iArr[com.garena.android.vodka.model.VodkaLogLevel.Verbose.ordinal()] = 6;
                } catch (java.lang.NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final com.garena.android.vodka.model.VodkaLogLevel fromValue(int i9) {
            java.lang.Object obj;
            java.util.Iterator<E> it = com.garena.android.vodka.model.VodkaLogLevel.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((com.garena.android.vodka.model.VodkaLogLevel) obj).getValue() == i9) {
                    break;
                }
            }
            com.garena.android.vodka.model.VodkaLogLevel vodkaLogLevel = (com.garena.android.vodka.model.VodkaLogLevel) obj;
            return vodkaLogLevel == null ? com.garena.android.vodka.model.VodkaLogLevel.Warning : vodkaLogLevel;
        }

        public final int mapVodkaLogLevelToAndroid(int i9) {
            switch (com.garena.android.vodka.model.VodkaLogLevel.Companion.WhenMappings.$EnumSwitchMapping$0[fromValue(i9).ordinal()]) {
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
                    throw new s7.C3241n();
            }
        }

        public final int normalize(int i9) {
            return fromValue(i9).getValue();
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ com.garena.android.vodka.model.VodkaLogLevel[] $values() {
        return new com.garena.android.vodka.model.VodkaLogLevel[]{Verbose, Debug, Info, Warning, Error, Fatal};
    }

    static {
        com.garena.android.vodka.model.VodkaLogLevel[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y7.AbstractC3489b.a($values);
        Companion = new com.garena.android.vodka.model.VodkaLogLevel.Companion(null);
    }

    private VodkaLogLevel(java.lang.String str, int i9, int i10) {
        this.value = i10;
    }

    @org.jetbrains.annotations.NotNull
    public static y7.InterfaceC3488a getEntries() {
        return $ENTRIES;
    }

    public static com.garena.android.vodka.model.VodkaLogLevel valueOf(java.lang.String str) {
        return (com.garena.android.vodka.model.VodkaLogLevel) java.lang.Enum.valueOf(com.garena.android.vodka.model.VodkaLogLevel.class, str);
    }

    public static com.garena.android.vodka.model.VodkaLogLevel[] values() {
        return (com.garena.android.vodka.model.VodkaLogLevel[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
