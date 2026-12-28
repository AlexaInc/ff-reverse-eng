package R1;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class h extends j {

    /* renamed from: d, reason: collision with root package name */
    public static final a f2249d = new a(null);
    public static final long serialVersionUID = 1;

    /* renamed from: b, reason: collision with root package name */
    private final int f2250b;

    /* renamed from: c, reason: collision with root package name */
    private final String f2251c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(String str, int i5, String str2) {
        super(str);
        this.f2250b = i5;
        this.f2251c = str2;
    }

    @Override // R1.j, java.lang.Throwable
    public String toString() {
        String str = "{FacebookDialogException: errorCode: " + this.f2250b + ", message: " + getMessage() + ", url: " + this.f2251c + "}";
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }
}
