package com.iab.omid.library.corpmailru.publisher;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.webkit.WebView;
import com.iab.omid.library.corpmailru.adsession.AdSessionContext;
import com.iab.omid.library.corpmailru.adsession.VerificationScriptResource;
import com.iab.omid.library.corpmailru.b.e;
import com.iab.omid.library.corpmailru.d.d;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b extends AdSessionStatePublisher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WebView f8711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f8712b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, VerificationScriptResource> f8713c;
    private final String d;

    public b(Map<String, VerificationScriptResource> map, String str) {
        this.f8713c = map;
        this.d = str;
    }

    @Override // com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher
    public void a() {
        super.a();
        j();
    }

    @Override // com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher
    public void a(com.iab.omid.library.corpmailru.adsession.a aVar, AdSessionContext adSessionContext) {
        JSONObject jSONObject = new JSONObject();
        Map<String, VerificationScriptResource> injectedResourcesMap = adSessionContext.getInjectedResourcesMap();
        for (String str : injectedResourcesMap.keySet()) {
            com.iab.omid.library.corpmailru.d.b.a(jSONObject, str, injectedResourcesMap.get(str));
        }
        a(aVar, adSessionContext, jSONObject);
    }

    @Override // com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher
    public void b() {
        super.b();
        new Handler().postDelayed(new Runnable() { // from class: com.iab.omid.library.corpmailru.publisher.b.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final WebView f8715b;

            {
                this.f8715b = b.this.f8711a;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f8715b.destroy();
            }
        }, Math.max(4000 - (this.f8712b == null ? 4000L : TimeUnit.MILLISECONDS.convert(d.a() - this.f8712b.longValue(), TimeUnit.NANOSECONDS)), 2000L));
        this.f8711a = null;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public void j() {
        WebView webView = new WebView(com.iab.omid.library.corpmailru.b.d.a().b());
        this.f8711a = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        a(this.f8711a);
        e.a().a(this.f8711a, this.d);
        for (String str : this.f8713c.keySet()) {
            e.a().a(this.f8711a, this.f8713c.get(str).getResourceUrl().toExternalForm(), str);
        }
        this.f8712b = Long.valueOf(d.a());
    }
}
