package x3;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Iterator;
import java.util.Set;
import y.C2504a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class b0 {

    /* renamed from: d, reason: collision with root package name */
    private int f23941d;

    /* renamed from: b, reason: collision with root package name */
    private final C2504a f23939b = new C2504a();

    /* renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource f23940c = new TaskCompletionSource();

    /* renamed from: e, reason: collision with root package name */
    private boolean f23942e = false;

    /* renamed from: a, reason: collision with root package name */
    private final C2504a f23938a = new C2504a();

    public b0(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.f23938a.put(((HasApiKey) it.next()).f(), null);
        }
        this.f23941d = this.f23938a.keySet().size();
    }

    public final Task a() {
        return this.f23940c.a();
    }

    public final Set b() {
        return this.f23938a.keySet();
    }

    public final void c(C2475b c2475b, ConnectionResult connectionResult, String str) {
        this.f23938a.put(c2475b, connectionResult);
        this.f23939b.put(c2475b, str);
        this.f23941d--;
        if (!connectionResult.N2()) {
            this.f23942e = true;
        }
        if (this.f23941d == 0) {
            if (!this.f23942e) {
                this.f23940c.c(this.f23939b);
            } else {
                this.f23940c.b(new com.google.android.gms.common.api.b(this.f23938a));
            }
        }
    }
}
