package g2;

import G7.G;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class e implements Closeable, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    private final Object f18862a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final List f18863b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f18864c = c.f18854d.e();

    /* renamed from: d, reason: collision with root package name */
    private ScheduledFuture f18865d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f18866e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f18867f;

    private final void b() {
        ScheduledFuture scheduledFuture = this.f18865d;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(true);
        this.f18865d = null;
    }

    private final void e(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            android.support.v4.media.session.b.a(it.next());
            throw null;
        }
    }

    private final void f() {
        if (this.f18867f) {
            throw new IllegalStateException("Object already closed");
        }
    }

    public final void a() {
        synchronized (this.f18862a) {
            f();
            if (this.f18866e) {
                return;
            }
            b();
            this.f18866e = true;
            ArrayList arrayList = new ArrayList(this.f18863b);
            Unit unit = Unit.a;
            e(arrayList);
        }
    }

    public final d c() {
        d dVar;
        synchronized (this.f18862a) {
            f();
            dVar = new d(this);
        }
        return dVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f18862a) {
            if (this.f18867f) {
                return;
            }
            b();
            Iterator it = this.f18863b.iterator();
            if (it.hasNext()) {
                android.support.v4.media.session.b.a(it.next());
                throw null;
            }
            this.f18863b.clear();
            this.f18867f = true;
            Unit unit = Unit.a;
        }
    }

    public final boolean d() {
        boolean z5;
        synchronized (this.f18862a) {
            f();
            z5 = this.f18866e;
        }
        return z5;
    }

    public String toString() {
        G g5 = G.a;
        String format = String.format(Locale.US, "%s@%s[cancellationRequested=%s]", Arrays.copyOf(new Object[]{e.class.getName(), Integer.toHexString(hashCode()), Boolean.toString(d())}, 3));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(locale, format, *args)");
        return format;
    }
}
