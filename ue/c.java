package ue;

import java.io.FileOutputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f16743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f16744b;

    public /* synthetic */ c(e eVar, f fVar) {
        this.f16743a = eVar;
        this.f16744b = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        e eVar = this.f16743a;
        f fVar = this.f16744b;
        j jVar = eVar.f16750b;
        synchronized (jVar) {
            FileOutputStream fileOutputStreamOpenFileOutput = jVar.f16771a.openFileOutput(jVar.f16772b, 0);
            try {
                fileOutputStreamOpenFileOutput.write(fVar.toString().getBytes("UTF-8"));
                fileOutputStreamOpenFileOutput.close();
            } catch (Throwable th2) {
                fileOutputStreamOpenFileOutput.close();
                throw th2;
            }
        }
        return null;
    }
}
