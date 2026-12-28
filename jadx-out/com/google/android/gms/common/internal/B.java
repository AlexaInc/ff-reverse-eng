package com.google.android.gms.common.internal;

/* loaded from: /home/user/ff_apk/classes.dex */
final class B implements android.os.Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.common.internal.C f15885a;

    /* synthetic */ B(com.google.android.gms.common.internal.C c9, byte[] bArr) {
        j$.util.Objects.requireNonNull(c9);
        this.f15885a = c9;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message message) {
        int i9 = message.what;
        if (i9 == 0) {
            com.google.android.gms.common.internal.C c9 = this.f15885a;
            synchronized (c9.f()) {
                try {
                    z3.H h9 = (z3.H) message.obj;
                    com.google.android.gms.common.internal.A a9 = (com.google.android.gms.common.internal.A) c9.f().get(h9);
                    if (a9 != null && a9.g()) {
                        if (a9.d()) {
                            a9.a("GmsClientSupervisor");
                        }
                        c9.f().remove(h9);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i9 != 1) {
            return false;
        }
        com.google.android.gms.common.internal.C c10 = this.f15885a;
        synchronized (c10.f()) {
            try {
                z3.H h10 = (z3.H) message.obj;
                com.google.android.gms.common.internal.A a10 = (com.google.android.gms.common.internal.A) c10.f().get(h10);
                if (a10 != null && a10.e() == 3) {
                    java.lang.String valueOf = java.lang.String.valueOf(h10);
                    java.lang.StringBuilder sb = new java.lang.StringBuilder(valueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    android.util.Log.e("GmsClientSupervisor", sb.toString(), new java.lang.Exception());
                    android.content.ComponentName i10 = a10.i();
                    if (i10 == null) {
                        i10 = h10.c();
                    }
                    if (i10 == null) {
                        java.lang.String b9 = h10.b();
                        z3.AbstractC3519k.l(b9);
                        i10 = new android.content.ComponentName(b9, "unknown");
                    }
                    a10.onServiceDisconnected(i10);
                }
            } finally {
            }
        }
        return true;
    }
}
