package l4;

/* renamed from: l4.y3, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public enum EnumC2889y3 implements l4.InterfaceC2767h {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);


    /* renamed from: a, reason: collision with root package name */
    private final int f28632a;

    EnumC2889y3(int i9) {
        this.f28632a = i9;
    }

    @Override // l4.InterfaceC2767h
    public final int zza() {
        return this.f28632a;
    }
}
