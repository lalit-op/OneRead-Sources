package z5;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19719a = p5.h.e("PackageManagerHelper");

    public static void a(Context context, Class<?> cls, boolean z10) {
        String str = f19719a;
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
            p5.h hVarC = p5.h.c();
            Object[] objArr = new Object[2];
            objArr[0] = cls.getName();
            objArr[1] = z10 ? "enabled" : "disabled";
            hVarC.a(str, String.format("%s %s", objArr), new Throwable[0]);
        } catch (Exception e4) {
            p5.h hVarC2 = p5.h.c();
            Object[] objArr2 = new Object[2];
            objArr2[0] = cls.getName();
            objArr2[1] = z10 ? "enabled" : "disabled";
            hVarC2.a(str, String.format("%s could not be %s", objArr2), e4);
        }
    }
}
