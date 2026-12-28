package V6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile kotlin.jvm.functions.Function0 f5114a = V6.a.C0111a.f5115b;

    public static final boolean a(com.vk.dto.common.id.UserId userId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(userId, "<this>");
        return userId.getValue() != 0;
    }

    public static final com.vk.dto.common.id.UserId b(long j9) {
        return new com.vk.dto.common.id.UserId(j9);
    }

    /* renamed from: V6.a$a, reason: collision with other inner class name */
    static final class C0111a extends G7.n implements kotlin.jvm.functions.Function0 {

        /* renamed from: b, reason: collision with root package name */
        public static final V6.a.C0111a f5115b = new V6.a.C0111a();

        C0111a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ java.lang.Object invoke() {
            c();
            return kotlin.Unit.f27331a;
        }

        public final void c() {
        }
    }
}
