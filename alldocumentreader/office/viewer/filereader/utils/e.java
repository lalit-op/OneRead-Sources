package alldocumentreader.office.viewer.filereader.utils;

import alldocumentreader.office.viewer.filereader.pages.RecycleBinActivity;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import android.util.Log;
import com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.a0;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final String a(Context context, e0.d dVar, String str) {
        boolean z10;
        String strF = fd.b.F(str);
        File externalFilesDir = context.getExternalFilesDir(null);
        File file = new File(externalFilesDir != null ? externalFilesDir.getParentFile() : null, fd.b.t("SWMnYyJl", "qUgFJxOB") + File.separator + fd.b.t("I2UReSdsZQ==", "7JQrD12s"));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, strF);
        File fileI = dVar.i();
        try {
            kh.b.Y(fileI, file2);
            z10 = file2.exists() && file2.length() == fileI.length();
        } catch (Throwable th2) {
            if (file2.exists()) {
                a0.a.t(context, file2);
            }
            fd.b.P(fd.b.t("P3I5Y2Y=", "2sYQHXcN"), th2);
        }
        if (z10) {
            return file2.getAbsolutePath();
        }
        return null;
    }

    public static final File b(File file) {
        File file2 = new File(file.getParentFile(), kh.b.a0(file) + "(1" + fd.b.t("TS4=", "Qjl4zRx1") + kh.b.Z(file));
        int i10 = 1;
        while (file2.exists()) {
            i10++;
            file2 = new File(file.getParentFile(), kh.b.a0(file) + '(' + i10 + fd.b.t("TS4=", "Eu3zEenO") + kh.b.Z(file));
        }
        return file2;
    }

    public static final String c(String str, ArrayList arrayList) {
        e0.d dVar;
        File file = new File(str);
        File file2 = new File(str);
        int i10 = 1;
        while (true) {
            String path = file2.getPath();
            kotlin.jvm.internal.f.e(path, fd.b.t("AGU+Rg1sKC5AYTlo", "zYIrpvY6"));
            Iterator it = arrayList.iterator();
            do {
                if (!it.hasNext()) {
                    dVar = null;
                    break;
                }
                dVar = (e0.d) it.next();
            } while (!kotlin.jvm.internal.f.a(dVar.f10476g, path));
            if (dVar == null) {
                String path2 = file2.getPath();
                kotlin.jvm.internal.f.e(path2, fd.b.t("AGU+Rg1sKC5AYTlo", "lzIMbMZ4"));
                return path2;
            }
            i10++;
            file2 = new File(file.getParentFile(), kh.b.a0(file) + '(' + i10 + fd.b.t("Wy4=", "k2uS6Qyz") + kh.b.Z(file));
        }
    }

    public static void d(PdfSdPermissionActivity pdfSdPermissionActivity, List list, alldocumentreader.office.viewer.filereader.viewer.pdf.f fVar) {
        kotlin.jvm.internal.f.f(pdfSdPermissionActivity, fd.b.t("E2MaaRNpLnk=", "uen58w9R"));
        kotlin.jvm.internal.f.f(list, fd.b.t("FGkCZShvPmU8cw==", "sAbLal1A"));
        fd.b.t("HW48ZRZ1NnQ=", "oIAtCaPT");
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        fd.b.L(pdfSdPermissionActivity, kotlinx.coroutines.internal.i.f13595a, new FileRecycleHelper$backRecycleFiles$1(pdfSdPermissionActivity, list, fVar, null), 2);
    }

    public static Object e(f8.a aVar, List list, kotlin.coroutines.c cVar) {
        Object objW = fd.b.W(a0.f13540b, new FileRecycleHelper$deleteRecycleBinFiles$2(aVar, list, null), cVar);
        return objW == CoroutineSingletons.COROUTINE_SUSPENDED ? objW : eh.d.f10775a;
    }

    public static s4.a f(Context context, File file, boolean z10) {
        String strSubstring;
        s4.a aVar;
        kotlin.jvm.internal.f.f(context, fd.b.t("EW8AdAB4dA==", "jtLNoc5H"));
        fd.b.t("A2kdZQ==", "2XeqRI9x");
        String strD = com.drojian.pdfscanner.baselib.utils.d.f5680b.a(context).d(fd.b.t("M3IwZTd1KmlvYSZsDHJUYT5lcg==", "J7GUhXWx"), "");
        s4.a aVarC = null;
        Uri uri = strD.length() > 0 ? Uri.parse(strD) : null;
        if (uri == null) {
            return null;
        }
        s4.a cVar = new s4.c(context, DocumentsContract.buildDocumentUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri)));
        String strT = a.m.T(context);
        if (strT == null) {
            return null;
        }
        String path = file.getPath();
        kotlin.jvm.internal.f.e(path, fd.b.t("AmkhZUpwLHRo", "MzeGipwB"));
        if (kotlin.text.j.g0(path, strT, 0, false, 6) != -1) {
            String absolutePath = file.getAbsolutePath();
            kotlin.jvm.internal.f.e(absolutePath, fd.b.t("MWkkZXZhGHNfbD90NlBQdGg=", "fyWHXzvE"));
            strSubstring = absolutePath.substring(strT.length());
            kotlin.jvm.internal.f.e(strSubstring, fd.b.t("BmgHc0VhKSA6YQ5hfWwJblQuYXQxaSNnHC46dRZzJXIbbgkoFnQ7ciRJFmQ2eCk=", "5ItQCWq2"));
        } else {
            strSubstring = null;
        }
        if (strSubstring == null) {
            Log.d(fd.b.t("A2U5RAtjOG1VbjlGPWxl", "d8UrOF1I"), fd.b.t("Qm4RYl5lZXRfICxpPWQRdDJlV2QfY0NtI24fICBpFGUbIBZpXmUVYURoOg==", "wD7p2EPE") + file.getPath() + fd.b.t("UnIBbxE6IA==", "CSf76GvC") + strT);
            return null;
        }
        String str = File.separator;
        kotlin.jvm.internal.f.e(str, fd.b.t("ImVJYR5hAm9y", "BjQ9lvK4"));
        if (kotlin.text.i.b0(strSubstring, str)) {
            strSubstring = strSubstring.substring(1);
            kotlin.jvm.internal.f.e(strSubstring, fd.b.t("BmgHc0VhKSA6YQ5hfWwJblQuYXQxaSNnXS4JdRhzNnIbbgkoFnQ7ciRJFmQ2eCk=", "tzzBocSX"));
        }
        Object[] array = kotlin.text.j.m0(strSubstring, new String[]{fd.b.t("Lw==", "lHFPONRt")}).toArray(new String[0]);
        kotlin.jvm.internal.f.d(array, fd.b.t("HHUCbEVjO24+bwwgMWVIY1JzRiA3b21uC24abjZsDyAGeR5lRWs1dDxpFi4SchphSjxmICxmbWsLdFtpLS4Abx5sC2MRaTVuIy45ciFhEXN4dG1fAnI/YR1zfVYOSxcuBm86eRVlPkEichl5Pg==", "d7CcsnGa"));
        String[] strArr = (String[]) array;
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            if (str2 != null && cVar != null) {
                s4.a[] aVarArrG = cVar.g();
                int length2 = aVarArrG.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length2) {
                        aVar = aVarC;
                        break;
                    }
                    aVar = aVarArrG[i11];
                    if (str2.equals(aVar.e())) {
                        break;
                    }
                    i11++;
                }
                if (aVar == null) {
                    s4.a[] aVarArrG2 = cVar.g();
                    kotlin.jvm.internal.f.e(aVarArrG2, fd.b.t("IW8mdRtlN3QebCNzJ0ZYbD9zXyk=", "qMEEvY4Z"));
                    int length3 = aVarArrG2.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length3) {
                            aVar = aVarC;
                            break;
                        }
                        aVar = aVarArrG2[i12];
                        if (aVar != null && kotlin.text.i.W(str2, aVar.e(), true)) {
                            break;
                        }
                        i12++;
                    }
                }
            } else {
                aVar = aVarC;
                break;
            }
            if (aVar != null) {
                cVar = aVar;
            } else {
                if (i10 >= strArr.length - 1) {
                    if (z10 && cVar != null) {
                        try {
                            aVarC = cVar.c(fd.b.t("FGRm", "3oIElDbu"), strArr[i10]);
                        } catch (Exception unused) {
                            continue;
                        }
                    }
                    return aVarC;
                }
                if (!z10) {
                    return aVarC;
                }
                cVar = cVar != null ? cVar.b(strArr[i10]) : aVarC;
            }
        }
        return cVar;
    }

    public static Object g(RecycleBinActivity recycleBinActivity, List list, kotlin.coroutines.c cVar) {
        return fd.b.W(a0.f13540b, new FileRecycleHelper$recoverRecycleBinFiles$2(list, recycleBinActivity, null), cVar);
    }

    public static Object h(f8.a aVar, List list, kotlin.coroutines.c cVar) {
        return fd.b.W(a0.f13540b, new FileRecycleHelper$recycleFiles$2(aVar, list, null), cVar);
    }
}
