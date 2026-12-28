package h8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface l {

    /* renamed from: a, reason: collision with root package name */
    public static final h8.l.a f24759a = h8.l.a.f24761a;

    /* renamed from: b, reason: collision with root package name */
    public static final h8.l f24760b = new h8.l.a.C0326a();

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ h8.l.a f24761a = new h8.l.a();

        /* renamed from: h8.l$a$a, reason: collision with other inner class name */
        private static final class C0326a implements h8.l {
            @Override // h8.l
            public boolean a(int i9, java.util.List requestHeaders) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
                return true;
            }

            @Override // h8.l
            public boolean b(int i9, java.util.List responseHeaders, boolean z9) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(responseHeaders, "responseHeaders");
                return true;
            }

            @Override // h8.l
            public boolean c(int i9, o8.InterfaceC3067g source, int i10, boolean z9) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(source, "source");
                source.skip(i10);
                return true;
            }

            @Override // h8.l
            public void d(int i9, h8.EnumC2088b errorCode) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            }
        }

        private a() {
        }
    }

    boolean a(int i9, java.util.List list);

    boolean b(int i9, java.util.List list, boolean z9);

    boolean c(int i9, o8.InterfaceC3067g interfaceC3067g, int i10, boolean z9);

    void d(int i9, h8.EnumC2088b enumC2088b);
}
