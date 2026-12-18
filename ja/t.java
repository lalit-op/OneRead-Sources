package ja;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f13113a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<String, String> f13114b;

    public final synchronized Map<String, String> a() {
        if (this.f13114b == null) {
            this.f13114b = Collections.unmodifiableMap(new HashMap(this.f13113a));
        }
        return this.f13114b;
    }
}
