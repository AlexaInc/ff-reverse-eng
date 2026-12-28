package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public class ConcurrentHashMap<K, V> extends java.util.AbstractMap<K, V> implements java.util.concurrent.ConcurrentMap<K, V>, java.io.Serializable, j$.util.concurrent.u {

    /* renamed from: g, reason: collision with root package name */
    public static final int f25333g = java.lang.Runtime.getRuntime().availableProcessors();

    /* renamed from: h, reason: collision with root package name */
    public static final j$.sun.misc.a f25334h;

    /* renamed from: i, reason: collision with root package name */
    public static final long f25335i;

    /* renamed from: j, reason: collision with root package name */
    public static final long f25336j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f25337k;

    /* renamed from: l, reason: collision with root package name */
    public static final long f25338l;

    /* renamed from: m, reason: collision with root package name */
    public static final long f25339m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f25340n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f25341o;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private static final long serialVersionUID = 7249069246763182397L;

    /* renamed from: a, reason: collision with root package name */
    public volatile transient j$.util.concurrent.l[] f25342a;

    /* renamed from: b, reason: collision with root package name */
    public volatile transient j$.util.concurrent.l[] f25343b;
    private volatile transient long baseCount;

    /* renamed from: c, reason: collision with root package name */
    public volatile transient j$.util.concurrent.c[] f25344c;
    private volatile transient int cellsBusy;

    /* renamed from: d, reason: collision with root package name */
    public transient j$.util.concurrent.i f25345d;

    /* renamed from: e, reason: collision with root package name */
    public transient j$.util.concurrent.s f25346e;

    /* renamed from: f, reason: collision with root package name */
    public transient j$.util.concurrent.e f25347f;
    private volatile transient int sizeCtl;
    private volatile transient int transferIndex;

    public static final int i(int i9) {
        return (i9 ^ (i9 >>> 16)) & com.google.protobuf.Reader.READ_DONE;
    }

    static {
        java.io.ObjectStreamField objectStreamField = new java.io.ObjectStreamField("segments", j$.util.concurrent.n[].class);
        java.lang.Class cls = java.lang.Integer.TYPE;
        serialPersistentFields = new java.io.ObjectStreamField[]{objectStreamField, new java.io.ObjectStreamField("segmentMask", cls), new java.io.ObjectStreamField("segmentShift", cls)};
        j$.sun.misc.a aVar = j$.sun.misc.a.f24965b;
        f25334h = aVar;
        f25335i = aVar.h(j$.util.concurrent.ConcurrentHashMap.class, "sizeCtl");
        f25336j = aVar.h(j$.util.concurrent.ConcurrentHashMap.class, "transferIndex");
        f25337k = aVar.h(j$.util.concurrent.ConcurrentHashMap.class, "baseCount");
        f25338l = aVar.h(j$.util.concurrent.ConcurrentHashMap.class, "cellsBusy");
        f25339m = aVar.h(j$.util.concurrent.c.class, "value");
        f25340n = aVar.a();
        int b9 = aVar.b();
        if (((b9 - 1) & b9) != 0) {
            throw new java.lang.ExceptionInInitializerError("array index scale not a power of two");
        }
        f25341o = 31 - java.lang.Integer.numberOfLeadingZeros(b9);
    }

    public static final int l(int i9) {
        int numberOfLeadingZeros = (-1) >>> java.lang.Integer.numberOfLeadingZeros(i9 - 1);
        if (numberOfLeadingZeros < 0) {
            return 1;
        }
        if (numberOfLeadingZeros >= 1073741824) {
            return 1073741824;
        }
        return numberOfLeadingZeros + 1;
    }

    public static java.lang.Class c(java.lang.Object obj) {
        java.lang.reflect.Type[] actualTypeArguments;
        if (!(obj instanceof java.lang.Comparable)) {
            return null;
        }
        java.lang.Class<?> cls = obj.getClass();
        if (cls != java.lang.String.class) {
            java.lang.reflect.Type[] genericInterfaces = cls.getGenericInterfaces();
            if (genericInterfaces == null) {
                return null;
            }
            for (java.lang.reflect.Type type : genericInterfaces) {
                if (type instanceof java.lang.reflect.ParameterizedType) {
                    java.lang.reflect.ParameterizedType parameterizedType = (java.lang.reflect.ParameterizedType) type;
                    if (parameterizedType.getRawType() == java.lang.Comparable.class && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null && actualTypeArguments.length == 1 && actualTypeArguments[0] == cls) {
                    }
                }
            }
            return null;
        }
        return cls;
    }

    public static final j$.util.concurrent.l k(j$.util.concurrent.l[] lVarArr, int i9) {
        return (j$.util.concurrent.l) f25334h.f(lVarArr, (i9 << f25341o) + f25340n);
    }

    public static final boolean b(j$.util.concurrent.l[] lVarArr, int i9, j$.util.concurrent.l lVar) {
        return j$.com.android.tools.r8.a.S(f25334h.f24966a, lVarArr, (i9 << f25341o) + f25340n, lVar);
    }

    public static final void h(j$.util.concurrent.l[] lVarArr, int i9, j$.util.concurrent.l lVar) {
        f25334h.j(lVarArr, (i9 << f25341o) + f25340n, lVar);
    }

    public ConcurrentHashMap() {
    }

    public ConcurrentHashMap(int i9) {
        this(i9, 0.75f, 1);
    }

    public ConcurrentHashMap(java.util.Map<? extends K, ? extends V> map) {
        this.sizeCtl = 16;
        putAll(map);
    }

    public ConcurrentHashMap(int i9, float f9, int i10) {
        if (f9 <= 0.0f || i9 < 0 || i10 <= 0) {
            throw new java.lang.IllegalArgumentException();
        }
        long j9 = (long) (((i9 < i10 ? i10 : i9) / f9) + 1.0d);
        this.sizeCtl = j9 >= 1073741824 ? 1073741824 : l((int) j9);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j9 = j();
        if (j9 < 0) {
            return 0;
        }
        return j9 > 2147483647L ? com.google.protobuf.Reader.READ_DONE : (int) j9;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return j() <= 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        return (V) r1.f25369c;
     */
    @Override // java.util.AbstractMap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public V get(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r4.hashCode()
            int r0 = i(r0)
            j$.util.concurrent.l[] r1 = r3.f25342a
            if (r1 == 0) goto L4d
            int r2 = r1.length
            if (r2 <= 0) goto L4d
            int r2 = r2 + (-1)
            r2 = r2 & r0
            j$.util.concurrent.l r1 = k(r1, r2)
            if (r1 == 0) goto L4d
            int r2 = r1.f25367a
            if (r2 != r0) goto L2b
            java.lang.Object r2 = r1.f25368b
            if (r2 == r4) goto L28
            if (r2 == 0) goto L36
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L36
        L28:
            java.lang.Object r4 = r1.f25369c
            return r4
        L2b:
            if (r2 >= 0) goto L36
            j$.util.concurrent.l r4 = r1.a(r0, r4)
            if (r4 == 0) goto L4d
            java.lang.Object r4 = r4.f25369c
            return r4
        L36:
            j$.util.concurrent.l r1 = r1.f25370d
            if (r1 == 0) goto L4d
            int r2 = r1.f25367a
            if (r2 != r0) goto L36
            java.lang.Object r2 = r1.f25368b
            if (r2 == r4) goto L4a
            if (r2 == 0) goto L36
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L36
        L4a:
            java.lang.Object r4 = r1.f25369c
            return r4
        L4d:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(java.lang.Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(java.lang.Object obj) {
        obj.getClass();
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        if (lVarArr != null) {
            j$.util.concurrent.p pVar = new j$.util.concurrent.p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                j$.util.concurrent.l a9 = pVar.a();
                if (a9 == null) {
                    break;
                }
                java.lang.Object obj2 = a9.f25369c;
                if (obj2 == obj) {
                    return true;
                }
                if (obj2 != null && obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k9, V v9) {
        return (V) f(k9, v9, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b4, code lost:
    
        a(1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b9, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x00a5, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.Object r9, java.lang.Object r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 195
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.f(java.lang.Object, java.lang.Object, boolean):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(java.util.Map<? extends K, ? extends V> map) {
        o(map.size());
        for (java.util.Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            f(entry.getKey(), entry.getValue(), false);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(java.lang.Object obj) {
        return (V) g(obj, null, null);
    }

    public final java.lang.Object g(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        int length;
        int i9;
        j$.util.concurrent.l k9;
        boolean z9;
        java.lang.Object obj4;
        j$.util.concurrent.r b9;
        java.lang.Object obj5;
        int i10 = i(obj.hashCode());
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        while (true) {
            if (lVarArr == null || (length = lVarArr.length) == 0 || (k9 = k(lVarArr, (i9 = (length - 1) & i10))) == null) {
                break;
            }
            int i11 = k9.f25367a;
            if (i11 == -1) {
                lVarArr = d(lVarArr, k9);
            } else {
                synchronized (k9) {
                    try {
                        if (k(lVarArr, i9) == k9) {
                            z9 = true;
                            if (i11 >= 0) {
                                j$.util.concurrent.l lVar = null;
                                j$.util.concurrent.l lVar2 = k9;
                                while (true) {
                                    if (lVar2.f25367a == i10 && ((obj5 = lVar2.f25368b) == obj || (obj5 != null && obj.equals(obj5)))) {
                                        break;
                                    }
                                    j$.util.concurrent.l lVar3 = lVar2.f25370d;
                                    if (lVar3 == null) {
                                        break;
                                    }
                                    lVar = lVar2;
                                    lVar2 = lVar3;
                                }
                                obj4 = lVar2.f25369c;
                                if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                    if (obj2 != null) {
                                        lVar2.f25369c = obj2;
                                    } else if (lVar != null) {
                                        lVar.f25370d = lVar2.f25370d;
                                    } else {
                                        h(lVarArr, i9, lVar2.f25370d);
                                    }
                                }
                                obj4 = null;
                            } else if (k9 instanceof j$.util.concurrent.q) {
                                j$.util.concurrent.q qVar = (j$.util.concurrent.q) k9;
                                j$.util.concurrent.r rVar = qVar.f25385e;
                                if (rVar != null && (b9 = rVar.b(i10, obj, null)) != null) {
                                    obj4 = b9.f25369c;
                                    if (obj3 == null || obj3 == obj4 || (obj4 != null && obj3.equals(obj4))) {
                                        if (obj2 != null) {
                                            b9.f25369c = obj2;
                                        } else if (qVar.f(b9)) {
                                            h(lVarArr, i9, p(qVar.f25386f));
                                        }
                                    }
                                }
                                obj4 = null;
                            } else if (k9 instanceof j$.util.concurrent.m) {
                                throw new java.lang.IllegalStateException("Recursive update");
                            }
                        }
                        z9 = false;
                        obj4 = null;
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                if (z9) {
                    if (obj4 != null) {
                        if (obj2 == null) {
                            a(-1L, -1);
                        }
                        return obj4;
                    }
                }
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        j$.util.concurrent.l k9;
        j$.util.concurrent.l lVar;
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        long j9 = 0;
        loop0: while (true) {
            int i9 = 0;
            while (lVarArr != null && i9 < lVarArr.length) {
                k9 = k(lVarArr, i9);
                if (k9 == null) {
                    i9++;
                } else {
                    int i10 = k9.f25367a;
                    if (i10 == -1) {
                        break;
                    }
                    synchronized (k9) {
                        try {
                            if (k(lVarArr, i9) == k9) {
                                if (i10 >= 0) {
                                    lVar = k9;
                                } else {
                                    lVar = k9 instanceof j$.util.concurrent.q ? ((j$.util.concurrent.q) k9).f25386f : null;
                                }
                                while (lVar != null) {
                                    j9--;
                                    lVar = lVar.f25370d;
                                }
                                h(lVarArr, i9, null);
                                i9++;
                            }
                        } finally {
                        }
                    }
                }
            }
            lVarArr = d(lVarArr, k9);
        }
        if (j9 != 0) {
            a(j9, -1);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public java.util.Set<K> keySet() {
        j$.util.concurrent.i iVar = this.f25345d;
        if (iVar != null) {
            return iVar;
        }
        j$.util.concurrent.i iVar2 = new j$.util.concurrent.i(this);
        this.f25345d = iVar2;
        return iVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Collection values() {
        j$.util.concurrent.s sVar = this.f25346e;
        if (sVar != null) {
            return sVar;
        }
        j$.util.concurrent.s sVar2 = new j$.util.concurrent.s(this);
        this.f25346e = sVar2;
        return sVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final java.util.Set entrySet() {
        j$.util.concurrent.e eVar = this.f25347f;
        if (eVar != null) {
            return eVar;
        }
        j$.util.concurrent.e eVar2 = new j$.util.concurrent.e(this);
        this.f25347f = eVar2;
        return eVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        int i9 = 0;
        if (lVarArr != null) {
            j$.util.concurrent.p pVar = new j$.util.concurrent.p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                j$.util.concurrent.l a9 = pVar.a();
                if (a9 == null) {
                    break;
                }
                i9 += a9.f25369c.hashCode() ^ a9.f25368b.hashCode();
            }
        }
        return i9;
    }

    @Override // java.util.AbstractMap
    public final java.lang.String toString() {
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        j$.util.concurrent.p pVar = new j$.util.concurrent.p(lVarArr, length, 0, length);
        java.lang.StringBuilder sb = new java.lang.StringBuilder("{");
        j$.util.concurrent.l a9 = pVar.a();
        if (a9 != null) {
            while (true) {
                java.lang.Object obj = a9.f25368b;
                java.lang.Object obj2 = a9.f25369c;
                if (obj == this) {
                    obj = "(this Map)";
                }
                sb.append(obj);
                sb.append('=');
                if (obj2 == this) {
                    obj2 = "(this Map)";
                }
                sb.append(obj2);
                a9 = pVar.a();
                if (a9 == null) {
                    break;
                }
                sb.append(", ");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(java.lang.Object obj) {
        V value;
        V v9;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof java.util.Map)) {
            return false;
        }
        java.util.Map map = (java.util.Map) obj;
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        int length = lVarArr == null ? 0 : lVarArr.length;
        j$.util.concurrent.p pVar = new j$.util.concurrent.p(lVarArr, length, 0, length);
        while (true) {
            j$.util.concurrent.l a9 = pVar.a();
            if (a9 != null) {
                java.lang.Object obj2 = a9.f25369c;
                java.lang.Object obj3 = map.get(a9.f25368b);
                if (obj3 == null || (obj3 != obj2 && !obj3.equals(obj2))) {
                    break;
                }
            } else {
                for (java.util.Map.Entry<K, V> entry : map.entrySet()) {
                    K key = entry.getKey();
                    if (key == null || (value = entry.getValue()) == null || (v9 = get(key)) == null || (value != v9 && !value.equals(v9))) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    private void writeObject(java.io.ObjectOutputStream objectOutputStream) {
        int i9 = 1;
        int i10 = 0;
        while (i9 < 16) {
            i10++;
            i9 <<= 1;
        }
        int i11 = 32 - i10;
        int i12 = i9 - 1;
        j$.util.concurrent.n[] nVarArr = new j$.util.concurrent.n[16];
        for (int i13 = 0; i13 < 16; i13++) {
            nVarArr[i13] = new j$.util.concurrent.n();
        }
        java.io.ObjectOutputStream.PutField putFields = objectOutputStream.putFields();
        putFields.put("segments", nVarArr);
        putFields.put("segmentShift", i11);
        putFields.put("segmentMask", i12);
        objectOutputStream.writeFields();
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        if (lVarArr != null) {
            j$.util.concurrent.p pVar = new j$.util.concurrent.p(lVarArr, lVarArr.length, 0, lVarArr.length);
            while (true) {
                j$.util.concurrent.l a9 = pVar.a();
                if (a9 == null) {
                    break;
                }
                objectOutputStream.writeObject(a9.f25368b);
                objectOutputStream.writeObject(a9.f25369c);
            }
        }
        objectOutputStream.writeObject(null);
        objectOutputStream.writeObject(null);
    }

    private void readObject(java.io.ObjectInputStream objectInputStream) {
        long j9;
        long j10;
        java.lang.Object obj;
        this.sizeCtl = -1;
        objectInputStream.defaultReadObject();
        long j11 = 0;
        long j12 = 0;
        j$.util.concurrent.l lVar = null;
        while (true) {
            java.lang.Object readObject = objectInputStream.readObject();
            java.lang.Object readObject2 = objectInputStream.readObject();
            j9 = 1;
            if (readObject == null || readObject2 == null) {
                break;
            }
            j12++;
            lVar = new j$.util.concurrent.l(i(readObject.hashCode()), readObject, readObject2, lVar);
        }
        if (j12 == 0) {
            this.sizeCtl = 0;
            return;
        }
        long j13 = (long) ((j12 / 0.75f) + 1.0d);
        int l9 = j13 >= 1073741824 ? 1073741824 : l((int) j13);
        j$.util.concurrent.l[] lVarArr = new j$.util.concurrent.l[l9];
        int i9 = l9 - 1;
        while (lVar != null) {
            j$.util.concurrent.l lVar2 = lVar.f25370d;
            int i10 = lVar.f25367a;
            int i11 = i10 & i9;
            j$.util.concurrent.l k9 = k(lVarArr, i11);
            boolean z9 = true;
            if (k9 == null) {
                j10 = j9;
            } else {
                java.lang.Object obj2 = lVar.f25368b;
                if (k9.f25367a < 0) {
                    if (((j$.util.concurrent.q) k9).e(i10, obj2, lVar.f25369c) == null) {
                        j11 += j9;
                    }
                    j10 = j9;
                } else {
                    j10 = j9;
                    int i12 = 0;
                    for (j$.util.concurrent.l lVar3 = k9; lVar3 != null; lVar3 = lVar3.f25370d) {
                        if (lVar3.f25367a == i10 && ((obj = lVar3.f25368b) == obj2 || (obj != null && obj2.equals(obj)))) {
                            z9 = false;
                            break;
                        }
                        i12++;
                    }
                    if (z9 && i12 >= 8) {
                        j11 += j10;
                        lVar.f25370d = k9;
                        j$.util.concurrent.l lVar4 = lVar;
                        j$.util.concurrent.r rVar = null;
                        j$.util.concurrent.r rVar2 = null;
                        while (lVar4 != null) {
                            j$.util.concurrent.r rVar3 = new j$.util.concurrent.r(lVar4.f25367a, lVar4.f25368b, lVar4.f25369c, null, null);
                            rVar3.f25391h = rVar2;
                            if (rVar2 == null) {
                                rVar = rVar3;
                            } else {
                                rVar2.f25370d = rVar3;
                            }
                            lVar4 = lVar4.f25370d;
                            rVar2 = rVar3;
                        }
                        h(lVarArr, i11, new j$.util.concurrent.q(rVar));
                    }
                }
                z9 = false;
            }
            if (z9) {
                j11 += j10;
                lVar.f25370d = k9;
                h(lVarArr, i11, lVar);
            }
            lVar = lVar2;
            j9 = j10;
        }
        this.f25342a = lVarArr;
        this.sizeCtl = l9 - (l9 >>> 2);
        this.baseCount = j11;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public V putIfAbsent(K k9, V v9) {
        return (V) f(k9, v9, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public boolean remove(java.lang.Object obj, java.lang.Object obj2) {
        obj.getClass();
        return (obj2 == null || g(obj, null, obj2) == null) ? false : true;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final boolean replace(java.lang.Object obj, java.lang.Object obj2, java.lang.Object obj3) {
        if (obj == null || obj2 == null || obj3 == null) {
            throw null;
        }
        return g(obj, obj3, obj2) != null;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final java.lang.Object replace(java.lang.Object obj, java.lang.Object obj2) {
        if (obj == null) {
            throw null;
        }
        if (obj2 == null) {
            throw null;
        }
        return g(obj, obj2, null);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final java.lang.Object getOrDefault(java.lang.Object obj, java.lang.Object obj2) {
        V v9 = get(obj);
        return v9 == null ? obj2 : v9;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final void forEach(java.util.function.BiConsumer biConsumer) {
        biConsumer.getClass();
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        if (lVarArr == null) {
            return;
        }
        j$.util.concurrent.p pVar = new j$.util.concurrent.p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            j$.util.concurrent.l a9 = pVar.a();
            if (a9 == null) {
                return;
            } else {
                biConsumer.accept(a9.f25368b, a9.f25369c);
            }
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    public final void replaceAll(java.util.function.BiFunction biFunction) {
        biFunction.getClass();
        j$.util.concurrent.l[] lVarArr = this.f25342a;
        if (lVarArr == null) {
            return;
        }
        j$.util.concurrent.p pVar = new j$.util.concurrent.p(lVarArr, lVarArr.length, 0, lVarArr.length);
        while (true) {
            j$.util.concurrent.l a9 = pVar.a();
            if (a9 == null) {
                return;
            }
            java.lang.Object obj = a9.f25369c;
            java.lang.Object obj2 = a9.f25368b;
            do {
                java.lang.Object apply = biFunction.apply(obj2, obj);
                apply.getClass();
                if (g(obj2, apply, obj) == null) {
                    obj = get(obj2);
                }
            } while (obj != null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f0, code lost:
    
        if (r5 == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00f2, code lost:
    
        a(1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f7, code lost:
    
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object computeIfAbsent(java.lang.Object r12, java.util.function.Function r13) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.computeIfAbsent(java.lang.Object, java.util.function.Function):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00aa, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object computeIfPresent(java.lang.Object r14, java.util.function.BiFunction r15) {
        /*
            r13 = this;
            r0 = 0
            if (r14 == 0) goto Lbd
            if (r15 == 0) goto Lbd
            int r1 = r14.hashCode()
            int r1 = i(r1)
            j$.util.concurrent.l[] r2 = r13.f25342a
            r3 = 0
            r5 = r0
            r4 = 0
        L12:
            if (r2 == 0) goto Lb7
            int r6 = r2.length
            if (r6 != 0) goto L19
            goto Lb7
        L19:
            int r6 = r6 + (-1)
            r6 = r6 & r1
            j$.util.concurrent.l r7 = k(r2, r6)
            if (r7 != 0) goto L24
            goto Lae
        L24:
            int r8 = r7.f25367a
            r9 = -1
            if (r8 != r9) goto L2e
            j$.util.concurrent.l[] r2 = r13.d(r2, r7)
            goto L12
        L2e:
            monitor-enter(r7)
            j$.util.concurrent.l r10 = k(r2, r6)     // Catch: java.lang.Throwable -> L4b
            if (r10 != r7) goto Lab
            if (r8 < 0) goto L70
            r4 = 1
            r10 = r0
            r8 = r7
        L3a:
            int r11 = r8.f25367a     // Catch: java.lang.Throwable -> L4b
            if (r11 != r1) goto L65
            java.lang.Object r11 = r8.f25368b     // Catch: java.lang.Throwable -> L4b
            if (r11 == r14) goto L4e
            if (r11 == 0) goto L65
            boolean r11 = r14.equals(r11)     // Catch: java.lang.Throwable -> L4b
            if (r11 == 0) goto L65
            goto L4e
        L4b:
            r14 = move-exception
            goto Lb5
        L4e:
            java.lang.Object r5 = r8.f25369c     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r5 = r15.apply(r14, r5)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L59
            r8.f25369c = r5     // Catch: java.lang.Throwable -> L4b
            goto Lab
        L59:
            j$.util.concurrent.l r3 = r8.f25370d     // Catch: java.lang.Throwable -> L4b
            if (r10 == 0) goto L60
            r10.f25370d = r3     // Catch: java.lang.Throwable -> L4b
            goto L63
        L60:
            h(r2, r6, r3)     // Catch: java.lang.Throwable -> L4b
        L63:
            r3 = -1
            goto Lab
        L65:
            j$.util.concurrent.l r10 = r8.f25370d     // Catch: java.lang.Throwable -> L4b
            if (r10 != 0) goto L6a
            goto Lab
        L6a:
            int r4 = r4 + 1
            r12 = r10
            r10 = r8
            r8 = r12
            goto L3a
        L70:
            boolean r8 = r7 instanceof j$.util.concurrent.q     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L9e
            r4 = r7
            j$.util.concurrent.q r4 = (j$.util.concurrent.q) r4     // Catch: java.lang.Throwable -> L4b
            j$.util.concurrent.r r8 = r4.f25385e     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L9c
            j$.util.concurrent.r r8 = r8.b(r1, r14, r0)     // Catch: java.lang.Throwable -> L4b
            if (r8 == 0) goto L9c
            java.lang.Object r5 = r8.f25369c     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r5 = r15.apply(r14, r5)     // Catch: java.lang.Throwable -> L4b
            if (r5 == 0) goto L8c
            r8.f25369c = r5     // Catch: java.lang.Throwable -> L4b
            goto L9c
        L8c:
            boolean r3 = r4.f(r8)     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L9b
            j$.util.concurrent.r r3 = r4.f25386f     // Catch: java.lang.Throwable -> L4b
            j$.util.concurrent.l r3 = p(r3)     // Catch: java.lang.Throwable -> L4b
            h(r2, r6, r3)     // Catch: java.lang.Throwable -> L4b
        L9b:
            r3 = -1
        L9c:
            r4 = 2
            goto Lab
        L9e:
            boolean r6 = r7 instanceof j$.util.concurrent.m     // Catch: java.lang.Throwable -> L4b
            if (r6 != 0) goto La3
            goto Lab
        La3:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L4b
            java.lang.String r15 = "Recursive update"
            r14.<init>(r15)     // Catch: java.lang.Throwable -> L4b
            throw r14     // Catch: java.lang.Throwable -> L4b
        Lab:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            if (r4 == 0) goto L12
        Lae:
            if (r3 == 0) goto Lb4
            long r14 = (long) r3
            r13.a(r14, r4)
        Lb4:
            return r5
        Lb5:
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L4b
            throw r14
        Lb7:
            j$.util.concurrent.l[] r2 = r13.e()
            goto L12
        Lbd:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.computeIfPresent(java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0112, code lost:
    
        if (r4 == 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0114, code lost:
    
        a(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0118, code lost:
    
        return r5;
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object compute(java.lang.Object r14, java.util.function.BiFunction r15) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.compute(java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00dd, code lost:
    
        throw new java.lang.IllegalStateException("Recursive update");
     */
    @Override // java.util.Map, java.util.concurrent.ConcurrentMap, j$.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object merge(java.lang.Object r18, java.lang.Object r19, java.util.function.BiFunction r20) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.merge(java.lang.Object, java.lang.Object, java.util.function.BiFunction):java.lang.Object");
    }

    public boolean contains(java.lang.Object obj) {
        return containsValue(obj);
    }

    public final j$.util.concurrent.l[] e() {
        while (true) {
            j$.util.concurrent.l[] lVarArr = this.f25342a;
            if (lVarArr != null && lVarArr.length != 0) {
                return lVarArr;
            }
            int i9 = this.sizeCtl;
            if (i9 < 0) {
                java.lang.Thread.yield();
            } else if (f25334h.c(this, f25335i, i9, -1)) {
                try {
                    j$.util.concurrent.l[] lVarArr2 = this.f25342a;
                    if (lVarArr2 != null) {
                        if (lVarArr2.length == 0) {
                        }
                        this.sizeCtl = i9;
                        return lVarArr2;
                    }
                    int i10 = i9 > 0 ? i9 : 16;
                    j$.util.concurrent.l[] lVarArr3 = new j$.util.concurrent.l[i10];
                    this.f25342a = lVarArr3;
                    i9 = i10 - (i10 >>> 2);
                    lVarArr2 = lVarArr3;
                    this.sizeCtl = i9;
                    return lVarArr2;
                } catch (java.lang.Throwable th) {
                    this.sizeCtl = i9;
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x013f, code lost:
    
        if (r1.f25344c != r6) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0141, code lost:
    
        r1.f25344c = (j$.util.concurrent.c[]) java.util.Arrays.copyOf(r6, r7 << 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r0.d(r1, r2, r4, r6) == false) goto L6;
     */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01aa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r25, int r27) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.ConcurrentHashMap.a(long, int):void");
    }

    public final j$.util.concurrent.l[] d(j$.util.concurrent.l[] lVarArr, j$.util.concurrent.l lVar) {
        int i9;
        if (lVar instanceof j$.util.concurrent.g) {
            j$.util.concurrent.l[] lVarArr2 = ((j$.util.concurrent.g) lVar).f25360e;
            int numberOfLeadingZeros = java.lang.Integer.numberOfLeadingZeros(lVarArr.length) | org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS;
            while (lVarArr2 == this.f25343b && this.f25342a == lVarArr && (i9 = this.sizeCtl) < 0 && (i9 >>> 16) == numberOfLeadingZeros && i9 != numberOfLeadingZeros + 1 && i9 != 65535 + numberOfLeadingZeros && this.transferIndex > 0) {
                if (f25334h.c(this, f25335i, i9, i9 + 1)) {
                    m(lVarArr, lVarArr2);
                    break;
                }
            }
            return lVarArr2;
        }
        return this.f25342a;
    }

    public final void o(int i9) {
        int length;
        int l9 = i9 >= 536870912 ? 1073741824 : l(i9 + (i9 >>> 1) + 1);
        while (true) {
            int i10 = this.sizeCtl;
            if (i10 >= 0) {
                j$.util.concurrent.l[] lVarArr = this.f25342a;
                if (lVarArr != null && (length = lVarArr.length) != 0) {
                    if (l9 <= i10 || length >= 1073741824) {
                        break;
                    } else if (lVarArr == this.f25342a) {
                        if (f25334h.c(this, f25335i, i10, ((java.lang.Integer.numberOfLeadingZeros(length) | org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS) << 16) + 2)) {
                            m(lVarArr, null);
                        }
                    }
                } else {
                    int i11 = i10 > l9 ? i10 : l9;
                    if (f25334h.c(this, f25335i, i10, -1)) {
                        try {
                            if (this.f25342a == lVarArr) {
                                this.f25342a = new j$.util.concurrent.l[i11];
                                i10 = i11 - (i11 >>> 2);
                            }
                        } finally {
                            this.sizeCtl = i10;
                        }
                    } else {
                        continue;
                    }
                }
            } else {
                break;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r10v9, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r5v5, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r8v13, types: [j$.util.concurrent.l] */
    /* JADX WARN: Type inference failed for: r8v8, types: [j$.util.concurrent.l] */
    public final void m(j$.util.concurrent.l[] lVarArr, j$.util.concurrent.l[] lVarArr2) {
        j$.util.concurrent.l[] lVarArr3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        j$.util.concurrent.l qVar;
        j$.util.concurrent.l qVar2;
        j$.util.concurrent.r rVar;
        int i15;
        j$.util.concurrent.ConcurrentHashMap<K, V> concurrentHashMap = this;
        int length = lVarArr.length;
        int i16 = f25333g;
        int i17 = i16 > 1 ? (length >>> 3) / i16 : length;
        int i18 = i17 < 16 ? 16 : i17;
        if (lVarArr2 == null) {
            try {
                j$.util.concurrent.l[] lVarArr4 = new j$.util.concurrent.l[length << 1];
                concurrentHashMap.f25343b = lVarArr4;
                concurrentHashMap.transferIndex = length;
                lVarArr3 = lVarArr4;
            } catch (java.lang.Throwable unused) {
                concurrentHashMap.sizeCtl = com.google.protobuf.Reader.READ_DONE;
                return;
            }
        } else {
            lVarArr3 = lVarArr2;
        }
        int length2 = lVarArr3.length;
        j$.util.concurrent.g gVar = new j$.util.concurrent.g(lVarArr3);
        int i19 = 0;
        int i20 = 0;
        boolean z9 = true;
        boolean z10 = false;
        while (true) {
            if (z9) {
                int i21 = i19 - 1;
                if (i21 >= i20 || z10) {
                    i20 = i20;
                    i19 = i21;
                } else {
                    int i22 = concurrentHashMap.transferIndex;
                    if (i22 <= 0) {
                        i19 = -1;
                    } else {
                        j$.sun.misc.a aVar = f25334h;
                        int i23 = i20;
                        long j9 = f25336j;
                        if (i22 > i18) {
                            i10 = i23;
                            i11 = i22 - i18;
                            i9 = i21;
                        } else {
                            i9 = i21;
                            i10 = i23;
                            i11 = 0;
                        }
                        boolean c9 = aVar.c(concurrentHashMap, j9, i22, i11);
                        i20 = i11;
                        if (c9) {
                            i19 = i22 - 1;
                        } else {
                            i20 = i10;
                            i19 = i9;
                        }
                    }
                }
                z9 = false;
            } else {
                int i24 = i20;
                j$.util.concurrent.r rVar2 = null;
                if (i19 < 0 || i19 >= length || (i14 = i19 + length) >= length2) {
                    i12 = length;
                    i13 = i18;
                    if (z10) {
                        concurrentHashMap.f25343b = null;
                        concurrentHashMap.f25342a = lVarArr3;
                        concurrentHashMap.sizeCtl = (i12 << 1) - (i12 >>> 1);
                        return;
                    }
                    int i25 = i19;
                    j$.sun.misc.a aVar2 = f25334h;
                    long j10 = f25335i;
                    int i26 = concurrentHashMap.sizeCtl;
                    if (!aVar2.c(concurrentHashMap, j10, i26, i26 - 1)) {
                        i19 = i25;
                    } else {
                        if (i26 - 2 != ((java.lang.Integer.numberOfLeadingZeros(i12) | org.webrtc.PeerConnection.PORTALLOCATOR_ENABLE_ANY_ADDRESS_PORTS) << 16)) {
                            return;
                        }
                        i19 = i12;
                        z9 = true;
                        z10 = true;
                    }
                } else {
                    ?? k9 = k(lVarArr, i19);
                    if (k9 == 0) {
                        z9 = b(lVarArr, i19, gVar);
                        i12 = length;
                        i13 = i18;
                    } else {
                        int i27 = k9.f25367a;
                        if (i27 == -1) {
                            i12 = length;
                            i13 = i18;
                            z9 = true;
                        } else {
                            synchronized (k9) {
                                try {
                                    if (k(lVarArr, i19) == k9) {
                                        if (i27 >= 0) {
                                            int i28 = i27 & length;
                                            j$.util.concurrent.r rVar3 = k9;
                                            for (j$.util.concurrent.r rVar4 = k9.f25370d; rVar4 != null; rVar4 = rVar4.f25370d) {
                                                int i29 = rVar4.f25367a & length;
                                                if (i29 != i28) {
                                                    rVar3 = rVar4;
                                                    i28 = i29;
                                                }
                                            }
                                            if (i28 == 0) {
                                                rVar = null;
                                                rVar2 = rVar3;
                                            } else {
                                                rVar = rVar3;
                                            }
                                            j$.util.concurrent.l lVar = k9;
                                            while (lVar != rVar3) {
                                                int i30 = lVar.f25367a;
                                                java.lang.Object obj = lVar.f25368b;
                                                int i31 = length;
                                                java.lang.Object obj2 = lVar.f25369c;
                                                if ((i30 & i31) == 0) {
                                                    i15 = i18;
                                                    rVar2 = new j$.util.concurrent.l(i30, obj, obj2, rVar2);
                                                } else {
                                                    i15 = i18;
                                                    rVar = new j$.util.concurrent.l(i30, obj, obj2, rVar);
                                                }
                                                lVar = lVar.f25370d;
                                                length = i31;
                                                i18 = i15;
                                            }
                                            i12 = length;
                                            i13 = i18;
                                            h(lVarArr3, i19, rVar2);
                                            h(lVarArr3, i14, rVar);
                                            h(lVarArr, i19, gVar);
                                        } else {
                                            i12 = length;
                                            i13 = i18;
                                            if (k9 instanceof j$.util.concurrent.q) {
                                                j$.util.concurrent.q qVar3 = (j$.util.concurrent.q) k9;
                                                j$.util.concurrent.r rVar5 = null;
                                                j$.util.concurrent.r rVar6 = null;
                                                j$.util.concurrent.l lVar2 = qVar3.f25386f;
                                                int i32 = 0;
                                                int i33 = 0;
                                                j$.util.concurrent.r rVar7 = null;
                                                while (lVar2 != null) {
                                                    j$.util.concurrent.q qVar4 = qVar3;
                                                    int i34 = lVar2.f25367a;
                                                    j$.util.concurrent.r rVar8 = new j$.util.concurrent.r(i34, lVar2.f25368b, lVar2.f25369c, null, null);
                                                    if ((i34 & i12) == 0) {
                                                        rVar8.f25391h = rVar6;
                                                        if (rVar6 == null) {
                                                            rVar2 = rVar8;
                                                        } else {
                                                            rVar6.f25370d = rVar8;
                                                        }
                                                        i32++;
                                                        rVar6 = rVar8;
                                                    } else {
                                                        rVar8.f25391h = rVar5;
                                                        if (rVar5 == null) {
                                                            rVar7 = rVar8;
                                                        } else {
                                                            rVar5.f25370d = rVar8;
                                                        }
                                                        i33++;
                                                        rVar5 = rVar8;
                                                    }
                                                    lVar2 = lVar2.f25370d;
                                                    qVar3 = qVar4;
                                                }
                                                j$.util.concurrent.q qVar5 = qVar3;
                                                if (i32 <= 6) {
                                                    qVar = p(rVar2);
                                                } else {
                                                    qVar = i33 != 0 ? new j$.util.concurrent.q(rVar2) : qVar5;
                                                }
                                                if (i33 <= 6) {
                                                    qVar2 = p(rVar7);
                                                } else {
                                                    qVar2 = i32 != 0 ? new j$.util.concurrent.q(rVar7) : qVar5;
                                                }
                                                h(lVarArr3, i19, qVar);
                                                h(lVarArr3, i14, qVar2);
                                                h(lVarArr, i19, gVar);
                                            }
                                        }
                                        z9 = true;
                                    } else {
                                        i12 = length;
                                        i13 = i18;
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                concurrentHashMap = this;
                i20 = i24;
                length = i12;
                i18 = i13;
            }
        }
    }

    public final long j() {
        j$.util.concurrent.c[] cVarArr = this.f25344c;
        long j9 = this.baseCount;
        if (cVarArr != null) {
            for (j$.util.concurrent.c cVar : cVarArr) {
                if (cVar != null) {
                    j9 += cVar.value;
                }
            }
        }
        return j9;
    }

    public final void n(j$.util.concurrent.l[] lVarArr, int i9) {
        int length = lVarArr.length;
        if (length < 64) {
            o(length << 1);
            return;
        }
        j$.util.concurrent.l k9 = k(lVarArr, i9);
        if (k9 == null || k9.f25367a < 0) {
            return;
        }
        synchronized (k9) {
            try {
                if (k(lVarArr, i9) == k9) {
                    j$.util.concurrent.r rVar = null;
                    j$.util.concurrent.r rVar2 = null;
                    j$.util.concurrent.l lVar = k9;
                    while (lVar != null) {
                        j$.util.concurrent.r rVar3 = new j$.util.concurrent.r(lVar.f25367a, lVar.f25368b, lVar.f25369c, null, null);
                        rVar3.f25391h = rVar2;
                        if (rVar2 == null) {
                            rVar = rVar3;
                        } else {
                            rVar2.f25370d = rVar3;
                        }
                        lVar = lVar.f25370d;
                        rVar2 = rVar3;
                    }
                    h(lVarArr, i9, new j$.util.concurrent.q(rVar));
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [j$.util.concurrent.l] */
    public static j$.util.concurrent.l p(j$.util.concurrent.r rVar) {
        j$.util.concurrent.l lVar = null;
        j$.util.concurrent.l lVar2 = null;
        for (j$.util.concurrent.r rVar2 = rVar; rVar2 != null; rVar2 = rVar2.f25370d) {
            j$.util.concurrent.l lVar3 = new j$.util.concurrent.l(rVar2.f25367a, rVar2.f25368b, rVar2.f25369c);
            if (lVar2 == null) {
                lVar = lVar3;
            } else {
                lVar2.f25370d = lVar3;
            }
            lVar2 = lVar3;
        }
        return lVar;
    }
}
