package com.garena.android.vodka.model;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public @interface ConfigKey {
    String value();
}
