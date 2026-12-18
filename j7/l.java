package j7;

import android.os.Build;
import android.util.Log;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final boolean f12899g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f12900h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final File f12901i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile l f12902j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile int f12903k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f12904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12906c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f12907e = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f12908f = new AtomicBoolean(false);

    static {
        int i10 = Build.VERSION.SDK_INT;
        f12899g = i10 < 29;
        f12900h = i10 >= 26;
        f12901i = new File("/proc/self/fd");
        f12903k = -1;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00a1  */
    public l() {
        boolean z10;
        boolean z11;
        if (Build.VERSION.SDK_INT == 26) {
            Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                } else {
                    if (Build.MODEL.startsWith((String) it.next())) {
                        z10 = true;
                        break;
                    }
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (!z10) {
            z11 = Build.VERSION.SDK_INT != 27 ? false : Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL) ? false : true;
        }
        this.f12904a = z11;
        if (Build.VERSION.SDK_INT >= 28) {
            this.f12905b = 20000;
            this.f12906c = 0;
        } else {
            this.f12905b = 700;
            this.f12906c = 128;
        }
    }

    public final boolean a(int i10, int i11, boolean z10, boolean z11) {
        boolean z12;
        if (!z10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f12904a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f12900h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (f12899g && !this.f12908f.get()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z11) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i12 = this.f12906c;
        if (i10 < i12) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i11 < i12) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        synchronized (this) {
            int i13 = this.d + 1;
            this.d = i13;
            if (i13 >= 50) {
                this.d = 0;
                int length = f12901i.list().length;
                long j10 = f12903k != -1 ? f12903k : this.f12905b;
                boolean z13 = ((long) length) < j10;
                this.f12907e = z13;
                if (!z13 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + j10);
                }
            }
            z12 = this.f12907e;
        }
        if (z12) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }
}
