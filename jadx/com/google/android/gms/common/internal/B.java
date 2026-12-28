package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import j$.util.Objects;
import z3.AbstractC2546k;
import z3.H;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class B implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C f12802a;

    /* synthetic */ B(C c5, byte[] bArr) {
        Objects.requireNonNull(c5);
        this.f12802a = c5;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i5 = message.what;
        if (i5 == 0) {
            C c5 = this.f12802a;
            synchronized (c5.f()) {
                try {
                    H h5 = (H) message.obj;
                    A a5 = (A) c5.f().get(h5);
                    if (a5 != null && a5.g()) {
                        if (a5.d()) {
                            a5.a("GmsClientSupervisor");
                        }
                        c5.f().remove(h5);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i5 != 1) {
            return false;
        }
        C c6 = this.f12802a;
        synchronized (c6.f()) {
            try {
                H h6 = (H) message.obj;
                A a6 = (A) c6.f().get(h6);
                if (a6 != null && a6.e() == 3) {
                    String valueOf = String.valueOf(h6);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName i6 = a6.i();
                    if (i6 == null) {
                        i6 = h6.c();
                    }
                    if (i6 == null) {
                        String b5 = h6.b();
                        AbstractC2546k.l(b5);
                        i6 = new ComponentName(b5, "unknown");
                    }
                    a6.onServiceDisconnected(i6);
                }
            } finally {
            }
        }
        return true;
    }
}
