package g;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f18800a;

    /* renamed from: b, reason: collision with root package name */
    private final Function0 f18801b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f18802c;

    /* renamed from: d, reason: collision with root package name */
    private int f18803d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f18804e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f18805f;

    /* renamed from: g, reason: collision with root package name */
    private final List f18806g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f18807h;

    public t(Executor executor, Function0 function0) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(function0, "reportFullyDrawn");
        this.f18800a = executor;
        this.f18801b = function0;
        this.f18802c = new Object();
        this.f18806g = new ArrayList();
        this.f18807h = new Runnable() { // from class: g.s
            @Override // java.lang.Runnable
            public final void run() {
                t.d(t.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(t tVar) {
        Intrinsics.checkNotNullParameter(tVar, "this$0");
        synchronized (tVar.f18802c) {
            try {
                tVar.f18804e = false;
                if (tVar.f18803d == 0 && !tVar.f18805f) {
                    tVar.f18801b.invoke();
                    tVar.b();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f18802c) {
            try {
                this.f18805f = true;
                Iterator it = this.f18806g.iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                this.f18806g.clear();
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z5;
        synchronized (this.f18802c) {
            z5 = this.f18805f;
        }
        return z5;
    }
}
