package i3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class f {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private l3.InterfaceC2712a f24835a;

        /* renamed from: b, reason: collision with root package name */
        private java.util.Map f24836b = new java.util.HashMap();

        public i3.f.a a(Z2.f fVar, i3.f.b bVar) {
            this.f24836b.put(fVar, bVar);
            return this;
        }

        public i3.f b() {
            if (this.f24835a == null) {
                throw new java.lang.NullPointerException("missing required property: clock");
            }
            if (this.f24836b.keySet().size() < Z2.f.values().length) {
                throw new java.lang.IllegalStateException("Not all priorities have been configured");
            }
            java.util.Map map = this.f24836b;
            this.f24836b = new java.util.HashMap();
            return i3.f.d(this.f24835a, map);
        }

        public i3.f.a c(l3.InterfaceC2712a interfaceC2712a) {
            this.f24835a = interfaceC2712a;
            return this;
        }
    }

    public static abstract class b {

        public static abstract class a {
            public abstract i3.f.b a();

            public abstract i3.f.b.a b(long j9);

            public abstract i3.f.b.a c(java.util.Set set);

            public abstract i3.f.b.a d(long j9);
        }

        public static i3.f.b.a a() {
            return new i3.C2102c.b().c(java.util.Collections.EMPTY_SET);
        }

        abstract long b();

        abstract java.util.Set c();

        abstract long d();
    }

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i9, long j9) {
        return (long) (java.lang.Math.pow(3.0d, i9 - 1) * j9 * java.lang.Math.max(1.0d, java.lang.Math.log(10000.0d) / java.lang.Math.log((j9 > 1 ? j9 : 2L) * r7)));
    }

    public static i3.f.a b() {
        return new i3.f.a();
    }

    static i3.f d(l3.InterfaceC2712a interfaceC2712a, java.util.Map map) {
        return new i3.C2101b(interfaceC2712a, map);
    }

    public static i3.f f(l3.InterfaceC2712a interfaceC2712a) {
        return b().a(Z2.f.DEFAULT, i3.f.b.a().b(30000L).d(86400000L).a()).a(Z2.f.HIGHEST, i3.f.b.a().b(1000L).d(86400000L).a()).a(Z2.f.VERY_LOW, i3.f.b.a().b(86400000L).d(86400000L).c(i(i3.f.c.DEVICE_IDLE)).a()).c(interfaceC2712a).b();
    }

    private static java.util.Set i(java.lang.Object... objArr) {
        return j$.util.DesugarCollections.unmodifiableSet(new java.util.HashSet(java.util.Arrays.asList(objArr)));
    }

    private void j(android.app.job.JobInfo.Builder builder, java.util.Set set) {
        if (set.contains(i3.f.c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(i3.f.c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(i3.f.c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public android.app.job.JobInfo.Builder c(android.app.job.JobInfo.Builder builder, Z2.f fVar, long j9, int i9) {
        builder.setMinimumLatency(g(fVar, j9, i9));
        j(builder, ((i3.f.b) h().get(fVar)).c());
        return builder;
    }

    abstract l3.InterfaceC2712a e();

    public long g(Z2.f fVar, long j9, int i9) {
        long a9 = j9 - e().a();
        i3.f.b bVar = (i3.f.b) h().get(fVar);
        return java.lang.Math.min(java.lang.Math.max(a(i9, bVar.b()), a9), bVar.d());
    }

    abstract java.util.Map h();
}
