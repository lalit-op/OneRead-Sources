package c5;

import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final HashMap f4875e = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f4876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lock f4877b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4878c;
    public FileChannel d;

    public a(String str, File file, boolean z10) {
        Lock reentrantLock;
        File file2 = new File(file, androidx.appcompat.widget.wps.fc.codec.a.h(str, ".lck"));
        this.f4876a = file2;
        String absolutePath = file2.getAbsolutePath();
        HashMap map = f4875e;
        synchronized (map) {
            reentrantLock = (Lock) map.get(absolutePath);
            if (reentrantLock == null) {
                reentrantLock = new ReentrantLock();
                map.put(absolutePath, reentrantLock);
            }
        }
        this.f4877b = reentrantLock;
        this.f4878c = z10;
    }

    public final void a() {
        FileChannel fileChannel = this.d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f4877b.unlock();
    }
}
