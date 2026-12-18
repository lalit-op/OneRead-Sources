package xd;

import android.util.Log;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18800b;

    public /* synthetic */ i(Object obj, int i10) {
        this.f18799a = i10;
        this.f18800b = obj;
    }

    private final ue.f a() {
        FileInputStream fileInputStreamOpenFileInput;
        ue.f fVarA;
        ue.j jVar = (ue.j) this.f18800b;
        synchronized (jVar) {
            FileInputStream fileInputStream = null;
            fVarA = null;
            fVarA = null;
            try {
                try {
                    fileInputStreamOpenFileInput = jVar.f16771a.openFileInput(jVar.f16772b);
                    try {
                        int iAvailable = fileInputStreamOpenFileInput.available();
                        byte[] bArr = new byte[iAvailable];
                        fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
                        fVarA = ue.f.a(new JSONObject(new String(bArr, "UTF-8")));
                    } catch (FileNotFoundException | JSONException unused) {
                        if (fileInputStreamOpenFileInput != null) {
                        }
                        return fVarA;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = fileInputStreamOpenFileInput;
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        throw th;
                    }
                } catch (FileNotFoundException | JSONException unused2) {
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th3) {
                    th = th3;
                }
                fileInputStreamOpenFileInput.close();
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return fVarA;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        Map<String, String> mapA;
        BufferedWriter bufferedWriter;
        switch (this.f18799a) {
            case 0:
                j.a aVar = (j.a) this.f18800b;
                BufferedWriter bufferedWriter2 = null;
                aVar.f18807b.set(null);
                synchronized (aVar) {
                    if (aVar.f18806a.isMarked()) {
                        mapA = aVar.f18806a.getReference().a();
                        AtomicMarkableReference<b> atomicMarkableReference = aVar.f18806a;
                        atomicMarkableReference.set(atomicMarkableReference.getReference(), false);
                    } else {
                        mapA = null;
                    }
                    break;
                }
                if (mapA != null) {
                    j jVar = aVar.d;
                    e eVar = jVar.f18801a;
                    String str = jVar.f18803c;
                    File fileC = aVar.f18808c ? eVar.f18780a.c(str, "internal-keys") : eVar.f18780a.c(str, "keys");
                    try {
                        String string = new JSONObject(mapA).toString();
                        bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileC), e.f18779b));
                        try {
                            bufferedWriter.write(string);
                            bufferedWriter.flush();
                        } catch (Exception e4) {
                            e = e4;
                            try {
                                Log.w("FirebaseCrashlytics", "Error serializing key/value metadata.", e);
                                e.d(fileC);
                            } catch (Throwable th2) {
                                th = th2;
                                bufferedWriter2 = bufferedWriter;
                                bufferedWriter = bufferedWriter2;
                                CommonUtils.a(bufferedWriter, "Failed to close key/value metadata file.");
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            CommonUtils.a(bufferedWriter, "Failed to close key/value metadata file.");
                            throw th;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        bufferedWriter = null;
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedWriter = bufferedWriter2;
                        CommonUtils.a(bufferedWriter, "Failed to close key/value metadata file.");
                        throw th;
                    }
                    CommonUtils.a(bufferedWriter, "Failed to close key/value metadata file.");
                    break;
                }
                return null;
            default:
                return a();
        }
    }
}
