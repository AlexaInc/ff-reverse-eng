package Z0;

import Q0.C0319t;
import Q0.InterfaceC0321v;
import Q0.S;
import Y0.InterfaceC0414b;
import Z0.AbstractC0421d;
import a1.InterfaceExecutorC0433a;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Z0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0421d {

    /* renamed from: Z0.d$a */
    static final class a extends G7.n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ S f3641b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ UUID f3642c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(S s5, UUID uuid) {
            super(0);
            this.f3641b = s5;
            this.f3642c = uuid;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(S s5, UUID uuid) {
            String uuid2 = uuid.toString();
            Intrinsics.checkNotNullExpressionValue(uuid2, "id.toString()");
            AbstractC0421d.d(s5, uuid2);
        }

        public final void c() {
            WorkDatabase q5 = this.f3641b.q();
            Intrinsics.checkNotNullExpressionValue(q5, "workManagerImpl.workDatabase");
            final S s5 = this.f3641b;
            final UUID uuid = this.f3642c;
            q5.C(new Runnable() { // from class: Z0.c
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC0421d.a.e(S.this, uuid);
                }
            });
            AbstractC0421d.i(this.f3641b);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            c();
            return Unit.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(S s5, String str) {
        WorkDatabase q5 = s5.q();
        Intrinsics.checkNotNullExpressionValue(q5, "workManagerImpl.workDatabase");
        h(q5, str);
        C0319t n5 = s5.n();
        Intrinsics.checkNotNullExpressionValue(n5, "workManagerImpl.processor");
        n5.q(str, 1);
        Iterator it = s5.o().iterator();
        while (it.hasNext()) {
            ((InterfaceC0321v) it.next()).c(str);
        }
    }

    public static final P0.y e(UUID uuid, S s5) {
        Intrinsics.checkNotNullParameter(uuid, "id");
        Intrinsics.checkNotNullParameter(s5, "workManagerImpl");
        P0.I n5 = s5.j().n();
        InterfaceExecutorC0433a c5 = s5.r().c();
        Intrinsics.checkNotNullExpressionValue(c5, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return P0.C.c(n5, "CancelWorkById", c5, new a(s5, uuid));
    }

    public static final void f(final String str, final S s5) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(s5, "workManagerImpl");
        final WorkDatabase q5 = s5.q();
        Intrinsics.checkNotNullExpressionValue(q5, "workManagerImpl.workDatabase");
        q5.C(new Runnable() { // from class: Z0.b
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0421d.g(WorkDatabase.this, str, s5);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(WorkDatabase workDatabase, String str, S s5) {
        Iterator it = workDatabase.K().o(str).iterator();
        while (it.hasNext()) {
            d(s5, (String) it.next());
        }
    }

    private static final void h(WorkDatabase workDatabase, String str) {
        Y0.x K5 = workDatabase.K();
        InterfaceC0414b F5 = workDatabase.F();
        List q5 = CollectionsKt.q(new String[]{str});
        while (!q5.isEmpty()) {
            String str2 = (String) CollectionsKt.B(q5);
            P0.L q6 = K5.q(str2);
            if (q6 != P0.L.SUCCEEDED && q6 != P0.L.FAILED) {
                K5.t(str2);
            }
            q5.addAll(F5.b(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(S s5) {
        androidx.work.impl.a.f(s5.j(), s5.q(), s5.o());
    }
}
