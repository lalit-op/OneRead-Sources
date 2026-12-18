package com.my.target;

import android.content.Context;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class z5 extends n<a6> {
    public static z5 a() {
        return new z5();
    }

    @Override // com.my.target.n
    public a6 a(a6 a6Var, j jVar, Context context) {
        List<n5> listC = a6Var.c();
        if (listC.isEmpty()) {
            o4 o4VarB = a6Var.b();
            if (o4VarB == null || !o4VarB.b()) {
                return null;
            }
            return a6Var;
        }
        ArrayList arrayList = new ArrayList();
        int cachePolicy = jVar.getCachePolicy();
        boolean z10 = cachePolicy == 0 || cachePolicy == 1;
        for (n5 n5Var : listC) {
            k4<VideoData> videoBanner = n5Var.getVideoBanner();
            if (videoBanner != null) {
                VideoData videoData = (VideoData) videoBanner.getMediaData();
                boolean z11 = cachePolicy == 0 || cachePolicy == 2;
                if (videoData != null && z11 && videoData.isCacheable()) {
                    videoData.setData(v1.d().a(videoData.getUrl(), null, context));
                }
            }
            ImageData image = n5Var.getImage();
            if (image != null) {
                image.useCache(true);
                if (z10) {
                    arrayList.add(image);
                }
            }
            ImageData icon = n5Var.getIcon();
            if (icon != null) {
                icon.useCache(true);
                if (z10) {
                    arrayList.add(icon);
                }
            }
            Iterator<p5> it = n5Var.getNativeAdCards().iterator();
            while (it.hasNext()) {
                ImageData image2 = it.next().getImage();
                if (image2 != null) {
                    image2.useCache(true);
                    if (z10) {
                        arrayList.add(image2);
                    }
                }
            }
            c adChoices = n5Var.getAdChoices();
            if (adChoices != null) {
                ImageData imageDataC = adChoices.c();
                imageDataC.useCache(true);
                if (z10) {
                    arrayList.add(imageDataC);
                }
            }
            ImageData ctcIcon = n5Var.getCtcIcon();
            if (ctcIcon != null) {
                arrayList.add(ctcIcon);
            }
        }
        if (arrayList.size() > 0) {
            d2.a(arrayList).a(jVar.getSlotId(), (String) null).c(context);
        }
        return a6Var;
    }
}
