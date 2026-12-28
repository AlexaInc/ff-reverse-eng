package x3;

/* renamed from: x3.u, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3438u {

    /* renamed from: a, reason: collision with root package name */
    private final java.util.Map f32266a = j$.util.DesugarCollections.synchronizedMap(new java.util.WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f32267b = j$.util.DesugarCollections.synchronizedMap(new java.util.WeakHashMap());

    private final void h(boolean z9, com.google.android.gms.common.api.Status status) {
        java.util.HashMap hashMap;
        java.util.HashMap hashMap2;
        synchronized (this.f32266a) {
            hashMap = new java.util.HashMap(this.f32266a);
        }
        synchronized (this.f32267b) {
            hashMap2 = new java.util.HashMap(this.f32267b);
        }
        for (java.util.Map.Entry entry : hashMap.entrySet()) {
            if (z9 || ((java.lang.Boolean) entry.getValue()).booleanValue()) {
                ((com.google.android.gms.common.api.internal.BasePendingResult) entry.getKey()).f(status);
            }
        }
        for (java.util.Map.Entry entry2 : hashMap2.entrySet()) {
            if (z9 || ((java.lang.Boolean) entry2.getValue()).booleanValue()) {
                ((com.google.android.gms.tasks.TaskCompletionSource) entry2.getKey()).d(new w3.C3360a(status));
            }
        }
    }

    final void c(com.google.android.gms.common.api.internal.BasePendingResult basePendingResult, boolean z9) {
        this.f32266a.put(basePendingResult, java.lang.Boolean.valueOf(z9));
        basePendingResult.c(new x3.C3436s(this, basePendingResult));
    }

    final void d(com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource, boolean z9) {
        this.f32267b.put(taskCompletionSource, java.lang.Boolean.valueOf(z9));
        taskCompletionSource.a().addOnCompleteListener(new x3.C3437t(this, taskCompletionSource));
    }

    final void e(int i9, java.lang.String str) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder("The connection to Google Play services was lost");
        if (i9 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i9 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        h(true, new com.google.android.gms.common.api.Status(20, sb.toString()));
    }

    public final void f() {
        h(false, x3.C3423f.f32219p);
    }

    final boolean g() {
        return (this.f32266a.isEmpty() && this.f32267b.isEmpty()) ? false : true;
    }
}
