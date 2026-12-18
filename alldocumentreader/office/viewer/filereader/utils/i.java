package alldocumentreader.office.viewer.filereader.utils;

import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public static boolean a() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 > 32) {
            return false;
        }
        String lowerCase = Build.MANUFACTURER.toLowerCase(Locale.ROOT);
        return fd.b.t("HXAebw==", "iXAeQbqS").equals(lowerCase) || fd.b.t("Emk7bw==", "nioOeg2E").equals(lowerCase) || fd.b.t("A2U7bBpl", "FnqZwOcJ").equals(lowerCase) || fd.b.t("C24ocAh1cw==", "BvPrfcwJ").equals(lowerCase) || fd.b.t("CWUkenU=", "4dyvQxmp").equals(lowerCase);
    }
}
