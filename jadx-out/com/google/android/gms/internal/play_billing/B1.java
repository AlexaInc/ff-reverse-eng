package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class B1 {
    static com.google.android.gms.internal.play_billing.C1588v1 a(java.lang.Class cls) {
        java.lang.String str;
        java.lang.ClassLoader classLoader = com.google.android.gms.internal.play_billing.B1.class.getClassLoader();
        if (cls.equals(com.google.android.gms.internal.play_billing.C1588v1.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!cls.getPackage().equals(com.google.android.gms.internal.play_billing.B1.class.getPackage())) {
                throw new java.lang.IllegalArgumentException(cls.getName());
            }
            str = java.lang.String.format("%s.BlazeGenerated%sLoader", cls.getPackage().getName(), cls.getSimpleName());
        }
        try {
            try {
                try {
                    try {
                        android.support.v4.media.session.b.a(java.lang.Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                        throw null;
                    } catch (java.lang.InstantiationException e9) {
                        throw new java.lang.IllegalStateException(e9);
                    }
                } catch (java.lang.IllegalAccessException e10) {
                    throw new java.lang.IllegalStateException(e10);
                }
            } catch (java.lang.NoSuchMethodException e11) {
                throw new java.lang.IllegalStateException(e11);
            } catch (java.lang.reflect.InvocationTargetException e12) {
                throw new java.lang.IllegalStateException(e12);
            }
        } catch (java.lang.ClassNotFoundException unused) {
            java.util.Iterator it = java.util.ServiceLoader.load(com.google.android.gms.internal.play_billing.B1.class, classLoader).iterator();
            java.util.ArrayList arrayList = new java.util.ArrayList();
            while (it.hasNext()) {
                try {
                    android.support.v4.media.session.b.a(it.next());
                    throw null;
                } catch (java.util.ServiceConfigurationError e13) {
                    java.util.logging.Logger.getLogger(com.google.android.gms.internal.play_billing.AbstractC1572r1.class.getName()).logp(java.util.logging.Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(cls.getSimpleName()), (java.lang.Throwable) e13);
                }
            }
            if (arrayList.size() == 1) {
                return (com.google.android.gms.internal.play_billing.C1588v1) arrayList.get(0);
            }
            if (arrayList.size() == 0) {
                return null;
            }
            try {
                return (com.google.android.gms.internal.play_billing.C1588v1) cls.getMethod("combine", java.util.Collection.class).invoke(null, arrayList);
            } catch (java.lang.IllegalAccessException e14) {
                throw new java.lang.IllegalStateException(e14);
            } catch (java.lang.NoSuchMethodException e15) {
                throw new java.lang.IllegalStateException(e15);
            } catch (java.lang.reflect.InvocationTargetException e16) {
                throw new java.lang.IllegalStateException(e16);
            }
        }
    }
}
