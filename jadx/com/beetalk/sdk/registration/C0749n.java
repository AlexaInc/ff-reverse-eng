package com.beetalk.sdk.registration;

import android.app.Activity;
import com.beetalk.sdk.X;
import com.beetalk.sdk.helper.C0713k;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* renamed from: com.beetalk.sdk.registration.n, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0749n {

    /* renamed from: a, reason: collision with root package name */
    private final Activity f10741a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.play.agesignals.d f10742b;

    @Metadata
    /* renamed from: com.beetalk.sdk.registration.n$a */
    static final class a extends G7.n implements Function1<com.google.android.play.agesignals.b, Unit> {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ X.e f10744c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(X.e<F2.a> eVar) {
            super(1);
            this.f10744c = eVar;
        }

        public final void a(com.google.android.play.agesignals.b bVar) {
            Integer a5 = bVar.a();
            if (a5 != null && a5.intValue() == 1) {
                C0749n.this.n(this.f10744c);
                return;
            }
            if (a5 != null && a5.intValue() == 2) {
                this.f10744c.onPluginResult(F2.a.b(com.garena.pay.android.l.USER_DENIED_REQUEST, "User or parent declined age signal sharing"));
            } else if (a5 != null && a5.intValue() == 3) {
                this.f10744c.onPluginResult(F2.a.b(com.garena.pay.android.l.CANNOT_GET_RESULT, "Age verification or supervision must be resolved in the Play Store"));
            } else {
                this.f10744c.onPluginResult(F2.a.b(com.garena.pay.android.l.UNSUPPORTED_API, "Unknown age signals access status"));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.google.android.play.agesignals.b) obj);
            return Unit.a;
        }
    }

    @Metadata
    /* renamed from: com.beetalk.sdk.registration.n$b */
    static final class b extends G7.n implements Function1<com.google.android.play.agesignals.g, Unit> {

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ X.e f10746c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(X.e<F2.a> eVar) {
            super(1);
            this.f10746c = eVar;
        }

        public final void a(com.google.android.play.agesignals.g gVar) {
            this.f10746c.onPluginResult(F2.a.i(new com.beetalk.sdk.registration.model.a(C0749n.this.m(gVar.b(), gVar.g()), gVar.a(), gVar.c())));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.google.android.play.agesignals.g) obj);
            return Unit.a;
        }
    }

    public C0749n(@NotNull Activity activity, com.beetalk.sdk.registration.model.a aVar) {
        com.google.android.play.agesignals.d dVar;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f10741a = activity;
        if (aVar != null) {
            R4.a aVar2 = new R4.a();
            aVar2.c(com.google.android.play.agesignals.b.b().b(1).a());
            aVar2.e(com.google.android.play.agesignals.g.d().c(l(aVar.c())).g(k(aVar.c())).b(aVar.a()).d(aVar.b()).a());
            dVar = aVar2;
        } else {
            dVar = com.google.android.play.agesignals.e.a(X.M());
        }
        Intrinsics.c(dVar);
        this.f10742b = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(C0749n c0749n, X.e eVar, Exception exc) {
        Intrinsics.checkNotNullParameter(c0749n, "this$0");
        Intrinsics.checkNotNullParameter(eVar, "$callback");
        Intrinsics.checkNotNullParameter(exc, "it");
        c0749n.j(eVar, exc);
    }

    private final void j(X.e eVar, Exception exc) {
        if (exc instanceof com.google.android.play.agesignals.c) {
            eVar.onPluginResult(F2.a.a(((com.google.android.play.agesignals.c) exc).c() == -3 ? com.garena.pay.android.l.NETWORK_EXCEPTION : com.garena.pay.android.l.UNSUPPORTED_API, exc));
        } else {
            eVar.onPluginResult(F2.a.a(com.garena.pay.android.l.UNSUPPORTED_API, exc));
        }
    }

    private final Integer k(int i5) {
        if (i5 != 2) {
            return i5 != 3 ? null : 3;
        }
        return 2;
    }

    private final Integer l(int i5) {
        if (i5 == 0) {
            return 4;
        }
        if (i5 == 1 || i5 == 2 || i5 == 3) {
            return 2;
        }
        return i5 != 5 ? null : 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int m(Integer num, Integer num2) {
        C0713k.a("mappingStatusFromOriginal: ageRangeSource=" + num + ", significantChangeStatus=" + num2, new Object[0]);
        if (num != null && num.intValue() == 1) {
            return 0;
        }
        if (num != null && num.intValue() == 2) {
            if (num2 != null && num2.intValue() == 2) {
                return 2;
            }
            return (num2 != null && num2.intValue() == 3) ? 3 : 1;
        }
        if (num != null && num.intValue() == 3) {
            return 0;
        }
        return (num != null && num.intValue() == 4) ? 0 : 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(final X.e eVar) {
        Task b5 = this.f10742b.b(com.google.android.play.agesignals.f.a().a());
        final b bVar = new b(eVar);
        b5.addOnSuccessListener(new OnSuccessListener() { // from class: com.beetalk.sdk.registration.j
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                C0749n.o(bVar, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.beetalk.sdk.registration.k
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                C0749n.p(C0749n.this, eVar, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(C0749n c0749n, X.e eVar, Exception exc) {
        Intrinsics.checkNotNullParameter(c0749n, "this$0");
        Intrinsics.checkNotNullParameter(eVar, "$callback");
        Intrinsics.checkNotNullParameter(exc, "it");
        c0749n.j(eVar, exc);
    }

    public final void g(final X.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "callback");
        Task a5 = this.f10742b.a(com.google.android.play.agesignals.a.b().b(this.f10741a).a());
        final a aVar = new a(eVar);
        a5.addOnSuccessListener(new OnSuccessListener() { // from class: com.beetalk.sdk.registration.l
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                C0749n.h(aVar, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.beetalk.sdk.registration.m
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                C0749n.i(C0749n.this, eVar, exc);
            }
        });
    }
}
