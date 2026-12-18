package com.my.target;

import android.content.Context;
import android.graphics.Point;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class n3 extends n<o3> {
    public static n3 a() {
        return new n3();
    }

    public final ImageData a(List<ImageData> list, int i10, int i11) {
        float width;
        float f10;
        ImageData imageData = null;
        if (list.size() == 0) {
            return null;
        }
        if (i11 == 0 || i10 == 0) {
            c9.a("InterstitialAdResultProcessor: Display size is zero");
            return null;
        }
        float f11 = i10;
        float f12 = i11;
        float f13 = f11 / f12;
        float f14 = 0.0f;
        for (ImageData imageData2 : list) {
            if (imageData2.getWidth() > 0 && imageData2.getHeight() > 0) {
                float width2 = imageData2.getWidth() / imageData2.getHeight();
                if (f13 < width2) {
                    width = imageData2.getWidth();
                    if (width > f11) {
                        width = f11;
                    }
                    f10 = width / width2;
                } else {
                    float height = imageData2.getHeight();
                    if (height > f12) {
                        height = f12;
                    }
                    float f15 = height;
                    width = width2 * height;
                    f10 = f15;
                }
                float f16 = f10 * width;
                if (f16 <= f14) {
                    break;
                }
                imageData = imageData2;
                f14 = f16;
            }
        }
        return imageData;
    }

    @Override // com.my.target.n
    public o3 a(o3 o3Var, j jVar, Context context) {
        z2 z2VarC = o3Var.c();
        if (z2VarC != null) {
            if (a(context, jVar, z2VarC)) {
                return o3Var;
            }
            return null;
        }
        o4 o4VarB = o3Var.b();
        if (o4VarB == null || !o4VarB.b()) {
            return null;
        }
        return o3Var;
    }

    public final void a(e3 e3Var, j jVar, Context context) {
        ArrayList arrayList = new ArrayList();
        c adChoices = e3Var.getAdChoices();
        if (adChoices != null) {
            arrayList.add(adChoices.c());
        }
        ImageData closeIcon = e3Var.getCloseIcon();
        if (closeIcon != null) {
            arrayList.add(closeIcon);
        }
        d2.a(arrayList).a(jVar.getSlotId(), e3Var.getId()).c(context);
    }

    public final boolean a(Context context, j jVar, z2 z2Var) {
        if (z2Var instanceof j3) {
            return a((j3) z2Var, jVar, context);
        }
        if (z2Var instanceof g3) {
            return a((g3) z2Var, jVar, context);
        }
        if (!(z2Var instanceof e3)) {
            return false;
        }
        a((e3) z2Var, jVar, context);
        return true;
    }

    public final boolean a(g3 g3Var, j jVar, Context context) {
        ImageData closeIcon;
        ArrayList arrayList = new ArrayList();
        Point pointB = d9.b(context);
        ImageData imageDataA = a(g3Var.getPortraitImages(), Math.min(pointB.x, pointB.y), Math.max(pointB.x, pointB.y));
        if (imageDataA != null) {
            arrayList.add(imageDataA);
            g3Var.setOptimalPortraitImage(imageDataA);
        }
        ImageData imageDataA2 = a(g3Var.getLandscapeImages(), Math.max(pointB.x, pointB.y), Math.min(pointB.x, pointB.y));
        if (imageDataA2 != null) {
            arrayList.add(imageDataA2);
            g3Var.setOptimalLandscapeImage(imageDataA2);
        }
        if ((imageDataA != null || imageDataA2 != null) && (closeIcon = g3Var.getCloseIcon()) != null) {
            arrayList.add(closeIcon);
        }
        c adChoices = g3Var.getAdChoices();
        if (adChoices != null) {
            arrayList.add(adChoices.c());
        }
        if (arrayList.size() <= 0) {
            return false;
        }
        d2.a(arrayList).a(jVar.getSlotId(), g3Var.getId()).c(context);
        if (imageDataA == null || imageDataA.getBitmap() == null) {
            return (imageDataA2 == null || imageDataA2.getBitmap() == null) ? false : true;
        }
        return true;
    }

    public final boolean a(j3 j3Var, j jVar, Context context) {
        ArrayList arrayList = new ArrayList();
        k4<VideoData> videoBanner = j3Var.getVideoBanner();
        if (videoBanner != null) {
            if (videoBanner.getPreview() != null) {
                arrayList.add(videoBanner.getPreview());
            }
            VideoData videoData = (VideoData) videoBanner.getMediaData();
            if (videoData != null && videoData.isCacheable()) {
                String strA = v1.d().a(videoData.getUrl(), null, context);
                if (strA != null) {
                    videoData.setData(strA);
                } else if (j3Var.isVideoRequired()) {
                    return false;
                }
            }
        }
        if (j3Var.getImage() != null) {
            arrayList.add(j3Var.getImage());
        }
        if (j3Var.getIcon() != null) {
            arrayList.add(j3Var.getIcon());
        }
        if (j3Var.getCloseIcon() != null) {
            arrayList.add(j3Var.getCloseIcon());
        }
        if (j3Var.getAdIcon() != null) {
            arrayList.add(j3Var.getAdIcon());
        }
        if (j3Var.getAdChoices() != null) {
            arrayList.add(j3Var.getAdChoices().c());
        }
        ImageData imageDataI = j3Var.getPromoStyleSettings().i();
        if (imageDataI != null) {
            arrayList.add(imageDataI);
        }
        List<b3> interstitialAdCards = j3Var.getInterstitialAdCards();
        if (!interstitialAdCards.isEmpty()) {
            Iterator<b3> it = interstitialAdCards.iterator();
            while (it.hasNext()) {
                ImageData image = it.next().getImage();
                if (image != null) {
                    arrayList.add(image);
                }
            }
        }
        z2 endCard = j3Var.getEndCard();
        if (endCard != null && !a(context, jVar, endCard)) {
            j3Var.setEndCard(null);
        }
        if (arrayList.size() <= 0) {
            return true;
        }
        d2.a(arrayList).a(jVar.getSlotId(), j3Var.getId()).c(context);
        return true;
    }
}
