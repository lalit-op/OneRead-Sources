package a5;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class s implements d5.d, d5.c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final TreeMap<Integer, s> f150i = new TreeMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double[] f153c;
    public final String[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[][] f154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f157h;

    public s(int i10) {
        this.f156g = i10;
        int i11 = i10 + 1;
        this.f155f = new int[i11];
        this.f152b = new long[i11];
        this.f153c = new double[i11];
        this.d = new String[i11];
        this.f154e = new byte[i11][];
    }

    public static s b(int i10, String str) {
        TreeMap<Integer, s> treeMap = f150i;
        synchronized (treeMap) {
            Map.Entry<Integer, s> entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
            if (entryCeilingEntry == null) {
                s sVar = new s(i10);
                sVar.f151a = str;
                sVar.f157h = i10;
                return sVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            s value = entryCeilingEntry.getValue();
            value.f151a = str;
            value.f157h = i10;
            return value;
        }
    }

    @Override // d5.c
    public final void C(double d, int i10) {
        this.f155f[i10] = 3;
        this.f153c[i10] = d;
    }

    @Override // d5.c
    public final void E(int i10) {
        this.f155f[i10] = 1;
    }

    @Override // d5.d
    public final void a(d5.c cVar) {
        for (int i10 = 1; i10 <= this.f157h; i10++) {
            int i11 = this.f155f[i10];
            if (i11 == 1) {
                cVar.E(i10);
            } else if (i11 == 2) {
                cVar.s(i10, this.f152b[i10]);
            } else if (i11 == 3) {
                cVar.C(this.f153c[i10], i10);
            } else if (i11 == 4) {
                cVar.j(i10, this.d[i10]);
            } else if (i11 == 5) {
                cVar.x(i10, this.f154e[i10]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // d5.d
    public final String h() {
        return this.f151a;
    }

    @Override // d5.c
    public final void j(int i10, String str) {
        this.f155f[i10] = 4;
        this.d[i10] = str;
    }

    public final void m() {
        TreeMap<Integer, s> treeMap = f150i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f156g), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i10 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i10;
                }
            }
        }
    }

    @Override // d5.c
    public final void s(int i10, long j10) {
        this.f155f[i10] = 2;
        this.f152b[i10] = j10;
    }

    @Override // d5.c
    public final void x(int i10, byte[] bArr) {
        this.f155f[i10] = 5;
        this.f154e[i10] = bArr;
    }
}
