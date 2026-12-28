package b4;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: b4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0561a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f9065g;

    /* renamed from: h, reason: collision with root package name */
    private final String f9066h;

    protected AbstractC0561a(IBinder iBinder, String str) {
        this.f9065g = iBinder;
        this.f9066h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f9065g;
    }
}
