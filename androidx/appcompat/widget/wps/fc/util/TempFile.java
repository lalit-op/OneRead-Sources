package androidx.appcompat.widget.wps.fc.util;

import a.a;
import java.io.File;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public final class TempFile {
    private static File dir;
    private static final Random rnd = new Random();

    public static File createTempFile(String str, String str2) {
        if (dir == null) {
            File file = new File(System.getProperty("java.io.tmpdir"), "poifiles");
            dir = file;
            file.mkdir();
            if (System.getProperty("poi.keep.tmp.files") == null) {
                dir.deleteOnExit();
            }
        }
        File file2 = dir;
        StringBuilder sbH = a.h(str);
        sbH.append(rnd.nextInt());
        sbH.append(str2);
        File file3 = new File(file2, sbH.toString());
        if (System.getProperty("poi.keep.tmp.files") == null) {
            file3.deleteOnExit();
        }
        return file3;
    }
}
