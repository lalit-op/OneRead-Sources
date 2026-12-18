package f5;

import android.content.Context;
import android.os.Trace;
import androidx.startup.StartupException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import q5.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static volatile a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f11052e = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f11055c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f11054b = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f11053a = new HashMap();

    public a(Context context) {
        this.f11055c = context.getApplicationContext();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001f A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:24:0x0067, B:25:0x006c, B:26:0x006d, B:30:0x0077, B:31:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:22:0x0058), top: B:41:0x0009, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x003a A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:22:0x0058), top: B:39:0x0022, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: all -> 0x0056, TryCatch #1 {all -> 0x0056, blocks: (B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:22:0x0058), top: B:39:0x0022, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x006d A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:24:0x0067, B:25:0x006c, B:26:0x006d, B:30:0x0077, B:31:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:22:0x0058), top: B:41:0x0009, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0077 A[Catch: all -> 0x008c, TRY_ENTER, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:24:0x0067, B:25:0x006c, B:26:0x006d, B:30:0x0077, B:31:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:22:0x0058), top: B:41:0x0009, outer: #0, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x003e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0017 A[Catch: all -> 0x008c, TryCatch #2 {all -> 0x008c, blocks: (B:6:0x0009, B:7:0x0010, B:9:0x0017, B:11:0x001f, B:24:0x0067, B:25:0x006c, B:26:0x006d, B:30:0x0077, B:31:0x008b, B:12:0x0022, B:14:0x003a, B:15:0x003e, B:17:0x0044, B:19:0x0052, B:22:0x0058), top: B:41:0x0009, outer: #0, inners: #1 }] */
    public final void a(Class cls, HashSet hashSet) {
        List<Class<? extends b<?>>> listA;
        synchronized (f11052e) {
            if (i5.a.a()) {
                try {
                    Trace.beginSection(cls.getSimpleName());
                    if (!hashSet.contains(cls)) {
                        throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
                    }
                    if (this.f11053a.containsKey(cls)) {
                        this.f11053a.get(cls);
                    } else {
                        hashSet.add(cls);
                        try {
                            b bVar = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                            listA = bVar.a();
                            if (!listA.isEmpty()) {
                                for (Class<? extends b<?>> cls2 : listA) {
                                    if (!this.f11053a.containsKey(cls2)) {
                                        a(cls2, hashSet);
                                    }
                                }
                            }
                            j jVarB = bVar.b(this.f11055c);
                            hashSet.remove(cls);
                            this.f11053a.put(cls, jVarB);
                        } catch (Throwable th2) {
                            throw new StartupException(th2);
                        }
                    }
                    Trace.endSection();
                } catch (Throwable th3) {
                    Trace.endSection();
                    throw th3;
                }
            } else {
                if (!hashSet.contains(cls)) {
                    throw new IllegalStateException(String.format("Cannot initialize %s. Cycle detected.", cls.getName()));
                }
                if (this.f11053a.containsKey(cls)) {
                    hashSet.add(cls);
                    b bVar2 = (b) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    listA = bVar2.a();
                    if (!listA.isEmpty()) {
                        while (r2.hasNext()) {
                            if (!this.f11053a.containsKey(cls2)) {
                                a(cls2, hashSet);
                            }
                        }
                    }
                    j jVarB2 = bVar2.b(this.f11055c);
                    hashSet.remove(cls);
                    this.f11053a.put(cls, jVarB2);
                } else {
                    this.f11053a.get(cls);
                }
                Trace.endSection();
            }
            throw th;
        }
    }
}
