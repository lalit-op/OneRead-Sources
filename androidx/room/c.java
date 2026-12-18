package androidx.room;

import a.i;
import a5.l;
import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class c extends d5.b.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.room.a f4201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f4202c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4203e;

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4204a;

        public a(int i10) {
            this.f4204a = i10;
        }

        public abstract void a(e5.a aVar);

        public abstract void b(e5.a aVar);

        public abstract void c();

        public abstract void d(e5.a aVar);

        public abstract void e();

        public abstract void f(e5.a aVar);

        public abstract b g(e5.a aVar);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f4205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4206b;

        public b(boolean z10, String str) {
            this.f4205a = z10;
            this.f4206b = str;
        }
    }

    public c(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.f4204a);
        this.f4201b = aVar;
        this.f4202c = aVar2;
        this.d = str;
        this.f4203e = str2;
    }

    @Override // d5.b.a
    public final void b() {
    }

    @Override // d5.b.a
    public final void c(e5.a aVar) {
        Cursor cursorA = aVar.a("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z10 = false;
            if (cursorA.moveToFirst() && cursorA.getInt(0) == 0) {
                z10 = true;
            }
            cursorA.close();
            a aVar2 = this.f4202c;
            aVar2.a(aVar);
            if (!z10) {
                b bVarG = aVar2.g(aVar);
                if (!bVarG.f4205a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f4206b);
                }
            }
            g(aVar);
            aVar2.c();
        } catch (Throwable th2) {
            cursorA.close();
            throw th2;
        }
    }

    @Override // d5.b.a
    public final void d(e5.a aVar, int i10, int i11) {
        f(aVar, i10, i11);
    }

    @Override // d5.b.a
    public final void e(e5.a aVar) {
        Cursor cursorA = aVar.a("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z10 = cursorA.moveToFirst() && cursorA.getInt(0) != 0;
            cursorA.close();
            a aVar2 = this.f4202c;
            if (z10) {
                Cursor cursorU = aVar.U(new l("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1", (Object) null));
                try {
                    String string = cursorU.moveToFirst() ? cursorU.getString(0) : null;
                    cursorU.close();
                    if (!this.d.equals(string) && !this.f4203e.equals(string)) {
                        throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
                    }
                } catch (Throwable th2) {
                    cursorU.close();
                    throw th2;
                }
            } else {
                b bVarG = aVar2.g(aVar);
                if (!bVarG.f4205a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + bVarG.f4206b);
                }
                aVar2.e();
                g(aVar);
            }
            aVar2.d(aVar);
            this.f4201b = null;
        } catch (Throwable th3) {
            cursorA.close();
            throw th3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:18:0x0035 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007a A[LOOP:1: B:11:0x001f->B:38:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:60:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0078 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:? A[LOOP:2: B:22:0x0044->B:68:?, LOOP_END, SYNTHETIC] */
    @Override // d5.b.a
    public final void f(e5.a aVar, int i10, int i11) {
        List listEmptyList;
        TreeMap<Integer, b5.a> treeMap;
        Set<Integer> setKeySet;
        Iterator<Integer> it;
        int iIntValue;
        boolean z10;
        androidx.room.a aVar2 = this.f4201b;
        a aVar3 = this.f4202c;
        boolean z11 = false;
        if (aVar2 != null) {
            RoomDatabase.c cVar = aVar2.d;
            cVar.getClass();
            if (i10 == i11) {
                listEmptyList = Collections.emptyList();
            } else {
                boolean z12 = i11 > i10;
                ArrayList arrayList = new ArrayList();
                int i12 = i10;
                while (true) {
                    if (z12) {
                        if (i12 < i11) {
                            treeMap = cVar.f4191a.get(Integer.valueOf(i12));
                            if (treeMap != null) {
                                if (z12) {
                                    setKeySet = treeMap.descendingKeySet();
                                } else {
                                    setKeySet = treeMap.keySet();
                                }
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        iIntValue = i12;
                                        z10 = false;
                                        break;
                                    } else {
                                        iIntValue = it.next().intValue();
                                        if (z12 ? !(iIntValue < i11 || iIntValue >= i12) : !(iIntValue > i11 || iIntValue <= i12)) {
                                            arrayList.add(treeMap.get(Integer.valueOf(iIntValue)));
                                            z10 = true;
                                            break;
                                        }
                                    }
                                }
                                if (!z10) {
                                    i12 = iIntValue;
                                }
                            }
                            listEmptyList = null;
                        } else {
                            listEmptyList = arrayList;
                        }
                    } else if (i12 > i11) {
                        treeMap = cVar.f4191a.get(Integer.valueOf(i12));
                        if (treeMap != null) {
                            if (z12) {
                                setKeySet = treeMap.descendingKeySet();
                            } else {
                                setKeySet = treeMap.keySet();
                            }
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    iIntValue = i12;
                                    z10 = false;
                                    break;
                                } else {
                                    iIntValue = it.next().intValue();
                                    if (z12 ? !(iIntValue < i11 || iIntValue >= i12) : !(iIntValue > i11 || iIntValue <= i12)) {
                                        arrayList.add(treeMap.get(Integer.valueOf(iIntValue)));
                                        z10 = true;
                                        break;
                                    }
                                }
                            }
                            if (!z10) {
                                i12 = iIntValue;
                            }
                        }
                        listEmptyList = null;
                    } else {
                        listEmptyList = arrayList;
                    }
                }
            }
            if (listEmptyList != null) {
                aVar3.f(aVar);
                Iterator it2 = listEmptyList.iterator();
                while (it2.hasNext()) {
                    ((b5.a) it2.next()).a(aVar);
                }
                b bVarG = aVar3.g(aVar);
                if (!bVarG.f4205a) {
                    throw new IllegalStateException("Migration didn't properly handle: " + bVarG.f4206b);
                }
                aVar3.e();
                g(aVar);
                z11 = true;
            }
        }
        if (z11) {
            return;
        }
        androidx.room.a aVar4 = this.f4201b;
        if (aVar4 == null || aVar4.a(i10, i11)) {
            throw new IllegalStateException(i.h("A migration from ", i10, " to ", i11, " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
        }
        aVar3.b(aVar);
        aVar3.a(aVar);
    }

    public final void g(e5.a aVar) {
        aVar.i("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        aVar.i("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + this.d + "')");
    }
}
