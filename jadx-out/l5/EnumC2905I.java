package l5;

/* renamed from: l5.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public enum EnumC2905I implements com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a {
    UNKNOWN_PREFIX(0),
    TINK(1),
    LEGACY(2),
    RAW(3),
    CRUNCHY(4),
    UNRECOGNIZED(-1);


    /* renamed from: h, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b f28665h = new com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b() { // from class: l5.I.a
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f28667a;

    EnumC2905I(int i9) {
        this.f28667a = i9;
    }

    public static l5.EnumC2905I a(int i9) {
        if (i9 == 0) {
            return UNKNOWN_PREFIX;
        }
        if (i9 == 1) {
            return TINK;
        }
        if (i9 == 2) {
            return LEGACY;
        }
        if (i9 == 3) {
            return RAW;
        }
        if (i9 != 4) {
            return null;
        }
        return CRUNCHY;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f28667a;
        }
        throw new java.lang.IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
