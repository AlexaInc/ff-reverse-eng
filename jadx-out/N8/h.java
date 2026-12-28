package N8;

@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
/* loaded from: /home/user/ff_apk/classes3.dex */
public @interface h {
    boolean hasBody() default false;

    java.lang.String method();

    java.lang.String path() default "";
}
