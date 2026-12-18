package com.my.target;

import android.content.Context;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.my.target.common.CustomParams;
import com.my.target.common.MyTargetConfig;
import com.my.target.common.MyTargetManager;
import com.my.target.common.MyTargetPrivacy;
import com.my.target.common.MyTargetVersion;
import com.my.target.mediation.AdNetworkConfig;
import com.my.target.mediation.AdNetworkLoader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {

    public static class a extends q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u4 f9665a;

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(final String str, final j jVar, final Context context, final b bVar, final Map map) {
            z.a(new Runnable() { // from class: ye.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.b(str, jVar, map, context, bVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(String str, j jVar, Map map, Context context, b bVar) {
            c9.a("DefaultAdServiceBuilder: mediation params is loaded");
            a(str, jVar, (Map<String, String>) map, context, bVar);
        }

        public int a(j jVar, Context context) {
            return d8.a();
        }

        @Override // com.my.target.q
        public void a(final String str, final j jVar, final Context context, final b bVar) {
            int cachePolicy = jVar.getCachePolicy();
            d8.a(cachePolicy == 0 || cachePolicy == 1);
            d8.b(cachePolicy == 0 || cachePolicy == 2);
            ArrayList arrayList = new ArrayList();
            Iterator<AdNetworkConfig> it = jVar.getAdNetworkConfigs().iterator();
            while (it.hasNext()) {
                AdNetworkLoader loader = it.next().getLoader();
                if (loader != null) {
                    arrayList.add(loader);
                }
            }
            if (arrayList.isEmpty()) {
                c9.a("DefaultAdServiceBuilder: no AdNetworkLoaders, direct call result");
                a(str, jVar, new HashMap(), context, bVar);
            } else {
                c9.a("DefaultAdServiceBuilder: loading mediation params");
                u4 u4Var = new u4(jVar.getFormat(), arrayList, context, new u4.a() { // from class: ye.l
                    @Override // com.my.target.u4.a
                    public final void a(Map map) {
                        this.f19600a.a(str, jVar, context, bVar, map);
                    }
                });
                this.f9665a = u4Var;
                u4Var.b();
            }
        }

        public final void a(String str, j jVar, Map<String, String> map, Context context, b bVar) {
            this.f9665a = null;
            map.putAll(b(jVar, context));
            bVar.a(p.a(str + jVar.getSlotId() + PackagingURIHelper.FORWARD_SLASH_STRING, f1.a(map)), null);
        }

        public Map<String, String> b(j jVar, Context context) {
            String str;
            HashMap map = new HashMap();
            map.put("formats", jVar.getFormat());
            map.put("adman_ver", MyTargetVersion.VERSION);
            map.put("sdk_ver_int", MyTargetVersion.VERSION_INT);
            MyTargetPrivacy myTargetPrivacyCurrentPrivacy = MyTargetPrivacy.currentPrivacy();
            Boolean bool = myTargetPrivacyCurrentPrivacy.userConsent;
            if (bool != null) {
                map.put("user_consent", bool.booleanValue() ? "1" : "0");
            }
            Boolean bool2 = myTargetPrivacyCurrentPrivacy.ccpaUserConsent;
            if (bool2 != null) {
                map.put("ccpa_user_consent", bool2.booleanValue() ? "1" : "0");
            }
            Boolean bool3 = myTargetPrivacyCurrentPrivacy.iabUserConsent;
            if (bool3 != null) {
                map.put("iab_user_consent", bool3.booleanValue() ? "1" : "0");
            }
            if (myTargetPrivacyCurrentPrivacy.userAgeRestricted) {
                map.put("user_age_restricted", "1");
            }
            if (jVar.getCachePolicy() == 0 || jVar.getCachePolicy() == 2) {
                map.put("preloadvideo", "1");
            }
            int bannersCount = jVar.getBannersCount();
            if (bannersCount > 0) {
                map.put("count", Integer.toString(bannersCount));
            }
            String bidId = jVar.getBidId();
            if (bidId != null) {
                map.put("bid_id", bidId);
            }
            CustomParams customParams = jVar.getCustomParams();
            if (myTargetPrivacyCurrentPrivacy.isConsent()) {
                customParams.putDataTo(map);
            } else {
                customParams.putCustomDataToMap(map);
            }
            j1 j1VarC = j1.c();
            j1VarC.a(myTargetPrivacyCurrentPrivacy.isConsent());
            MyTargetConfig sdkConfig = MyTargetManager.getSdkConfig();
            try {
                g1 g1VarB = j1VarC.b();
                g1VarB.a(sdkConfig.isTrackingEnvironmentEnabled);
                g1VarB.b(sdkConfig.isTrackingLocationEnabled);
                j1VarC.collectData(context);
            } catch (Throwable th2) {
                c9.a("AdServiceBuilder: Error collecting data - " + th2);
            }
            j1VarC.putDataTo(map);
            String lang = customParams.getLang();
            if (lang != null) {
                map.put("lang", lang);
            }
            int iA = a(jVar, context);
            if (iA >= 0) {
                map.put("sdk_flags", String.valueOf(iA));
            }
            String[] strArr = sdkConfig.testDevices;
            String str2 = (String) map.get("instance_id");
            if (str2 == null) {
                return map;
            }
            if (strArr == null || !y.a(strArr, str2)) {
                str = "AdServiceBuilder: Device instanceId is " + str2 + ". Use this value in adInstance.withTestDevices() to enable test mode on this device.";
            } else {
                map.put("test_mode", "1");
                str = "DefaultAdServiceBuilder: Test mode is enabled on current device";
            }
            c9.a(str);
            return map;
        }
    }

    public interface b {
        void a(p pVar, String str);
    }

    public static q a() {
        return new a();
    }

    public final p a(String str, j jVar, p pVar) {
        StringBuilder sbH = a.a.h(str);
        sbH.append(jVar.getSlotId());
        sbH.append(PackagingURIHelper.FORWARD_SLASH_STRING);
        return p.a(sbH.toString(), pVar.f9563a);
    }

    public abstract void a(String str, j jVar, Context context, b bVar);
}
