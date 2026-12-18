package alldocumentreader.office.viewer.filereader.data.loadfile;

import android.webkit.MimeTypeMap;
import fd.b;
import java.util.ArrayList;
import kotlin.jvm.internal.f;
import kotlin.text.j;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f411a = {b.t("AXg5ZRZuLGw=", "DDKiVyUm"), b.t("K24gZTVuF2w=", "cHBTGvH7")};

    public static void a(ArrayList arrayList, String[] strArr) {
        for (String strSubstring : strArr) {
            MimeTypeMap singleton = MimeTypeMap.getSingleton();
            String strT = b.t("Lg==", "VvQuYBZt");
            f.f(strSubstring, "<this>");
            int iJ0 = j.j0(strSubstring, strT, 6);
            if (iJ0 != -1) {
                strSubstring = strSubstring.substring(strT.length() + iJ0, strSubstring.length());
                f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            String mimeTypeFromExtension = singleton.getMimeTypeFromExtension(strSubstring);
            if (mimeTypeFromExtension != null) {
                arrayList.add(mimeTypeFromExtension);
            }
        }
    }
}
