package io.jsonwebtoken.impl;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class JwtMap implements java.util.Map<java.lang.String, java.lang.Object> {
    private final java.util.Map<java.lang.String, java.lang.Object> map;

    public JwtMap() {
        this.map = new java.util.LinkedHashMap();
    }

    private static java.util.Date parseIso8601Date(java.lang.String str, java.lang.String str2) throws java.lang.IllegalArgumentException {
        try {
            return io.jsonwebtoken.lang.DateFormats.parseIso8601Date(str);
        } catch (java.text.ParseException e9) {
            throw new java.lang.IllegalArgumentException("'" + str2 + "' value does not appear to be ISO-8601-formatted: " + str, e9);
        }
    }

    protected static java.util.Date toDate(java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.util.Date) {
            return (java.util.Date) obj;
        }
        if (obj instanceof java.util.Calendar) {
            return ((java.util.Calendar) obj).getTime();
        }
        if (obj instanceof java.lang.Number) {
            return new java.util.Date(((java.lang.Number) obj).longValue());
        }
        if (obj instanceof java.lang.String) {
            return parseIso8601Date((java.lang.String) obj, str);
        }
        throw new java.lang.IllegalStateException("Cannot create Date from '" + str + "' value '" + obj + "'.");
    }

    protected static java.util.Date toSpecDate(java.lang.Object obj, java.lang.String str) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.lang.Number) {
            obj = java.lang.Long.valueOf(((java.lang.Number) obj).longValue() * 1000);
        } else if (obj instanceof java.lang.String) {
            try {
                obj = java.lang.Long.valueOf(java.lang.Long.parseLong((java.lang.String) obj) * 1000);
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        return toDate(obj, str);
    }

    @Override // java.util.Map
    public void clear() {
        this.map.clear();
    }

    @Override // java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(java.lang.Object obj) {
        return this.map.containsValue(obj);
    }

    @Override // java.util.Map
    public java.util.Set<java.util.Map.Entry<java.lang.String, java.lang.Object>> entrySet() {
        return this.map.entrySet();
    }

    @Override // java.util.Map
    public boolean equals(java.lang.Object obj) {
        return this.map.equals(obj);
    }

    @Override // java.util.Map
    public java.lang.Object get(java.lang.Object obj) {
        return this.map.get(obj);
    }

    protected java.lang.String getString(java.lang.String str) {
        java.lang.Object obj = get(str);
        if (obj != null) {
            return java.lang.String.valueOf(obj);
        }
        return null;
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.map.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.map.isEmpty();
    }

    @Override // java.util.Map
    public java.util.Set<java.lang.String> keySet() {
        return this.map.keySet();
    }

    @Override // java.util.Map
    public void putAll(java.util.Map<? extends java.lang.String, ? extends java.lang.Object> map) {
        if (map == null) {
            return;
        }
        for (java.lang.String str : map.keySet()) {
            put(str, map.get(str));
        }
    }

    @Override // java.util.Map
    public java.lang.Object remove(java.lang.Object obj) {
        return this.map.remove(obj);
    }

    @java.lang.Deprecated
    protected void setDate(java.lang.String str, java.util.Date date) {
        if (date == null) {
            this.map.remove(str);
        } else {
            this.map.put(str, java.lang.Long.valueOf(date.getTime() / 1000));
        }
    }

    protected java.lang.Object setDateAsSeconds(java.lang.String str, java.util.Date date) {
        if (date == null) {
            return this.map.remove(str);
        }
        return this.map.put(str, java.lang.Long.valueOf(date.getTime() / 1000));
    }

    protected void setValue(java.lang.String str, java.lang.Object obj) {
        if (obj == null) {
            this.map.remove(str);
        } else {
            this.map.put(str, obj);
        }
    }

    @Override // java.util.Map
    public int size() {
        return this.map.size();
    }

    public java.lang.String toString() {
        return this.map.toString();
    }

    @Override // java.util.Map
    public java.util.Collection<java.lang.Object> values() {
        return this.map.values();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public java.lang.Object put(java.lang.String str, java.lang.Object obj) {
        return obj == null ? this.map.remove(str) : this.map.put(str, obj);
    }

    public JwtMap(java.util.Map<java.lang.String, ?> map) {
        this();
        io.jsonwebtoken.lang.Assert.notNull(map, "Map argument cannot be null.");
        putAll(map);
    }
}
