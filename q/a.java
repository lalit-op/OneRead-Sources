package q;

import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentInfo;
import fd.b;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class a extends PrintDocumentAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f15378a;

    public a(String str) {
        this.f15378a = str;
    }

    @Override // android.print.PrintDocumentAdapter
    public final void onLayout(PrintAttributes printAttributes, PrintAttributes printAttributes2, CancellationSignal cancellationSignal, PrintDocumentAdapter.LayoutResultCallback layoutResultCallback, Bundle bundle) {
        if (cancellationSignal.isCanceled()) {
            layoutResultCallback.onLayoutCancelled();
        } else {
            layoutResultCallback.onLayoutFinished(new PrintDocumentInfo.Builder(b.t("AGEiZQ==", "8HnOk6Qy")).setContentType(0).build(), true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.os.CancellationSignal] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // android.print.PrintDocumentAdapter
    public final void onWrite(PageRange[] pageRangeArr, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, PrintDocumentAdapter.WriteResultCallback writeResultCallback) throws Throwable {
        OutputStream outputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        Exception e4;
        FileNotFoundException e10;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(this.f15378a);
                    try {
                        fileOutputStream = new FileOutputStream(parcelFileDescriptor.getFileDescriptor());
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i10 = fileInputStream.read(bArr);
                                if (i10 <= 0) {
                                    break;
                                } else {
                                    fileOutputStream.write(bArr, 0, i10);
                                }
                            }
                            writeResultCallback.onWriteFinished(new PageRange[]{PageRange.ALL_PAGES});
                            try {
                                fileOutputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                            fileInputStream.close();
                        } catch (FileNotFoundException e12) {
                            e10 = e12;
                            e10.printStackTrace();
                            try {
                                fileOutputStream.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                            fileInputStream.close();
                        } catch (Exception e14) {
                            e4 = e14;
                            e4.printStackTrace();
                            try {
                                fileOutputStream.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                            fileInputStream.close();
                        }
                    } catch (FileNotFoundException e16) {
                        e = e16;
                        fileOutputStream = null;
                        fileInputStream = fileInputStream;
                        e10 = e;
                        e10.printStackTrace();
                        fileOutputStream.close();
                        fileInputStream.close();
                    } catch (Exception e17) {
                        e = e17;
                        fileOutputStream = null;
                        fileInputStream = fileInputStream;
                        e4 = e;
                        e4.printStackTrace();
                        fileOutputStream.close();
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                        cancellationSignal = fileInputStream;
                        th = th;
                        try {
                            outputStream.close();
                        } catch (IOException e18) {
                            e18.printStackTrace();
                        }
                        try {
                            cancellationSignal.close();
                            throw th;
                        } catch (IOException e19) {
                            e19.printStackTrace();
                            throw th;
                        }
                    }
                } catch (FileNotFoundException e20) {
                    e = e20;
                    fileInputStream = null;
                    fileOutputStream = null;
                } catch (Exception e21) {
                    e = e21;
                    fileInputStream = null;
                    fileOutputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    cancellationSignal = 0;
                    outputStream = null;
                }
            } catch (IOException e22) {
                e22.printStackTrace();
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
