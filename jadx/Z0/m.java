package Z0;

import androidx.work.impl.WorkDatabase;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final WorkDatabase f3648a;

    public m(WorkDatabase workDatabase) {
        Intrinsics.checkNotNullParameter(workDatabase, "workDatabase");
        this.f3648a = workDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer d(m mVar) {
        int d5;
        d5 = n.d(mVar.f3648a, "next_alarm_manager_id");
        return Integer.valueOf(d5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer f(m mVar, int i5, int i6) {
        int d5;
        d5 = n.d(mVar.f3648a, "next_job_scheduler_id");
        if (i5 > d5 || d5 > i6) {
            n.e(mVar.f3648a, "next_job_scheduler_id", i5 + 1);
        } else {
            i5 = d5;
        }
        return Integer.valueOf(i5);
    }

    public final int c() {
        Object B5 = this.f3648a.B(new Callable() { // from class: Z0.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer d5;
                d5 = m.d(m.this);
                return d5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(B5, "workDatabase.runInTransa…NAGER_ID_KEY) }\n        )");
        return ((Number) B5).intValue();
    }

    public final int e(final int i5, final int i6) {
        Object B5 = this.f3648a.B(new Callable() { // from class: Z0.k
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Integer f5;
                f5 = m.f(m.this, i5, i6);
                return f5;
            }
        });
        Intrinsics.checkNotNullExpressionValue(B5, "workDatabase.runInTransa…d\n            }\n        )");
        return ((Number) B5).intValue();
    }
}
