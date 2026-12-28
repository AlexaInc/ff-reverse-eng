package h8;

/* renamed from: h8.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public enum EnumC2088b {
    NO_ERROR(0),
    PROTOCOL_ERROR(1),
    INTERNAL_ERROR(2),
    FLOW_CONTROL_ERROR(3),
    SETTINGS_TIMEOUT(4),
    STREAM_CLOSED(5),
    FRAME_SIZE_ERROR(6),
    REFUSED_STREAM(7),
    CANCEL(8),
    COMPRESSION_ERROR(9),
    CONNECT_ERROR(10),
    ENHANCE_YOUR_CALM(11),
    INADEQUATE_SECURITY(12),
    HTTP_1_1_REQUIRED(13);


    /* renamed from: b, reason: collision with root package name */
    public static final h8.EnumC2088b.a f24566b = new h8.EnumC2088b.a(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f24581a;

    /* renamed from: h8.b$a */
    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final h8.EnumC2088b a(int i9) {
            for (h8.EnumC2088b enumC2088b : h8.EnumC2088b.values()) {
                if (enumC2088b.b() == i9) {
                    return enumC2088b;
                }
            }
            return null;
        }

        private a() {
        }
    }

    EnumC2088b(int i9) {
        this.f24581a = i9;
    }

    public final int b() {
        return this.f24581a;
    }
}
