package i3;

import android.app.job.JobInfo;
import i3.C1596c;
import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import l3.InterfaceC1979a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class f {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private InterfaceC1979a f19303a;

        /* renamed from: b, reason: collision with root package name */
        private Map f19304b = new HashMap();

        public a a(Z2.f fVar, b bVar) {
            this.f19304b.put(fVar, bVar);
            return this;
        }

        public f b() {
            if (this.f19303a == null) {
                throw new NullPointerException("missing required property: clock");
            }
            if (this.f19304b.keySet().size() < Z2.f.values().length) {
                throw new IllegalStateException("Not all priorities have been configured");
            }
            Map map = this.f19304b;
            this.f19304b = new HashMap();
            return f.d(this.f19303a, map);
        }

        public a c(InterfaceC1979a interfaceC1979a) {
            this.f19303a = interfaceC1979a;
            return this;
        }
    }

    public static abstract class b {

        public static abstract class a {
            public abstract b a();

            public abstract a b(long j5);

            public abstract a c(Set set);

            public abstract a d(long j5);
        }

        public static a a() {
            return new C1596c.b().c(Collections.EMPTY_SET);
        }

        abstract long b();

        abstract Set c();

        abstract long d();
    }

    public enum c {
        NETWORK_UNMETERED,
        DEVICE_IDLE,
        DEVICE_CHARGING
    }

    private long a(int i5, long j5) {
        return (long) (Math.pow(3.0d, i5 - 1) * j5 * Math.max(1.0d, Math.log(10000.0d) / Math.log((j5 > 1 ? j5 : 2L) * r7)));
    }

    public static a b() {
        return new a();
    }

    static f d(InterfaceC1979a interfaceC1979a, Map map) {
        return new C1595b(interfaceC1979a, map);
    }

    public static f f(InterfaceC1979a interfaceC1979a) {
        return b().a(Z2.f.DEFAULT, b.a().b(30000L).d(86400000L).a()).a(Z2.f.HIGHEST, b.a().b(1000L).d(86400000L).a()).a(Z2.f.VERY_LOW, b.a().b(86400000L).d(86400000L).c(i(c.DEVICE_IDLE)).a()).c(interfaceC1979a).b();
    }

    private static Set i(Object... objArr) {
        return DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(objArr)));
    }

    private void j(JobInfo.Builder builder, Set set) {
        if (set.contains(c.NETWORK_UNMETERED)) {
            builder.setRequiredNetworkType(2);
        } else {
            builder.setRequiredNetworkType(1);
        }
        if (set.contains(c.DEVICE_CHARGING)) {
            builder.setRequiresCharging(true);
        }
        if (set.contains(c.DEVICE_IDLE)) {
            builder.setRequiresDeviceIdle(true);
        }
    }

    public JobInfo.Builder c(JobInfo.Builder builder, Z2.f fVar, long j5, int i5) {
        builder.setMinimumLatency(g(fVar, j5, i5));
        j(builder, ((b) h().get(fVar)).c());
        return builder;
    }

    abstract InterfaceC1979a e();

    public long g(Z2.f fVar, long j5, int i5) {
        long a5 = j5 - e().a();
        b bVar = (b) h().get(fVar);
        return Math.min(Math.max(a(i5, bVar.b()), a5), bVar.d());
    }

    abstract Map h();
}
