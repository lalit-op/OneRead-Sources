package we;

import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final JSONObject f18649m;

    public f(ve.e eVar, fd.e eVar2, JSONObject jSONObject, String str) {
        super(eVar, eVar2);
        this.f18649m = jSONObject;
        if (TextUtils.isEmpty(str)) {
            this.f18636a = new IllegalArgumentException("mContentType is null or empty");
        }
        n("X-Goog-Upload-Protocol", "resumable");
        n("X-Goog-Upload-Command", "start");
        n("X-Goog-Upload-Header-Content-Type", str);
    }

    @Override // we.a
    public final void c() {
    }

    @Override // we.a
    public final JSONObject d() {
        return this.f18649m;
    }

    @Override // we.a
    public final Map<String, String> g() {
        HashMap map = new HashMap();
        String path = this.f18637b.f17302b.getPath();
        if (path == null) {
            path = "";
        } else if (path.startsWith(PackagingURIHelper.FORWARD_SLASH_STRING)) {
            path = path.substring(1);
        }
        map.put("name", path);
        map.put("uploadType", "resumable");
        return map;
    }

    @Override // we.a
    public final Uri j() {
        ve.e eVar = this.f18637b;
        String authority = eVar.f17302b.getAuthority();
        Uri.Builder builderBuildUpon = eVar.f17301a.buildUpon();
        builderBuildUpon.appendPath("b");
        builderBuildUpon.appendPath(authority);
        builderBuildUpon.appendPath("o");
        return builderBuildUpon.build();
    }
}
