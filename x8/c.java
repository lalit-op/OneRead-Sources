package x8;

import android.media.MediaDrm;
import ka.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static boolean a(Throwable th2) {
        return th2 instanceof MediaDrm.MediaDrmStateException;
    }

    public static int b(Throwable th2) {
        String[] strArrSplit;
        int length;
        String diagnosticInfo = ((MediaDrm.MediaDrmStateException) th2).getDiagnosticInfo();
        int i10 = z.f13456a;
        int i11 = 0;
        if (diagnosticInfo != null && (length = (strArrSplit = diagnosticInfo.split("_", -1)).length) >= 2) {
            String str = strArrSplit[length - 1];
            boolean z10 = length >= 3 && "neg".equals(strArrSplit[length - 2]);
            try {
                str.getClass();
                i11 = Integer.parseInt(str);
                if (z10) {
                    i11 = -i11;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return z.q(i11);
    }
}
