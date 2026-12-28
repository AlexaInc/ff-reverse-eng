package com.google.android.play.deku;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class u extends c implements v {
    u(IBinder iBinder) {
        super(iBinder, "com.google.android.play.deku.protocol.IDekuServiceController");
    }

    @Override // com.google.android.play.deku.v
    public final void E(String str, IBinder iBinder, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        f5.writeStrongBinder(iBinder);
        e.b(f5, bundle);
        g(5, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void F0(String str, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        e.b(f5, bundle);
        g(3, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void J(String str, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        e.b(f5, bundle);
        g(6, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void K1(IBinder iBinder, Bundle bundle) {
        Parcel f5 = f();
        f5.writeStrongBinder(iBinder);
        e.b(f5, bundle);
        g(1, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void R(Rect rect, int i5, Bundle bundle) {
        Parcel f5 = f();
        e.b(f5, rect);
        f5.writeInt(i5);
        e.b(f5, bundle);
        g(9, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void j(int i5, String str, String str2, Bundle bundle) {
        Parcel f5 = f();
        f5.writeInt(i5);
        f5.writeString(str);
        f5.writeString(str2);
        e.b(f5, bundle);
        g(2, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void j0(String str, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        e.b(f5, bundle);
        g(4, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void l(String str, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        e.b(f5, bundle);
        g(7, f5);
    }

    @Override // com.google.android.play.deku.v
    public final void l1(String str, Bundle bundle) {
        Parcel f5 = f();
        f5.writeString(str);
        e.b(f5, bundle);
        g(8, f5);
    }
}
