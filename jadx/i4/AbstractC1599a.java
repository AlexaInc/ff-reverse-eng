package i4;

import android.os.IBinder;
import android.os.IInterface;

/* renamed from: i4.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1599a implements IInterface {

    /* renamed from: g, reason: collision with root package name */
    private final IBinder f19362g;

    /* renamed from: h, reason: collision with root package name */
    private final String f19363h;

    protected AbstractC1599a(IBinder iBinder, String str) {
        this.f19362g = iBinder;
        this.f19363h = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f19362g;
    }
}
