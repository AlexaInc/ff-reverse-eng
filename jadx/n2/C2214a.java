package n2;

import android.content.Intent;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: n2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2214a {

    /* renamed from: d, reason: collision with root package name */
    public static final C0235a f22462d = new C0235a(null);

    /* renamed from: e, reason: collision with root package name */
    private static C2214a f22463e;

    /* renamed from: a, reason: collision with root package name */
    private int f22464a;

    /* renamed from: b, reason: collision with root package name */
    private final UUID f22465b;

    /* renamed from: c, reason: collision with root package name */
    private Intent f22466c;

    /* renamed from: n2.a$a, reason: collision with other inner class name */
    public static final class C0235a {
        public /* synthetic */ C0235a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized boolean d(C2214a c2214a) {
            C2214a c5;
            c5 = c();
            C2214a.f22463e = c2214a;
            return c5 != null;
        }

        public final synchronized C2214a b(UUID uuid, int i5) {
            Intrinsics.checkNotNullParameter(uuid, "callId");
            C2214a c5 = c();
            if (c5 != null && Intrinsics.a(c5.c(), uuid) && c5.d() == i5) {
                d(null);
                return c5;
            }
            return null;
        }

        public final C2214a c() {
            return C2214a.f22463e;
        }

        private C0235a() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2214a(int r3) {
        /*
            r2 = this;
            r0 = 0
            r1 = 2
            r2.<init>(r3, r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.C2214a.<init>(int):void");
    }

    public final UUID c() {
        return this.f22465b;
    }

    public final int d() {
        return this.f22464a;
    }

    public final Intent e() {
        return this.f22466c;
    }

    public final boolean f() {
        return f22462d.d(this);
    }

    public final void g(Intent intent) {
        this.f22466c = intent;
    }

    public C2214a(int i5, UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        this.f22464a = i5;
        this.f22465b = uuid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C2214a(int r1, java.util.UUID r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
        /*
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto Ld
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r3 = "randomUUID(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
        Ld:
            r0.<init>(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n2.C2214a.<init>(int, java.util.UUID, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
