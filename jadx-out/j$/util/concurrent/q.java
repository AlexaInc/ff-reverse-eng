package j$.util.concurrent;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final class q extends j$.util.concurrent.l {

    /* renamed from: h, reason: collision with root package name */
    public static final j$.sun.misc.a f25383h;

    /* renamed from: i, reason: collision with root package name */
    public static final long f25384i;

    /* renamed from: e, reason: collision with root package name */
    public j$.util.concurrent.r f25385e;

    /* renamed from: f, reason: collision with root package name */
    public volatile j$.util.concurrent.r f25386f;

    /* renamed from: g, reason: collision with root package name */
    public volatile java.lang.Thread f25387g;
    volatile int lockState;

    static {
        j$.sun.misc.a aVar = j$.sun.misc.a.f24965b;
        f25383h = aVar;
        f25384i = aVar.h(j$.util.concurrent.q.class, "lockState");
    }

    public static int i(java.lang.Object obj, java.lang.Object obj2) {
        int compareTo;
        return (obj == null || obj2 == null || (compareTo = obj.getClass().getName().compareTo(obj2.getClass().getName())) == 0) ? java.lang.System.identityHashCode(obj) <= java.lang.System.identityHashCode(obj2) ? -1 : 1 : compareTo;
    }

    public q(j$.util.concurrent.r rVar) {
        super(-2, null, null);
        int i9;
        this.f25386f = rVar;
        j$.util.concurrent.r rVar2 = null;
        while (rVar != null) {
            j$.util.concurrent.r rVar3 = (j$.util.concurrent.r) rVar.f25370d;
            rVar.f25390g = null;
            rVar.f25389f = null;
            if (rVar2 == null) {
                rVar.f25388e = null;
                rVar.f25392i = false;
            } else {
                java.lang.Object obj = rVar.f25368b;
                int i10 = rVar.f25367a;
                j$.util.concurrent.r rVar4 = rVar2;
                java.lang.Class<?> cls = null;
                while (true) {
                    java.lang.Object obj2 = rVar4.f25368b;
                    int i11 = rVar4.f25367a;
                    if (i11 > i10) {
                        i9 = -1;
                    } else if (i11 < i10) {
                        i9 = 1;
                    } else {
                        if (cls != null || (cls = j$.util.concurrent.ConcurrentHashMap.c(obj)) != null) {
                            int i12 = j$.util.concurrent.ConcurrentHashMap.f25333g;
                            int compareTo = (obj2 == null || obj2.getClass() != cls) ? 0 : ((java.lang.Comparable) obj).compareTo(obj2);
                            if (compareTo != 0) {
                                i9 = compareTo;
                            }
                        }
                        i9 = i(obj, obj2);
                    }
                    j$.util.concurrent.r rVar5 = i9 <= 0 ? rVar4.f25389f : rVar4.f25390g;
                    if (rVar5 == null) {
                        break;
                    } else {
                        rVar4 = rVar5;
                    }
                }
                rVar.f25388e = rVar4;
                if (i9 <= 0) {
                    rVar4.f25389f = rVar;
                } else {
                    rVar4.f25390g = rVar;
                }
                rVar = c(rVar2, rVar);
            }
            rVar2 = rVar;
            rVar = rVar3;
        }
        this.f25385e = rVar2;
    }

    public final void d() {
        if (f25383h.c(this, f25384i, 0, 1)) {
            return;
        }
        boolean z9 = false;
        while (true) {
            int i9 = this.lockState;
            if ((i9 & (-3)) == 0) {
                if (f25383h.c(this, f25384i, i9, 1)) {
                    break;
                }
            } else if ((i9 & 2) == 0) {
                if (f25383h.c(this, f25384i, i9, i9 | 2)) {
                    this.f25387g = java.lang.Thread.currentThread();
                    z9 = true;
                }
            } else if (z9) {
                java.util.concurrent.locks.LockSupport.park(this);
            }
        }
        if (z9) {
            this.f25387g = null;
        }
    }

    @Override // j$.util.concurrent.l
    public final j$.util.concurrent.l a(int i9, java.lang.Object obj) {
        java.lang.Object obj2;
        java.lang.Thread thread;
        j$.util.concurrent.l lVar = this.f25386f;
        while (true) {
            j$.util.concurrent.r rVar = null;
            if (lVar == null) {
                return null;
            }
            int i10 = this.lockState;
            if ((i10 & 3) != 0) {
                if (lVar.f25367a != i9 || ((obj2 = lVar.f25368b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                    lVar = lVar.f25370d;
                }
            } else {
                j$.sun.misc.a aVar = f25383h;
                long j9 = f25384i;
                if (aVar.c(this, j9, i10, i10 + 4)) {
                    try {
                        j$.util.concurrent.r rVar2 = this.f25385e;
                        if (rVar2 != null) {
                            rVar = rVar2.b(i9, obj, null);
                        }
                        if (aVar.e(this, j9) == 6 && (thread = this.f25387g) != null) {
                            java.util.concurrent.locks.LockSupport.unpark(thread);
                        }
                        return rVar;
                    } finally {
                    }
                }
            }
        }
        return lVar;
    }

    public final j$.util.concurrent.r e(int i9, java.lang.Object obj, java.lang.Object obj2) {
        int i10;
        j$.util.concurrent.r b9;
        j$.util.concurrent.r b10;
        j$.util.concurrent.r rVar = this.f25385e;
        java.lang.Class<?> cls = null;
        boolean z9 = false;
        while (rVar != null) {
            int i11 = rVar.f25367a;
            if (i11 > i9) {
                i10 = -1;
            } else if (i11 < i9) {
                i10 = 1;
            } else {
                java.lang.Object obj3 = rVar.f25368b;
                if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                    return rVar;
                }
                if (cls != null || (cls = j$.util.concurrent.ConcurrentHashMap.c(obj)) != null) {
                    int i12 = j$.util.concurrent.ConcurrentHashMap.f25333g;
                    int compareTo = (obj3 == null || obj3.getClass() != cls) ? 0 : ((java.lang.Comparable) obj).compareTo(obj3);
                    if (compareTo != 0) {
                        i10 = compareTo;
                    }
                }
                if (!z9) {
                    j$.util.concurrent.r rVar2 = rVar.f25389f;
                    if (rVar2 != null && (b10 = rVar2.b(i9, obj, cls)) != null) {
                        return b10;
                    }
                    j$.util.concurrent.r rVar3 = rVar.f25390g;
                    if (rVar3 != null && (b9 = rVar3.b(i9, obj, cls)) != null) {
                        return b9;
                    }
                    z9 = true;
                }
                i10 = i(obj, obj3);
            }
            j$.util.concurrent.r rVar4 = i10 <= 0 ? rVar.f25389f : rVar.f25390g;
            if (rVar4 == null) {
                j$.util.concurrent.r rVar5 = this.f25386f;
                j$.util.concurrent.r rVar6 = new j$.util.concurrent.r(i9, obj, obj2, rVar5, rVar);
                this.f25386f = rVar6;
                if (rVar5 != null) {
                    rVar5.f25391h = rVar6;
                }
                if (i10 <= 0) {
                    rVar.f25389f = rVar6;
                } else {
                    rVar.f25390g = rVar6;
                }
                if (!rVar.f25392i) {
                    rVar6.f25392i = true;
                    return null;
                }
                d();
                try {
                    this.f25385e = c(this.f25385e, rVar6);
                    return null;
                } finally {
                    this.lockState = 0;
                }
            }
            rVar = rVar4;
        }
        j$.util.concurrent.r rVar7 = new j$.util.concurrent.r(i9, obj, obj2, null, null);
        this.f25385e = rVar7;
        this.f25386f = rVar7;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0091 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f(j$.util.concurrent.r r11) {
        /*
            Method dump skipped, instructions count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.util.concurrent.q.f(j$.util.concurrent.r):boolean");
    }

    public static j$.util.concurrent.r g(j$.util.concurrent.r rVar, j$.util.concurrent.r rVar2) {
        j$.util.concurrent.r rVar3;
        if (rVar2 != null && (rVar3 = rVar2.f25390g) != null) {
            j$.util.concurrent.r rVar4 = rVar3.f25389f;
            rVar2.f25390g = rVar4;
            if (rVar4 != null) {
                rVar4.f25388e = rVar2;
            }
            j$.util.concurrent.r rVar5 = rVar2.f25388e;
            rVar3.f25388e = rVar5;
            if (rVar5 == null) {
                rVar3.f25392i = false;
                rVar = rVar3;
            } else if (rVar5.f25389f == rVar2) {
                rVar5.f25389f = rVar3;
            } else {
                rVar5.f25390g = rVar3;
            }
            rVar3.f25389f = rVar2;
            rVar2.f25388e = rVar3;
        }
        return rVar;
    }

    public static j$.util.concurrent.r h(j$.util.concurrent.r rVar, j$.util.concurrent.r rVar2) {
        j$.util.concurrent.r rVar3;
        if (rVar2 != null && (rVar3 = rVar2.f25389f) != null) {
            j$.util.concurrent.r rVar4 = rVar3.f25390g;
            rVar2.f25389f = rVar4;
            if (rVar4 != null) {
                rVar4.f25388e = rVar2;
            }
            j$.util.concurrent.r rVar5 = rVar2.f25388e;
            rVar3.f25388e = rVar5;
            if (rVar5 == null) {
                rVar3.f25392i = false;
                rVar = rVar3;
            } else if (rVar5.f25390g == rVar2) {
                rVar5.f25390g = rVar3;
            } else {
                rVar5.f25389f = rVar3;
            }
            rVar3.f25390g = rVar2;
            rVar2.f25388e = rVar3;
        }
        return rVar;
    }

    public static j$.util.concurrent.r c(j$.util.concurrent.r rVar, j$.util.concurrent.r rVar2) {
        j$.util.concurrent.r rVar3;
        rVar2.f25392i = true;
        while (true) {
            j$.util.concurrent.r rVar4 = rVar2.f25388e;
            if (rVar4 == null) {
                rVar2.f25392i = false;
                return rVar2;
            }
            if (!rVar4.f25392i || (rVar3 = rVar4.f25388e) == null) {
                break;
            }
            j$.util.concurrent.r rVar5 = rVar3.f25389f;
            if (rVar4 == rVar5) {
                j$.util.concurrent.r rVar6 = rVar3.f25390g;
                if (rVar6 != null && rVar6.f25392i) {
                    rVar6.f25392i = false;
                    rVar4.f25392i = false;
                    rVar3.f25392i = true;
                    rVar2 = rVar3;
                } else {
                    if (rVar2 == rVar4.f25390g) {
                        rVar = g(rVar, rVar4);
                        j$.util.concurrent.r rVar7 = rVar4.f25388e;
                        rVar3 = rVar7 == null ? null : rVar7.f25388e;
                        rVar4 = rVar7;
                        rVar2 = rVar4;
                    }
                    if (rVar4 != null) {
                        rVar4.f25392i = false;
                        if (rVar3 != null) {
                            rVar3.f25392i = true;
                            rVar = h(rVar, rVar3);
                        }
                    }
                }
            } else if (rVar5 != null && rVar5.f25392i) {
                rVar5.f25392i = false;
                rVar4.f25392i = false;
                rVar3.f25392i = true;
                rVar2 = rVar3;
            } else {
                if (rVar2 == rVar4.f25389f) {
                    rVar = h(rVar, rVar4);
                    j$.util.concurrent.r rVar8 = rVar4.f25388e;
                    rVar3 = rVar8 == null ? null : rVar8.f25388e;
                    rVar4 = rVar8;
                    rVar2 = rVar4;
                }
                if (rVar4 != null) {
                    rVar4.f25392i = false;
                    if (rVar3 != null) {
                        rVar3.f25392i = true;
                        rVar = g(rVar, rVar3);
                    }
                }
            }
        }
        return rVar;
    }

    public static j$.util.concurrent.r b(j$.util.concurrent.r rVar, j$.util.concurrent.r rVar2) {
        while (rVar2 != null && rVar2 != rVar) {
            j$.util.concurrent.r rVar3 = rVar2.f25388e;
            if (rVar3 == null) {
                rVar2.f25392i = false;
                return rVar2;
            }
            if (rVar2.f25392i) {
                rVar2.f25392i = false;
                return rVar;
            }
            j$.util.concurrent.r rVar4 = rVar3.f25389f;
            if (rVar4 == rVar2) {
                j$.util.concurrent.r rVar5 = rVar3.f25390g;
                if (rVar5 != null && rVar5.f25392i) {
                    rVar5.f25392i = false;
                    rVar3.f25392i = true;
                    rVar = g(rVar, rVar3);
                    rVar3 = rVar2.f25388e;
                    rVar5 = rVar3 == null ? null : rVar3.f25390g;
                }
                if (rVar5 != null) {
                    j$.util.concurrent.r rVar6 = rVar5.f25389f;
                    j$.util.concurrent.r rVar7 = rVar5.f25390g;
                    if ((rVar7 == null || !rVar7.f25392i) && (rVar6 == null || !rVar6.f25392i)) {
                        rVar5.f25392i = true;
                    } else {
                        if (rVar7 == null || !rVar7.f25392i) {
                            if (rVar6 != null) {
                                rVar6.f25392i = false;
                            }
                            rVar5.f25392i = true;
                            rVar = h(rVar, rVar5);
                            rVar3 = rVar2.f25388e;
                            rVar5 = rVar3 != null ? rVar3.f25390g : null;
                        }
                        if (rVar5 != null) {
                            rVar5.f25392i = rVar3 == null ? false : rVar3.f25392i;
                            j$.util.concurrent.r rVar8 = rVar5.f25390g;
                            if (rVar8 != null) {
                                rVar8.f25392i = false;
                            }
                        }
                        if (rVar3 != null) {
                            rVar3.f25392i = false;
                            rVar = g(rVar, rVar3);
                        }
                        rVar2 = rVar;
                    }
                }
                rVar2 = rVar3;
            } else {
                if (rVar4 != null && rVar4.f25392i) {
                    rVar4.f25392i = false;
                    rVar3.f25392i = true;
                    rVar = h(rVar, rVar3);
                    rVar3 = rVar2.f25388e;
                    rVar4 = rVar3 == null ? null : rVar3.f25389f;
                }
                if (rVar4 != null) {
                    j$.util.concurrent.r rVar9 = rVar4.f25389f;
                    j$.util.concurrent.r rVar10 = rVar4.f25390g;
                    if ((rVar9 == null || !rVar9.f25392i) && (rVar10 == null || !rVar10.f25392i)) {
                        rVar4.f25392i = true;
                    } else {
                        if (rVar9 == null || !rVar9.f25392i) {
                            if (rVar10 != null) {
                                rVar10.f25392i = false;
                            }
                            rVar4.f25392i = true;
                            rVar = g(rVar, rVar4);
                            rVar3 = rVar2.f25388e;
                            rVar4 = rVar3 != null ? rVar3.f25389f : null;
                        }
                        if (rVar4 != null) {
                            rVar4.f25392i = rVar3 == null ? false : rVar3.f25392i;
                            j$.util.concurrent.r rVar11 = rVar4.f25389f;
                            if (rVar11 != null) {
                                rVar11.f25392i = false;
                            }
                        }
                        if (rVar3 != null) {
                            rVar3.f25392i = false;
                            rVar = h(rVar, rVar3);
                        }
                        rVar2 = rVar;
                    }
                }
                rVar2 = rVar3;
            }
        }
        return rVar;
    }
}
