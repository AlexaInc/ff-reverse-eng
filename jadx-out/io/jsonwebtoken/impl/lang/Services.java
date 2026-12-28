package io.jsonwebtoken.impl.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Services {
    private static final java.util.List<io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor> CLASS_LOADER_ACCESSORS = io.jsonwebtoken.lang.Collections.arrayToList(new io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor[]{new io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor() { // from class: io.jsonwebtoken.impl.lang.Services.1
        @Override // io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor
        public java.lang.ClassLoader getClassLoader() {
            return java.lang.Thread.currentThread().getContextClassLoader();
        }
    }, new io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor() { // from class: io.jsonwebtoken.impl.lang.Services.2
        @Override // io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor
        public java.lang.ClassLoader getClassLoader() {
            return io.jsonwebtoken.impl.lang.Services.class.getClassLoader();
        }
    }, new io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor() { // from class: io.jsonwebtoken.impl.lang.Services.3
        @Override // io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor
        public java.lang.ClassLoader getClassLoader() {
            return java.lang.ClassLoader.getSystemClassLoader();
        }
    }});

    private interface ClassLoaderAccessor {
        java.lang.ClassLoader getClassLoader();
    }

    private Services() {
    }

    public static <T> java.util.List<T> loadAll(java.lang.Class<T> cls) {
        io.jsonwebtoken.lang.Assert.notNull(cls, "Parameter 'spi' must not be null.");
        java.util.Iterator<io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor> it = CLASS_LOADER_ACCESSORS.iterator();
        while (it.hasNext()) {
            java.util.List loadAll = loadAll(cls, it.next().getClassLoader());
            if (!loadAll.isEmpty()) {
                return j$.util.DesugarCollections.unmodifiableList(loadAll);
            }
        }
        throw new io.jsonwebtoken.impl.lang.UnavailableImplementationException(cls);
    }

    public static <T> T loadFirst(java.lang.Class<T> cls) {
        io.jsonwebtoken.lang.Assert.notNull(cls, "Parameter 'spi' must not be null.");
        java.util.Iterator<io.jsonwebtoken.impl.lang.Services.ClassLoaderAccessor> it = CLASS_LOADER_ACCESSORS.iterator();
        while (it.hasNext()) {
            T t9 = (T) loadFirst(cls, it.next().getClassLoader());
            if (t9 != null) {
                return t9;
            }
        }
        throw new io.jsonwebtoken.impl.lang.UnavailableImplementationException(cls);
    }

    private static <T> T loadFirst(java.lang.Class<T> cls, java.lang.ClassLoader classLoader) {
        java.util.ServiceLoader load = java.util.ServiceLoader.load(cls, classLoader);
        if (load.iterator().hasNext()) {
            return (T) load.iterator().next();
        }
        return null;
    }

    private static <T> java.util.List<T> loadAll(java.lang.Class<T> cls, java.lang.ClassLoader classLoader) {
        java.util.ServiceLoader load = java.util.ServiceLoader.load(cls, classLoader);
        java.util.ArrayList arrayList = new java.util.ArrayList();
        java.util.Iterator it = load.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
