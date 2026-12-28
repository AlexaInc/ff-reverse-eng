package com.google.firebase.iid;

@androidx.annotation.Keep
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Registrar implements com.google.firebase.components.ComponentRegistrar {

    /* JADX INFO: Access modifiers changed from: private */
    static class a implements com.google.firebase.iid.internal.FirebaseInstanceIdInternal {

        /* renamed from: a, reason: collision with root package name */
        final com.google.firebase.iid.FirebaseInstanceId f22172a;

        public a(com.google.firebase.iid.FirebaseInstanceId firebaseInstanceId) {
            this.f22172a = firebaseInstanceId;
        }

        @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public void a(java.lang.String str, java.lang.String str2) {
            this.f22172a.f(str, str2);
        }

        @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public com.google.android.gms.tasks.Task b() {
            java.lang.String n9 = this.f22172a.n();
            return n9 != null ? com.google.android.gms.tasks.AbstractC1789c.f(n9) : this.f22172a.j().continueWith(com.google.firebase.iid.q.f22208a);
        }

        @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public void c(com.google.firebase.iid.internal.FirebaseInstanceIdInternal.a aVar) {
            this.f22172a.a(aVar);
        }

        @Override // com.google.firebase.iid.internal.FirebaseInstanceIdInternal
        public java.lang.String getToken() {
            return this.f22172a.n();
        }
    }

    static final /* synthetic */ com.google.firebase.iid.FirebaseInstanceId lambda$getComponents$0$Registrar(q5.e eVar) {
        return new com.google.firebase.iid.FirebaseInstanceId((com.google.firebase.FirebaseApp) eVar.a(com.google.firebase.FirebaseApp.class), eVar.d(com.google.firebase.platforminfo.h.class), eVar.d(L5.j.class), (com.google.firebase.installations.FirebaseInstallationsApi) eVar.a(com.google.firebase.installations.FirebaseInstallationsApi.class));
    }

    static final /* synthetic */ com.google.firebase.iid.internal.FirebaseInstanceIdInternal lambda$getComponents$1$Registrar(q5.e eVar) {
        return new com.google.firebase.iid.Registrar.a((com.google.firebase.iid.FirebaseInstanceId) eVar.a(com.google.firebase.iid.FirebaseInstanceId.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @androidx.annotation.Keep
    public java.util.List<q5.c> getComponents() {
        return java.util.Arrays.asList(q5.c.c(com.google.firebase.iid.FirebaseInstanceId.class).b(q5.n.k(com.google.firebase.FirebaseApp.class)).b(q5.n.i(com.google.firebase.platforminfo.h.class)).b(q5.n.i(L5.j.class)).b(q5.n.k(com.google.firebase.installations.FirebaseInstallationsApi.class)).f(com.google.firebase.iid.o.f22206a).c().d(), q5.c.c(com.google.firebase.iid.internal.FirebaseInstanceIdInternal.class).b(q5.n.k(com.google.firebase.iid.FirebaseInstanceId.class)).f(com.google.firebase.iid.p.f22207a).d(), com.google.firebase.platforminfo.g.b("fire-iid", "21.1.0"));
    }
}
