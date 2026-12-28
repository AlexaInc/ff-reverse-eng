package i0;

import G7.n;
import L7.i;
import O7.H;
import android.content.Context;
import g0.C1503b;
import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class c implements I7.a {

    /* renamed from: a, reason: collision with root package name */
    private final String f19258a;

    /* renamed from: b, reason: collision with root package name */
    private final C1503b f19259b;

    /* renamed from: c, reason: collision with root package name */
    private final Function1 f19260c;

    /* renamed from: d, reason: collision with root package name */
    private final H f19261d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f19262e;

    /* renamed from: f, reason: collision with root package name */
    private volatile f0.h f19263f;

    static final class a extends n implements Function0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f19264b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ c f19265c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, c cVar) {
            super(0);
            this.f19264b = context;
            this.f19265c = cVar;
        }

        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            Context context = this.f19264b;
            Intrinsics.checkNotNullExpressionValue(context, "applicationContext");
            return b.a(context, this.f19265c.f19258a);
        }
    }

    public c(String str, C1503b c1503b, Function1 function1, H h5) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(function1, "produceMigrations");
        Intrinsics.checkNotNullParameter(h5, "scope");
        this.f19258a = str;
        this.f19259b = c1503b;
        this.f19260c = function1;
        this.f19261d = h5;
        this.f19262e = new Object();
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public f0.h a(Context context, i iVar) {
        f0.h hVar;
        Intrinsics.checkNotNullParameter(context, "thisRef");
        Intrinsics.checkNotNullParameter(iVar, "property");
        f0.h hVar2 = this.f19263f;
        if (hVar2 != null) {
            return hVar2;
        }
        synchronized (this.f19262e) {
            try {
                if (this.f19263f == null) {
                    Context applicationContext = context.getApplicationContext();
                    j0.e eVar = j0.e.f19387a;
                    C1503b c1503b = this.f19259b;
                    Function1 function1 = this.f19260c;
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
                    this.f19263f = eVar.b(c1503b, (List) function1.invoke(applicationContext), this.f19261d, new a(applicationContext, this));
                }
                hVar = this.f19263f;
                Intrinsics.c(hVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        return hVar;
    }
}
