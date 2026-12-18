package com.my.target;

import android.content.Context;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class w1 extends i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9991a = false;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void b(Context context) {
        String str;
        Object objInvoke;
        String str2;
        String str3 = null;
        try {
            Class<?> cls = Class.forName("com.huawei.hms.ads.identifier.AdvertisingIdClient");
            c9.a("HuaweiOAIdDataProvider: Send huawei AId");
            Method method = cls.getMethod("getAdvertisingIdInfo", Context.class);
            if (method == null || (objInvoke = method.invoke(null, context)) == null) {
                str = null;
            } else {
                Method method2 = objInvoke.getClass().getMethod("getId", new Class[0]);
                if (method2 != null) {
                    str2 = (String) method2.invoke(objInvoke, new Object[0]);
                    try {
                        c9.a("HuaweiOAIdDataProvider: Huawei AId - " + str2);
                    } catch (Throwable unused) {
                    }
                } else {
                    str2 = null;
                }
                Method method3 = objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", new Class[0]);
                if (method3 != null) {
                    Boolean bool = (Boolean) method3.invoke(objInvoke, new Object[0]);
                    str3 = (!bool.booleanValue() ? 1 : 0) + "";
                    StringBuilder sb2 = new StringBuilder("HuaweiOAIdDataProvider: Huawei ad tracking enabled - ");
                    sb2.append(!bool.booleanValue());
                    c9.a(sb2.toString());
                }
                str = str3;
                str3 = str2;
            }
        } catch (Throwable unused2) {
        }
        synchronized (this) {
            addParam("oaid", str3);
            addParam("oaid_tracking_enabled", str);
        }
        z6.a(context).d(str3);
        z6.a(context).e(str);
    }

    @Override // com.my.target.i1
    public synchronized void collectData(Context context) {
        if (z.a()) {
            c9.a("HuaweiOAIdDataProvider: You must not call collectData method from main thread");
            return;
        }
        if (this.f9991a) {
            return;
        }
        z6 z6VarA = z6.a(context);
        try {
            Class.forName("com.huawei.hms.ads.identifier.AdvertisingIdClient");
            String strE = z6VarA.e();
            String strD = z6VarA.d();
            if (strE == null || strE.length() == 0) {
                b(context);
            } else {
                addParam("oaid", strE);
                addParam("oaid_tracking_enabled", strD);
                z.b(new alldocumentreader.office.viewer.filereader.viewer.pdf.h0(7, this, context));
            }
            this.f9991a = true;
        } catch (Throwable unused) {
            z6VarA.d(null);
            z6VarA.e(null);
            this.f9991a = true;
        }
    }
}
