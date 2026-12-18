package k8;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f13361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f13362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f13363c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f13364a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Map<String, String> f13365b = null;

        public a(Context context) {
            this.f13364a = context;
        }

        /* JADX WARN: Code duplicated, block: B:17:0x0037  */
        /* JADX WARN: Code duplicated, block: B:18:0x0041  */
        /* JADX WARN: Code duplicated, block: B:21:0x0054  */
        public final c a(String str) {
            String str2;
            String str3;
            Bundle bundle;
            Map<String, String> mapEmptyMap;
            Object obj;
            String str4;
            if (this.f13365b == null) {
                Context context = this.f13364a;
                try {
                    PackageManager packageManager = context.getPackageManager();
                    if (packageManager == null) {
                        str4 = "Context has no PackageManager.";
                    } else {
                        ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                        if (serviceInfo == null) {
                            str4 = "TransportBackendDiscovery has no service info.";
                        } else {
                            bundle = serviceInfo.metaData;
                        }
                        if (bundle == null) {
                            Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                            mapEmptyMap = Collections.emptyMap();
                        } else {
                            HashMap map = new HashMap();
                            for (String str5 : bundle.keySet()) {
                                obj = bundle.get(str5);
                                if (!(obj instanceof String) && str5.startsWith("backend:")) {
                                    for (String str6 : ((String) obj).split(",", -1)) {
                                        String strTrim = str6.trim();
                                        if (!strTrim.isEmpty()) {
                                            map.put(strTrim, str5.substring(8));
                                        }
                                    }
                                }
                            }
                            mapEmptyMap = map;
                        }
                        this.f13365b = mapEmptyMap;
                    }
                    Log.w("BackendRegistry", str4);
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.w("BackendRegistry", "Application info not found.");
                }
                bundle = null;
                if (bundle == null) {
                    Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map2 = new HashMap();
                    while (r7.hasNext()) {
                        obj = bundle.get(str5);
                        if (!(obj instanceof String)) {
                        }
                    }
                    mapEmptyMap = map2;
                }
                this.f13365b = mapEmptyMap;
            }
            String str7 = this.f13365b.get(str);
            if (str7 == null) {
                return null;
            }
            try {
                return (c) Class.forName(str7).asSubclass(c.class).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (ClassNotFoundException e4) {
                e = e4;
                str3 = String.format("Class %s is not found.", str7);
                Log.w("BackendRegistry", str3, e);
                return null;
            } catch (IllegalAccessException e10) {
                e = e10;
                str3 = String.format("Could not instantiate %s.", str7);
                Log.w("BackendRegistry", str3, e);
                return null;
            } catch (InstantiationException e11) {
                e = e11;
                str3 = String.format("Could not instantiate %s.", str7);
                Log.w("BackendRegistry", str3, e);
                return null;
            } catch (NoSuchMethodException e12) {
                e = e12;
                str2 = String.format("Could not instantiate %s", str7);
                Log.w("BackendRegistry", str2, e);
                return null;
            } catch (InvocationTargetException e13) {
                e = e13;
                str2 = String.format("Could not instantiate %s", str7);
                Log.w("BackendRegistry", str2, e);
                return null;
            }
        }
    }

    public i(Context context, g gVar) {
        a aVar = new a(context);
        this.f13363c = new HashMap();
        this.f13361a = aVar;
        this.f13362b = gVar;
    }

    @Override // k8.d
    public final synchronized j a(String str) {
        if (this.f13363c.containsKey(str)) {
            return (j) this.f13363c.get(str);
        }
        c cVarA = this.f13361a.a(str);
        if (cVarA == null) {
            return null;
        }
        g gVar = this.f13362b;
        j jVarCreate = cVarA.create(new b(gVar.f13355a, gVar.f13356b, gVar.f13357c, str));
        this.f13363c.put(str, jVarCreate);
        return jVarCreate;
    }
}
