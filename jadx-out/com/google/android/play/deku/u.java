package com.google.android.play.deku;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class u extends com.google.android.play.deku.c implements com.google.android.play.deku.v {
    u(android.os.IBinder iBinder) {
        super(iBinder, "com.google.android.play.deku.protocol.IDekuServiceController");
    }

    @Override // com.google.android.play.deku.v
    public final void E(java.lang.String str, android.os.IBinder iBinder, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        f9.writeStrongBinder(iBinder);
        com.google.android.play.deku.e.b(f9, bundle);
        g(5, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void F0(java.lang.String str, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        com.google.android.play.deku.e.b(f9, bundle);
        g(3, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void J(java.lang.String str, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        com.google.android.play.deku.e.b(f9, bundle);
        g(6, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void K1(android.os.IBinder iBinder, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeStrongBinder(iBinder);
        com.google.android.play.deku.e.b(f9, bundle);
        g(1, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void R(android.graphics.Rect rect, int i9, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        com.google.android.play.deku.e.b(f9, rect);
        f9.writeInt(i9);
        com.google.android.play.deku.e.b(f9, bundle);
        g(9, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void j(int i9, java.lang.String str, java.lang.String str2, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeInt(i9);
        f9.writeString(str);
        f9.writeString(str2);
        com.google.android.play.deku.e.b(f9, bundle);
        g(2, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void j0(java.lang.String str, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        com.google.android.play.deku.e.b(f9, bundle);
        g(4, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void l(java.lang.String str, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        com.google.android.play.deku.e.b(f9, bundle);
        g(7, f9);
    }

    @Override // com.google.android.play.deku.v
    public final void l1(java.lang.String str, android.os.Bundle bundle) {
        android.os.Parcel f9 = f();
        f9.writeString(str);
        com.google.android.play.deku.e.b(f9, bundle);
        g(8, f9);
    }
}
