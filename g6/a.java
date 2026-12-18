package g6;

import android.content.res.AssetManager;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashMap;
import m6.c;
import t2.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final AssetManager d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f11468a = new f(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f11469b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f11470c = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f11471e = ".ttf";

    public a(Drawable.Callback callback) {
        AssetManager assets;
        if (callback instanceof View) {
            assets = ((View) callback).getContext().getAssets();
        } else {
            c.b("LottieDrawable must be inside of a view for images to work.");
            assets = null;
        }
        this.d = assets;
    }
}
