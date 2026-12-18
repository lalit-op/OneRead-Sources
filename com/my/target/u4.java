package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hpsf.Constants;
import com.my.target.mediation.AdNetworkLoader;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class u4 implements Runnable, AdNetworkLoader.AdParamsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w7 f9917a = w7.a(Constants.CP_MAC_ROMAN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9919c;
    public final List<AdNetworkLoader> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f9920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile a f9921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile int f9922g;

    public interface a {
        void a(Map<String, String> map);
    }

    public u4(String str, List<AdNetworkLoader> list, Context context, a aVar) {
        this.f9918b = str;
        this.d = list;
        this.f9919c = context;
        this.f9921f = aVar;
        this.f9922g = list.size();
        this.f9920e = this.f9922g == 0 ? Collections.emptyMap() : new HashMap<>();
    }

    public void a() {
        synchronized (this) {
            a aVar = this.f9921f;
            if (aVar == null) {
                c9.a("MediationParamsLoader: onResult has already been called");
                return;
            }
            this.f9921f = null;
            aVar.a(this.f9920e);
            this.f9917a.close();
        }
    }

    public void b() {
        if (this.f9922g == 0) {
            c9.a("MediationParamsLoader: empty loaders list, direct onResult call");
            a();
            return;
        }
        c9.a("MediationParamsLoader: params loading started, loaders count: " + this.f9922g);
        this.f9917a.a(this);
        for (AdNetworkLoader adNetworkLoader : this.d) {
            c9.a("MediationParamsLoader: loading params for " + adNetworkLoader);
            adNetworkLoader.setAdParamsListener(this);
            adNetworkLoader.loadParams(this.f9918b, this.f9919c);
        }
    }

    @Override // com.my.target.mediation.AdNetworkLoader.AdParamsListener
    public void onLoad(AdNetworkLoader adNetworkLoader, Map<String, String> map, String str) {
        synchronized (this) {
            if (this.f9921f == null) {
                c9.a("MediationParamsLoader: onResult has already been called, skipping params processing");
                return;
            }
            if (TextUtils.isEmpty(str)) {
                c9.a("MediationParamsLoader: mediation params is received for " + adNetworkLoader);
                if (!map.isEmpty()) {
                    this.f9920e.putAll(map);
                }
            } else {
                c9.a("MediationParamsLoader: failed to get params in " + adNetworkLoader + " with error - " + str);
            }
            this.f9922g--;
            if (this.f9922g > 0) {
                return;
            }
            a();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        c9.a("MediationParamsLoader: loading timeout");
        Iterator<AdNetworkLoader> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().setAdParamsListener(null);
        }
        a();
    }
}
