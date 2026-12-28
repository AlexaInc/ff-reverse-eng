package b1;

import P0.AbstractC0299u;
import R7.e;
import R7.f;
import Y0.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import s7.q;
import x7.d;
import x7.l;

/* renamed from: b1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC0551a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f8915a;

    /* renamed from: b1.a$a, reason: collision with other inner class name */
    public static final class C0140a implements e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f8916a;

        /* renamed from: b1.a$a$a, reason: collision with other inner class name */
        public static final class C0141a implements f {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ f f8917a;

            /* renamed from: b1.a$a$a$a, reason: collision with other inner class name */
            public static final class C0142a extends d {

                /* renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f8918a;

                /* renamed from: b, reason: collision with root package name */
                int f8919b;

                public C0142a(v7.c cVar) {
                    super(cVar);
                }

                public final Object invokeSuspend(Object obj) {
                    this.f8918a = obj;
                    this.f8919b |= Integer.MIN_VALUE;
                    return C0141a.this.e(null, this);
                }
            }

            public C0141a(f fVar) {
                this.f8917a = fVar;
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object e(java.lang.Object r5, v7.c r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof b1.AbstractC0551a.C0140a.C0141a.C0142a
                    if (r0 == 0) goto L13
                    r0 = r6
                    b1.a$a$a$a r0 = (b1.AbstractC0551a.C0140a.C0141a.C0142a) r0
                    int r1 = r0.f8919b
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f8919b = r1
                    goto L18
                L13:
                    b1.a$a$a$a r0 = new b1.a$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f8918a
                    java.lang.Object r1 = w7.b.e()
                    int r2 = r0.f8919b
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    s7.q.b(r6)
                    goto L43
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    s7.q.b(r6)
                    R7.f r6 = r4.f8917a
                    boolean r2 = r5 instanceof U0.b.C0053b
                    if (r2 == 0) goto L43
                    r0.f8919b = r3
                    java.lang.Object r5 = r6.e(r5, r0)
                    if (r5 != r1) goto L43
                    return r1
                L43:
                    kotlin.Unit r5 = kotlin.Unit.a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: b1.AbstractC0551a.C0140a.C0141a.e(java.lang.Object, v7.c):java.lang.Object");
            }
        }

        public C0140a(e eVar) {
            this.f8916a = eVar;
        }

        public Object b(f fVar, v7.c cVar) {
            Object b5 = this.f8916a.b(new C0141a(fVar), cVar);
            return b5 == w7.b.e() ? b5 : Unit.a;
        }
    }

    /* renamed from: b1.a$b */
    static final class b extends d {

        /* renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f8921a;

        /* renamed from: b, reason: collision with root package name */
        int f8922b;

        b(v7.c cVar) {
            super(cVar);
        }

        public final Object invokeSuspend(Object obj) {
            this.f8921a = obj;
            this.f8922b |= Integer.MIN_VALUE;
            return AbstractC0551a.c(null, null, this);
        }
    }

    /* renamed from: b1.a$c */
    static final class c extends l implements Function2 {

        /* renamed from: a, reason: collision with root package name */
        int f8923a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ w f8924b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(w wVar, v7.c cVar) {
            super(2, cVar);
            this.f8924b = wVar;
        }

        public final v7.c create(Object obj, v7.c cVar) {
            return new c(this.f8924b, cVar);
        }

        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(U0.b bVar, v7.c cVar) {
            return create(bVar, cVar).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            w7.b.e();
            if (this.f8923a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            String str = AbstractC0551a.f8915a;
            w wVar = this.f8924b;
            AbstractC0299u.e().a(str, "Constraints changed for " + wVar);
            return Unit.a;
        }
    }

    static {
        String i5 = AbstractC0299u.i("ConstraintTrkngWrkr");
        Intrinsics.checkNotNullExpressionValue(i5, "tagWithPrefix(\"ConstraintTrkngWrkr\")");
        f8915a = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(U0.k r4, Y0.w r5, v7.c r6) {
        /*
            boolean r0 = r6 instanceof b1.AbstractC0551a.b
            if (r0 == 0) goto L13
            r0 = r6
            b1.a$b r0 = (b1.AbstractC0551a.b) r0
            int r1 = r0.f8922b
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f8922b = r1
            goto L18
        L13:
            b1.a$b r0 = new b1.a$b
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f8921a
            java.lang.Object r1 = w7.b.e()
            int r2 = r0.f8922b
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            s7.q.b(r6)
            goto L50
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            s7.q.b(r6)
            R7.e r4 = r4.b(r5)
            b1.a$c r6 = new b1.a$c
            r2 = 0
            r6.<init>(r5, r2)
            R7.e r4 = R7.g.q(r4, r6)
            b1.a$a r5 = new b1.a$a
            r5.<init>(r4)
            r0.f8922b = r3
            java.lang.Object r6 = R7.g.m(r5, r0)
            if (r6 != r1) goto L50
            return r1
        L50:
            U0.b$b r6 = (U0.b.C0053b) r6
            int r4 = r6.a()
            java.lang.Integer r4 = x7.b.b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.AbstractC0551a.c(U0.k, Y0.w, v7.c):java.lang.Object");
    }
}
