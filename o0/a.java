package o0;

import a.m;
import android.os.FileObserver;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class a extends FileObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f14936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n0.b f14937b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(File file, n0.b listener) {
        super(file.getPath(), 962);
        f.f(file, "file");
        f.f(listener, "listener");
        this.f14936a = file;
        this.f14937b = listener;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i10, String str) {
        HashMap<String, Long> map = p0.a.f15133a;
        String str2 = this.f14936a.getPath() + '/' + str;
        n0.b listener = this.f14937b;
        f.f(listener, "listener");
        if (str == null || str2 == null || fd.b.f11340n) {
            return;
        }
        HashMap<String, Long> map2 = p0.a.f15133a;
        Long l10 = map2.get(str);
        if (l10 != null) {
            long jLongValue = l10.longValue();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j10 = rb.a.f15849z;
            if (jCurrentTimeMillis <= j10) {
                jCurrentTimeMillis = 1 + j10;
            }
            rb.a.f15849z = jCurrentTimeMillis;
            if (jLongValue > jCurrentTimeMillis) {
                a0.a.v("ignore handle " + i10 + ' ' + str + ' ' + str2);
                return;
            }
            map2.remove(str);
        }
        File file = new File(str2);
        if (file.isDirectory() && (i10 & 256) != 0) {
            a0.a.v("handle event dir create " + i10 + ' ' + str + ' ' + str2);
            listener.b(file);
            return;
        }
        Locale ROOT = Locale.ROOT;
        f.e(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        f.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        String strG = m.G(lowerCase);
        if (m.u(strG, rb.a.f15835j) || m.u(strG, rb.a.f15836k) || m.u(strG, rb.a.f15837l) || m.u(strG, rb.a.f15839n) || m.u(strG, rb.a.f15840o) || m.u(strG, rb.a.f15838m)) {
            a0.a.v("handle event file " + i10 + ' ' + str + ' ' + str2);
            if ((i10 & 64) == 0) {
                if ((i10 & 128) != 0 || (i10 & 256) != 0) {
                    listener.c(str2);
                    return;
                } else if ((i10 & 512) == 0) {
                    if ((i10 & 2) != 0) {
                        listener.d(str2);
                        return;
                    }
                    return;
                }
            }
            listener.a(str2);
        }
    }
}
