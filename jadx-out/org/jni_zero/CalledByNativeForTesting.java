package org.jni_zero;

@java.lang.annotation.Target({java.lang.annotation.ElementType.CONSTRUCTOR, java.lang.annotation.ElementType.METHOD})
@org.jni_zero.UsedReflectively
@java.lang.annotation.Retention(java.lang.annotation.RetentionPolicy.CLASS)
/* loaded from: /home/user/ff_apk/classes3.dex */
public @interface CalledByNativeForTesting {
    java.lang.String value() default "";
}
