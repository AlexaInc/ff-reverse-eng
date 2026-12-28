package Y4;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b extends Y4.c {

    private static final class a implements java.lang.Runnable {

        /* renamed from: a, reason: collision with root package name */
        final java.util.concurrent.Future f5839a;

        /* renamed from: b, reason: collision with root package name */
        final Y4.a f5840b;

        a(java.util.concurrent.Future future, Y4.a aVar) {
            this.f5839a = future;
            this.f5840b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5840b.onSuccess(Y4.b.b(this.f5839a));
            } catch (java.lang.Error e9) {
                e = e9;
                this.f5840b.onFailure(e);
            } catch (java.lang.RuntimeException e10) {
                e = e10;
                this.f5840b.onFailure(e);
            } catch (java.util.concurrent.ExecutionException e11) {
                this.f5840b.onFailure(e11.getCause());
            }
        }

        public java.lang.String toString() {
            return X4.d.a(this).c(this.f5840b).toString();
        }
    }

    public static void a(Y4.d dVar, Y4.a aVar, java.util.concurrent.Executor executor) {
        X4.h.h(aVar);
        dVar.a(new Y4.b.a(dVar, aVar), executor);
    }

    public static java.lang.Object b(java.util.concurrent.Future future) {
        X4.h.o(future.isDone(), "Future was expected to be done: %s", future);
        return Y4.e.a(future);
    }
}
