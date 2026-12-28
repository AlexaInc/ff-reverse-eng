package i0;

import G7.n;
import O7.H;
import O7.I;
import O7.M0;
import O7.X;
import O7.r0;
import android.content.Context;
import g0.C1503b;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: i0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1591a {

    /* renamed from: i0.a$a, reason: collision with other inner class name */
    static final class C0222a extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final C0222a f19257b = new C0222a();

        C0222a() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List invoke(Context context) {
            Intrinsics.checkNotNullParameter(context, "it");
            return CollectionsKt.k();
        }
    }

    public static final I7.a a(String str, C1503b c1503b, Function1 function1, H h5) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function1, "produceMigrations");
        Intrinsics.checkNotNullParameter(h5, "scope");
        return new c(str, c1503b, function1, h5);
    }

    public static /* synthetic */ I7.a b(String str, C1503b c1503b, Function1 function1, H h5, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            c1503b = null;
        }
        if ((i5 & 4) != 0) {
            function1 = C0222a.f19257b;
        }
        if ((i5 & 8) != 0) {
            h5 = I.a(X.b().h(M0.b((r0) null, 1, (Object) null)));
        }
        return a(str, c1503b, function1, h5);
    }
}
