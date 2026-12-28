package Q0;

import P0.AbstractC0299u;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.appff.haptic.base.Utils;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1959a;

    /* renamed from: b, reason: collision with root package name */
    private static final long f1960b;

    static final class a extends x7.l implements F7.o {

        /* renamed from: a, reason: collision with root package name */
        int f1961a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f1962b;

        /* renamed from: c, reason: collision with root package name */
        /* synthetic */ long f1963c;

        a(v7.c cVar) {
            super(4, cVar);
        }

        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2, Object obj3, Object obj4) {
            return g((R7.f) obj, (Throwable) obj2, ((Number) obj3).longValue(), (v7.c) obj4);
        }

        public final Object g(R7.f fVar, Throwable th, long j5, v7.c cVar) {
            a aVar = new a(cVar);
            aVar.f1962b = th;
            aVar.f1963c = j5;
            return aVar.invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object e5 = w7.b.e();
            int i5 = this.f1961a;
            if (i5 == 0) {
                s7.q.b(obj);
                Throwable th = (Throwable) this.f1962b;
                long j5 = this.f1963c;
                AbstractC0299u.e().d(E.f1959a, "Cannot check for unfinished work", th);
                long min = Math.min(j5 * Utils.MAX_DURATION, E.f1960b);
                this.f1961a = 1;
                if (O7.S.a(min, this) == e5) {
                    return e5;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s7.q.b(obj);
            }
            return x7.b.a(true);
        }
    }

    static final class b extends x7.l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f1964a;

        /* renamed from: b, reason: collision with root package name */
        /* synthetic */ boolean f1965b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Context f1966c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Context context, v7.c cVar) {
            super(2, cVar);
            this.f1966c = context;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            b bVar = new b(this.f1966c, cVar);
            bVar.f1965b = ((Boolean) obj).booleanValue();
            return bVar;
        }

        public final Object g(boolean z5, v7.c cVar) {
            return create(Boolean.valueOf(z5), cVar).invokeSuspend(Unit.a);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return g(((Boolean) obj).booleanValue(), (v7.c) obj2);
        }

        public final Object invokeSuspend(Object obj) {
            w7.b.e();
            if (this.f1964a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s7.q.b(obj);
            Z0.z.c(this.f1966c, RescheduleReceiver.class, this.f1965b);
            return Unit.a;
        }
    }

    static {
        String i5 = AbstractC0299u.i("UnfinishedWorkListener");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"UnfinishedWorkListener\")");
        f1959a = i5;
        f1960b = TimeUnit.HOURS.toMillis(1L);
    }

    public static final void c(O7.H h5, Context context, androidx.work.a aVar, WorkDatabase workDatabase) {
        Intrinsics.checkNotNullParameter(h5, "<this>");
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(aVar, "configuration");
        Intrinsics.checkNotNullParameter(workDatabase, "db");
        if (Z0.B.b(context, aVar)) {
            R7.g.o(R7.g.q(R7.g.h(R7.g.g(R7.g.s(workDatabase.K().f(), new a(null)))), new b(context, null)), h5);
        }
    }
}
