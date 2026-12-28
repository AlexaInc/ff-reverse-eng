package j3;

import android.content.Context;
import d3.AbstractC1458d;
import d3.InterfaceC1456b;

/* renamed from: j3.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1623h implements InterfaceC1456b {

    /* renamed from: a, reason: collision with root package name */
    private final r7.a f19465a;

    public C1623h(r7.a aVar) {
        this.f19465a = aVar;
    }

    public static C1623h a(r7.a aVar) {
        return new C1623h(aVar);
    }

    public static String c(Context context) {
        return (String) AbstractC1458d.d(AbstractC1621f.b(context));
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f19465a.get());
    }
}
