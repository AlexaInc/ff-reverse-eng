package U0;

import G7.n;
import P0.AbstractC0299u;
import U0.b;
import W0.o;
import Y0.w;
import android.os.Build;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import s7.q;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final List f2678a;

    static final class a extends n implements Function1 {

        /* renamed from: b, reason: collision with root package name */
        public static final a f2679b = new a();

        a() {
            super(1);
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(V0.d dVar) {
            Intrinsics.checkNotNullParameter(dVar, "it");
            String simpleName = dVar.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "it.javaClass.simpleName");
            return simpleName;
        }
    }

    public static final class b implements R7.e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ R7.e[] f2680a;

        static final class a extends n implements Function0 {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ R7.e[] f2681b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(R7.e[] eVarArr) {
                super(0);
                this.f2681b = eVarArr;
            }

            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Object[] invoke() {
                return new U0.b[this.f2681b.length];
            }
        }

        /* renamed from: U0.k$b$b, reason: collision with other inner class name */
        public static final class C0056b extends x7.l implements F7.n {

            /* renamed from: a, reason: collision with root package name */
            int f2682a;

            /* renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f2683b;

            /* renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f2684c;

            public C0056b(v7.c cVar) {
                super(3, cVar);
            }

            /* renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object d(R7.f fVar, Object[] objArr, v7.c cVar) {
                C0056b c0056b = new C0056b(cVar);
                c0056b.f2683b = fVar;
                c0056b.f2684c = objArr;
                return c0056b.invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                U0.b bVar;
                Object e5 = w7.b.e();
                int i5 = this.f2682a;
                if (i5 == 0) {
                    q.b(obj);
                    R7.f fVar = (R7.f) this.f2683b;
                    U0.b[] bVarArr = (U0.b[]) ((Object[]) this.f2684c);
                    int length = bVarArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            bVar = null;
                            break;
                        }
                        bVar = bVarArr[i6];
                        if (!Intrinsics.a(bVar, b.a.f2647a)) {
                            break;
                        }
                        i6++;
                    }
                    if (bVar == null) {
                        bVar = b.a.f2647a;
                    }
                    this.f2682a = 1;
                    if (fVar.e(bVar, this) == e5) {
                        return e5;
                    }
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.a;
            }
        }

        public b(R7.e[] eVarArr) {
            this.f2680a = eVarArr;
        }

        public Object b(R7.f fVar, v7.c cVar) {
            R7.e[] eVarArr = this.f2680a;
            Object a5 = S7.i.a(fVar, eVarArr, new a(eVarArr), new C0056b(null), cVar);
            return a5 == w7.b.e() ? a5 : Unit.a;
        }
    }

    public k(List list) {
        Intrinsics.checkNotNullParameter(list, "controllers");
        this.f2678a = list;
    }

    public final boolean a(w wVar) {
        String str;
        Intrinsics.checkNotNullParameter(wVar, "workSpec");
        List list = this.f2678a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((V0.d) obj).a(wVar)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            AbstractC0299u e5 = AbstractC0299u.e();
            str = l.f2685a;
            e5.a(str, "Work " + wVar.f3458a + " constrained by " + CollectionsKt.V(arrayList, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, a.f2679b, 31, (Object) null));
        }
        return arrayList.isEmpty();
    }

    public final R7.e b(w wVar) {
        Intrinsics.checkNotNullParameter(wVar, "spec");
        List list = this.f2678a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((V0.d) obj).b(wVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.v(arrayList, 10));
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj2 = arrayList.get(i5);
            i5++;
            arrayList2.add(((V0.d) obj2).c(wVar.f3467j));
        }
        return R7.g.h(new b((R7.e[]) CollectionsKt.m0(arrayList2).toArray(new R7.e[0])));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(o oVar) {
        this(CollectionsKt.p(new V0.d[]{new V0.b(oVar.a()), new V0.c(oVar.b()), new V0.i(oVar.e()), new V0.e(oVar.d()), new V0.h(oVar.d()), new V0.g(oVar.d()), new V0.f(oVar.d()), Build.VERSION.SDK_INT >= 28 ? l.a(oVar.c()) : null}));
        Intrinsics.checkNotNullParameter(oVar, "trackers");
    }
}
