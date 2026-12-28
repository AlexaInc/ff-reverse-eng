package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import j$.util.Objects;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class r extends f4.p {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ AbstractC0816b f12915b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AbstractC0816b abstractC0816b, Looper looper) {
        super(looper);
        Objects.requireNonNull(abstractC0816b);
        this.f12915b = abstractC0816b;
    }

    private static final void a(Message message) {
        s sVar = (s) message.obj;
        if (sVar != null) {
            sVar.c();
        }
    }

    private static final boolean b(Message message) {
        int i5 = message.what;
        return i5 == 2 || i5 == 1 || i5 == 7;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        AbstractC0816b abstractC0816b = this.f12915b;
        if (abstractC0816b.f12862D.get() != message.arg1) {
            if (b(message)) {
                a(message);
                return;
            }
            return;
        }
        int i5 = message.what;
        if ((i5 == 1 || i5 == 7 || ((i5 == 4 && !abstractC0816b.t()) || message.what == 5)) && !abstractC0816b.d()) {
            a(message);
            return;
        }
        int i6 = message.what;
        if (i6 == 4) {
            abstractC0816b.h0(new ConnectionResult(message.arg2));
            if (abstractC0816b.a0() && !abstractC0816b.i0()) {
                abstractC0816b.X(3, null);
                return;
            }
            ConnectionResult g02 = abstractC0816b.g0() != null ? abstractC0816b.g0() : new ConnectionResult(8);
            abstractC0816b.f12878p.a(g02);
            abstractC0816b.L(g02);
            return;
        }
        if (i6 == 5) {
            ConnectionResult g03 = abstractC0816b.g0() != null ? abstractC0816b.g0() : new ConnectionResult(8);
            abstractC0816b.f12878p.a(g03);
            abstractC0816b.L(g03);
            return;
        }
        if (i6 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null);
            abstractC0816b.f12878p.a(connectionResult);
            abstractC0816b.L(connectionResult);
            return;
        }
        if (i6 == 6) {
            abstractC0816b.X(5, null);
            if (abstractC0816b.e0() != null) {
                abstractC0816b.e0().f(message.arg2);
            }
            abstractC0816b.M(message.arg2);
            abstractC0816b.Y(5, 1, null);
            return;
        }
        if (i6 == 2 && !abstractC0816b.i()) {
            a(message);
            return;
        }
        if (b(message)) {
            ((s) message.obj).b();
            return;
        }
        int i7 = message.what;
        StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 34);
        sb.append("Don't know how to handle message: ");
        sb.append(i7);
        Log.wtf("GmsClient", sb.toString(), new Exception());
    }
}
