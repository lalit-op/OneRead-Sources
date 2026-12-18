package a5;

import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends u {
    public /* synthetic */ i(RoomDatabase roomDatabase) {
        super(roomDatabase);
    }

    public abstract void d(d5.e eVar, Object obj);

    public final void e(ArrayList arrayList) {
        d5.e eVarA = a();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d(eVarA, it.next());
                eVarA.k();
            }
            c(eVarA);
        } catch (Throwable th2) {
            c(eVarA);
            throw th2;
        }
    }

    public final void f(Object obj) {
        d5.e eVarA = a();
        try {
            d(eVarA, obj);
            eVarA.T();
        } finally {
            c(eVarA);
        }
    }

    public final long g(Object obj) {
        d5.e eVarA = a();
        try {
            d(eVarA, obj);
            return eVarA.T();
        } finally {
            c(eVarA);
        }
    }

    public final ArrayList h(Collection collection) {
        d5.e eVarA = a();
        try {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator it = collection.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                d(eVarA, it.next());
                arrayList.add(i10, Long.valueOf(eVarA.T()));
                i10++;
            }
            c(eVarA);
            return arrayList;
        } catch (Throwable th2) {
            c(eVarA);
            throw th2;
        }
    }
}
