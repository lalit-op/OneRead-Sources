package com.my.target;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class a9 {
    public static <T> T a(Context context, String str, Class<T> cls) {
        try {
            return cls.cast(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.get(str));
        } catch (Throwable th2) {
            a.j.n(th2, alldocumentreader.office.viewer.filereader.utils.d.f("SystemUtils: exception when access to application info with key - ", str, ", "));
            return null;
        }
    }

    public static String a(String str) {
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            c9.a("SystemUtils: value in system properties is null for " + str);
        } catch (Throwable th2) {
            a.j.n(th2, alldocumentreader.office.viewer.filereader.utils.d.f("SystemUtils: error occurred when getting value for property - ", str, ", "));
        }
        return null;
    }
}
