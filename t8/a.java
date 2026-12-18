package t8;

import alldocumentreader.office.viewer.filereader.utils.d;
import android.util.SparseArray;
import com.google.android.datatransport.Priority;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseArray<Priority> f16283a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<Priority, Integer> f16284b;

    static {
        HashMap<Priority, Integer> map = new HashMap<>();
        f16284b = map;
        map.put(Priority.DEFAULT, 0);
        map.put(Priority.VERY_LOW, 1);
        map.put(Priority.HIGHEST, 2);
        for (Priority priority : map.keySet()) {
            f16283a.append(f16284b.get(priority).intValue(), priority);
        }
    }

    public static int a(Priority priority) {
        Integer num = f16284b.get(priority);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + priority);
    }

    public static Priority b(int i10) {
        Priority priority = f16283a.get(i10);
        if (priority != null) {
            return priority;
        }
        throw new IllegalArgumentException(d.b("Unknown Priority for value ", i10));
    }
}
