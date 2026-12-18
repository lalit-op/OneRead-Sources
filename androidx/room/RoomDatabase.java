package androidx.room;

import a5.f;
import a5.h;
import a5.m;
import a5.t;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.Looper;
import android.util.Log;
import d5.d;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public volatile d5.a f4169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Executor f4170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d5.b f4171c;
    public final m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public List<b> f4174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantReadWriteLock f4175h = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThreadLocal<Integer> f4176i = new ThreadLocal<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f4177j;

    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        @SuppressLint({"NewApi"})
        public JournalMode resolve(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (activityManager == null || activityManager.isLowRamDevice()) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    public static class a<T extends RoomDatabase> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<T> f4179a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4180b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f4181c;
        public ArrayList<b> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Executor f4182e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Executor f4183f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public d5.b.c f4184g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4185h;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f4188k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public HashSet f4190m;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final JournalMode f4186i = JournalMode.AUTOMATIC;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f4187j = true;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final c f4189l = new c();

        public a(Context context, String str, Class cls) {
            this.f4181c = context;
            this.f4179a = cls;
            this.f4180b = str;
        }

        public final void a(b5.a... aVarArr) {
            if (this.f4190m == null) {
                this.f4190m = new HashSet();
            }
            for (b5.a aVar : aVarArr) {
                this.f4190m.add(Integer.valueOf(aVar.f4714a));
                this.f4190m.add(Integer.valueOf(aVar.f4715b));
            }
            c cVar = this.f4189l;
            cVar.getClass();
            for (b5.a aVar2 : aVarArr) {
                int i10 = aVar2.f4714a;
                HashMap<Integer, TreeMap<Integer, b5.a>> map = cVar.f4191a;
                TreeMap<Integer, b5.a> treeMap = map.get(Integer.valueOf(i10));
                if (treeMap == null) {
                    treeMap = new TreeMap<>();
                    map.put(Integer.valueOf(i10), treeMap);
                }
                int i11 = aVar2.f4715b;
                b5.a aVar3 = treeMap.get(Integer.valueOf(i11));
                if (aVar3 != null) {
                    Log.w("ROOM", "Overriding migration " + aVar3 + " with " + aVar2);
                }
                treeMap.put(Integer.valueOf(i11), aVar2);
            }
        }

        /* JADX WARN: Code duplicated, block: B:21:0x002c  */
        /* JADX WARN: Code duplicated, block: B:25:0x0078  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a2 A[Catch: InstantiationException -> 0x01bd, IllegalAccessException -> 0x01d5, ClassNotFoundException -> 0x01ed, TryCatch #2 {ClassNotFoundException -> 0x01ed, IllegalAccessException -> 0x01d5, InstantiationException -> 0x01bd, blocks: (B:27:0x009a, B:31:0x00b6, B:30:0x00a2), top: B:78:0x009a }] */
        /* JADX WARN: Code duplicated, block: B:34:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:37:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:39:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:40:0x00e8  */
        /* JADX WARN: Code duplicated, block: B:44:0x0118  */
        /* JADX WARN: Code duplicated, block: B:47:0x0134  */
        /* JADX WARN: Code duplicated, block: B:49:0x0141  */
        /* JADX WARN: Code duplicated, block: B:52:0x0153 A[LOOP:2: B:48:0x013f->B:52:0x0153, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:55:0x0159 A[LOOP:1: B:45:0x012e->B:55:0x0159, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:60:0x018f  */
        /* JADX WARN: Code duplicated, block: B:62:0x0195 A[LOOP:3: B:59:0x018d->B:62:0x0195, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:66:0x01b6  */
        /* JADX WARN: Code duplicated, block: B:80:0x0188 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:81:0x0163 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x0156 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x014f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:0x0198 A[SYNTHETIC] */
        /* JADX WARN: Instruction removed from duplicated block: B:30:0x00a2, please report this as an issue */
        @SuppressLint({"RestrictedApi"})
        public final T b() {
            Executor executor;
            d5.b.c cVar;
            androidx.room.a aVar;
            ArrayList<b> arrayList;
            boolean z10;
            JournalMode journalModeResolve;
            Executor executor2;
            String name;
            String canonicalName;
            String str;
            String str2;
            T t;
            t tVar;
            boolean z11;
            BitSet bitSet;
            Iterator<Map.Entry<Class<?>, List<Class<?>>>> it;
            boolean zHasNext;
            List<Object> list;
            int size;
            Class<?> key;
            int size2;
            Context context = this.f4181c;
            if (context == null) {
                throw new IllegalArgumentException("Cannot provide null context for the database.");
            }
            Class<T> cls = this.f4179a;
            if (cls == null) {
                throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
            }
            Executor executor3 = this.f4182e;
            try {
                if (executor3 == null && this.f4183f == null) {
                    executor = n3.a.f14708c;
                    this.f4183f = executor;
                } else {
                    if (executor3 != null && this.f4183f == null) {
                        this.f4183f = executor3;
                    } else if (executor3 == null && (executor = this.f4183f) != null) {
                    }
                    cVar = this.f4184g;
                    if (cVar == null) {
                        cVar = new e5.c();
                    }
                    String str3 = this.f4180b;
                    c cVar2 = this.f4189l;
                    arrayList = this.d;
                    z10 = this.f4185h;
                    journalModeResolve = this.f4186i.resolve(context);
                    executor2 = this.f4182e;
                    aVar = new androidx.room.a(context, str3, cVar, cVar2, arrayList, z10, journalModeResolve, executor2, this.f4183f, this.f4187j, this.f4188k);
                    name = cls.getPackage().getName();
                    canonicalName = cls.getCanonicalName();
                    if (!name.isEmpty()) {
                        canonicalName = canonicalName.substring(name.length() + 1);
                    }
                    str = canonicalName.replace('.', '_') + "_Impl";
                    if (name.isEmpty()) {
                        str2 = str;
                    } else {
                        str2 = name + "." + str;
                    }
                    t = (T) Class.forName(str2, true, cls.getClassLoader()).newInstance();
                    d5.b bVarE = t.e(aVar);
                    t.f4171c = bVarE;
                    tVar = (t) RoomDatabase.k(t.class, bVarE);
                    if (tVar != null) {
                        tVar.f158a = aVar;
                    }
                    if (((f) RoomDatabase.k(f.class, t.f4171c)) == null) {
                        t.d.getClass();
                        throw null;
                    }
                    if (journalModeResolve == JournalMode.WRITE_AHEAD_LOGGING) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    t.f4171c.setWriteAheadLoggingEnabled(z11);
                    t.f4174g = arrayList;
                    t.f4170b = executor2;
                    new ArrayDeque();
                    t.f4172e = z10;
                    t.f4173f = z11;
                    Map<Class<?>, List<Class<?>>> mapF = t.f();
                    bitSet = new BitSet();
                    it = mapF.entrySet().iterator();
                    while (true) {
                        zHasNext = it.hasNext();
                        list = aVar.f4196f;
                        if (zHasNext) {
                            for (size = list.size() - 1; size >= 0; size--) {
                                if (bitSet.get(size)) {
                                    throw new IllegalArgumentException("Unexpected type converter " + list.get(size) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                                }
                            }
                            return t;
                        }
                        Map.Entry<Class<?>, List<Class<?>>> next = it.next();
                        key = next.getKey();
                        for (Class<?> cls2 : next.getValue()) {
                            size2 = list.size() - 1;
                            while (true) {
                                if (size2 >= 0) {
                                    size2 = -1;
                                    break;
                                }
                                if (cls2.isAssignableFrom(list.get(size2).getClass())) {
                                    bitSet.set(size2);
                                    break;
                                }
                                size2--;
                            }
                            if (size2 >= 0) {
                                throw new IllegalArgumentException("A required type converter (" + cls2 + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                            }
                            t.f4177j.put(cls2, list.get(size2));
                        }
                    }
                }
                if (name.isEmpty()) {
                    str2 = str;
                } else {
                    str2 = name + "." + str;
                }
                t = (T) Class.forName(str2, true, cls.getClassLoader()).newInstance();
                d5.b bVarE2 = t.e(aVar);
                t.f4171c = bVarE2;
                tVar = (t) RoomDatabase.k(t.class, bVarE2);
                if (tVar != null) {
                    tVar.f158a = aVar;
                }
                if (((f) RoomDatabase.k(f.class, t.f4171c)) == null) {
                    t.d.getClass();
                    throw null;
                }
                if (journalModeResolve == JournalMode.WRITE_AHEAD_LOGGING) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                t.f4171c.setWriteAheadLoggingEnabled(z11);
                t.f4174g = arrayList;
                t.f4170b = executor2;
                new ArrayDeque();
                t.f4172e = z10;
                t.f4173f = z11;
                Map<Class<?>, List<Class<?>>> mapF2 = t.f();
                bitSet = new BitSet();
                it = mapF2.entrySet().iterator();
                while (true) {
                    zHasNext = it.hasNext();
                    list = aVar.f4196f;
                    if (zHasNext) {
                        while (size >= 0) {
                            if (bitSet.get(size)) {
                                throw new IllegalArgumentException("Unexpected type converter " + list.get(size) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                            }
                        }
                        return t;
                    }
                    Map.Entry<Class<?>, List<Class<?>>> next2 = it.next();
                    key = next2.getKey();
                    while (r3.hasNext()) {
                        size2 = list.size() - 1;
                        while (true) {
                            if (size2 >= 0) {
                                size2 = -1;
                                break;
                            }
                            if (cls2.isAssignableFrom(list.get(size2).getClass())) {
                                bitSet.set(size2);
                                break;
                            }
                            size2--;
                        }
                        if (size2 >= 0) {
                            throw new IllegalArgumentException("A required type converter (" + cls2 + ") for " + key.getCanonicalName() + " is missing in the database configuration.");
                        }
                        t.f4177j.put(cls2, list.get(size2));
                    }
                }
            } catch (ClassNotFoundException unused) {
                throw new RuntimeException("cannot find implementation for " + cls.getCanonicalName() + ". " + str + " does not exist");
            } catch (IllegalAccessException unused2) {
                throw new RuntimeException("Cannot access the constructor" + cls.getCanonicalName());
            } catch (InstantiationException unused3) {
                throw new RuntimeException("Failed to create an instance of " + cls.getCanonicalName());
            }
            this.f4182e = executor;
            cVar = this.f4184g;
            if (cVar == null) {
                cVar = new e5.c();
            }
            String str4 = this.f4180b;
            c cVar3 = this.f4189l;
            arrayList = this.d;
            z10 = this.f4185h;
            journalModeResolve = this.f4186i.resolve(context);
            executor2 = this.f4182e;
            aVar = new androidx.room.a(context, str4, cVar, cVar3, arrayList, z10, journalModeResolve, executor2, this.f4183f, this.f4187j, this.f4188k);
            name = cls.getPackage().getName();
            canonicalName = cls.getCanonicalName();
            if (!name.isEmpty()) {
                canonicalName = canonicalName.substring(name.length() + 1);
            }
            str = canonicalName.replace('.', '_') + "_Impl";
        }
    }

    public static abstract class b {
        public void a(e5.a aVar) {
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<Integer, TreeMap<Integer, b5.a>> f4191a = new HashMap<>();
    }

    public RoomDatabase() {
        Collections.synchronizedMap(new HashMap());
        this.d = d();
        this.f4177j = new HashMap();
    }

    public static Object k(Class cls, d5.b bVar) {
        if (cls.isInstance(bVar)) {
            return bVar;
        }
        if (bVar instanceof h) {
            return k(cls, ((h) bVar).getDelegate());
        }
        return null;
    }

    public final void a() {
        if (this.f4172e) {
            return;
        }
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public final void b() {
        if (!this.f4171c.y().F() && this.f4176i.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        }
    }

    @Deprecated
    public final void c() {
        a();
        a();
        d5.a aVarY = this.f4171c.y();
        this.d.c(aVarY);
        if (aVarY.L()) {
            aVarY.w();
        } else {
            aVarY.c();
        }
    }

    public abstract m d();

    public abstract d5.b e(androidx.room.a aVar);

    public Map<Class<?>, List<Class<?>>> f() {
        return Collections.emptyMap();
    }

    public final void g() {
        this.f4171c.y().z();
        if (this.f4171c.y().F()) {
            return;
        }
        m mVar = this.d;
        if (mVar.d.compareAndSet(false, true)) {
            mVar.f133c.f4170b.execute(mVar.f138i);
        }
    }

    public final void h(e5.a aVar) {
        m mVar = this.d;
        synchronized (mVar) {
            if (mVar.f134e) {
                Log.e("ROOM", "Invalidation tracker is initialized twice :/.");
            } else {
                aVar.i("PRAGMA temp_store = MEMORY;");
                aVar.i("PRAGMA recursive_triggers='ON';");
                aVar.i("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                mVar.c(aVar);
                mVar.f135f = aVar.l("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");
                mVar.f134e = true;
            }
        }
    }

    public final Cursor i(d dVar) {
        a();
        b();
        return this.f4171c.y().U(dVar);
    }

    @Deprecated
    public final void j() {
        this.f4171c.y().t();
    }
}
