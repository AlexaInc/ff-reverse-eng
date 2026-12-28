package j0;

import G7.n;
import O7.H;
import f0.w;
import g0.C1503b;
import h0.C1522d;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import o8.Q;
import o8.k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f19387a = new e();

    static final class a extends n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function0 f19388b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0 function0) {
            super(0);
            this.f19388b = function0;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Q invoke() {
            File file = (File) this.f19388b.invoke();
            if (Intrinsics.a(C7.f.k(file), "preferences_pb")) {
                Q.a aVar = Q.b;
                File absoluteFile = file.getAbsoluteFile();
                Intrinsics.checkNotNullExpressionValue(absoluteFile, "file.absoluteFile");
                return Q.a.d(aVar, absoluteFile, false, 1, (Object) null);
            }
            throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    private e() {
    }

    public final f0.h a(w wVar, C1503b c1503b, List list, H h5) {
        Intrinsics.checkNotNullParameter(wVar, "storage");
        Intrinsics.checkNotNullParameter(list, "migrations");
        Intrinsics.checkNotNullParameter(h5, "scope");
        return new d(f0.i.f18521a.a(wVar, c1503b, list, h5));
    }

    public final f0.h b(C1503b c1503b, List list, H h5, Function0 function0) {
        Intrinsics.checkNotNullParameter(list, "migrations");
        Intrinsics.checkNotNullParameter(h5, "scope");
        Intrinsics.checkNotNullParameter(function0, "produceFile");
        return new d(a(new C1522d(k.b, j.f19393a, null, new a(function0), 4, null), c1503b, list, h5));
    }
}
