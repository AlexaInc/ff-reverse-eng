package j4;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import j$.util.Objects;
import java.util.HashMap;
import java.util.concurrent.Callable;
import z3.C2543h;

/* renamed from: j4.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1647I {

    /* renamed from: i, reason: collision with root package name */
    private static final AbstractC1657i f19495i = AbstractC1657i.e("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* renamed from: a, reason: collision with root package name */
    private final String f19496a;

    /* renamed from: b, reason: collision with root package name */
    private final String f19497b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1640B f19498c;

    /* renamed from: d, reason: collision with root package name */
    private final d6.m f19499d;

    /* renamed from: e, reason: collision with root package name */
    private final Task f19500e;

    /* renamed from: f, reason: collision with root package name */
    private final Task f19501f;

    /* renamed from: g, reason: collision with root package name */
    private final String f19502g;

    /* renamed from: h, reason: collision with root package name */
    private final int f19503h;

    public C1647I(Context context, final d6.m mVar, InterfaceC1640B interfaceC1640B, String str) {
        new HashMap();
        new HashMap();
        this.f19496a = context.getPackageName();
        this.f19497b = d6.c.a(context);
        this.f19499d = mVar;
        this.f19498c = interfaceC1640B;
        T.a();
        this.f19502g = str;
        this.f19500e = d6.g.a().b(new Callable() { // from class: j4.G
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1647I.this.a();
            }
        });
        d6.g a5 = d6.g.a();
        Objects.requireNonNull(mVar);
        this.f19501f = a5.b(new Callable() { // from class: j4.H
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return mVar.a();
            }
        });
        AbstractC1657i abstractC1657i = f19495i;
        this.f19503h = abstractC1657i.containsKey(str) ? DynamiteModule.b(context, (String) abstractC1657i.get(str)) : -1;
    }

    final /* synthetic */ String a() {
        return C2543h.a().b(this.f19502g);
    }
}
