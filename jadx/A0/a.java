package A0;

import O7.H;
import O7.I;
import O7.J;
import O7.X;
import Y4.d;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.n;
import androidx.privacysandbox.ads.adservices.measurement.o;
import androidx.privacysandbox.ads.adservices.measurement.p;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s7.q;
import x7.l;
import z0.AbstractC2522b;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f15a = new b(null);

    /* renamed from: A0.a$a, reason: collision with other inner class name */
    private static final class C0001a extends a {

        /* renamed from: b, reason: collision with root package name */
        private final androidx.privacysandbox.ads.adservices.measurement.b f16b;

        /* renamed from: A0.a$a$a, reason: collision with other inner class name */
        static final class C0002a extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f17a;

            C0002a(androidx.privacysandbox.ads.adservices.measurement.a aVar, v7.c cVar) {
                super(2, cVar);
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return C0001a.this.new C0002a(null, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f17a;
                if (i5 == 0) {
                    q.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0001a.this.f16b;
                    this.f17a = 1;
                    if (bVar.a(null, this) == e5) {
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

        /* renamed from: A0.a$a$b */
        static final class b extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f19a;

            b(v7.c cVar) {
                super(2, cVar);
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return C0001a.this.new b(cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f19a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                    return obj;
                }
                q.b(obj);
                androidx.privacysandbox.ads.adservices.measurement.b bVar = C0001a.this.f16b;
                this.f19a = 1;
                Object b5 = bVar.b(this);
                return b5 == e5 ? e5 : b5;
            }
        }

        /* renamed from: A0.a$a$c */
        static final class c extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f21a;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Uri f23c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ InputEvent f24d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Uri uri, InputEvent inputEvent, v7.c cVar) {
                super(2, cVar);
                this.f23c = uri;
                this.f24d = inputEvent;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return C0001a.this.new c(this.f23c, this.f24d, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f21a;
                if (i5 == 0) {
                    q.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0001a.this.f16b;
                    Uri uri = this.f23c;
                    InputEvent inputEvent = this.f24d;
                    this.f21a = 1;
                    if (bVar.c(uri, inputEvent, this) == e5) {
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

        /* renamed from: A0.a$a$d */
        static final class d extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f25a;

            d(n nVar, v7.c cVar) {
                super(2, cVar);
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return C0001a.this.new d(null, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f25a;
                if (i5 == 0) {
                    q.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0001a.this.f16b;
                    this.f25a = 1;
                    if (bVar.d(null, this) == e5) {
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

        /* renamed from: A0.a$a$e */
        static final class e extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f27a;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Uri f29c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(Uri uri, v7.c cVar) {
                super(2, cVar);
                this.f29c = uri;
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return C0001a.this.new e(this.f29c, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f27a;
                if (i5 == 0) {
                    q.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0001a.this.f16b;
                    Uri uri = this.f29c;
                    this.f27a = 1;
                    if (bVar.e(uri, this) == e5) {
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

        /* renamed from: A0.a$a$f */
        static final class f extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f30a;

            f(o oVar, v7.c cVar) {
                super(2, cVar);
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return C0001a.this.new f(null, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f30a;
                if (i5 == 0) {
                    q.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0001a.this.f16b;
                    this.f30a = 1;
                    if (bVar.f(null, this) == e5) {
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

        /* renamed from: A0.a$a$g */
        static final class g extends l implements Function2 {

            /* renamed from: a, reason: collision with root package name */
            int f32a;

            g(p pVar, v7.c cVar) {
                super(2, cVar);
            }

            public final v7.c create(Object obj, v7.c cVar) {
                return C0001a.this.new g(null, cVar);
            }

            public final Object invoke(H h5, v7.c cVar) {
                return create(h5, cVar).invokeSuspend(Unit.a);
            }

            public final Object invokeSuspend(Object obj) {
                Object e5 = w7.b.e();
                int i5 = this.f32a;
                if (i5 == 0) {
                    q.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0001a.this.f16b;
                    this.f32a = 1;
                    if (bVar.g(null, this) == e5) {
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

        public C0001a(androidx.privacysandbox.ads.adservices.measurement.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "mMeasurementManager");
            this.f16b = bVar;
        }

        @Override // A0.a
        @NotNull
        public Y4.d b() {
            return AbstractC2522b.c(O7.g.b(I.a(X.a()), (CoroutineContext) null, (J) null, new b(null), 3, (Object) null), null, 1, null);
        }

        @Override // A0.a
        @NotNull
        public Y4.d c(@NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "trigger");
            return AbstractC2522b.c(O7.g.b(I.a(X.a()), (CoroutineContext) null, (J) null, new e(uri, null), 3, (Object) null), null, 1, null);
        }

        @NotNull
        public Y4.d e(@NotNull androidx.privacysandbox.ads.adservices.measurement.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "deletionRequest");
            return AbstractC2522b.c(O7.g.b(I.a(X.a()), (CoroutineContext) null, (J) null, new C0002a(aVar, null), 3, (Object) null), null, 1, null);
        }

        @NotNull
        public Y4.d f(@NotNull Uri uri, InputEvent inputEvent) {
            Intrinsics.checkNotNullParameter(uri, "attributionSource");
            return AbstractC2522b.c(O7.g.b(I.a(X.a()), (CoroutineContext) null, (J) null, new c(uri, inputEvent, null), 3, (Object) null), null, 1, null);
        }

        @NotNull
        public Y4.d g(@NotNull n nVar) {
            Intrinsics.checkNotNullParameter(nVar, "request");
            return AbstractC2522b.c(O7.g.b(I.a(X.a()), (CoroutineContext) null, (J) null, new d(nVar, null), 3, (Object) null), null, 1, null);
        }

        @NotNull
        public Y4.d h(@NotNull o oVar) {
            Intrinsics.checkNotNullParameter(oVar, "request");
            return AbstractC2522b.c(O7.g.b(I.a(X.a()), (CoroutineContext) null, (J) null, new f(oVar, null), 3, (Object) null), null, 1, null);
        }

        @NotNull
        public Y4.d i(@NotNull p pVar) {
            Intrinsics.checkNotNullParameter(pVar, "request");
            return AbstractC2522b.c(O7.g.b(I.a(X.a()), (CoroutineContext) null, (J) null, new g(pVar, null), 3, (Object) null), null, 1, null);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            androidx.privacysandbox.ads.adservices.measurement.b a5 = androidx.privacysandbox.ads.adservices.measurement.b.f7637a.a(context);
            if (a5 != null) {
                return new C0001a(a5);
            }
            return null;
        }

        private b() {
        }
    }

    public static final a a(Context context) {
        return f15a.a(context);
    }

    public abstract d b();

    public abstract d c(Uri uri);
}
