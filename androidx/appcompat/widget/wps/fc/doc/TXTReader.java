package androidx.appcompat.widget.wps.fc.doc;

import androidx.appcompat.widget.wps.system.c;
import androidx.appcompat.widget.wps.system.g;
import i2.b;
import i2.f;
import i2.h;
import i2.i;
import i2.k;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import l3.e;

/* JADX INFO: loaded from: classes.dex */
public class TXTReader extends c {
    private String encoding;
    private String filePath;
    private long offset;
    private f wpdoc;

    public TXTReader(g gVar, String str, String str2) {
        this.control = gVar;
        this.filePath = str;
        this.encoding = str2;
    }

    public boolean authenticate(String str) {
        if (this.encoding != null) {
            return true;
        }
        this.encoding = str;
        if (str != null) {
            try {
                this.control.h(0, getModel());
                return true;
            } catch (Throwable th2) {
                this.control.c().c().a(false, th2);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void dispose() {
        if (isReaderFinish()) {
            this.wpdoc = null;
            this.filePath = null;
            this.control = null;
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public Object getModel() throws IOException {
        f fVar = this.wpdoc;
        if (fVar != null) {
            return fVar;
        }
        this.wpdoc = new e();
        if (this.encoding != null) {
            readFile();
        }
        return this.wpdoc;
    }

    public void readFile() throws IOException {
        k kVar = new k();
        b bVar = (b) kVar.f12266c;
        bVar.e((short) 8192, 11906);
        bVar.e((short) 8193, 16838);
        bVar.e((short) 8194, 1800);
        bVar.e((short) 8195, 1800);
        bVar.e((short) 8196, 1440);
        bVar.e((short) 8197, 1440);
        kVar.f12264a = this.offset;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File(this.filePath)), this.encoding));
        while (true) {
            String line = bufferedReader.readLine();
            if ((line == null && this.offset != 0) || this.abortReader) {
                break;
            }
            String strReplace = (line == null ? "\n" : line.concat("\n")).replace('\t', ' ');
            int length = strReplace.length();
            if (length > 500) {
                int i10 = 200;
                int i11 = 0;
                while (i10 <= length) {
                    String strConcat = strReplace.substring(i11, i10).concat("\n");
                    i iVar = new i();
                    iVar.f12264a = this.offset;
                    h hVar = new h(strConcat);
                    long j10 = this.offset;
                    hVar.f12264a = j10;
                    long length2 = j10 + ((long) strConcat.length());
                    this.offset = length2;
                    hVar.f12265b = length2;
                    iVar.a(hVar);
                    iVar.f12265b = this.offset;
                    this.wpdoc.c(iVar, 0L);
                    if (i10 == length) {
                        break;
                    }
                    int i12 = i10 + 100;
                    if (i12 > length) {
                        i12 = length;
                    }
                    int i13 = i12;
                    i11 = i10;
                    i10 = i13;
                }
            } else {
                i iVar2 = new i();
                iVar2.f12264a = this.offset;
                h hVar2 = new h(strReplace);
                long j11 = this.offset;
                hVar2.f12264a = j11;
                long length3 = j11 + ((long) strReplace.length());
                this.offset = length3;
                hVar2.f12265b = length3;
                iVar2.a(hVar2);
                iVar2.f12265b = this.offset;
                this.wpdoc.c(iVar2, 0L);
            }
        }
        bufferedReader.close();
        kVar.f12265b = this.offset;
        this.wpdoc.h(kVar);
    }

    @Override // androidx.appcompat.widget.wps.system.c
    public boolean searchContent(File file, String str) throws IOException {
        String line;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        do {
            line = bufferedReader.readLine();
            if (line == null) {
                return false;
            }
        } while (line.indexOf(str) <= 0);
        return true;
    }
}
