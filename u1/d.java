package u1;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ File f16397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f16398b;

    public d(e eVar, File file) {
        this.f16398b = eVar;
        this.f16397a = file;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            e eVar = this.f16398b;
            File file = this.f16397a;
            eVar.getClass();
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
                file.delete();
            }
        } catch (Exception unused) {
        }
    }
}
