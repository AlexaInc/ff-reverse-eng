package l5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum z implements com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a {
    UNKNOWN_STATUS(0),
    ENABLED(1),
    DISABLED(2),
    DESTROYED(3),
    UNRECOGNIZED(-1);


    /* renamed from: g, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b f28719g = new com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b() { // from class: l5.z.a
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f28721a;

    z(int i9) {
        this.f28721a = i9;
    }

    public static l5.z a(int i9) {
        if (i9 == 0) {
            return UNKNOWN_STATUS;
        }
        if (i9 == 1) {
            return ENABLED;
        }
        if (i9 == 2) {
            return DISABLED;
        }
        if (i9 != 3) {
            return null;
        }
        return DESTROYED;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f28721a;
        }
        throw new java.lang.IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
