package f0;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: f0.A, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1472A implements CoroutineContext.Element {

    /* renamed from: c, reason: collision with root package name */
    public static final a f18496c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final String f18497d = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* renamed from: a, reason: collision with root package name */
    private final C1472A f18498a;

    /* renamed from: b, reason: collision with root package name */
    private final j f18499b;

    /* renamed from: f0.A$a */
    public static final class a {

        /* renamed from: f0.A$a$a, reason: collision with other inner class name */
        public static final class C0205a implements CoroutineContext.b {

            /* renamed from: a, reason: collision with root package name */
            public static final C0205a f18500a = new C0205a();

            private C0205a() {
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C1472A(C1472A c1472a, j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "instance");
        this.f18498a = c1472a;
        this.f18499b = jVar;
    }

    public Object G(Object obj, Function2 function2) {
        return CoroutineContext.Element.a.a(this, obj, function2);
    }

    public CoroutineContext.Element b(CoroutineContext.b bVar) {
        return CoroutineContext.Element.a.b(this, bVar);
    }

    public final void d(h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "candidate");
        if (this.f18499b == hVar) {
            throw new IllegalStateException(f18497d.toString());
        }
        C1472A c1472a = this.f18498a;
        if (c1472a != null) {
            c1472a.d(hVar);
        }
    }

    public CoroutineContext.b getKey() {
        return a.C0205a.f18500a;
    }

    public CoroutineContext h(CoroutineContext coroutineContext) {
        return CoroutineContext.Element.a.d(this, coroutineContext);
    }

    public CoroutineContext r(CoroutineContext.b bVar) {
        return CoroutineContext.Element.a.c(this, bVar);
    }
}
