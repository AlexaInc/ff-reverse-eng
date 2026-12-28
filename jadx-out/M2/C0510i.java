package M2;

/* renamed from: M2.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0510i {

    /* renamed from: d, reason: collision with root package name */
    private static final java.lang.String f2420d = "M2.i";

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f2421a;

    /* renamed from: b, reason: collision with root package name */
    private com.garena.android.vodka.model.VodkaNetConfigs f2422b;

    /* renamed from: c, reason: collision with root package name */
    private M2.C0510i.b f2423c;

    /* renamed from: M2.i$a */
    class a implements M2.r.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.io.File f2424a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ M2.C0510i.b f2425b;

        a(java.io.File file, M2.C0510i.b bVar) {
            this.f2424a = file;
            this.f2425b = bVar;
        }

        @Override // M2.r.a
        public void a(java.lang.String str) {
            O8.a.h("PcmDumpFiles Upload %s failed: %s", this.f2424a.getName(), P2.f.q(str));
            M2.C0510i.this.f(this.f2425b, com.garena.android.vodka.InterfaceC1148d.a.FAILED, str);
        }

        @Override // M2.r.a
        public void b(java.lang.String str) {
            O8.a.a("PcmDumpFiles Upload %s response: %s", this.f2424a.getName(), P2.f.q(str));
            M2.C0510i.this.f(this.f2425b, com.garena.android.vodka.InterfaceC1148d.a.SUCCESS, str);
        }
    }

    /* renamed from: M2.i$b */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.List f2427a;

        /* renamed from: b, reason: collision with root package name */
        private M2.r.b f2428b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f2429c;

        private b() {
            this.f2427a = new java.util.ArrayList();
        }
    }

    public static /* synthetic */ boolean a(java.io.File file) {
        return file != null && file.isFile() && file.getName().endsWith(".pcm");
    }

    private synchronized void d(M2.C0510i.b bVar, com.garena.android.vodka.InterfaceC1148d interfaceC1148d) {
        if (bVar != null && interfaceC1148d != null) {
            if (!bVar.f2427a.contains(interfaceC1148d)) {
                bVar.f2427a.add(interfaceC1148d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(M2.C0510i.b bVar, com.garena.android.vodka.InterfaceC1148d.a aVar, java.lang.String str) {
        synchronized (this) {
            if (bVar != null) {
                try {
                    if (!bVar.f2429c) {
                        bVar.f2429c = true;
                        java.util.ArrayList arrayList = new java.util.ArrayList(bVar.f2427a);
                        if (this.f2423c == bVar) {
                            this.f2423c = null;
                        }
                        o(arrayList, aVar, str);
                    }
                } finally {
                }
            }
        }
    }

    private synchronized boolean i() {
        boolean z9;
        M2.C0510i.b bVar = this.f2423c;
        if (bVar != null) {
            z9 = bVar.f2429c ? false : true;
        }
        return z9;
    }

    private java.io.File[] l() {
        java.lang.String str = this.f2421a;
        if (str == null || str.isEmpty()) {
            return new java.io.File[0];
        }
        java.io.File file = new java.io.File(this.f2421a);
        if (!file.exists() || !file.isDirectory()) {
            return new java.io.File[0];
        }
        java.io.File[] listFiles = file.listFiles(new java.io.FileFilter() { // from class: M2.h
            @Override // java.io.FileFilter
            public final boolean accept(java.io.File file2) {
                return M2.C0510i.a(file2);
            }
        });
        return listFiles == null ? new java.io.File[0] : listFiles;
    }

    private void m(M2.C0510i.b bVar, com.garena.android.vodka.InterfaceC1148d.a aVar, java.lang.String str) {
        synchronized (this) {
            if (bVar != null) {
                if (!bVar.f2429c) {
                    o(new java.util.ArrayList(bVar.f2427a), aVar, str);
                }
            }
        }
    }

    private void n(com.garena.android.vodka.InterfaceC1148d interfaceC1148d, com.garena.android.vodka.InterfaceC1148d.a aVar, java.lang.String str) {
        if (interfaceC1148d != null) {
            interfaceC1148d.a(aVar, str);
        }
    }

    private void o(java.util.List list, com.garena.android.vodka.InterfaceC1148d.a aVar, java.lang.String str) {
        if (list == null) {
            return;
        }
        java.util.Iterator it = list.iterator();
        while (it.hasNext()) {
            n((com.garena.android.vodka.InterfaceC1148d) it.next(), aVar, str);
        }
    }

    public void c(org.webrtc.MediaConstraints mediaConstraints) {
        if (mediaConstraints == null || !j()) {
            return;
        }
        java.lang.String str = this.f2421a;
        boolean z9 = false;
        if (str == null || str.isEmpty()) {
            O8.a.f(f2420d).o("Local audio track pcm dump disabled because dump dir is empty", new java.lang.Object[0]);
        } else {
            try {
                java.io.File file = new java.io.File(this.f2421a);
                if (file.exists() || file.mkdirs()) {
                    z9 = true;
                } else {
                    O8.a.f(f2420d).a("Local audio track create pcm dump fail", new java.lang.Object[0]);
                }
            } catch (java.lang.RuntimeException e9) {
                O8.a.f(f2420d).p(e9, "Local audio track create pcm dump fail", new java.lang.Object[0]);
            }
        }
        mediaConstraints.mandatory.add(new org.webrtc.MediaConstraints.KeyValuePair("AudioPcmDumpEnable", java.lang.String.valueOf(z9)));
        if (z9) {
            mediaConstraints.mandatory.add(new org.webrtc.MediaConstraints.KeyValuePair("AudioPcmDumpPath", this.f2421a));
        }
    }

    public synchronized boolean e() {
        if (i() && this.f2423c.f2428b != null && !this.f2423c.f2428b.e()) {
            return this.f2423c.f2428b.c();
        }
        this.f2423c = null;
        return false;
    }

    public boolean g() {
        java.lang.String str = this.f2421a;
        if (str == null || str.isEmpty()) {
            O8.a.f(f2420d).o("deletePcmDumpFiles skipped because pcmDumpDir is empty", new java.lang.Object[0]);
            return false;
        }
        java.io.File file = new java.io.File(this.f2421a);
        try {
            if (!file.exists()) {
                return true;
            }
            boolean a9 = P2.e.a(file);
            O8.a.f(f2420d).a("deletePcmDumpFiles %s result=%s", this.f2421a, java.lang.Boolean.valueOf(a9));
            return a9;
        } catch (java.lang.Exception e9) {
            O8.a.f(f2420d).p(e9, "deletePcmDumpFiles %s err", this.f2421a);
            return false;
        }
    }

    public void h(com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs, java.lang.String str) {
        this.f2422b = vodkaNetConfigs;
        this.f2421a = str;
    }

    public boolean j() {
        com.garena.android.vodka.model.VodkaNetConfigs vodkaNetConfigs = this.f2422b;
        return vodkaNetConfigs != null && vodkaNetConfigs.isAudioPcmDumpEnable();
    }

    public boolean k() {
        return l().length > 0;
    }

    public synchronized boolean p(java.lang.String str, java.lang.String str2, java.lang.String str3, com.garena.android.vodka.InterfaceC1148d interfaceC1148d) {
        if (!j()) {
            n(interfaceC1148d, com.garena.android.vodka.InterfaceC1148d.a.FAILED, "PCM dump is disabled");
            return false;
        }
        if (i()) {
            d(this.f2423c, interfaceC1148d);
            n(interfaceC1148d, com.garena.android.vodka.InterfaceC1148d.a.STARTED, "PCM dump upload is already in progress");
            return true;
        }
        java.io.File[] l9 = l();
        if (l9.length == 0) {
            n(interfaceC1148d, com.garena.android.vodka.InterfaceC1148d.a.FAILED, "No PCM dump files found");
            return false;
        }
        java.io.File file = new java.io.File(java.lang.String.format("%s/%s.zip", this.f2421a, str3));
        M2.C0510i.b bVar = new M2.C0510i.b();
        d(bVar, interfaceC1148d);
        this.f2423c = bVar;
        m(bVar, com.garena.android.vodka.InterfaceC1148d.a.STARTED, "PCM dump upload started: " + file.getName());
        bVar.f2428b = M2.r.h(str, str2, M.g.a(l9), file, new M2.C0510i.a(file, bVar));
        return true;
    }
}
