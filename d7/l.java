package d7;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class l implements j {
    public static final Bitmap.Config[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Bitmap.Config[] f10246e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Bitmap.Config[] f10247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Bitmap.Config[] f10248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Bitmap.Config[] f10249h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f10250a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f<b, Bitmap> f10251b = new f<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f10252c = new HashMap();

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f10253a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f10253a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10253a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10253a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10253a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class b implements k {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c f10254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f10255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Bitmap.Config f10256c;

        public b(c cVar) {
            this.f10254a = cVar;
        }

        @Override // d7.k
        public final void a() {
            this.f10254a.c(this);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f10255b == bVar.f10255b && w7.j.a(this.f10256c, bVar.f10256c);
        }

        public final int hashCode() {
            int i10 = this.f10255b * 31;
            Bitmap.Config config = this.f10256c;
            return i10 + (config != null ? config.hashCode() : 0);
        }

        public final String toString() {
            return l.c(this.f10255b, this.f10256c);
        }
    }

    public static class c extends i6.k {
        public c() {
            super(1);
        }

        @Override // i6.k
        public final k a() {
            return new b(this);
        }
    }

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        d = configArr;
        f10246e = configArr;
        f10247f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f10248g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f10249h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String c(int i10, Bitmap.Config config) {
        return "[" + i10 + "](" + config + ")";
    }

    public final void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num2 = navigableMapD.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapD.remove(num);
                return;
            } else {
                navigableMapD.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + e(bitmap) + ", this: " + this);
    }

    public final Bitmap b(int i10, int i11, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iB = w7.j.b(i10, i11, config);
        c cVar = this.f10250a;
        b bVar = (b) cVar.b();
        bVar.f10255b = iB;
        bVar.f10256c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i12 = a.f10253a[config.ordinal()];
            if (i12 == 1) {
                configArr = d;
            } else if (i12 == 2) {
                configArr = f10247f;
            } else if (i12 != 3) {
                configArr = i12 != 4 ? new Bitmap.Config[]{config} : f10249h;
            } else {
                configArr = f10248g;
            }
        } else {
            configArr = f10246e;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer numCeilingKey = d(config2).ceilingKey(Integer.valueOf(iB));
            if (numCeilingKey != null && numCeilingKey.intValue() <= iB * 8) {
                if (numCeilingKey.intValue() == iB && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                cVar.c(bVar);
                int iIntValue = numCeilingKey.intValue();
                bVar = (b) cVar.b();
                bVar.f10255b = iIntValue;
                bVar.f10256c = config2;
                break;
            }
        }
        Bitmap bitmapA = this.f10251b.a(bVar);
        if (bitmapA != null) {
            a(Integer.valueOf(bVar.f10255b), bitmapA);
            bitmapA.reconfigure(i10, i11, config);
        }
        return bitmapA;
    }

    public final NavigableMap<Integer, Integer> d(Bitmap.Config config) {
        HashMap map = this.f10252c;
        NavigableMap<Integer, Integer> navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final String e(Bitmap bitmap) {
        return c(w7.j.c(bitmap), bitmap.getConfig());
    }

    public final void f(Bitmap bitmap) {
        int iC = w7.j.c(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        b bVar = (b) this.f10250a.b();
        bVar.f10255b = iC;
        bVar.f10256c = config;
        this.f10251b.b(bVar, bitmap);
        NavigableMap<Integer, Integer> navigableMapD = d(bitmap.getConfig());
        Integer num = navigableMapD.get(Integer.valueOf(bVar.f10255b));
        navigableMapD.put(Integer.valueOf(bVar.f10255b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbH = a.a.h("SizeConfigStrategy{groupedMap=");
        sbH.append(this.f10251b);
        sbH.append(", sortedSizes=(");
        HashMap map = this.f10252c;
        for (Map.Entry entry : map.entrySet()) {
            sbH.append(entry.getKey());
            sbH.append('[');
            sbH.append(entry.getValue());
            sbH.append("], ");
        }
        if (!map.isEmpty()) {
            sbH.replace(sbH.length() - 2, sbH.length(), "");
        }
        sbH.append(")}");
        return sbH.toString();
    }
}
