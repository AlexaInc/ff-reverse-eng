package k4;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum Y6 implements L0 {
    TYPE_UNKNOWN(0),
    TYPE_CONTACT_INFO(1),
    TYPE_EMAIL(2),
    TYPE_ISBN(3),
    TYPE_PHONE(4),
    TYPE_PRODUCT(5),
    TYPE_SMS(6),
    TYPE_TEXT(7),
    TYPE_URL(8),
    TYPE_WIFI(9),
    TYPE_GEO(10),
    TYPE_CALENDAR_EVENT(11),
    TYPE_DRIVER_LICENSE(12);


    /* renamed from: a, reason: collision with root package name */
    private final int f20321a;

    Y6(int i5) {
        this.f20321a = i5;
    }

    @Override // k4.L0
    public final int zza() {
        return this.f20321a;
    }
}
