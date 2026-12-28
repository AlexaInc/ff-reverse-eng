package S7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface n extends R7.e {

    public static final class a {
        public static /* synthetic */ R7.e a(S7.n nVar, kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar, int i10, java.lang.Object obj) {
            if (obj != null) {
                throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i10 & 1) != 0) {
                coroutineContext = kotlin.coroutines.e.f27367a;
            }
            if ((i10 & 2) != 0) {
                i9 = -3;
            }
            if ((i10 & 4) != 0) {
                aVar = Q7.a.f3600a;
            }
            return nVar.a(coroutineContext, i9, aVar);
        }
    }

    R7.e a(kotlin.coroutines.CoroutineContext coroutineContext, int i9, Q7.a aVar);
}
