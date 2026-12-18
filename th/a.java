package th;

import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap<Integer, ArrayList<vh.a>> f16348a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap<Integer, ArrayList<vh.a>> f16349b = new HashMap<>();

    public static ArrayList<vh.a> a(int i10) {
        return f16348a.get(Integer.valueOf(i10));
    }

    public static ArrayList<vh.a> b(int i10) {
        return f16349b.get(Integer.valueOf(i10));
    }
}
