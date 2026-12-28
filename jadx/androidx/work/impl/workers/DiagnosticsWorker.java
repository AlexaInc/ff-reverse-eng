package androidx.work.impl.workers;

import P0.AbstractC0299u;
import Q0.S;
import Y0.C;
import Y0.k;
import Y0.p;
import Y0.x;
import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.c;
import androidx.work.impl.WorkDatabase;
import b1.AbstractC0552b;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(workerParameters, "parameters");
    }

    @Override // androidx.work.Worker
    public c.a n() {
        String str;
        String str2;
        String d5;
        String str3;
        String str4;
        String d6;
        String str5;
        String str6;
        String d7;
        S l5 = S.l(a());
        Intrinsics.checkNotNullExpressionValue(l5, "getInstance(applicationContext)");
        WorkDatabase q5 = l5.q();
        Intrinsics.checkNotNullExpressionValue(q5, "workManager.workDatabase");
        x K5 = q5.K();
        p I5 = q5.I();
        C L5 = q5.L();
        k H5 = q5.H();
        List g5 = K5.g(l5.j().a().a() - TimeUnit.DAYS.toMillis(1L));
        List m5 = K5.m();
        List y5 = K5.y(200);
        if (!g5.isEmpty()) {
            AbstractC0299u e5 = AbstractC0299u.e();
            str5 = AbstractC0552b.f8925a;
            e5.f(str5, "Recently completed work:\n\n");
            AbstractC0299u e6 = AbstractC0299u.e();
            str6 = AbstractC0552b.f8925a;
            d7 = AbstractC0552b.d(I5, L5, H5, g5);
            e6.f(str6, d7);
        }
        if (!m5.isEmpty()) {
            AbstractC0299u e7 = AbstractC0299u.e();
            str3 = AbstractC0552b.f8925a;
            e7.f(str3, "Running work:\n\n");
            AbstractC0299u e8 = AbstractC0299u.e();
            str4 = AbstractC0552b.f8925a;
            d6 = AbstractC0552b.d(I5, L5, H5, m5);
            e8.f(str4, d6);
        }
        if (!y5.isEmpty()) {
            AbstractC0299u e9 = AbstractC0299u.e();
            str = AbstractC0552b.f8925a;
            e9.f(str, "Enqueued work:\n\n");
            AbstractC0299u e10 = AbstractC0299u.e();
            str2 = AbstractC0552b.f8925a;
            d5 = AbstractC0552b.d(I5, L5, H5, y5);
            e10.f(str2, d5);
        }
        c.a c5 = c.a.c();
        Intrinsics.checkNotNullExpressionValue(c5, "success()");
        return c5;
    }
}
