package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface r {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final H6.r.e f1479a;

        /* renamed from: b, reason: collision with root package name */
        private volatile java.lang.Object f1480b;

        public a(H6.r.e lock) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(lock, "lock");
            this.f1479a = lock;
        }

        public void a() {
            this.f1479a.c();
        }

        public final java.lang.Object b() {
            return this.f1480b;
        }

        public void c(java.lang.Object obj) {
            this.f1480b = obj;
            this.f1479a.c();
        }
    }

    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f1481a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.Integer f1482b;

        /* renamed from: c, reason: collision with root package name */
        private final java.lang.Integer f1483c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.Double f1484d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean f1485e;

        public b(java.lang.String img, java.lang.Integer num, java.lang.Integer num2, java.lang.Double d9, boolean z9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(img, "img");
            this.f1481a = img;
            this.f1482b = num;
            this.f1483c = num2;
            this.f1484d = d9;
            this.f1485e = z9;
        }

        public final java.lang.Integer a() {
            return this.f1482b;
        }

        public final java.lang.String b() {
            return this.f1481a;
        }

        public final java.lang.Integer c() {
            return this.f1483c;
        }

        public boolean equals(java.lang.Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof H6.r.b)) {
                return false;
            }
            H6.r.b bVar = (H6.r.b) obj;
            return kotlin.jvm.internal.Intrinsics.a(this.f1481a, bVar.f1481a) && kotlin.jvm.internal.Intrinsics.a(this.f1482b, bVar.f1482b) && kotlin.jvm.internal.Intrinsics.a(this.f1483c, bVar.f1483c) && kotlin.jvm.internal.Intrinsics.a(this.f1484d, bVar.f1484d) && this.f1485e == bVar.f1485e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public int hashCode() {
            int hashCode = this.f1481a.hashCode() * 31;
            java.lang.Integer num = this.f1482b;
            int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
            java.lang.Integer num2 = this.f1483c;
            int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            java.lang.Double d9 = this.f1484d;
            int hashCode4 = (hashCode3 + (d9 != null ? d9.hashCode() : 0)) * 31;
            boolean z9 = this.f1485e;
            int i9 = z9;
            if (z9 != 0) {
                i9 = 1;
            }
            return hashCode4 + i9;
        }

        public java.lang.String toString() {
            return "Captcha(img=" + this.f1481a + ", height=" + this.f1482b + ", width=" + this.f1483c + ", ratio=" + this.f1484d + ", isRefreshEnabled=" + this.f1485e + ')';
        }
    }

    public static final class c {

        /* renamed from: g, reason: collision with root package name */
        public static final H6.r.c.a f1486g = new H6.r.c.a(null);

        /* renamed from: h, reason: collision with root package name */
        private static final H6.r.c f1487h = new H6.r.c("", "", null, 0, 0);

        /* renamed from: a, reason: collision with root package name */
        private final java.lang.String f1488a;

        /* renamed from: b, reason: collision with root package name */
        private final java.lang.String f1489b;

        /* renamed from: c, reason: collision with root package name */
        private final com.vk.dto.common.id.UserId f1490c;

        /* renamed from: d, reason: collision with root package name */
        private final int f1491d;

        /* renamed from: e, reason: collision with root package name */
        private final long f1492e;

        /* renamed from: f, reason: collision with root package name */
        private final boolean f1493f;

        public static final class a {
            public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final H6.r.c a() {
                return H6.r.c.f1487h;
            }

            private a() {
            }
        }

        public c(java.lang.String str, java.lang.String str2, com.vk.dto.common.id.UserId userId, int i9, long j9) {
            this.f1488a = str;
            this.f1489b = str2;
            this.f1490c = userId;
            this.f1491d = i9;
            this.f1492e = j9;
            this.f1493f = true ^ (str2 == null || kotlin.text.StringsKt.b0(str2));
        }

        public final long b() {
            return this.f1492e;
        }

        public final int c() {
            return this.f1491d;
        }

        public final java.lang.String d() {
            return this.f1488a;
        }

        public final java.lang.String e() {
            return this.f1489b;
        }

        public final com.vk.dto.common.id.UserId f() {
            return this.f1490c;
        }

        public final boolean g() {
            return this.f1493f;
        }
    }

    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.concurrent.atomic.AtomicReference f1494a = new java.util.concurrent.atomic.AtomicReference();

        public final boolean a() {
            return k.b.a(this.f1494a, null, new java.util.concurrent.CountDownLatch(1));
        }

        public final void b() {
            java.util.concurrent.CountDownLatch countDownLatch = (java.util.concurrent.CountDownLatch) this.f1494a.get();
            if (countDownLatch != null) {
                countDownLatch.await();
            }
        }

        public final void c() {
            kotlin.Unit unit = null;
            java.util.concurrent.CountDownLatch countDownLatch = (java.util.concurrent.CountDownLatch) this.f1494a.getAndSet(null);
            if (countDownLatch != null) {
                countDownLatch.countDown();
                unit = kotlin.Unit.f27331a;
            }
            if (unit == null) {
                throw new java.lang.NullPointerException("Latch is null!");
            }
        }
    }

    void a(java.lang.String str, H6.r.a aVar);

    void b(java.lang.String str, H6.r.a aVar);

    void c(K6.g gVar, H6.p pVar);

    void d();

    void e(H6.r.b bVar, H6.r.a aVar);

    public static final class d {
        public static void b(H6.r rVar, K6.g ex, H6.p apiManager) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(ex, "ex");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(apiManager, "apiManager");
            throw ex;
        }

        public static void a(H6.r rVar) {
        }
    }
}
