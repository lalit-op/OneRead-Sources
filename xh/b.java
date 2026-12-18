package xh;

import android.content.Context;
import ltd.sd.common.core.service.DownloadService;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f18816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DownloadService f18817b;

    public b(DownloadService downloadService, Context context) {
        this.f18817b = downloadService;
        this.f18816a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f18816a;
        DownloadService downloadService = this.f18817b;
        try {
            try {
                DownloadService.a(downloadService, context);
                DownloadService.b(downloadService, context);
                DownloadService.c(downloadService, context);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } finally {
            downloadService.f14251a.sendEmptyMessage(0);
        }
    }
}
