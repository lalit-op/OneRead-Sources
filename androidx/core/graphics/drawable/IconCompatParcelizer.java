package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcelable;
import androidx.appcompat.widget.wps.fc.codec.CharEncoding;
import java.nio.charset.Charset;
import l5.a;

/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(a aVar) {
        Parcelable parcelable;
        IconCompat iconCompat = new IconCompat();
        int i10 = iconCompat.f3559a;
        if (aVar.h(1)) {
            i10 = aVar.i();
        }
        iconCompat.f3559a = i10;
        byte[] bArrF = iconCompat.f3561c;
        if (aVar.h(2)) {
            bArrF = aVar.f();
        }
        iconCompat.f3561c = bArrF;
        Parcelable parcelableJ = iconCompat.d;
        if (aVar.h(3)) {
            parcelableJ = aVar.j();
        }
        iconCompat.d = parcelableJ;
        int i11 = iconCompat.f3562e;
        if (aVar.h(4)) {
            i11 = aVar.i();
        }
        iconCompat.f3562e = i11;
        int i12 = iconCompat.f3563f;
        if (aVar.h(5)) {
            i12 = aVar.i();
        }
        iconCompat.f3563f = i12;
        Parcelable parcelableJ2 = iconCompat.f3564g;
        if (aVar.h(6)) {
            parcelableJ2 = aVar.j();
        }
        iconCompat.f3564g = (ColorStateList) parcelableJ2;
        String strK = iconCompat.f3566i;
        if (aVar.h(7)) {
            strK = aVar.k();
        }
        iconCompat.f3566i = strK;
        String strK2 = iconCompat.f3567j;
        if (aVar.h(8)) {
            strK2 = aVar.k();
        }
        iconCompat.f3567j = strK2;
        iconCompat.f3565h = PorterDuff.Mode.valueOf(iconCompat.f3566i);
        switch (iconCompat.f3559a) {
            case -1:
                parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.f3560b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.f3560b = parcelable;
                } else {
                    byte[] bArr = iconCompat.f3561c;
                    iconCompat.f3560b = bArr;
                    iconCompat.f3559a = 3;
                    iconCompat.f3562e = 0;
                    iconCompat.f3563f = bArr.length;
                }
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.f3561c, Charset.forName(CharEncoding.UTF_16));
                iconCompat.f3560b = str;
                if (iconCompat.f3559a == 2 && iconCompat.f3567j == null) {
                    iconCompat.f3567j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.f3560b = iconCompat.f3561c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, a aVar) {
        aVar.getClass();
        iconCompat.f3566i = iconCompat.f3565h.name();
        switch (iconCompat.f3559a) {
            case -1:
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.f3560b;
                break;
            case 2:
                iconCompat.f3561c = ((String) iconCompat.f3560b).getBytes(Charset.forName(CharEncoding.UTF_16));
                break;
            case 3:
                iconCompat.f3561c = (byte[]) iconCompat.f3560b;
                break;
            case 4:
            case 6:
                iconCompat.f3561c = iconCompat.f3560b.toString().getBytes(Charset.forName(CharEncoding.UTF_16));
                break;
        }
        int i10 = iconCompat.f3559a;
        if (-1 != i10) {
            aVar.m(1);
            aVar.q(i10);
        }
        byte[] bArr = iconCompat.f3561c;
        if (bArr != null) {
            aVar.m(2);
            aVar.o(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            aVar.m(3);
            aVar.r(parcelable);
        }
        int i11 = iconCompat.f3562e;
        if (i11 != 0) {
            aVar.m(4);
            aVar.q(i11);
        }
        int i12 = iconCompat.f3563f;
        if (i12 != 0) {
            aVar.m(5);
            aVar.q(i12);
        }
        ColorStateList colorStateList = iconCompat.f3564g;
        if (colorStateList != null) {
            aVar.m(6);
            aVar.r(colorStateList);
        }
        String str = iconCompat.f3566i;
        if (str != null) {
            aVar.m(7);
            aVar.s(str);
        }
        String str2 = iconCompat.f3567j;
        if (str2 != null) {
            aVar.m(8);
            aVar.s(str2);
        }
    }
}
