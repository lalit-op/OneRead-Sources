package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final PorterDuff.Mode f3558k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f3560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f3561c;
    public Parcelable d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f3564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f3565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f3567j;

    public IconCompat() {
        this.f3559a = -1;
        this.f3561c = null;
        this.d = null;
        this.f3562e = 0;
        this.f3563f = 0;
        this.f3564g = null;
        this.f3565h = f3558k;
        this.f3566i = null;
    }

    public IconCompat(int i10) {
        this.f3561c = null;
        this.d = null;
        this.f3562e = 0;
        this.f3563f = 0;
        this.f3564g = null;
        this.f3565h = f3558k;
        this.f3566i = null;
        this.f3559a = 2;
    }

    public static IconCompat a(int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(0);
        iconCompat.f3562e = i10;
        iconCompat.f3560b = "";
        iconCompat.f3567j = "";
        return iconCompat;
    }

    public final int b() {
        int i10;
        int i11 = this.f3559a;
        if (i11 != -1 || (i10 = Build.VERSION.SDK_INT) < 23) {
            if (i11 == 2) {
                return this.f3562e;
            }
            throw new IllegalStateException("called getResId() on " + this);
        }
        Icon icon = (Icon) this.f3560b;
        if (i10 >= 28) {
            return icon.getResId();
        }
        try {
            return ((Integer) icon.getClass().getMethod("getResId", new Class[0]).invoke(icon, new Object[0])).intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon resource", e4);
            return 0;
        }
    }

    public final Uri c() {
        int i10;
        int i11 = this.f3559a;
        if (i11 != -1 || (i10 = Build.VERSION.SDK_INT) < 23) {
            if (i11 == 4 || i11 == 6) {
                return Uri.parse((String) this.f3560b);
            }
            throw new IllegalStateException("called getUri() on " + this);
        }
        Icon icon = (Icon) this.f3560b;
        if (i10 >= 28) {
            return icon.getUri();
        }
        try {
            return (Uri) icon.getClass().getMethod("getUri", new Class[0]).invoke(icon, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e4) {
            Log.e("IconCompat", "Unable to get icon uri", e4);
            return null;
        }
    }

    public final String toString() {
        String str;
        int height;
        if (this.f3559a == -1) {
            return String.valueOf(this.f3560b);
        }
        StringBuilder sb2 = new StringBuilder("Icon(typ=");
        switch (this.f3559a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb2.append(str);
        switch (this.f3559a) {
            case 1:
            case 5:
                sb2.append(" size=");
                sb2.append(((Bitmap) this.f3560b).getWidth());
                sb2.append("x");
                height = ((Bitmap) this.f3560b).getHeight();
                sb2.append(height);
                break;
            case 2:
                sb2.append(" pkg=");
                sb2.append(this.f3567j);
                sb2.append(" id=");
                sb2.append(String.format("0x%08x", Integer.valueOf(b())));
                break;
            case 3:
                sb2.append(" len=");
                sb2.append(this.f3562e);
                if (this.f3563f != 0) {
                    sb2.append(" off=");
                    height = this.f3563f;
                    sb2.append(height);
                }
                break;
            case 4:
            case 6:
                sb2.append(" uri=");
                sb2.append(this.f3560b);
                break;
        }
        if (this.f3564g != null) {
            sb2.append(" tint=");
            sb2.append(this.f3564g);
        }
        if (this.f3565h != f3558k) {
            sb2.append(" mode=");
            sb2.append(this.f3565h);
        }
        sb2.append(")");
        return sb2.toString();
    }
}
