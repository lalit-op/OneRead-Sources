package be;

import android.util.Log;
import ia.e;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import yd.l;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f4779g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f4781a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f4782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final de.e f4783c;
    public static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f4777e = 15;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final zd.a f4778f = new zd.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f4780h = new FilenameFilter() { // from class: be.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* JADX WARN: Type inference failed for: r0v4, types: [ia.e] */
    /* JADX WARN: Type inference failed for: r0v5, types: [be.b] */
    static {
        final int i10 = 1;
        f4779g = new Comparator() { // from class: ia.e
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                switch (i10) {
                    case 0:
                        return d.h.c((d.h) obj, (d.h) obj2);
                    default:
                        Charset charset = be.c.d;
                        return ((File) obj2).getName().compareTo(((File) obj).getName());
                }
            }
        };
    }

    public c(d dVar, com.google.firebase.crashlytics.internal.settings.a aVar) {
        this.f4782b = dVar;
        this.f4783c = aVar;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String d(File file) {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i10 = fileInputStream.read(bArr);
                if (i10 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), d);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void e(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        d dVar = this.f4782b;
        arrayList.addAll(d.f(dVar.f4787e.listFiles()));
        arrayList.addAll(d.f(dVar.f4788f.listFiles()));
        e eVar = f4779g;
        Collections.sort(arrayList, eVar);
        List listF = d.f(dVar.d.listFiles());
        Collections.sort(listF, eVar);
        arrayList.addAll(listF);
        return arrayList;
    }

    public final void c(l lVar, String str, boolean z10) {
        d dVar = this.f4782b;
        int i10 = ((com.google.firebase.crashlytics.internal.settings.a) this.f4783c).b().f10393a.f10401a;
        f4778f.getClass();
        ie.d dVar2 = zd.a.f19951a;
        dVar2.getClass();
        StringWriter stringWriter = new StringWriter();
        try {
            dVar2.a(lVar, stringWriter);
        } catch (IOException unused) {
        }
        try {
            e(dVar.c(str, androidx.appcompat.widget.wps.fc.codec.a.i("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f4781a.getAndIncrement())), z10 ? "_" : "")), stringWriter.toString());
        } catch (IOException e4) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e4);
        }
        FilenameFilter filenameFilter = new FilenameFilter() { // from class: be.a
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith("event") && !str2.endsWith("_");
            }
        };
        dVar.getClass();
        File file = new File(dVar.f4786c, str);
        file.mkdirs();
        List<File> listF = d.f(file.listFiles(filenameFilter));
        Collections.sort(listF, new z9.b(5));
        int size = listF.size();
        for (File file2 : listF) {
            if (size <= i10) {
                return;
            }
            d.e(file2);
            size--;
        }
    }
}
