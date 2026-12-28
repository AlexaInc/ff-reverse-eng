package Z2;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class d {
    public static Z2.d f(java.lang.Object obj) {
        return new Z2.a(null, obj, Z2.f.DEFAULT, null, null);
    }

    public static Z2.d g(java.lang.Object obj, Z2.g gVar) {
        return new Z2.a(null, obj, Z2.f.DEFAULT, gVar, null);
    }

    public static Z2.d h(java.lang.Object obj) {
        return new Z2.a(null, obj, Z2.f.VERY_LOW, null, null);
    }

    public static Z2.d i(java.lang.Object obj) {
        return new Z2.a(null, obj, Z2.f.HIGHEST, null, null);
    }

    public abstract java.lang.Integer a();

    public abstract Z2.e b();

    public abstract java.lang.Object c();

    public abstract Z2.f d();

    public abstract Z2.g e();
}
