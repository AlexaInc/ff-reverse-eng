package P3;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class b extends P3.a.AbstractBinderC0061a {

    /* renamed from: g, reason: collision with root package name */
    private final java.lang.Object f3337g;

    private b(java.lang.Object obj) {
        this.f3337g = obj;
    }

    public static P3.a M1(java.lang.Object obj) {
        return new P3.b(obj);
    }

    public static java.lang.Object k(P3.a aVar) {
        if (aVar instanceof P3.b) {
            return ((P3.b) aVar).f3337g;
        }
        android.os.IBinder asBinder = aVar.asBinder();
        java.lang.reflect.Field[] declaredFields = asBinder.getClass().getDeclaredFields();
        java.lang.reflect.Field field = null;
        int i9 = 0;
        for (java.lang.reflect.Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i9++;
                field = field2;
            }
        }
        if (i9 != 1) {
            int length = declaredFields.length;
            java.lang.StringBuilder sb = new java.lang.StringBuilder(java.lang.String.valueOf(length).length() + 53);
            sb.append("Unexpected number of IObjectWrapper declared fields: ");
            sb.append(length);
            throw new java.lang.IllegalArgumentException(sb.toString());
        }
        z3.AbstractC3519k.l(field);
        if (field.isAccessible()) {
            throw new java.lang.IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(asBinder);
        } catch (java.lang.IllegalAccessException e9) {
            throw new java.lang.IllegalArgumentException("Could not access the field in remoteBinder.", e9);
        } catch (java.lang.NullPointerException e10) {
            throw new java.lang.IllegalArgumentException("Binder object is null.", e10);
        }
    }
}
