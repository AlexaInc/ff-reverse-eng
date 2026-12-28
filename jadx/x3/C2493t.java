package x3;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* renamed from: x3.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C2493t implements OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f23999a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ C2494u f24000b;

    C2493t(C2494u c2494u, TaskCompletionSource taskCompletionSource) {
        this.f23999a = taskCompletionSource;
        this.f24000b = c2494u;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        Map map;
        map = this.f24000b.f24002b;
        map.remove(this.f23999a);
    }
}
