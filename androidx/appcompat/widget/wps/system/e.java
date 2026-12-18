package androidx.appcompat.widget.wps.system;

import androidx.appcompat.widget.wps.fc.OldFileFormatException;
import androidx.appcompat.widget.wps.fc.poifs.filesystem.OfficeXmlFileException;
import java.io.File;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r f2831a;

    static {
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    public e(r rVar) {
        this.f2831a = rVar;
        g gVar = rVar.f2869i;
        if (gVar == null || gVar.i() == null || !((z0.c) rVar.f2869i.i()).f19626b) {
            return;
        }
        File fileE = ((alldocumentreader.office.viewer.filereader.viewer.wps.g) rVar.f2869i.i()).e();
        if (fileE.exists() && fileE.canWrite()) {
            File file = new File(fileE.getAbsolutePath() + File.separatorChar + "ASReader");
            if (!file.exists()) {
                file.mkdirs();
            }
            new File(file.getAbsolutePath() + File.separatorChar + "errorLog.txt");
        }
    }

    public final void a(boolean z10, Throwable th2) {
        int i10;
        g gVar = this.f2831a.f2869i;
        if (gVar == null || gVar.i() == null) {
            return;
        }
        j jVarI = this.f2831a.f2869i.i();
        if (jVarI instanceof z0.c) {
            z0.c cVar = (z0.c) jVarI;
            String string = th2.toString();
            if (string.contains("SD")) {
                i10 = 8;
            } else if (string.contains("Write Permission denied")) {
                i10 = 9;
            } else if (string.contains("No space left on device")) {
                i10 = 10;
            } else if ((th2 instanceof OutOfMemoryError) || string.contains("OutOfMemoryError")) {
                i10 = 0;
            } else if (string.contains("no such entry") || string.contains("Format error") || string.contains("Unable to read entire header") || (th2 instanceof OfficeXmlFileException) || string.contains("The text piece table is corrupted") || string.contains("Invalid header signature")) {
                i10 = 2;
            } else if (string.contains("The document is really a RTF file")) {
                i10 = 5;
            } else if (th2 instanceof OldFileFormatException) {
                i10 = 3;
            } else if (string.contains("Cannot process encrypted office file")) {
                i10 = 6;
            } else if (string.contains("Password is incorrect")) {
                i10 = 7;
            } else if (z10) {
                i10 = 4;
            } else {
                if (!(th2 instanceof NullPointerException) && !(th2 instanceof IllegalArgumentException) && !(th2 instanceof ClassCastException)) {
                    this.f2831a.getClass();
                }
                i10 = 1;
            }
            cVar.d(i10, th2);
        }
    }
}
