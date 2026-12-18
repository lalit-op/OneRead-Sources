package y6;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f18928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f18929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f18930c;
    public final File d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f18932f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BufferedWriter f18935i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18937k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f18934h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap<String, d> f18936j = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f18938l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ThreadPoolExecutor f18939m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CallableC0221a f18940n = new CallableC0221a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f18931e = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f18933g = 1;

    /* JADX INFO: renamed from: y6.a$a, reason: collision with other inner class name */
    public class CallableC0221a implements Callable<Void> {
        public CallableC0221a() {
        }

        @Override // java.util.concurrent.Callable
        public final Void call() {
            synchronized (a.this) {
                a aVar = a.this;
                if (aVar.f18935i != null) {
                    aVar.P();
                    if (a.this.u()) {
                        a.this.M();
                        a.this.f18937k = 0;
                    }
                }
            }
            return null;
        }
    }

    public static final class b implements ThreadFactory {
        @Override // java.util.concurrent.ThreadFactory
        public final synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }
    }

    public final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d f18942a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f18943b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f18944c;

        public c(d dVar) {
            this.f18942a = dVar;
            this.f18943b = dVar.f18948e ? null : new boolean[a.this.f18933g];
        }

        public final void a() {
            a.a(a.this, this, false);
        }

        public final File b() {
            File file;
            synchronized (a.this) {
                d dVar = this.f18942a;
                if (dVar.f18949f != this) {
                    throw new IllegalStateException();
                }
                if (!dVar.f18948e) {
                    this.f18943b[0] = true;
                }
                file = dVar.d[0];
                a.this.f18928a.mkdirs();
            }
            return file;
        }
    }

    public final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f18945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long[] f18946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final File[] f18947c;
        public final File[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f18948e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public c f18949f;

        public d(String str) {
            this.f18945a = str;
            int i10 = a.this.f18933g;
            this.f18946b = new long[i10];
            this.f18947c = new File[i10];
            this.d = new File[i10];
            StringBuilder sb2 = new StringBuilder(str);
            sb2.append('.');
            int length = sb2.length();
            for (int i11 = 0; i11 < a.this.f18933g; i11++) {
                sb2.append(i11);
                File[] fileArr = this.f18947c;
                String string = sb2.toString();
                File file = a.this.f18928a;
                fileArr[i11] = new File(file, string);
                sb2.append(".tmp");
                this.d[i11] = new File(file, sb2.toString());
                sb2.setLength(length);
            }
        }

        public final String a() {
            StringBuilder sb2 = new StringBuilder();
            for (long j10 : this.f18946b) {
                sb2.append(' ');
                sb2.append(j10);
            }
            return sb2.toString();
        }
    }

    public final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final File[] f18951a;

        public e(File[] fileArr) {
            this.f18951a = fileArr;
        }
    }

    public a(File file, long j10) {
        this.f18928a = file;
        this.f18929b = new File(file, "journal");
        this.f18930c = new File(file, "journal.tmp");
        this.d = new File(file, "journal.bkp");
        this.f18932f = j10;
    }

    public static a D(File file, long j10) throws IOException {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                N(file2, file3, false);
            }
        }
        a aVar = new a(file, j10);
        if (aVar.f18929b.exists()) {
            try {
                aVar.I();
                aVar.G();
                return aVar;
            } catch (IOException e4) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e4.getMessage() + ", removing");
                aVar.close();
                y6.c.a(aVar.f18928a);
            }
        }
        file.mkdirs();
        a aVar2 = new a(file, j10);
        aVar2.M();
        return aVar2;
    }

    public static void N(File file, File file2, boolean z10) throws IOException {
        if (z10) {
            h(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0049 A[Catch: all -> 0x00f8, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x004f A[Catch: all -> 0x00f8, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0055 A[Catch: all -> 0x00f8, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x00f8, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0087 A[Catch: all -> 0x00f8, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac A[Catch: all -> 0x00f8, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7 A[Catch: all -> 0x00f8, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00e9 A[Catch: all -> 0x00f8, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:7:0x000a, B:10:0x000f, B:12:0x0013, B:14:0x0019, B:16:0x0023, B:17:0x0028, B:18:0x002b, B:19:0x0044, B:20:0x0045, B:22:0x0049, B:24:0x004f, B:26:0x0055, B:28:0x0072, B:27:0x006f, B:29:0x0075, B:31:0x0087, B:33:0x00ac, B:35:0x00d6, B:37:0x00e3, B:39:0x00e9, B:34:0x00b7, B:42:0x00f2, B:43:0x00f7), top: B:47:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0072 A[SYNTHETIC] */
    public static void a(a aVar, c cVar, boolean z10) {
        File file;
        synchronized (aVar) {
            d dVar = cVar.f18942a;
            if (dVar.f18949f != cVar) {
                throw new IllegalStateException();
            }
            if (!z10 || dVar.f18948e) {
                for (int i10 = 0; i10 < aVar.f18933g; i10++) {
                    file = dVar.d[i10];
                    if (z10) {
                        h(file);
                    } else if (file.exists()) {
                        File file2 = dVar.f18947c[i10];
                        file.renameTo(file2);
                        long j10 = dVar.f18946b[i10];
                        long length = file2.length();
                        dVar.f18946b[i10] = length;
                        aVar.f18934h = (aVar.f18934h - j10) + length;
                    }
                }
                aVar.f18937k++;
                dVar.f18949f = null;
                if (dVar.f18948e || z10) {
                    dVar.f18948e = true;
                    aVar.f18935i.append((CharSequence) "CLEAN");
                    aVar.f18935i.append(' ');
                    aVar.f18935i.append((CharSequence) dVar.f18945a);
                    aVar.f18935i.append((CharSequence) dVar.a());
                    aVar.f18935i.append('\n');
                    if (z10) {
                        aVar.f18938l++;
                        dVar.getClass();
                    }
                } else {
                    aVar.f18936j.remove(dVar.f18945a);
                    aVar.f18935i.append((CharSequence) "REMOVE");
                    aVar.f18935i.append(' ');
                    aVar.f18935i.append((CharSequence) dVar.f18945a);
                    aVar.f18935i.append('\n');
                }
                q(aVar.f18935i);
                if (aVar.f18934h <= aVar.f18932f || aVar.u()) {
                    aVar.f18939m.submit(aVar.f18940n);
                }
            } else {
                for (int i11 = 0; i11 < aVar.f18933g; i11++) {
                    if (!cVar.f18943b[i11]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i11);
                    }
                    if (!dVar.d[i11].exists()) {
                        cVar.a();
                    }
                }
                while (i10 < aVar.f18933g) {
                    file = dVar.d[i10];
                    if (z10) {
                        h(file);
                    } else if (file.exists()) {
                        File file3 = dVar.f18947c[i10];
                        file.renameTo(file3);
                        long j11 = dVar.f18946b[i10];
                        long length2 = file3.length();
                        dVar.f18946b[i10] = length2;
                        aVar.f18934h = (aVar.f18934h - j11) + length2;
                    }
                }
                aVar.f18937k++;
                dVar.f18949f = null;
                if (dVar.f18948e || z10) {
                    dVar.f18948e = true;
                    aVar.f18935i.append((CharSequence) "CLEAN");
                    aVar.f18935i.append(' ');
                    aVar.f18935i.append((CharSequence) dVar.f18945a);
                    aVar.f18935i.append((CharSequence) dVar.a());
                    aVar.f18935i.append('\n');
                    if (z10) {
                        aVar.f18938l++;
                        dVar.getClass();
                    }
                } else {
                    aVar.f18936j.remove(dVar.f18945a);
                    aVar.f18935i.append((CharSequence) "REMOVE");
                    aVar.f18935i.append(' ');
                    aVar.f18935i.append((CharSequence) dVar.f18945a);
                    aVar.f18935i.append('\n');
                }
                q(aVar.f18935i);
                if (aVar.f18934h <= aVar.f18932f) {
                    aVar.f18939m.submit(aVar.f18940n);
                } else {
                    aVar.f18939m.submit(aVar.f18940n);
                }
            }
        }
    }

    @TargetApi(26)
    public static void b(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void h(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void q(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public final void G() throws IOException {
        h(this.f18930c);
        Iterator<d> it = this.f18936j.values().iterator();
        while (it.hasNext()) {
            d next = it.next();
            c cVar = next.f18949f;
            int i10 = this.f18933g;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f18934h += next.f18946b[i11];
                    i11++;
                }
            } else {
                next.f18949f = null;
                while (i11 < i10) {
                    h(next.f18947c[i11]);
                    h(next.d[i11]);
                    i11++;
                }
                it.remove();
            }
        }
    }

    public final void I() {
        File file = this.f18929b;
        y6.b bVar = new y6.b(new FileInputStream(file), y6.c.f18957a);
        try {
            String strA = bVar.a();
            String strA2 = bVar.a();
            String strA3 = bVar.a();
            String strA4 = bVar.a();
            String strA5 = bVar.a();
            if (!"libcore.io.DiskLruCache".equals(strA) || !"1".equals(strA2) || !Integer.toString(this.f18931e).equals(strA3) || !Integer.toString(this.f18933g).equals(strA4) || !"".equals(strA5)) {
                throw new IOException("unexpected journal header: [" + strA + ", " + strA2 + ", " + strA4 + ", " + strA5 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    J(bVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.f18937k = i10 - this.f18936j.size();
                    if (bVar.f18955e == -1) {
                        M();
                    } else {
                        this.f18935i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), y6.c.f18957a));
                    }
                    try {
                        bVar.close();
                        return;
                    } catch (RuntimeException e4) {
                        throw e4;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    public final void J(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i10);
        LinkedHashMap<String, d> linkedHashMap = this.f18936j;
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i10);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i10, iIndexOf2);
        }
        d dVar = linkedHashMap.get(strSubstring);
        if (dVar == null) {
            dVar = new d(strSubstring);
            linkedHashMap.put(strSubstring, dVar);
        }
        if (iIndexOf2 == -1 || iIndexOf != 5 || !str.startsWith("CLEAN")) {
            if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f18949f = new c(dVar);
                return;
            } else {
                if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
        dVar.f18948e = true;
        dVar.f18949f = null;
        if (strArrSplit.length != a.this.f18933g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
        }
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            try {
                dVar.f18946b[i11] = Long.parseLong(strArrSplit[i11]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(strArrSplit));
            }
        }
    }

    public final synchronized void M() {
        StringBuilder sb2;
        BufferedWriter bufferedWriter = this.f18935i;
        if (bufferedWriter != null) {
            b(bufferedWriter);
        }
        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f18930c), y6.c.f18957a));
        try {
            bufferedWriter2.write("libcore.io.DiskLruCache");
            bufferedWriter2.write("\n");
            bufferedWriter2.write("1");
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.f18931e));
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.f18933g));
            bufferedWriter2.write("\n");
            bufferedWriter2.write("\n");
            for (d dVar : this.f18936j.values()) {
                if (dVar.f18949f != null) {
                    sb2 = new StringBuilder();
                    sb2.append("DIRTY ");
                    sb2.append(dVar.f18945a);
                    sb2.append('\n');
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("CLEAN ");
                    sb2.append(dVar.f18945a);
                    sb2.append(dVar.a());
                    sb2.append('\n');
                }
                bufferedWriter2.write(sb2.toString());
            }
            b(bufferedWriter2);
            if (this.f18929b.exists()) {
                N(this.f18929b, this.d, true);
            }
            N(this.f18930c, this.f18929b, false);
            this.d.delete();
            this.f18935i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f18929b, true), y6.c.f18957a));
        } catch (Throwable th2) {
            b(bufferedWriter2);
            throw th2;
        }
    }

    public final void P() {
        while (this.f18934h > this.f18932f) {
            String key = this.f18936j.entrySet().iterator().next().getKey();
            synchronized (this) {
                if (this.f18935i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                d dVar = this.f18936j.get(key);
                if (dVar != null && dVar.f18949f == null) {
                    for (int i10 = 0; i10 < this.f18933g; i10++) {
                        File file = dVar.f18947c[i10];
                        if (file.exists() && !file.delete()) {
                            throw new IOException("failed to delete " + file);
                        }
                        long j10 = this.f18934h;
                        long[] jArr = dVar.f18946b;
                        this.f18934h = j10 - jArr[i10];
                        jArr[i10] = 0;
                    }
                    this.f18937k++;
                    this.f18935i.append((CharSequence) "REMOVE");
                    this.f18935i.append(' ');
                    this.f18935i.append((CharSequence) key);
                    this.f18935i.append('\n');
                    this.f18936j.remove(key);
                    if (u()) {
                        this.f18939m.submit(this.f18940n);
                    }
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f18935i == null) {
            return;
        }
        Iterator it = new ArrayList(this.f18936j.values()).iterator();
        while (it.hasNext()) {
            c cVar = ((d) it.next()).f18949f;
            if (cVar != null) {
                cVar.a();
            }
        }
        P();
        b(this.f18935i);
        this.f18935i = null;
    }

    public final c m(String str) {
        synchronized (this) {
            if (this.f18935i == null) {
                throw new IllegalStateException("cache is closed");
            }
            d dVar = this.f18936j.get(str);
            if (dVar == null) {
                dVar = new d(str);
                this.f18936j.put(str, dVar);
            } else if (dVar.f18949f != null) {
                return null;
            }
            c cVar = new c(dVar);
            dVar.f18949f = cVar;
            this.f18935i.append((CharSequence) "DIRTY");
            this.f18935i.append(' ');
            this.f18935i.append((CharSequence) str);
            this.f18935i.append('\n');
            q(this.f18935i);
            return cVar;
        }
    }

    public final synchronized e r(String str) {
        if (this.f18935i == null) {
            throw new IllegalStateException("cache is closed");
        }
        d dVar = this.f18936j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f18948e) {
            return null;
        }
        for (File file : dVar.f18947c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f18937k++;
        this.f18935i.append((CharSequence) "READ");
        this.f18935i.append(' ');
        this.f18935i.append((CharSequence) str);
        this.f18935i.append('\n');
        if (u()) {
            this.f18939m.submit(this.f18940n);
        }
        return new e(dVar.f18947c);
    }

    public final boolean u() {
        int i10 = this.f18937k;
        return i10 >= 2000 && i10 >= this.f18936j.size();
    }
}
