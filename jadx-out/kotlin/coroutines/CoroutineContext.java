package kotlin.coroutines;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public interface CoroutineContext {

    @kotlin.Metadata
    public interface Element extends kotlin.coroutines.CoroutineContext {

        public static final class a {
            public static java.lang.Object a(kotlin.coroutines.CoroutineContext.Element element, java.lang.Object obj, kotlin.jvm.functions.Function2 operation) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(operation, "operation");
                return operation.invoke(obj, element);
            }

            public static kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.Element element, kotlin.coroutines.CoroutineContext.b key) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
                if (!kotlin.jvm.internal.Intrinsics.a(element.getKey(), key)) {
                    return null;
                }
                kotlin.jvm.internal.Intrinsics.d(element, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return element;
            }

            public static kotlin.coroutines.CoroutineContext c(kotlin.coroutines.CoroutineContext.Element element, kotlin.coroutines.CoroutineContext.b key) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
                return kotlin.jvm.internal.Intrinsics.a(element.getKey(), key) ? kotlin.coroutines.e.f27367a : element;
            }

            public static kotlin.coroutines.CoroutineContext d(kotlin.coroutines.CoroutineContext.Element element, kotlin.coroutines.CoroutineContext context) {
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
                return kotlin.coroutines.CoroutineContext.a.b(element, context);
            }
        }

        @Override // kotlin.coroutines.CoroutineContext
        kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b bVar);

        kotlin.coroutines.CoroutineContext.b getKey();
    }

    public static final class a {
        public static kotlin.coroutines.CoroutineContext b(kotlin.coroutines.CoroutineContext coroutineContext, kotlin.coroutines.CoroutineContext context) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
            return context == kotlin.coroutines.e.f27367a ? coroutineContext : (kotlin.coroutines.CoroutineContext) context.G(coroutineContext, new kotlin.jvm.functions.Function2() { // from class: v7.e
                @Override // kotlin.jvm.functions.Function2
                public final java.lang.Object invoke(java.lang.Object obj, java.lang.Object obj2) {
                    kotlin.coroutines.CoroutineContext c9;
                    c9 = kotlin.coroutines.CoroutineContext.a.c((kotlin.coroutines.CoroutineContext) obj, (kotlin.coroutines.CoroutineContext.Element) obj2);
                    return c9;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static kotlin.coroutines.CoroutineContext c(kotlin.coroutines.CoroutineContext acc, kotlin.coroutines.CoroutineContext.Element element) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(acc, "acc");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(element, "element");
            kotlin.coroutines.CoroutineContext r9 = acc.r(element.getKey());
            kotlin.coroutines.e eVar = kotlin.coroutines.e.f27367a;
            if (r9 == eVar) {
                return element;
            }
            kotlin.coroutines.d.b bVar = kotlin.coroutines.d.f27365D;
            kotlin.coroutines.d dVar = (kotlin.coroutines.d) r9.b(bVar);
            if (dVar == null) {
                return new kotlin.coroutines.c(r9, element);
            }
            kotlin.coroutines.CoroutineContext r10 = r9.r(bVar);
            return r10 == eVar ? new kotlin.coroutines.c(element, dVar) : new kotlin.coroutines.c(new kotlin.coroutines.c(r10, element), dVar);
        }
    }

    public interface b {
    }

    java.lang.Object G(java.lang.Object obj, kotlin.jvm.functions.Function2 function2);

    kotlin.coroutines.CoroutineContext.Element b(kotlin.coroutines.CoroutineContext.b bVar);

    kotlin.coroutines.CoroutineContext h(kotlin.coroutines.CoroutineContext coroutineContext);

    kotlin.coroutines.CoroutineContext r(kotlin.coroutines.CoroutineContext.b bVar);
}
