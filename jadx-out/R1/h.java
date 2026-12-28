package R1;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class h extends R1.j {

    /* renamed from: d, reason: collision with root package name */
    public static final R1.h.a f3773d = new R1.h.a(null);
    public static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private final int f3774b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.String f3775c;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(java.lang.String str, int i9, java.lang.String str2) {
        super(str);
        this.f3774b = i9;
        this.f3775c = str2;
    }

    @Override // R1.j, java.lang.Throwable
    public java.lang.String toString() {
        java.lang.String str = "{FacebookDialogException: errorCode: " + this.f3774b + ", message: " + getMessage() + ", url: " + this.f3775c + "}";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
