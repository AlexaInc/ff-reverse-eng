package V0;

import P0.AbstractC0299u;
import P0.EnumC0300v;
import Y0.w;
import android.os.Build;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class f extends V0.a {

    /* renamed from: c, reason: collision with root package name */
    public static final a f2919c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final String f2920d;

    /* renamed from: b, reason: collision with root package name */
    private final int f2921b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        String i5 = AbstractC0299u.i("NetworkMeteredCtrlr");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"NetworkMeteredCtrlr\")");
        f2920d = i5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(W0.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(hVar, "tracker");
        this.f2921b = 7;
    }

    @Override // V0.d
    public boolean b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        return wVar.f3467j.f() == EnumC0300v.METERED;
    }

    @Override // V0.a
    protected int e() {
        return this.f2921b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // V0.a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean f(U0.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "value");
        if (Build.VERSION.SDK_INT >= 26) {
            return (eVar.a() && eVar.b()) ? false : true;
        }
        AbstractC0299u.e().a(f2920d, "Metered network constraint is not supported before API 26, only checking for connected state.");
        return !eVar.a();
    }
}
