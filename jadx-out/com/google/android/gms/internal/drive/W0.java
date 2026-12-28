package com.google.android.gms.internal.drive;

/* loaded from: /home/user/ff_apk/classes.dex */
public class W0 extends java.io.IOException {

    /* renamed from: a, reason: collision with root package name */
    private com.google.android.gms.internal.drive.InterfaceC1238q1 f17005a;

    public W0(java.lang.String str) {
        super(str);
        this.f17005a = null;
    }

    static com.google.android.gms.internal.drive.W0 a() {
        return new com.google.android.gms.internal.drive.W0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static com.google.android.gms.internal.drive.W0 b() {
        return new com.google.android.gms.internal.drive.W0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static com.google.android.gms.internal.drive.X0 c() {
        return new com.google.android.gms.internal.drive.X0("Protocol message tag had invalid wire type.");
    }
}
