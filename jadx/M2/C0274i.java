package M2;

import M2.r;
import com.garena.android.vodka.InterfaceC0788d;
import com.garena.android.vodka.model.VodkaNetConfigs;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.webrtc.MediaConstraints;

/* renamed from: M2.i, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0274i {

    /* renamed from: d, reason: collision with root package name */
    private static final String f1372d = "M2.i";

    /* renamed from: a, reason: collision with root package name */
    private String f1373a;

    /* renamed from: b, reason: collision with root package name */
    private VodkaNetConfigs f1374b;

    /* renamed from: c, reason: collision with root package name */
    private b f1375c;

    /* renamed from: M2.i$a */
    class a implements r.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f1376a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f1377b;

        a(File file, b bVar) {
            this.f1376a = file;
            this.f1377b = bVar;
        }

        @Override // M2.r.a
        public void a(String str) {
            O8.a.h("PcmDumpFiles Upload %s failed: %s", new Object[]{this.f1376a.getName(), P2.f.q(str)});
            C0274i.this.f(this.f1377b, InterfaceC0788d.a.FAILED, str);
        }

        @Override // M2.r.a
        public void b(String str) {
            O8.a.a("PcmDumpFiles Upload %s response: %s", new Object[]{this.f1376a.getName(), P2.f.q(str)});
            C0274i.this.f(this.f1377b, InterfaceC0788d.a.SUCCESS, str);
        }
    }

    /* renamed from: M2.i$b */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        private final List f1379a;

        /* renamed from: b, reason: collision with root package name */
        private r.b f1380b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f1381c;

        private b() {
            this.f1379a = new ArrayList();
        }
    }

    public static /* synthetic */ boolean a(File file) {
        return file != null && file.isFile() && file.getName().endsWith(".pcm");
    }

    private synchronized void d(b bVar, InterfaceC0788d interfaceC0788d) {
        if (bVar != null && interfaceC0788d != null) {
            if (!bVar.f1379a.contains(interfaceC0788d)) {
                bVar.f1379a.add(interfaceC0788d);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(b bVar, InterfaceC0788d.a aVar, String str) {
        synchronized (this) {
            if (bVar != null) {
                try {
                    if (!bVar.f1381c) {
                        bVar.f1381c = true;
                        ArrayList arrayList = new ArrayList(bVar.f1379a);
                        if (this.f1375c == bVar) {
                            this.f1375c = null;
                        }
                        o(arrayList, aVar, str);
                    }
                } finally {
                }
            }
        }
    }

    private synchronized boolean i() {
        boolean z5;
        b bVar = this.f1375c;
        if (bVar != null) {
            z5 = bVar.f1381c ? false : true;
        }
        return z5;
    }

    private File[] l() {
        String str = this.f1373a;
        if (str == null || str.isEmpty()) {
            return new File[0];
        }
        File file = new File(this.f1373a);
        if (!file.exists() || !file.isDirectory()) {
            return new File[0];
        }
        File[] listFiles = file.listFiles(new FileFilter() { // from class: M2.h
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return C0274i.a(file2);
            }
        });
        return listFiles == null ? new File[0] : listFiles;
    }

    private void m(b bVar, InterfaceC0788d.a aVar, String str) {
        synchronized (this) {
            if (bVar != null) {
                if (!bVar.f1381c) {
                    o(new ArrayList(bVar.f1379a), aVar, str);
                }
            }
        }
    }

    private void n(InterfaceC0788d interfaceC0788d, InterfaceC0788d.a aVar, String str) {
        if (interfaceC0788d != null) {
            interfaceC0788d.a(aVar, str);
        }
    }

    private void o(List list, InterfaceC0788d.a aVar, String str) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            n((InterfaceC0788d) it.next(), aVar, str);
        }
    }

    public void c(MediaConstraints mediaConstraints) {
        if (mediaConstraints == null || !j()) {
            return;
        }
        String str = this.f1373a;
        boolean z5 = false;
        if (str == null || str.isEmpty()) {
            O8.a.f(f1372d).o("Local audio track pcm dump disabled because dump dir is empty", new Object[0]);
        } else {
            try {
                File file = new File(this.f1373a);
                if (file.exists() || file.mkdirs()) {
                    z5 = true;
                } else {
                    O8.a.f(f1372d).a("Local audio track create pcm dump fail", new Object[0]);
                }
            } catch (RuntimeException e5) {
                O8.a.f(f1372d).p(e5, "Local audio track create pcm dump fail", new Object[0]);
            }
        }
        mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("AudioPcmDumpEnable", String.valueOf(z5)));
        if (z5) {
            mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("AudioPcmDumpPath", this.f1373a));
        }
    }

    public synchronized boolean e() {
        if (i() && this.f1375c.f1380b != null && !this.f1375c.f1380b.e()) {
            return this.f1375c.f1380b.c();
        }
        this.f1375c = null;
        return false;
    }

    public boolean g() {
        String str = this.f1373a;
        if (str == null || str.isEmpty()) {
            O8.a.f(f1372d).o("deletePcmDumpFiles skipped because pcmDumpDir is empty", new Object[0]);
            return false;
        }
        File file = new File(this.f1373a);
        try {
            if (!file.exists()) {
                return true;
            }
            boolean a5 = P2.e.a(file);
            O8.a.f(f1372d).a("deletePcmDumpFiles %s result=%s", new Object[]{this.f1373a, Boolean.valueOf(a5)});
            return a5;
        } catch (Exception e5) {
            O8.a.f(f1372d).p(e5, "deletePcmDumpFiles %s err", new Object[]{this.f1373a});
            return false;
        }
    }

    public void h(VodkaNetConfigs vodkaNetConfigs, String str) {
        this.f1374b = vodkaNetConfigs;
        this.f1373a = str;
    }

    public boolean j() {
        VodkaNetConfigs vodkaNetConfigs = this.f1374b;
        return vodkaNetConfigs != null && vodkaNetConfigs.isAudioPcmDumpEnable();
    }

    public boolean k() {
        return l().length > 0;
    }

    public synchronized boolean p(String str, String str2, String str3, InterfaceC0788d interfaceC0788d) {
        if (!j()) {
            n(interfaceC0788d, InterfaceC0788d.a.FAILED, "PCM dump is disabled");
            return false;
        }
        if (i()) {
            d(this.f1375c, interfaceC0788d);
            n(interfaceC0788d, InterfaceC0788d.a.STARTED, "PCM dump upload is already in progress");
            return true;
        }
        File[] l5 = l();
        if (l5.length == 0) {
            n(interfaceC0788d, InterfaceC0788d.a.FAILED, "No PCM dump files found");
            return false;
        }
        File file = new File(String.format("%s/%s.zip", this.f1373a, str3));
        b bVar = new b();
        d(bVar, interfaceC0788d);
        this.f1375c = bVar;
        m(bVar, InterfaceC0788d.a.STARTED, "PCM dump upload started: " + file.getName());
        bVar.f1380b = r.h(str, str2, M.g.a(l5), file, new a(file, bVar));
        return true;
    }
}
