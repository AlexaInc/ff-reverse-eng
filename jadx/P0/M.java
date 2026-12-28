package P0;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class M {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1822a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public M a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Q0.S l5 = Q0.S.l(context);
            Intrinsics.checkNotNullExpressionValue(l5, "getInstance(context)");
            return l5;
        }

        public void b(Context context, androidx.work.a aVar) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(aVar, "configuration");
            Q0.S.f(context, aVar);
        }

        private a() {
        }
    }

    public static M e(Context context) {
        return f1822a.a(context);
    }

    public static void f(Context context, androidx.work.a aVar) {
        f1822a.b(context, aVar);
    }

    public final y a(N n5) {
        Intrinsics.checkNotNullParameter(n5, "request");
        return b(CollectionsKt.e(n5));
    }

    public abstract y b(List list);

    public y c(String str, EnumC0288i enumC0288i, x xVar) {
        Intrinsics.checkNotNullParameter(str, "uniqueWorkName");
        Intrinsics.checkNotNullParameter(enumC0288i, "existingWorkPolicy");
        Intrinsics.checkNotNullParameter(xVar, "request");
        return d(str, enumC0288i, CollectionsKt.e(xVar));
    }

    public abstract y d(String str, EnumC0288i enumC0288i, List list);
}
