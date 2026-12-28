package com.google.firebase.components;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class c {

    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final q5.c f21859a;

        /* renamed from: b, reason: collision with root package name */
        private final java.util.Set f21860b = new java.util.HashSet();

        /* renamed from: c, reason: collision with root package name */
        private final java.util.Set f21861c = new java.util.HashSet();

        b(q5.c cVar) {
            this.f21859a = cVar;
        }

        void a(com.google.firebase.components.c.b bVar) {
            this.f21860b.add(bVar);
        }

        void b(com.google.firebase.components.c.b bVar) {
            this.f21861c.add(bVar);
        }

        q5.c c() {
            return this.f21859a;
        }

        java.util.Set d() {
            return this.f21860b;
        }

        boolean e() {
            return this.f21860b.isEmpty();
        }

        boolean f() {
            return this.f21861c.isEmpty();
        }

        void g(com.google.firebase.components.c.b bVar) {
            this.f21861c.remove(bVar);
        }
    }

    /* renamed from: com.google.firebase.components.c$c, reason: collision with other inner class name */
    private static class C0271c {

        /* renamed from: a, reason: collision with root package name */
        private final q5.t f21862a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f21863b;

        public boolean equals(java.lang.Object obj) {
            if (obj instanceof com.google.firebase.components.c.C0271c) {
                com.google.firebase.components.c.C0271c c0271c = (com.google.firebase.components.c.C0271c) obj;
                if (c0271c.f21862a.equals(this.f21862a) && c0271c.f21863b == this.f21863b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f21862a.hashCode() ^ 1000003) * 1000003) ^ java.lang.Boolean.valueOf(this.f21863b).hashCode();
        }

        private C0271c(q5.t tVar, boolean z9) {
            this.f21862a = tVar;
            this.f21863b = z9;
        }
    }

    static void a(java.util.List list) {
        java.util.Set<com.google.firebase.components.c.b> c9 = c(list);
        java.util.Set b9 = b(c9);
        int i9 = 0;
        while (!b9.isEmpty()) {
            com.google.firebase.components.c.b bVar = (com.google.firebase.components.c.b) b9.iterator().next();
            b9.remove(bVar);
            i9++;
            for (com.google.firebase.components.c.b bVar2 : bVar.d()) {
                bVar2.g(bVar);
                if (bVar2.f()) {
                    b9.add(bVar2);
                }
            }
        }
        if (i9 == list.size()) {
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        for (com.google.firebase.components.c.b bVar3 : c9) {
            if (!bVar3.f() && !bVar3.e()) {
                arrayList.add(bVar3.c());
            }
        }
        throw new q5.o(arrayList);
    }

    private static java.util.Set b(java.util.Set set) {
        java.util.HashSet hashSet = new java.util.HashSet();
        java.util.Iterator it = set.iterator();
        while (it.hasNext()) {
            com.google.firebase.components.c.b bVar = (com.google.firebase.components.c.b) it.next();
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static java.util.Set c(java.util.List list) {
        java.util.Set<com.google.firebase.components.c.b> set;
        java.util.HashMap hashMap = new java.util.HashMap(list.size());
        java.util.Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                java.util.Iterator it2 = hashMap.values().iterator();
                while (it2.hasNext()) {
                    for (com.google.firebase.components.c.b bVar : (java.util.Set) it2.next()) {
                        for (q5.n nVar : bVar.c().g()) {
                            if (nVar.e() && (set = (java.util.Set) hashMap.get(new com.google.firebase.components.c.C0271c(nVar.c(), nVar.g()))) != null) {
                                for (com.google.firebase.components.c.b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                java.util.HashSet hashSet = new java.util.HashSet();
                java.util.Iterator it3 = hashMap.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((java.util.Set) it3.next());
                }
                return hashSet;
            }
            q5.c cVar = (q5.c) it.next();
            com.google.firebase.components.c.b bVar3 = new com.google.firebase.components.c.b(cVar);
            for (q5.t tVar : cVar.j()) {
                com.google.firebase.components.c.C0271c c0271c = new com.google.firebase.components.c.C0271c(tVar, !cVar.p());
                if (!hashMap.containsKey(c0271c)) {
                    hashMap.put(c0271c, new java.util.HashSet());
                }
                java.util.Set set2 = (java.util.Set) hashMap.get(c0271c);
                if (!set2.isEmpty() && !c0271c.f21863b) {
                    throw new java.lang.IllegalArgumentException(java.lang.String.format("Multiple components provide %s.", tVar));
                }
                set2.add(bVar3);
            }
        }
    }
}
