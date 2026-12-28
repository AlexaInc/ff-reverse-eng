package j3;

/* loaded from: /home/user/ff_apk/classes.dex */
final class W extends android.database.sqlite.SQLiteOpenHelper {

    /* renamed from: c, reason: collision with root package name */
    private static final java.lang.String f25954c = "INSERT INTO global_log_event_state VALUES (" + java.lang.System.currentTimeMillis() + ")";

    /* renamed from: d, reason: collision with root package name */
    static int f25955d = 7;

    /* renamed from: e, reason: collision with root package name */
    private static final j3.W.a f25956e;

    /* renamed from: f, reason: collision with root package name */
    private static final j3.W.a f25957f;

    /* renamed from: g, reason: collision with root package name */
    private static final j3.W.a f25958g;

    /* renamed from: h, reason: collision with root package name */
    private static final j3.W.a f25959h;

    /* renamed from: i, reason: collision with root package name */
    private static final j3.W.a f25960i;

    /* renamed from: j, reason: collision with root package name */
    private static final j3.W.a f25961j;

    /* renamed from: k, reason: collision with root package name */
    private static final j3.W.a f25962k;

    /* renamed from: l, reason: collision with root package name */
    private static final java.util.List f25963l;

    /* renamed from: a, reason: collision with root package name */
    private final int f25964a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f25965b;

    public interface a {
        void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase);
    }

    static {
        j3.W.a aVar = new j3.W.a() { // from class: j3.O
            @Override // j3.W.a
            public final void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                j3.W.a(sQLiteDatabase);
            }
        };
        f25956e = aVar;
        j3.W.a aVar2 = new j3.W.a() { // from class: j3.P
            @Override // j3.W.a
            public final void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                j3.W.f(sQLiteDatabase);
            }
        };
        f25957f = aVar2;
        j3.W.a aVar3 = new j3.W.a() { // from class: j3.Q
            @Override // j3.W.a
            public final void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f25958g = aVar3;
        j3.W.a aVar4 = new j3.W.a() { // from class: j3.S
            @Override // j3.W.a
            public final void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                j3.W.g(sQLiteDatabase);
            }
        };
        f25959h = aVar4;
        j3.W.a aVar5 = new j3.W.a() { // from class: j3.T
            @Override // j3.W.a
            public final void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                j3.W.d(sQLiteDatabase);
            }
        };
        f25960i = aVar5;
        j3.W.a aVar6 = new j3.W.a() { // from class: j3.U
            @Override // j3.W.a
            public final void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        f25961j = aVar6;
        j3.W.a aVar7 = new j3.W.a() { // from class: j3.V
            @Override // j3.W.a
            public final void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
                j3.W.b(sQLiteDatabase);
            }
        };
        f25962k = aVar7;
        f25963l = java.util.Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    W(android.content.Context context, java.lang.String str, int i9) {
        super(context, str, (android.database.sqlite.SQLiteDatabase.CursorFactory) null, i9);
        this.f25965b = false;
        this.f25964a = i9;
    }

    public static /* synthetic */ void a(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    public static /* synthetic */ void b(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    public static /* synthetic */ void d(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        sQLiteDatabase.execSQL("CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))");
        sQLiteDatabase.execSQL("CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)");
        sQLiteDatabase.execSQL(f25954c);
    }

    public static /* synthetic */ void f(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    public static /* synthetic */ void g(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    private void h(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        if (this.f25965b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    private void i(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i9) {
        h(sQLiteDatabase);
        j(sQLiteDatabase, 0, i9);
    }

    private void j(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        java.util.List list = f25963l;
        if (i10 <= list.size()) {
            while (i9 < i10) {
                ((j3.W.a) f25963l.get(i9)).a(sQLiteDatabase);
                i9++;
            }
            return;
        }
        throw new java.lang.IllegalArgumentException("Migration from " + i9 + " to " + i10 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        this.f25965b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new java.lang.String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        i(sQLiteDatabase, this.f25964a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS log_event_dropped");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS global_log_event_state");
        i(sQLiteDatabase, i10);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(android.database.sqlite.SQLiteDatabase sQLiteDatabase) {
        h(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(android.database.sqlite.SQLiteDatabase sQLiteDatabase, int i9, int i10) {
        h(sQLiteDatabase);
        j(sQLiteDatabase, i9, i10);
    }
}
