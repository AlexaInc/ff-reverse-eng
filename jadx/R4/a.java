package R4;

import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Task;
import com.google.android.play.agesignals.b;
import com.google.android.play.agesignals.c;
import com.google.android.play.agesignals.d;
import com.google.android.play.agesignals.f;
import com.google.android.play.agesignals.g;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a implements d {

    /* renamed from: a, reason: collision with root package name */
    private c f2294a;

    /* renamed from: b, reason: collision with root package name */
    private g f2295b;

    /* renamed from: c, reason: collision with root package name */
    private c f2296c;

    /* renamed from: d, reason: collision with root package name */
    private b f2297d;

    @Override // com.google.android.play.agesignals.d
    public Task a(com.google.android.play.agesignals.a aVar) {
        c cVar = this.f2296c;
        if (cVar != null) {
            return AbstractC1429c.e(cVar);
        }
        b bVar = this.f2297d;
        return bVar != null ? AbstractC1429c.f(bVar) : AbstractC1429c.e(new IllegalStateException("FakeAgeSignalsManager not configured with an age signals access response or exception."));
    }

    @Override // com.google.android.play.agesignals.d
    public Task b(f fVar) {
        c cVar = this.f2294a;
        if (cVar != null) {
            return AbstractC1429c.e(cVar);
        }
        g gVar = this.f2295b;
        return gVar != null ? AbstractC1429c.f(gVar) : AbstractC1429c.e(new IllegalStateException("FakeAgeSignalsManager not configured with a response or exception."));
    }

    public void c(b bVar) {
        this.f2296c = null;
        this.f2297d = bVar;
    }

    public void d(c cVar) {
        this.f2294a = cVar;
        this.f2295b = null;
    }

    public void e(g gVar) {
        this.f2294a = null;
        this.f2295b = gVar;
    }

    public void f(c cVar) {
        this.f2296c = cVar;
        this.f2297d = null;
    }
}
