package e0;

import a.m;
import java.io.File;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10472b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f10473c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f10474e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f10477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f10479j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10475f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f10476g = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f10480k = "";

    public static final class a {
        public static d a(File file) {
            long length;
            kotlin.jvm.internal.f.f(file, "file");
            d dVar = new d();
            if (file.isFile()) {
                dVar.f10471a = b(file);
                dVar.f10474e = file.lastModified();
                String name = file.getName();
                kotlin.jvm.internal.f.e(name, "file.name");
                dVar.f10475f = name;
                String path = file.getPath();
                kotlin.jvm.internal.f.e(path, "file.path");
                dVar.f10476g = path;
                length = file.length();
            } else {
                dVar.f10474e = file.lastModified();
                String name2 = file.getName();
                kotlin.jvm.internal.f.e(name2, "file.name");
                dVar.f10475f = name2;
                String path2 = file.getPath();
                kotlin.jvm.internal.f.e(path2, "file.path");
                dVar.f10476g = path2;
                File[] fileArrListFiles = file.listFiles();
                length = fileArrListFiles != null ? fileArrListFiles.length : 0L;
            }
            dVar.f10477h = length;
            return dVar;
        }

        public static int b(File file) {
            kotlin.jvm.internal.f.f(file, "file");
            String name = file.getName();
            kotlin.jvm.internal.f.e(name, "file.name");
            Locale ROOT = Locale.ROOT;
            kotlin.jvm.internal.f.e(ROOT, "ROOT");
            String lowerCase = name.toLowerCase(ROOT);
            kotlin.jvm.internal.f.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            return c(lowerCase);
        }

        public static int c(String fileName) {
            kotlin.jvm.internal.f.f(fileName, "fileName");
            Locale ROOT = Locale.ROOT;
            kotlin.jvm.internal.f.e(ROOT, "ROOT");
            String lowerCase = fileName.toLowerCase(ROOT);
            kotlin.jvm.internal.f.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            String strG = m.G(lowerCase);
            if (m.u(strG, rb.a.f15837l)) {
                return 7;
            }
            if (m.u(strG, rb.a.f15836k)) {
                return 5;
            }
            if (m.u(strG, rb.a.f15835j)) {
                return 1;
            }
            if (m.u(strG, rb.a.f15839n)) {
                return 4;
            }
            if (m.u(strG, rb.a.f15840o)) {
                return 3;
            }
            if (m.u(strG, rb.a.f15838m)) {
                return 2;
            }
            return m.u(strG, rb.a.t) ? 6 : -1;
        }
    }

    public static void g(d dVar, boolean z10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        dVar.getClass();
        if (!z10) {
            jCurrentTimeMillis = 0;
        }
        dVar.f10472b = jCurrentTimeMillis;
    }

    public static void h(d dVar, String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        dVar.f10479j = jCurrentTimeMillis;
        dVar.f10480k = str;
    }

    public final void a(d dVar) {
        this.f10471a = dVar.f10471a;
        this.f10474e = dVar.f10474e;
        this.f10475f = dVar.f10475f;
        this.f10476g = dVar.f10476g;
        this.f10477h = dVar.f10477h;
    }

    public final d b() {
        d dVar = new d();
        dVar.f10471a = this.f10471a;
        dVar.f10472b = this.f10472b;
        dVar.f10473c = this.f10473c;
        dVar.d = this.d;
        dVar.f10474e = this.f10474e;
        dVar.f10475f = this.f10475f;
        dVar.f10476g = this.f10476g;
        dVar.f10477h = this.f10477h;
        dVar.f10478i = this.f10478i;
        return dVar;
    }

    public final int c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        long j11 = (jCurrentTimeMillis - this.f10479j) / 86400000;
        if (j11 <= 0) {
            return 0;
        }
        return (int) j11;
    }

    public final boolean d() {
        return this.f10478i == 1;
    }

    public final boolean e() {
        return this.f10472b > 0;
    }

    public final boolean f() {
        return this.f10478i == 0;
    }

    public final File i() {
        return new File(this.f10476g);
    }

    public final String toString() {
        return "fileType = " + this.f10471a + " fileName = " + this.f10475f + " favoriteTimestamp = " + this.f10472b + " recentOpenTimestamp = " + this.f10473c + " isSelected = " + this.d + " modifiedTimestamp = " + this.f10474e + " fileLength = " + this.f10477h + " filePath = " + this.f10476g + " pwdStatus = " + this.f10478i;
    }
}
