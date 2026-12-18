package g6;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import c6.m;
import java.util.HashMap;
import java.util.Map;
import m6.c;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final Object d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, m> f11474c;

    public b(Drawable.Callback callback, String str, Map map) {
        this.f11473b = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            this.f11473b = str.concat(PackagingURIHelper.FORWARD_SLASH_STRING);
        }
        if (callback instanceof View) {
            this.f11472a = ((View) callback).getContext();
            this.f11474c = map;
        } else {
            c.b("LottieDrawable must be inside of a view for images to work.");
            this.f11474c = new HashMap();
            this.f11472a = null;
        }
    }
}
