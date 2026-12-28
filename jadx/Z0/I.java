package Z0;

import P0.AbstractC0298t;
import P0.AbstractC0299u;
import P0.C0289j;
import P0.InterfaceC0290k;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class I implements InterfaceC0290k {

    /* renamed from: d, reason: collision with root package name */
    private static final String f3621d = AbstractC0299u.i("WMFgUpdater");

    /* renamed from: a, reason: collision with root package name */
    private final a1.c f3622a;

    /* renamed from: b, reason: collision with root package name */
    final X0.a f3623b;

    /* renamed from: c, reason: collision with root package name */
    final Y0.x f3624c;

    public I(WorkDatabase workDatabase, X0.a aVar, a1.c cVar) {
        this.f3623b = aVar;
        this.f3622a = cVar;
        this.f3624c = workDatabase.K();
    }

    public static /* synthetic */ Void b(I i5, UUID uuid, C0289j c0289j, Context context) {
        i5.getClass();
        String uuid2 = uuid.toString();
        Y0.w r5 = i5.f3624c.r(uuid2);
        if (r5 == null || r5.f3459b.b()) {
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
        }
        i5.f3623b.a(uuid2, c0289j);
        context.startService(androidx.work.impl.foreground.a.d(context, Y0.z.a(r5), c0289j));
        return null;
    }

    @Override // P0.InterfaceC0290k
    public Y4.d a(final Context context, final UUID uuid, final C0289j c0289j) {
        return AbstractC0298t.f(this.f3622a.c(), "setForegroundAsync", new Function0() { // from class: Z0.H
            public final Object invoke() {
                return I.b(I.this, uuid, c0289j, context);
            }
        });
    }
}
