package androidx.appcompat.widget.wps.fc.doc;

import a.m;
import android.os.Handler;
import androidx.appcompat.widget.wps.fc.fs.storage.LittleEndian;
import androidx.appcompat.widget.wps.system.f;
import androidx.appcompat.widget.wps.system.g;
import androidx.appcompat.widget.wps.system.h;
import java.io.FileInputStream;
import java.util.Vector;

/* JADX INFO: loaded from: classes.dex */
public class TXTKit {
    private static TXTKit kit = new TXTKit();

    /* JADX INFO: renamed from: androidx.appcompat.widget.wps.fc.doc.TXTKit$1, reason: invalid class name */
    public class AnonymousClass1 implements h {
        final /* synthetic */ g val$control;
        final /* synthetic */ String val$filePath;
        final /* synthetic */ Handler val$handler;

        public AnonymousClass1(g gVar, Handler handler, String str) {
            this.val$control = gVar;
            this.val$handler = handler;
            this.val$filePath = str;
        }

        public void dispose() {
        }

        public void doAction(int i10, Vector<Object> vector) {
            if ("BP".equals(vector.get(0))) {
                ((alldocumentreader.office.viewer.filereader.viewer.wps.g) this.val$control.i()).f1483g.onBackPressed();
            } else {
                new f(this.val$control, this.val$handler, this.val$filePath, vector.get(0).toString()).start();
            }
        }

        public g getControl() {
            return this.val$control;
        }
    }

    public static TXTKit instance() {
        return kit;
    }

    public void readText(g gVar, Handler handler, String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[16];
            fileInputStream.read(bArr);
            long j10 = LittleEndian.getLong(bArr, 0);
            if (j10 == -2226271756974174256L || j10 == 1688935826934608L) {
                fileInputStream.close();
                gVar.c().c().a(true, new Exception("Format error"));
                return;
            }
            if ((j10 & 72057594037927935L) == 13001919450861605L) {
                fileInputStream.close();
                gVar.c().c().a(true, new Exception("Format error"));
                return;
            }
            fileInputStream.close();
            String strA = gVar.f() ? "GBK" : m.A(str);
            if (strA != null) {
                new f(gVar, handler, str, strA).start();
                return;
            }
            gVar.i().getClass();
            gVar.i().getClass();
            new f(gVar, handler, str, "UTF-8").start();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public void reopenFile(g gVar, Handler handler, String str, String str2) {
        new f(gVar, handler, str, str2).start();
    }
}
