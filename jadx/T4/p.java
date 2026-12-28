package T4;

import android.os.IBinder;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class p extends j {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ IBinder f2598b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ s f2599c;

    p(s sVar, IBinder iBinder) {
        this.f2599c = sVar;
        this.f2598b = iBinder;
    }

    @Override // T4.j
    public final void a() {
        List list;
        List list2;
        this.f2599c.f2601a.f2615m = e.g(this.f2598b);
        t.n(this.f2599c.f2601a);
        this.f2599c.f2601a.f2609g = false;
        list = this.f2599c.f2601a.f2606d;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        list2 = this.f2599c.f2601a.f2606d;
        list2.clear();
    }
}
