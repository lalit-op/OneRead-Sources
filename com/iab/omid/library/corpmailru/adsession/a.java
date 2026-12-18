package com.iab.omid.library.corpmailru.adsession;

import android.view.View;
import com.iab.omid.library.corpmailru.b.c;
import com.iab.omid.library.corpmailru.b.f;
import com.iab.omid.library.corpmailru.d.e;
import com.iab.omid.library.corpmailru.publisher.AdSessionStatePublisher;
import com.iab.omid.library.corpmailru.publisher.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a extends AdSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f8655a = Pattern.compile("^[a-zA-Z0-9 ]+$");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AdSessionContext f8656b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AdSessionConfiguration f8657c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.iab.omid.library.corpmailru.e.a f8658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AdSessionStatePublisher f8659f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f8663j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f8664k;
    private final List<c> d = new ArrayList();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f8660g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f8661h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f8662i = UUID.randomUUID().toString();

    public a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        this.f8657c = adSessionConfiguration;
        this.f8656b = adSessionContext;
        c(null);
        this.f8659f = (adSessionContext.getAdSessionContextType() == AdSessionContextType.HTML || adSessionContext.getAdSessionContextType() == AdSessionContextType.JAVASCRIPT) ? new com.iab.omid.library.corpmailru.publisher.a(adSessionContext.getWebView()) : new b(adSessionContext.getInjectedResourcesMap(), adSessionContext.getOmidJsScriptContent());
        this.f8659f.a();
        com.iab.omid.library.corpmailru.b.a.a().a(this);
        this.f8659f.a(adSessionConfiguration);
    }

    private c a(View view) {
        for (c cVar : this.d) {
            if (cVar.a().get() == view) {
                return cVar;
            }
        }
        return null;
    }

    private void a(String str) {
        if (str != null) {
            if (str.length() > 50 || !f8655a.matcher(str).matches()) {
                throw new IllegalArgumentException("FriendlyObstruction has improperly formatted detailed reason");
            }
        }
    }

    private static void b(View view) {
        if (view == null) {
            throw new IllegalArgumentException("FriendlyObstruction is null");
        }
    }

    private void c(View view) {
        this.f8658e = new com.iab.omid.library.corpmailru.e.a(view);
    }

    private void d(View view) {
        Collection<a> collectionB = com.iab.omid.library.corpmailru.b.a.a().b();
        if (collectionB == null || collectionB.isEmpty()) {
            return;
        }
        for (a aVar : collectionB) {
            if (aVar != this && aVar.d() == view) {
                aVar.f8658e.clear();
            }
        }
    }

    private void j() {
        if (this.f8663j) {
            throw new IllegalStateException("Impression event can only be sent once");
        }
    }

    private void k() {
        if (this.f8664k) {
            throw new IllegalStateException("Loaded event can only be sent once");
        }
    }

    public List<c> a() {
        return this.d;
    }

    public void a(JSONObject jSONObject) {
        k();
        getAdSessionStatePublisher().a(jSONObject);
        this.f8664k = true;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void addFriendlyObstruction(View view, FriendlyObstructionPurpose friendlyObstructionPurpose, String str) {
        if (this.f8661h) {
            return;
        }
        b(view);
        a(str);
        if (a(view) == null) {
            this.d.add(new c(view, friendlyObstructionPurpose, str));
        }
    }

    public void b() {
        j();
        getAdSessionStatePublisher().g();
        this.f8663j = true;
    }

    public void c() {
        k();
        getAdSessionStatePublisher().h();
        this.f8664k = true;
    }

    public View d() {
        return this.f8658e.get();
    }

    public boolean e() {
        return this.f8660g && !this.f8661h;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void error(ErrorType errorType, String str) {
        if (this.f8661h) {
            throw new IllegalStateException("AdSession is finished");
        }
        e.a(errorType, "Error type is null");
        e.a(str, "Message is null");
        getAdSessionStatePublisher().a(errorType, str);
    }

    public boolean f() {
        return this.f8660g;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void finish() {
        if (this.f8661h) {
            return;
        }
        this.f8658e.clear();
        removeAllFriendlyObstructions();
        this.f8661h = true;
        getAdSessionStatePublisher().f();
        com.iab.omid.library.corpmailru.b.a.a().c(this);
        getAdSessionStatePublisher().b();
        this.f8659f = null;
    }

    public boolean g() {
        return this.f8661h;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public String getAdSessionId() {
        return this.f8662i;
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public AdSessionStatePublisher getAdSessionStatePublisher() {
        return this.f8659f;
    }

    public boolean h() {
        return this.f8657c.isNativeImpressionOwner();
    }

    public boolean i() {
        return this.f8657c.isNativeMediaEventsOwner();
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void registerAdView(View view) {
        if (this.f8661h) {
            return;
        }
        e.a(view, "AdView is null");
        if (d() == view) {
            return;
        }
        c(view);
        getAdSessionStatePublisher().i();
        d(view);
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void removeAllFriendlyObstructions() {
        if (this.f8661h) {
            return;
        }
        this.d.clear();
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void removeFriendlyObstruction(View view) {
        if (this.f8661h) {
            return;
        }
        b(view);
        c cVarA = a(view);
        if (cVarA != null) {
            this.d.remove(cVarA);
        }
    }

    @Override // com.iab.omid.library.corpmailru.adsession.AdSession
    public void start() {
        if (this.f8660g) {
            return;
        }
        this.f8660g = true;
        com.iab.omid.library.corpmailru.b.a.a().b(this);
        this.f8659f.a(f.a().d());
        this.f8659f.a(this, this.f8656b);
    }
}
