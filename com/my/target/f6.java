package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k6 f9096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w0 f9097b;

    public f6(k6 k6Var, p pVar, j jVar, Context context) {
        this.f9096a = k6Var;
        this.f9097b = w0.a(pVar, jVar, context);
    }

    public static f6 a(k6 k6Var, p pVar, j jVar, Context context) {
        return new f6(k6Var, pVar, jVar, context);
    }

    public void a(JSONObject jSONObject, e6 e6Var) {
        this.f9097b.a(jSONObject, e6Var);
        e6Var.setHasNotification(jSONObject.optBoolean("hasNotification", e6Var.isHasNotification()));
        e6Var.setBanner(jSONObject.optBoolean("Banner", e6Var.isBanner()));
        e6Var.setRequireCategoryHighlight(jSONObject.optBoolean("RequireCategoryHighlight", e6Var.isRequireCategoryHighlight()));
        e6Var.setItemHighlight(jSONObject.optBoolean("ItemHighlight", e6Var.isItemHighlight()));
        e6Var.setMain(jSONObject.optBoolean("Main", e6Var.isMain()));
        e6Var.setRequireWifi(jSONObject.optBoolean("RequireWifi", e6Var.isRequireWifi()));
        e6Var.setSubItem(jSONObject.optBoolean("subitem", e6Var.isSubItem()));
        e6Var.setBubbleId(jSONObject.optString("bubble_id", e6Var.getBubbleId()));
        e6Var.setLabelType(jSONObject.optString("labelType", e6Var.getLabelType()));
        e6Var.setStatus(jSONObject.optString("status", e6Var.getStatus()));
        e6Var.setMrgsId(jSONObject.optInt("mrgs_id"));
        e6Var.setCoins(jSONObject.optInt("coins"));
        e6Var.setCoinsIconBgColor(h4.a(jSONObject, "coins_icon_bgcolor", e6Var.getCoinsIconBgColor()));
        e6Var.setCoinsIconTextColor(h4.a(jSONObject, "coins_icon_textcolor", e6Var.getCoinsIconTextColor()));
        String strOptString = jSONObject.optString("icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            e6Var.setIcon(ImageData.newImageData(strOptString));
        }
        String strOptString2 = jSONObject.optString("coins_icon_hd");
        if (!TextUtils.isEmpty(strOptString2)) {
            e6Var.setCoinsIcon(ImageData.newImageData(strOptString2));
        }
        String strOptString3 = jSONObject.optString("cross_notif_icon_hd");
        if (!TextUtils.isEmpty(strOptString3)) {
            e6Var.setCrossNotifIcon(ImageData.newImageData(strOptString3));
        }
        String strD = this.f9096a.d();
        if (!TextUtils.isEmpty(strD)) {
            e6Var.setBubbleIcon(ImageData.newImageData(strD));
        }
        String strE = this.f9096a.e();
        if (!TextUtils.isEmpty(strE)) {
            e6Var.setGotoAppIcon(ImageData.newImageData(strE));
        }
        String strH = this.f9096a.h();
        if (!TextUtils.isEmpty(strH)) {
            e6Var.setLabelIcon(ImageData.newImageData(strH));
        }
        String status = e6Var.getStatus();
        if (status != null) {
            String strA = this.f9096a.a(status);
            if (!TextUtils.isEmpty(strA)) {
                e6Var.setStatusIcon(ImageData.newImageData(strA));
            }
        }
        String strG = this.f9096a.g();
        if (!e6Var.isItemHighlight() || TextUtils.isEmpty(strG)) {
            return;
        }
        e6Var.setItemHighlightIcon(ImageData.newImageData(strG));
    }
}
