package x3;

/* renamed from: x3.t, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C3437t implements com.google.android.gms.tasks.OnCompleteListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.tasks.TaskCompletionSource f32264a;

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ x3.C3438u f32265b;

    C3437t(x3.C3438u c3438u, com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource) {
        this.f32264a = taskCompletionSource;
        this.f32265b = c3438u;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(com.google.android.gms.tasks.Task task) {
        java.util.Map map;
        map = this.f32265b.f32267b;
        map.remove(this.f32264a);
    }
}
