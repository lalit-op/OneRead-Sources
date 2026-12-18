package z7;

import a.m;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.text.TextUtils;
import n4.i;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static a f19806g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19809c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f19810e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f19811f;

    public a(Context context) {
        this.f19807a = false;
        this.f19808b = Color.parseColor("#FE0000");
        this.f19809c = 7;
        this.d = 7;
        i iVar = new i();
        this.f19810e = iVar;
        i iVar2 = new i();
        this.f19811f = iVar2;
        if (a8.i.f189b == null) {
            a8.i.f189b = new a8.i(context);
        }
        SharedPreferences sharedPreferences = a8.i.f189b.f190a;
        String string = sharedPreferences == null ? "" : sharedPreferences.getString("user_key", "");
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            this.f19807a = jSONObject.optBoolean("keep_on", false);
            i iVarX = m.X(jSONObject.optString("all_sort", ""));
            int i10 = iVarX.f14730c;
            int i11 = 11;
            iVar.f14730c = i10 == 0 ? 11 : i10;
            int i12 = iVarX.f14729b;
            int i13 = 2;
            iVar.f14729b = i12 == 0 ? 2 : i12;
            i iVarX2 = m.X(jSONObject.optString("favorite_sort", ""));
            int i14 = iVarX2.f14730c;
            if (i14 != 0) {
                i11 = i14;
            }
            iVar2.f14730c = i11;
            int i15 = iVarX2.f14729b;
            if (i15 != 0) {
                i13 = i15;
            }
            iVar2.f14729b = i13;
            this.f19809c = jSONObject.optInt("paint_th", 7);
            this.d = jSONObject.optInt("xp_th", 7);
            this.f19808b = jSONObject.optInt("paint_color", Color.parseColor("#FE0000"));
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static a a(Context context) {
        if (f19806g == null) {
            f19806g = new a(context.getApplicationContext());
        }
        return f19806g;
    }
}
