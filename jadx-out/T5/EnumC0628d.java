package T5;

/* renamed from: T5.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public enum EnumC0628d implements I5.f {
    COLLECTION_UNKNOWN(0),
    COLLECTION_SDK_NOT_INSTALLED(1),
    COLLECTION_ENABLED(2),
    COLLECTION_DISABLED(3),
    COLLECTION_DISABLED_REMOTE(4),
    COLLECTION_SAMPLED(5);


    /* renamed from: a, reason: collision with root package name */
    private final int f4516a;

    EnumC0628d(int i9) {
        this.f4516a = i9;
    }

    @Override // I5.f
    public int getNumber() {
        return this.f4516a;
    }
}
