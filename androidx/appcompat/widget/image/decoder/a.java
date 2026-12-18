package androidx.appcompat.widget.image.decoder;

import android.app.ActivityManager;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SkiaPooledImageRegionDecoder f2432a;

    public a(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder) {
        this.f2432a = skiaPooledImageRegionDecoder;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0000 A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int size;
        boolean z10;
        boolean z11;
        String str;
        while (true) {
            SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder = this.f2432a;
            SkiaPooledImageRegionDecoder.a aVar = skiaPooledImageRegionDecoder.f2423a;
            if (aVar == null) {
                return;
            }
            synchronized (aVar) {
                size = aVar.f2431b.size();
            }
            long j10 = this.f2432a.f2427f;
            if (size >= 4) {
                str = "No additional decoders allowed, reached hard limit (4)";
            } else {
                long j11 = ((long) size) * j10;
                if (j11 > 20971520) {
                    str = "No additional encoders allowed, reached hard memory limit (20Mb)";
                } else if (size >= Runtime.getRuntime().availableProcessors()) {
                    str = "No additional encoders allowed, limited by CPU cores (" + Runtime.getRuntime().availableProcessors() + ")";
                } else {
                    ActivityManager activityManager = (ActivityManager) skiaPooledImageRegionDecoder.d.getSystemService("activity");
                    z10 = true;
                    if (activityManager != null) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        z11 = memoryInfo.lowMemory;
                    } else {
                        z11 = true;
                    }
                    if (z11) {
                        str = "No additional encoders allowed, memory is low";
                    } else {
                        StringBuilder sbI = a.a.i("Additional decoder allowed, current count is ", size, ", estimated native memory ");
                        sbI.append(j11 / 1048576);
                        sbI.append("Mb");
                        SkiaPooledImageRegionDecoder.e(sbI.toString());
                    }
                    if (z10) {
                        return;
                    }
                    try {
                        if (this.f2432a.f2423a != null) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.f2432a.getClass();
                            SkiaPooledImageRegionDecoder.e("Starting decoder");
                            this.f2432a.f();
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            this.f2432a.getClass();
                            SkiaPooledImageRegionDecoder.e("Started decoder, took " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + "ms");
                        }
                    } catch (Exception e4) {
                        SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder2 = this.f2432a;
                        String str2 = "Failed to start decoder: " + e4.getMessage();
                        skiaPooledImageRegionDecoder2.getClass();
                        SkiaPooledImageRegionDecoder.e(str2);
                    }
                }
            }
            SkiaPooledImageRegionDecoder.e(str);
            z10 = false;
            if (z10) {
                return;
            }
            if (this.f2432a.f2423a != null) {
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                this.f2432a.getClass();
                SkiaPooledImageRegionDecoder.e("Starting decoder");
                this.f2432a.f();
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                this.f2432a.getClass();
                SkiaPooledImageRegionDecoder.e("Started decoder, took " + (jCurrentTimeMillis4 - jCurrentTimeMillis3) + "ms");
            }
        }
    }
}
