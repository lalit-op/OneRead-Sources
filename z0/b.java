package z0;

import android.graphics.Bitmap;
import android.os.Environment;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bitmap f19622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f19623b;

    public b(c cVar, Bitmap bitmap) {
        this.f19623b = cVar;
        this.f19622a = bitmap;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        c cVar = this.f19623b;
        if (cVar.d == null) {
            if ("mounted".equals(Environment.getExternalStorageState())) {
                cVar.d = Environment.getExternalStorageDirectory().getAbsolutePath();
            }
            File file = new File(cVar.d + File.separatorChar + "tempPic");
            if (!file.exists()) {
                file.mkdir();
            }
            cVar.d = file.getAbsolutePath();
        }
        File file2 = new File(cVar.d + File.separatorChar + "export_image.jpg");
        try {
            if (file2.exists()) {
                file2.delete();
            }
            file2.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            this.f19622a.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException unused) {
        }
    }
}
