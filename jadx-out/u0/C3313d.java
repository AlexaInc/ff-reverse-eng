package u0;

/* renamed from: u0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3313d {

    /* renamed from: a, reason: collision with root package name */
    public static final u0.C3313d f30934a = new u0.C3313d();

    private C3313d() {
    }

    public final androidx.lifecycle.V a(java.lang.Class modelClass) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        try {
            java.lang.Object newInstance = modelClass.getDeclaredConstructor(null).newInstance(null);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(newInstance, "{\n            modelClass…).newInstance()\n        }");
            return (androidx.lifecycle.V) newInstance;
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.RuntimeException("Cannot create an instance of " + modelClass, e9);
        } catch (java.lang.InstantiationException e10) {
            throw new java.lang.RuntimeException("Cannot create an instance of " + modelClass, e10);
        } catch (java.lang.NoSuchMethodException e11) {
            throw new java.lang.RuntimeException("Cannot create an instance of " + modelClass, e11);
        }
    }
}
