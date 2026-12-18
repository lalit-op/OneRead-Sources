package c6;

import android.content.Context;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Callable<q<e>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f4920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f4921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f4922c;

    public g(Context context, String str, String str2) {
        this.f4920a = context;
        this.f4921b = str;
        this.f4922c = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final q<e> call() {
        m4.c cVar;
        f6.g gVar = new f6.g(this.f4920a, this.f4921b, this.f4922c);
        k2.c cVar2 = (k2.c) gVar.f11071c;
        e eVar = null;
        if (cVar2 != null) {
            String str = (String) gVar.f11070b;
            try {
                File fileG = cVar2.g();
                FileExtension fileExtension = FileExtension.JSON;
                File file = new File(fileG, k2.c.e(str, fileExtension, false));
                if (!file.exists()) {
                    file = new File(cVar2.g(), k2.c.e(str, FileExtension.ZIP, false));
                    if (!file.exists()) {
                        file = null;
                    }
                }
                if (file == null) {
                    cVar = null;
                } else {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    if (file.getAbsolutePath().endsWith(".zip")) {
                        fileExtension = FileExtension.ZIP;
                    }
                    file.getAbsolutePath();
                    m6.c.a();
                    cVar = new m4.c(fileExtension, fileInputStream);
                }
            } catch (FileNotFoundException unused) {
            }
            if (cVar != null) {
                FileExtension fileExtension2 = (FileExtension) cVar.f14363a;
                InputStream inputStream = (InputStream) cVar.f14364b;
                e eVar2 = (fileExtension2 == FileExtension.ZIP ? f.f(new ZipInputStream(inputStream), (String) gVar.f11070b) : f.c(inputStream, (String) gVar.f11070b)).f5001a;
                if (eVar2 != null) {
                    eVar = eVar2;
                }
            }
        }
        if (eVar != null) {
            return new q<>(eVar);
        }
        m6.c.a();
        try {
            return gVar.a();
        } catch (IOException e4) {
            return new q<>(e4);
        }
    }
}
