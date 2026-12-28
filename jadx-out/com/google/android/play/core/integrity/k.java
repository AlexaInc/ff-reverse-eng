package com.google.android.play.core.integrity;

/* loaded from: /home/user/ff_apk/classes.dex */
final class k {

    /* renamed from: a, reason: collision with root package name */
    private final V4.z f21277a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f21278b;

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.play.core.integrity.s f21279c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.play.core.integrity.v f21280d;

    /* renamed from: e, reason: collision with root package name */
    final V4.C0658f f21281e;

    k(android.content.Context context, V4.z zVar, com.google.android.play.core.integrity.s sVar, com.google.android.play.core.integrity.v vVar) {
        this.f21278b = context.getPackageName();
        this.f21277a = zVar;
        this.f21279c = sVar;
        this.f21280d = vVar;
        if (V4.j.a(context)) {
            this.f21281e = new V4.C0658f(context, zVar, "IntegrityService", com.google.android.play.core.integrity.l.f21282a, new V4.G() { // from class: com.google.android.play.core.integrity.g
                @Override // V4.G
                public final java.lang.Object a(android.os.IBinder iBinder) {
                    return V4.v.g(iBinder);
                }
            }, null);
        } else {
            zVar.a("Phonesky is not installed.", new java.lang.Object[0]);
            this.f21281e = null;
        }
    }

    static /* bridge */ /* synthetic */ android.os.Bundle a(com.google.android.play.core.integrity.k kVar, byte[] bArr, java.lang.Long l9, android.os.Parcelable parcelable) {
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putString("package.name", kVar.f21278b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l9 != null) {
            bundle.putLong("cloud.prj", l9.longValue());
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        V4.r.b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new java.util.ArrayList<>(V4.r.a(arrayList)));
        return bundle;
    }

    public final com.google.android.gms.tasks.Task b(com.google.android.play.core.integrity.IntegrityTokenRequest integrityTokenRequest) {
        if (this.f21281e == null) {
            return com.google.android.gms.tasks.AbstractC1789c.e(new com.google.android.play.core.integrity.C1805a(-2, null));
        }
        try {
            byte[] decode = android.util.Base64.decode(integrityTokenRequest.b(), 10);
            java.lang.Long a9 = integrityTokenRequest.a();
            if (android.os.Build.VERSION.SDK_INT >= 23 && (integrityTokenRequest instanceof com.google.android.play.core.integrity.p)) {
            }
            this.f21277a.c("requestIntegrityToken(%s)", integrityTokenRequest);
            com.google.android.gms.tasks.TaskCompletionSource taskCompletionSource = new com.google.android.gms.tasks.TaskCompletionSource();
            this.f21281e.t(new com.google.android.play.core.integrity.h(this, taskCompletionSource, decode, a9, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.a();
        } catch (java.lang.IllegalArgumentException e9) {
            return com.google.android.gms.tasks.AbstractC1789c.e(new com.google.android.play.core.integrity.C1805a(-13, e9));
        }
    }
}
