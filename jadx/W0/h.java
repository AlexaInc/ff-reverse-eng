package W0;

import P0.AbstractC0299u;
import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    private final a1.c f3208a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f3209b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f3210c;

    /* renamed from: d, reason: collision with root package name */
    private final LinkedHashSet f3211d;

    /* renamed from: e, reason: collision with root package name */
    private Object f3212e;

    protected h(Context context, a1.c cVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cVar, "taskExecutor");
        this.f3208a = cVar;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.f3209b = applicationContext;
        this.f3210c = new Object();
        this.f3211d = new LinkedHashSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(List list, h hVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((U0.a) it.next()).a(hVar.f3212e);
        }
    }

    public final void c(U0.a aVar) {
        String str;
        Intrinsics.checkNotNullParameter(aVar, "listener");
        synchronized (this.f3210c) {
            try {
                if (this.f3211d.add(aVar)) {
                    if (this.f3211d.size() == 1) {
                        this.f3212e = e();
                        AbstractC0299u e5 = AbstractC0299u.e();
                        str = i.f3213a;
                        e5.a(str, getClass().getSimpleName() + ": initial state = " + this.f3212e);
                        h();
                    }
                    aVar.a(this.f3212e);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final Context d() {
        return this.f3209b;
    }

    public abstract Object e();

    public final void f(U0.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "listener");
        synchronized (this.f3210c) {
            try {
                if (this.f3211d.remove(aVar) && this.f3211d.isEmpty()) {
                    i();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(Object obj) {
        synchronized (this.f3210c) {
            Object obj2 = this.f3212e;
            if (obj2 == null || !Intrinsics.a(obj2, obj)) {
                this.f3212e = obj;
                final List m02 = CollectionsKt.m0(this.f3211d);
                this.f3208a.b().execute(new Runnable() { // from class: W0.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        h.b(m02, this);
                    }
                });
                Unit unit = Unit.a;
            }
        }
    }

    public abstract void h();

    public abstract void i();
}
