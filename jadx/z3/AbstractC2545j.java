package z3;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import w3.AbstractC2442e;

/* renamed from: z3.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC2545j {

    /* renamed from: a, reason: collision with root package name */
    private static final z f24158a = new w();

    /* renamed from: z3.j$a */
    public interface a {
        Object a(w3.i iVar);
    }

    public static Task a(AbstractC2442e abstractC2442e, a aVar) {
        z zVar = f24158a;
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        abstractC2442e.c(new x(abstractC2442e, taskCompletionSource, aVar, zVar));
        return taskCompletionSource.a();
    }

    public static Task b(AbstractC2442e abstractC2442e) {
        return a(abstractC2442e, new y());
    }
}
