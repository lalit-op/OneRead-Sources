package n0;

import a.m;
import android.content.Context;
import android.os.Environment;
import androidx.appcompat.app.lf.BaseLoadFileRepo;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import kotlin.jvm.internal.f;
import kotlin.text.j;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f14648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o0.b f14649b;

    /* JADX WARN: Code duplicated, block: B:83:0x0137  */
    public a(Context applicationContext, BaseLoadFileRepo listener) {
        File filesDir;
        o0.b bVar;
        File file;
        boolean z10;
        f.f(applicationContext, "applicationContext");
        f.f(listener, "listener");
        this.f14648a = listener;
        String path = Environment.getExternalStorageDirectory().getPath();
        String strT = m.T(applicationContext);
        File file2 = !(path == null || path.length() == 0) ? new File(path) : null;
        File file3 = !(strT == null || strT.length() == 0) ? new File(strT) : null;
        try {
            filesDir = applicationContext.getExternalFilesDir(null);
            if (filesDir == null) {
                filesDir = applicationContext.getFilesDir();
                f.e(filesDir, "context.filesDir");
            } else {
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
                if (!filesDir.exists()) {
                    filesDir = applicationContext.getFilesDir();
                    f.e(filesDir, "context.filesDir");
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        File file4 = new File(filesDir, "docs");
        ArrayList<File> arrayList = new ArrayList();
        if (file4.exists() && file4.isDirectory()) {
            e(file4, arrayList, null);
        }
        if ((file2 != null && file2.exists()) && file2.isDirectory()) {
            e(file2, arrayList, file4.getPath());
        }
        if ((file3 != null && file3.exists()) && file3.isDirectory()) {
            e(file3, arrayList, file4.getPath());
        }
        if (arrayList.size() > 8000) {
            ArrayList arrayList2 = new ArrayList();
            for (File file5 : arrayList) {
                c cVar = new c(file5, 6);
                File[] fileArrListFiles = file5.listFiles();
                if (fileArrListFiles != null) {
                    for (File file6 : fileArrListFiles) {
                        if (file6 != null) {
                            String name = file6.getName();
                            if (name == null) {
                                z10 = false;
                            } else {
                                Locale ROOT = Locale.ROOT;
                                f.e(ROOT, "ROOT");
                                String lowerCase = name.toLowerCase(ROOT);
                                f.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                                String strG = m.G(lowerCase);
                                if (m.u(strG, rb.a.f15841p) || m.u(strG, rb.a.f15842q) || m.u(strG, rb.a.f15843r) || m.u(strG, rb.a.f15844s) || m.u(strG, rb.a.t)) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            }
                            if (z10) {
                                cVar.f14652c++;
                            }
                        }
                    }
                }
                arrayList2.add(cVar);
            }
            if (arrayList2.size() > 1) {
                Collections.sort(arrayList2);
            }
            ArrayList arrayList3 = new ArrayList(8000);
            int i10 = 0;
            while (i10 < 8000) {
                if ((i10 >= 0 && i10 < arrayList2.size()) && (file = ((c) arrayList2.get(i10)).f14650a) != null) {
                    arrayList3.add(file);
                }
                i10++;
            }
            bVar = new o0.b(arrayList3, this);
        } else {
            bVar = new o0.b(arrayList, this);
        }
        this.f14649b = bVar;
        a0.a.v("watching file size = " + arrayList.size());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0045  */
    public static void e(File file, ArrayList arrayList, String str) {
        boolean z10;
        if (!file.isDirectory() || f.a(file.getName(), ".") || f.a(file.getName(), "..")) {
            return;
        }
        if (str != null) {
            String path = file.getPath();
            f.e(path, "file.path");
            if (j.c0(path, str)) {
                return;
            }
        }
        arrayList.add(file);
        File[] fileList = file.listFiles();
        if (fileList != null) {
            z10 = (fileList.length == 0) ^ true;
        }
        if (z10) {
            f.e(fileList, "fileList");
            for (File file2 : fileList) {
                if (file2 != null) {
                    e(file2, arrayList, str);
                }
            }
        }
    }

    @Override // n0.b
    public final void a(String str) {
        this.f14648a.a(str);
    }

    @Override // n0.b
    public final void b(File file) {
        if (file.exists()) {
            o0.b bVar = this.f14649b;
            bVar.getClass();
            o0.a aVar = new o0.a(file, bVar.f14938a);
            bVar.f14939b.add(aVar);
            aVar.startWatching();
        }
    }

    @Override // n0.b
    public final void c(String str) {
        this.f14648a.c(str);
    }

    @Override // n0.b
    public final void d(String str) {
        this.f14648a.d(str);
    }
}
