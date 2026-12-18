package alldocumentreader.office.viewer.filereader.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f958a = new ArrayList();

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    public static InputStream a(Context context, File file) {
        try {
            boolean z10 = true;
            boolean z11 = file.exists() && file.canWrite();
            if (!z11 && !file.exists()) {
                try {
                    if (file.isDirectory()) {
                        if (!file.mkdirs() || !file.delete()) {
                            z10 = false;
                        }
                    } else if (!file.createNewFile() || !file.delete()) {
                        z10 = false;
                    }
                    z11 = z10;
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            if (z11 || !c(context, file)) {
                return new FileInputStream(file);
            }
            s4.a aVarF = e.f(context, file, false);
            if (aVarF != null && aVarF.a()) {
                return context.getContentResolver().openInputStream(aVarF.f());
            }
            return null;
        } catch (FileNotFoundException e10) {
            e10.printStackTrace();
        }
    }

    public static OutputStream b(Context context, File file) {
        try {
            if (!c(context, file)) {
                return new FileOutputStream(file);
            }
            s4.a aVarF = e.f(context, file, true);
            if (aVarF != null && aVarF.a()) {
                return context.getContentResolver().openOutputStream(aVarF.f());
            }
            a0.a.v(fd.b.t("AmkhZURuInQQZiJ1OmQ=", "xAAdWGWV"));
            return null;
        } catch (FileNotFoundException e4) {
            e4.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00b1 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    @TargetApi(19)
    public static boolean c(Context context, File file) {
        Object[] array;
        String str;
        ArrayList arrayList = f958a;
        if (arrayList.size() > 0) {
            array = arrayList.toArray(new String[0]);
        } else {
            for (File file2 : context.getExternalFilesDirs(fd.b.t("F3gaZRduO2w=", "qESdagpK"))) {
                if (file2 != null && !file2.equals(context.getExternalFilesDir(fd.b.t("F3gaZRduO2w=", "L3BKM0Zh")))) {
                    int iLastIndexOf = file2.getAbsolutePath().lastIndexOf(fd.b.t("XUEAZBdvM2R/ZBl0YQ==", "SawwMYFm"));
                    if (iLastIndexOf < 0) {
                        Log.w("a", fd.b.t("J24LeBVlOXQ1ZFhlK3QNcl1hXiAlaSFlV2QZcmAg", "wpZLf2SL") + file2.getAbsolutePath());
                    } else {
                        String strSubstring = file2.getAbsolutePath().substring(0, iLastIndexOf);
                        try {
                            strSubstring = new File(strSubstring).getCanonicalPath();
                        } catch (IOException unused) {
                        }
                        arrayList.add(strSubstring);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                arrayList.add(fd.b.t("WnM8bwZhJmUfcy5jMnJVMQ==", "v4uHtAjR"));
            }
            array = arrayList.toArray(new String[0]);
        }
        String[] strArr = (String[]) array;
        for (int i10 = 0; i10 < strArr.length; i10++) {
            try {
                if (file.getCanonicalPath().startsWith(strArr[i10])) {
                    str = strArr[i10];
                    if (str != null) {
                        return true;
                    }
                    return false;
                }
            } catch (IOException unused2) {
            }
        }
        str = null;
        if (str != null) {
            return true;
        }
        return false;
    }
}
