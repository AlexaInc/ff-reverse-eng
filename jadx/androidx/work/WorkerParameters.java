package androidx.work;

import P0.E;
import P0.InterfaceC0290k;
import P0.P;
import android.net.Network;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class WorkerParameters {

    /* renamed from: a, reason: collision with root package name */
    private UUID f8675a;

    /* renamed from: b, reason: collision with root package name */
    private b f8676b;

    /* renamed from: c, reason: collision with root package name */
    private Set f8677c;

    /* renamed from: d, reason: collision with root package name */
    private a f8678d;

    /* renamed from: e, reason: collision with root package name */
    private int f8679e;

    /* renamed from: f, reason: collision with root package name */
    private Executor f8680f;

    /* renamed from: g, reason: collision with root package name */
    private CoroutineContext f8681g;

    /* renamed from: h, reason: collision with root package name */
    private a1.c f8682h;

    /* renamed from: i, reason: collision with root package name */
    private P f8683i;

    /* renamed from: j, reason: collision with root package name */
    private E f8684j;

    /* renamed from: k, reason: collision with root package name */
    private InterfaceC0290k f8685k;

    /* renamed from: l, reason: collision with root package name */
    private int f8686l;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public List f8687a;

        /* renamed from: b, reason: collision with root package name */
        public List f8688b;

        /* renamed from: c, reason: collision with root package name */
        public Network f8689c;

        public a() {
            List list = Collections.EMPTY_LIST;
            this.f8687a = list;
            this.f8688b = list;
        }
    }

    public WorkerParameters(UUID uuid, b bVar, Collection collection, a aVar, int i5, int i6, Executor executor, CoroutineContext coroutineContext, a1.c cVar, P p5, E e5, InterfaceC0290k interfaceC0290k) {
        this.f8675a = uuid;
        this.f8676b = bVar;
        this.f8677c = new HashSet(collection);
        this.f8678d = aVar;
        this.f8679e = i5;
        this.f8686l = i6;
        this.f8680f = executor;
        this.f8681g = coroutineContext;
        this.f8682h = cVar;
        this.f8683i = p5;
        this.f8684j = e5;
        this.f8685k = interfaceC0290k;
    }

    public Executor a() {
        return this.f8680f;
    }

    public InterfaceC0290k b() {
        return this.f8685k;
    }

    public UUID c() {
        return this.f8675a;
    }

    public b d() {
        return this.f8676b;
    }

    public a1.c e() {
        return this.f8682h;
    }

    public CoroutineContext f() {
        return this.f8681g;
    }

    public P g() {
        return this.f8683i;
    }
}
