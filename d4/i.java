package d4;

import alldocumentreader.office.viewer.filereader.R;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f10187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f10188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q[] f10189c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10191f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f10192g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public final int f10193h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f10194i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PendingIntent f10195j;

    public i(String str, PendingIntent pendingIntent) {
        int i10;
        StringBuilder sb2;
        IconCompat iconCompatA = IconCompat.a(R.drawable.common_full_open_on_phone);
        Bundle bundle = new Bundle();
        this.f10190e = true;
        this.f10188b = iconCompatA;
        int iIntValue = iconCompatA.f3559a;
        if (iIntValue == -1 && (i10 = Build.VERSION.SDK_INT) >= 23) {
            Icon icon = (Icon) iconCompatA.f3560b;
            if (i10 >= 28) {
                iIntValue = icon.getType();
            } else {
                try {
                    iIntValue = ((Integer) icon.getClass().getMethod("getType", new Class[0]).invoke(icon, new Object[0])).intValue();
                } catch (IllegalAccessException e4) {
                    e = e4;
                    sb2 = new StringBuilder("Unable to get icon type ");
                    sb2.append(icon);
                    Log.e("IconCompat", sb2.toString(), e);
                    iIntValue = -1;
                } catch (NoSuchMethodException e10) {
                    e = e10;
                    sb2 = new StringBuilder("Unable to get icon type ");
                    sb2.append(icon);
                    Log.e("IconCompat", sb2.toString(), e);
                    iIntValue = -1;
                } catch (InvocationTargetException e11) {
                    e = e11;
                    sb2 = new StringBuilder("Unable to get icon type ");
                    sb2.append(icon);
                    Log.e("IconCompat", sb2.toString(), e);
                    iIntValue = -1;
                }
            }
        }
        if (iIntValue == 2) {
            this.f10193h = iconCompatA.b();
        }
        this.f10194i = k.b(str);
        this.f10195j = pendingIntent;
        this.f10187a = bundle;
        this.f10189c = null;
        this.d = true;
        this.f10191f = 0;
        this.f10190e = true;
        this.f10192g = false;
    }
}
