package com.google.firebase.iid;

/* loaded from: /home/user/ff_apk/classes3.dex */
final /* synthetic */ class q implements com.google.android.gms.tasks.Continuation {

    /* renamed from: a, reason: collision with root package name */
    static final com.google.android.gms.tasks.Continuation f22208a = new com.google.firebase.iid.q();

    private q() {
    }

    @Override // com.google.android.gms.tasks.Continuation
    public java.lang.Object then(com.google.android.gms.tasks.Task task) {
        java.lang.String token;
        token = ((com.google.firebase.iid.l) task.getResult()).getToken();
        return token;
    }
}
