package z3;

/* renamed from: z3.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC3518j {

    /* renamed from: a, reason: collision with root package name */
    private static final z3.z f33076a = new z3.w();

    /* renamed from: z3.j$a */
    public interface a {
        java.lang.Object a(w3.i iVar);
    }

    public static com.google.android.gms.tasks.Task a(w3.AbstractC3364e abstractC3364e, z3.AbstractC3518j.a aVar) {
        z3.z zVar = f33076a;
        com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
        abstractC3364e.c(new z3.x(abstractC3364e, taskCompletionSource, aVar, zVar));
        return taskCompletionSource.a();
    }

    public static com.google.android.gms.tasks.Task b(w3.AbstractC3364e abstractC3364e) {
        return a(abstractC3364e, new z3.y());
    }
}
