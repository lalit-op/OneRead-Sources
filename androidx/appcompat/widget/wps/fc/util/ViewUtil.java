package androidx.appcompat.widget.wps.fc.util;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class ViewUtil {
    public static int dip2px(Context context, float f10) {
        return (int) ((f10 * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int px2dip(Context context, float f10) {
        return (int) ((f10 / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
