package l5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public enum u implements com.google.crypto.tink.shaded.protobuf.AbstractC1835z.a {
    UNKNOWN_HASH(0),
    SHA1(1),
    SHA384(2),
    SHA256(3),
    SHA512(4),
    SHA224(5),
    UNRECOGNIZED(-1);


    /* renamed from: i, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b f28698i = new com.google.crypto.tink.shaded.protobuf.AbstractC1835z.b() { // from class: l5.u.a
    };

    /* renamed from: a, reason: collision with root package name */
    private final int f28700a;

    u(int i9) {
        this.f28700a = i9;
    }

    public static l5.u a(int i9) {
        if (i9 == 0) {
            return UNKNOWN_HASH;
        }
        if (i9 == 1) {
            return SHA1;
        }
        if (i9 == 2) {
            return SHA384;
        }
        if (i9 == 3) {
            return SHA256;
        }
        if (i9 == 4) {
            return SHA512;
        }
        if (i9 != 5) {
            return null;
        }
        return SHA224;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f28700a;
        }
        throw new java.lang.IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
