package com.google.android.gms.internal.drive;

import java.io.IOException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class W0 extends IOException {

    /* renamed from: a, reason: collision with root package name */
    private InterfaceC0878q1 f13922a;

    public W0(String str) {
        super(str);
        this.f13922a = null;
    }

    static W0 a() {
        return new W0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    static W0 b() {
        return new W0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static X0 c() {
        return new X0("Protocol message tag had invalid wire type.");
    }
}
