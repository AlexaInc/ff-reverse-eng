package J5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public @interface d {

    public enum a {
        DEFAULT,
        SIGNED,
        FIXED
    }

    J5.d.a intEncoding() default J5.d.a.DEFAULT;

    int tag();
}
