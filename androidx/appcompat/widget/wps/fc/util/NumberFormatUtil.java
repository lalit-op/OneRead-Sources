package androidx.appcompat.widget.wps.fc.util;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class NumberFormatUtil {
    private static final String TAG = "NumberFormatUtil";

    public static int toInt(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str, 10);
        } catch (NumberFormatException unused) {
            Log.e(TAG, "toInt error");
            try {
                return Integer.parseInt(str.substring(0, str.indexOf(".")), 10);
            } catch (Exception unused2) {
                return 0;
            }
        }
    }

    public static int toInt(String str, int i10) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str, i10);
        } catch (NumberFormatException unused) {
            Log.e(TAG, "toInt error");
            try {
                return Integer.parseInt(str.substring(0, str.indexOf(".")), i10);
            } catch (Exception unused2) {
                return 0;
            }
        }
    }
}
