package androidx.appcompat.widget.wps.system;

import android.os.Handler;
import android.os.Message;
import androidx.appcompat.widget.wps.fc.doc.DOCReader;
import androidx.appcompat.widget.wps.fc.doc.DOCXReader;
import androidx.appcompat.widget.wps.fc.doc.TXTReader;
import androidx.appcompat.widget.wps.fc.pdf.PDFReader;
import androidx.appcompat.widget.wps.fc.ppt.PPTReader;
import androidx.appcompat.widget.wps.fc.ppt.PPTXReader;
import androidx.appcompat.widget.wps.fc.xls.XLSReader;
import androidx.appcompat.widget.wps.fc.xls.XLSXReader;

/* JADX INFO: loaded from: classes.dex */
public final class f extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f2834c;
    public g d;

    public f(g gVar, Handler handler, String str, String str2) {
        this.d = gVar;
        this.f2834c = handler;
        this.f2833b = str;
        this.f2832a = str2;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        k dOCReader;
        Message message = new Message();
        message.what = 2;
        this.f2834c.handleMessage(message);
        Message message2 = new Message();
        message2.what = 3;
        try {
            try {
                try {
                    String lowerCase = this.f2833b.toLowerCase();
                    if (lowerCase.endsWith(".doc") || lowerCase.endsWith(".dot")) {
                        dOCReader = new DOCReader(this.d, this.f2833b);
                    } else if (lowerCase.endsWith(".docx") || lowerCase.endsWith(".dotx") || lowerCase.endsWith(".dotm")) {
                        dOCReader = new DOCXReader(this.d, this.f2833b);
                    } else if (lowerCase.endsWith(".txt")) {
                        dOCReader = new TXTReader(this.d, this.f2833b, this.f2832a);
                    } else if (lowerCase.endsWith(".xls") || lowerCase.endsWith(".xlt")) {
                        dOCReader = new XLSReader(this.d, this.f2833b);
                    } else if (lowerCase.endsWith(".xlsx") || lowerCase.endsWith(".xltx") || lowerCase.endsWith(".xltm") || lowerCase.endsWith(".xlsm")) {
                        dOCReader = new XLSXReader(this.d, this.f2833b);
                    } else if (lowerCase.endsWith(".ppt") || lowerCase.endsWith(".pot")) {
                        dOCReader = new PPTReader(this.d, this.f2833b);
                    } else if (lowerCase.endsWith(".pptx") || lowerCase.endsWith(".pptm") || lowerCase.endsWith(".potx") || lowerCase.endsWith(".potm")) {
                        dOCReader = new PPTXReader(this.d, this.f2833b);
                    } else {
                        dOCReader = lowerCase.endsWith(".pdf") ? new PDFReader(this.d, this.f2833b) : new TXTReader(this.d, this.f2833b, this.f2832a);
                    }
                    Message message3 = new Message();
                    message3.obj = dOCReader;
                    message3.what = 4;
                    this.f2834c.handleMessage(message3);
                    message2.obj = dOCReader.getModel();
                    message2.what = 0;
                } catch (AbortReaderError e4) {
                    e = e4;
                    message2.what = 1;
                    message2.obj = e;
                } catch (Exception e10) {
                    e = e10;
                    message2.what = 1;
                    message2.obj = e;
                }
            } catch (OutOfMemoryError e11) {
                e = e11;
                message2.what = 1;
                message2.obj = e;
            }
        } finally {
            this.f2834c.handleMessage(message2);
            this.d = null;
            this.f2834c = null;
            this.f2832a = null;
            this.f2833b = null;
        }
    }
}
