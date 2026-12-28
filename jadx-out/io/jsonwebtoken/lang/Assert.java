package io.jsonwebtoken.lang;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Assert {
    private Assert() {
    }

    public static void doesNotContain(java.lang.String str, java.lang.String str2, java.lang.String str3) {
        if (io.jsonwebtoken.lang.Strings.hasLength(str) && io.jsonwebtoken.lang.Strings.hasLength(str2) && str.indexOf(str2) != -1) {
            throw new java.lang.IllegalArgumentException(str3);
        }
    }

    public static void hasLength(java.lang.String str, java.lang.String str2) {
        if (!io.jsonwebtoken.lang.Strings.hasLength(str)) {
            throw new java.lang.IllegalArgumentException(str2);
        }
    }

    public static void hasText(java.lang.String str, java.lang.String str2) {
        if (!io.jsonwebtoken.lang.Strings.hasText(str)) {
            throw new java.lang.IllegalArgumentException(str2);
        }
    }

    public static void isAssignable(java.lang.Class cls, java.lang.Class cls2) {
        isAssignable(cls, cls2, "");
    }

    public static void isInstanceOf(java.lang.Class cls, java.lang.Object obj) {
        isInstanceOf(cls, obj, "");
    }

    public static void isNull(java.lang.Object obj, java.lang.String str) {
        if (obj != null) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static void isTrue(boolean z9, java.lang.String str) {
        if (!z9) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static void noNullElements(java.lang.Object[] objArr, java.lang.String str) {
        if (objArr != null) {
            for (java.lang.Object obj : objArr) {
                if (obj == null) {
                    throw new java.lang.IllegalArgumentException(str);
                }
            }
        }
    }

    public static void notEmpty(java.lang.Object[] objArr, java.lang.String str) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(objArr)) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static void notNull(java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static void state(boolean z9, java.lang.String str) {
        if (!z9) {
            throw new java.lang.IllegalStateException(str);
        }
    }

    public static void isAssignable(java.lang.Class cls, java.lang.Class cls2, java.lang.String str) {
        notNull(cls, "Type to check against must not be null");
        if (cls2 == null || !cls.isAssignableFrom(cls2)) {
            throw new java.lang.IllegalArgumentException(str + cls2 + " is not assignable to " + cls);
        }
    }

    public static void isInstanceOf(java.lang.Class cls, java.lang.Object obj, java.lang.String str) {
        notNull(cls, "Type to check against must not be null");
        if (cls.isInstance(obj)) {
            return;
        }
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        sb.append(str);
        sb.append("Object of class [");
        sb.append(obj != null ? obj.getClass().getName() : "null");
        sb.append("] must be an instance of ");
        sb.append(cls);
        throw new java.lang.IllegalArgumentException(sb.toString());
    }

    public static void isNull(java.lang.Object obj) {
        isNull(obj, "[Assertion failed] - the object argument must be null");
    }

    public static void isTrue(boolean z9) {
        isTrue(z9, "[Assertion failed] - this expression must be true");
    }

    public static void notNull(java.lang.Object obj) {
        notNull(obj, "[Assertion failed] - this argument is required; it must not be null");
    }

    public static void state(boolean z9) {
        state(z9, "[Assertion failed] - this state invariant must be true");
    }

    public static void doesNotContain(java.lang.String str, java.lang.String str2) {
        doesNotContain(str, str2, "[Assertion failed] - this String argument must not contain the substring [" + str2 + "]");
    }

    public static void hasLength(java.lang.String str) {
        hasLength(str, "[Assertion failed] - this String argument must have length; it must not be null or empty");
    }

    public static void hasText(java.lang.String str) {
        hasText(str, "[Assertion failed] - this String argument must have text; it must not be null, empty, or blank");
    }

    public static void notEmpty(java.lang.Object[] objArr) {
        notEmpty(objArr, "[Assertion failed] - this array must not be empty: it must contain at least 1 element");
    }

    public static void noNullElements(java.lang.Object[] objArr) {
        noNullElements(objArr, "[Assertion failed] - this array must not contain any null elements");
    }

    public static void notEmpty(byte[] bArr, java.lang.String str) {
        if (io.jsonwebtoken.lang.Objects.isEmpty(bArr)) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static void notEmpty(java.util.Collection collection, java.lang.String str) {
        if (io.jsonwebtoken.lang.Collections.isEmpty(collection)) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static void notEmpty(java.util.Collection collection) {
        notEmpty(collection, "[Assertion failed] - this collection must not be empty: it must contain at least 1 element");
    }

    public static void notEmpty(java.util.Map map, java.lang.String str) {
        if (io.jsonwebtoken.lang.Collections.isEmpty(map)) {
            throw new java.lang.IllegalArgumentException(str);
        }
    }

    public static void notEmpty(java.util.Map map) {
        notEmpty(map, "[Assertion failed] - this map must not be empty; it must contain at least one entry");
    }
}
