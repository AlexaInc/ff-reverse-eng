package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Collections {

    private static class EnumerationIterator<E> implements java.util.Iterator<E> {
        private java.util.Enumeration<E> enumeration;

        public EnumerationIterator(java.util.Enumeration<E> enumeration) {
            this.enumeration = enumeration;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.enumeration.hasMoreElements();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.enumeration.nextElement();
        }

        @Override // java.util.Iterator
        public void remove() throws java.lang.UnsupportedOperationException {
            throw new java.lang.UnsupportedOperationException("Not supported");
        }
    }

    private Collections() {
    }

    public static java.util.List arrayToList(java.lang.Object obj) {
        return java.util.Arrays.asList(io.jsonwebtoken.lang.Objects.toObjectArray(obj));
    }

    public static boolean contains(java.util.Iterator it, java.lang.Object obj) {
        if (it == null) {
            return false;
        }
        while (it.hasNext()) {
            if (io.jsonwebtoken.lang.Objects.nullSafeEquals(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsAny(java.util.Collection collection, java.util.Collection collection2) {
        if (!isEmpty(collection) && !isEmpty(collection2)) {
            java.util.Iterator it = collection2.iterator();
            while (it.hasNext()) {
                if (collection.contains(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean containsInstance(java.util.Collection collection, java.lang.Object obj) {
        if (collection == null) {
            return false;
        }
        java.util.Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == obj) {
                return true;
            }
        }
        return false;
    }

    public static java.lang.Class<?> findCommonElementType(java.util.Collection collection) {
        if (isEmpty(collection)) {
            return null;
        }
        java.lang.Class<?> cls = null;
        for (java.lang.Object obj : collection) {
            if (obj != null) {
                if (cls == null) {
                    cls = obj.getClass();
                } else if (cls != obj.getClass()) {
                    return null;
                }
            }
        }
        return cls;
    }

    public static java.lang.Object findFirstMatch(java.util.Collection collection, java.util.Collection collection2) {
        if (!isEmpty(collection) && !isEmpty(collection2)) {
            for (java.lang.Object obj : collection2) {
                if (collection.contains(obj)) {
                    return obj;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T findValueOfType(java.util.Collection<?> collection, java.lang.Class<T> cls) {
        if (isEmpty(collection)) {
            return null;
        }
        T t9 = null;
        for (java.lang.Object obj : collection) {
            if (cls == null || cls.isInstance(obj)) {
                if (t9 != null) {
                    return null;
                }
                t9 = obj;
            }
        }
        return t9;
    }

    public static boolean hasUniqueObject(java.util.Collection collection) {
        if (isEmpty(collection)) {
            return false;
        }
        java.lang.Object obj = null;
        boolean z9 = false;
        for (java.lang.Object obj2 : collection) {
            if (!z9) {
                obj = obj2;
                z9 = true;
            } else if (obj != obj2) {
                return false;
            }
        }
        return true;
    }

    public static boolean isEmpty(java.util.Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static void mergeArrayIntoCollection(java.lang.Object obj, java.util.Collection collection) {
        if (collection == null) {
            throw new java.lang.IllegalArgumentException("Collection must not be null");
        }
        for (java.lang.Object obj2 : io.jsonwebtoken.lang.Objects.toObjectArray(obj)) {
            collection.add(obj2);
        }
    }

    public static void mergePropertiesIntoMap(java.util.Properties properties, java.util.Map map) {
        if (map == null) {
            throw new java.lang.IllegalArgumentException("Map must not be null");
        }
        if (properties != null) {
            java.util.Enumeration<?> propertyNames = properties.propertyNames();
            while (propertyNames.hasMoreElements()) {
                java.lang.String str = (java.lang.String) propertyNames.nextElement();
                java.lang.Object property = properties.getProperty(str);
                if (property == null) {
                    property = properties.get(str);
                }
                map.put(str, property);
            }
        }
    }

    public static int size(java.util.Collection collection) {
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    public static <A, E extends A> A[] toArray(java.util.Enumeration<E> enumeration, A[] aArr) {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        while (enumeration.hasMoreElements()) {
            arrayList.add(enumeration.nextElement());
        }
        return (A[]) arrayList.toArray(aArr);
    }

    public static <E> java.util.Iterator<E> toIterator(java.util.Enumeration<E> enumeration) {
        return new io.jsonwebtoken.lang.Collections.EnumerationIterator(enumeration);
    }

    public static boolean isEmpty(java.util.Map map) {
        return map == null || map.isEmpty();
    }

    public static int size(java.util.Map map) {
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    public static boolean contains(java.util.Enumeration enumeration, java.lang.Object obj) {
        if (enumeration == null) {
            return false;
        }
        while (enumeration.hasMoreElements()) {
            if (io.jsonwebtoken.lang.Objects.nullSafeEquals(enumeration.nextElement(), obj)) {
                return true;
            }
        }
        return false;
    }

    public static java.lang.Object findValueOfType(java.util.Collection<?> collection, java.lang.Class<?>[] clsArr) {
        if (!isEmpty(collection) && !io.jsonwebtoken.lang.Objects.isEmpty(clsArr)) {
            for (java.lang.Class<?> cls : clsArr) {
                java.lang.Object findValueOfType = findValueOfType(collection, cls);
                if (findValueOfType != null) {
                    return findValueOfType;
                }
            }
        }
        return null;
    }
}
