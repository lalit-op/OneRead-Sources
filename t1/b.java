package t1;

import android.content.Context;
import android.util.Log;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import ei.c;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f16149c;

    public b(int i10) {
        this.f16147a = i10;
        if (i10 == 2) {
            this.f16149c = new HashMap();
            this.f16148b = new HashMap();
        } else if (i10 != 3) {
            if (i10 != 5) {
                this.f16148b = new ArrayList();
                this.f16149c = new HashMap();
            } else {
                this.f16148b = new ArrayList();
                this.f16149c = new c();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0047 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static b a(Context context) {
        Throwable e4;
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new b(channel, fileLockLock);
                } catch (IOException e10) {
                    e4 = e10;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e4);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e11) {
                    e4 = e11;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e4);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e12) {
                    e4 = e12;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e4);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e13) {
                e4 = e13;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e14) {
            e4 = e14;
            channel = null;
            fileLockLock = null;
        }
    }

    public final int b(int i10, String str) {
        Integer num = (Integer) ((Map) this.f16149c).get(str);
        if (num != null) {
            return num.intValue();
        }
        a aVar = new a();
        aVar.f16145a = i10;
        aVar.f16146b = str;
        int size = ((List) this.f16148b).size();
        ((List) this.f16148b).add(aVar);
        ((Map) this.f16149c).put(str, Integer.valueOf(size));
        return size;
    }

    public final void c() {
        this.f16148b = null;
        this.f16149c = null;
    }

    public final a d(int i10) {
        if (i10 < 0 || i10 >= ((List) this.f16148b).size()) {
            return null;
        }
        return (a) ((List) this.f16148b).get(i10);
    }

    public final void e() {
        try {
            ((FileLock) this.f16149c).release();
            ((FileChannel) this.f16148b).close();
        } catch (IOException e4) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e4);
        }
    }

    public final String toString() {
        switch (this.f16147a) {
            case 1:
                return "  Region\n    bounds: " + ((Rectangle) this.f16148b) + "\n    region: " + ((Rectangle) this.f16149c);
            default:
                return super.toString();
        }
    }

    public b(e3.c cVar) throws EOFException {
        this.f16147a = 1;
        cVar.m();
        cVar.m();
        cVar.m();
        int iM = (int) cVar.m();
        this.f16148b = cVar.M();
        this.f16149c = cVar.M();
        for (int i10 = 16; i10 < iM; i10 += 16) {
            cVar.M();
        }
    }

    public b(FileChannel fileChannel, FileLock fileLock) {
        this.f16147a = 4;
        this.f16148b = fileChannel;
        this.f16149c = fileLock;
    }
}
