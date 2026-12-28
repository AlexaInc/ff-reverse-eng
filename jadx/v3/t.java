package v3;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class t {

    /* renamed from: a, reason: collision with root package name */
    final int f23234a;

    /* renamed from: b, reason: collision with root package name */
    final TaskCompletionSource f23235b = new TaskCompletionSource();

    /* renamed from: c, reason: collision with root package name */
    final int f23236c;

    /* renamed from: d, reason: collision with root package name */
    final Bundle f23237d;

    t(int i5, int i6, Bundle bundle) {
        this.f23234a = i5;
        this.f23236c = i6;
        this.f23237d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean b();

    final void c(u uVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Failing " + toString() + " with " + uVar.toString());
        }
        this.f23235b.b(uVar);
    }

    final void d(Object obj) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            Log.d("MessengerIpcClient", "Finishing " + toString() + " with " + String.valueOf(obj));
        }
        this.f23235b.c(obj);
    }

    public final String toString() {
        return "Request { what=" + this.f23236c + " id=" + this.f23234a + " oneWay=" + b() + "}";
    }
}
