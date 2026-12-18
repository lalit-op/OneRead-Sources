package ya;

import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbap;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbyt;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzeyc;
import com.google.android.gms.internal.ads.zzfng;
import com.google.android.gms.internal.ads.zzfoh;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {
    public static WindowManager.LayoutParams a() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) wa.u.d.f17802c.zzb(zzbar.zzhs)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static JSONObject b(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    int i10 = point2.x;
                    wa.s sVar = wa.s.f17771f;
                    jSONObject3.put("x", sVar.f17772a.zzb(context, i10));
                    jSONObject3.put("y", sVar.f17772a.zzb(context, point2.y));
                    jSONObject3.put("start_x", sVar.f17772a.zzb(context, point.x));
                    jSONObject3.put("start_y", sVar.f17772a.zzb(context, point.y));
                    jSONObject = jSONObject3;
                } catch (JSONException e4) {
                    zzbza.zzh("Error occurred while putting signals into JSON object.", e4);
                }
                jSONObject2.put("click_point", jSONObject);
                jSONObject2.put("asset_id", str);
                return jSONObject2;
            } catch (Exception e10) {
                e = e10;
                jSONObject = jSONObject2;
                zzbza.zzh("Error occurred while grabbing click signals.", e);
                return jSONObject;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public static JSONObject c(Context context, Map map, Map map2, View view, ImageView.ScaleType scaleType) {
        Iterator it;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3 = new JSONObject();
        if (map == null || view == null) {
            return jSONObject3;
        }
        int i10 = 2;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry = (Map.Entry) it2.next();
            View view2 = (View) ((WeakReference) entry.getValue()).get();
            if (view2 != null) {
                int[] iArr2 = new int[i10];
                view2.getLocationOnScreen(iArr2);
                JSONObject jSONObject4 = new JSONObject();
                JSONObject jSONObject5 = new JSONObject();
                it = it2;
                try {
                    int measuredWidth = view2.getMeasuredWidth();
                    JSONObject jSONObject6 = jSONObject3;
                    try {
                        wa.s sVar = wa.s.f17771f;
                        try {
                            zzbyt zzbytVar = sVar.f17772a;
                            zzbyt zzbytVar2 = sVar.f17772a;
                            jSONObject5.put("width", zzbytVar.zzb(context, measuredWidth));
                            jSONObject5.put("height", zzbytVar2.zzb(context, view2.getMeasuredHeight()));
                            jSONObject5.put("x", zzbytVar2.zzb(context, iArr2[0] - iArr[0]));
                            jSONObject5.put("y", zzbytVar2.zzb(context, iArr2[1] - iArr[1]));
                            jSONObject5.put("relative_to", "ad_view");
                            jSONObject4.put("frame", jSONObject5);
                            Rect rect = new Rect();
                            if (view2.getLocalVisibleRect(rect)) {
                                jSONObject2 = i(context, rect);
                            } else {
                                jSONObject2 = new JSONObject();
                                jSONObject2.put("width", 0);
                                jSONObject2.put("height", 0);
                                jSONObject2.put("x", zzbytVar2.zzb(context, iArr2[0] - iArr[0]));
                                jSONObject2.put("y", zzbytVar2.zzb(context, iArr2[1] - iArr[1]));
                                jSONObject2.put("relative_to", "ad_view");
                            }
                            jSONObject4.put("visible_bounds", jSONObject2);
                            if (((String) entry.getKey()).equals("3010")) {
                                zzbaj zzbajVar = zzbar.zzhm;
                                wa.u uVar = wa.u.d;
                                zzbap zzbapVar = uVar.f17802c;
                                zzbap zzbapVar2 = uVar.f17802c;
                                if (((Boolean) zzbapVar.zzb(zzbajVar)).booleanValue()) {
                                    jSONObject4.put("mediaview_graphics_matrix", view2.getMatrix().toShortString());
                                }
                                if (((Boolean) zzbapVar2.zzb(zzbar.zzhn)).booleanValue()) {
                                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                    int i11 = layoutParams.width;
                                    int i12 = 3;
                                    jSONObject4.put("view_width_layout_type", (i11 != -2 ? i11 != -1 ? 2 : 3 : 4) - 1);
                                    int i13 = layoutParams.height;
                                    if (i13 == -2) {
                                        i12 = 4;
                                    } else if (i13 != -1) {
                                        i12 = 2;
                                    }
                                    jSONObject4.put("view_height_layout_type", i12 - 1);
                                }
                                if (((Boolean) zzbapVar2.zzb(zzbar.zzho)).booleanValue()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(view2.getId()));
                                    for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        arrayList.add(Integer.valueOf(((View) parent).getId()));
                                    }
                                    jSONObject4.put("view_path", TextUtils.join(PackagingURIHelper.FORWARD_SLASH_STRING, arrayList));
                                }
                                if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzhp)).booleanValue() && scaleType != null) {
                                    jSONObject4.put("mediaview_scale_type", scaleType.ordinal());
                                }
                            }
                            if (view2 instanceof TextView) {
                                TextView textView = (TextView) view2;
                                jSONObject4.put("text_color", textView.getCurrentTextColor());
                                jSONObject4.put("font_size", textView.getTextSize());
                                jSONObject4.put("text", textView.getText());
                            }
                            jSONObject4.put("is_clickable", map2 != null && map2.containsKey(entry.getKey()) && view2.isClickable());
                            jSONObject = jSONObject6;
                            try {
                                jSONObject.put((String) entry.getKey(), jSONObject4);
                            } catch (JSONException unused) {
                                zzbza.zzj("Unable to get asset views information");
                            }
                        } catch (JSONException unused2) {
                            jSONObject = jSONObject6;
                            zzbza.zzj("Unable to get asset views information");
                            jSONObject3 = jSONObject;
                            i10 = 2;
                            it2 = it;
                        }
                    } catch (JSONException unused3) {
                    }
                } catch (JSONException unused4) {
                    jSONObject = jSONObject3;
                }
            } else {
                it = it2;
                jSONObject = jSONObject3;
            }
            jSONObject3 = jSONObject;
            i10 = 2;
            it2 = it;
        }
        return jSONObject3;
    }

    public static JSONObject d(Context context, View view) {
        boolean z10;
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        try {
            h1 h1Var = va.q.B.f17160c;
            jSONObject.put("can_show_on_lock_screen", h1.y(view));
            if (context != null) {
                Object systemService = context.getSystemService("keyguard");
                KeyguardManager keyguardManager = (systemService == null || !(systemService instanceof KeyguardManager)) ? null : (KeyguardManager) systemService;
                if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                    z10 = true;
                }
                jSONObject.put("is_keyguard_locked", z10);
                return jSONObject;
            }
            z10 = false;
            jSONObject.put("is_keyguard_locked", z10);
        } catch (JSONException unused) {
            zzbza.zzj("Unable to get lock screen information");
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    public static JSONObject e(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        try {
            boolean z10 = false;
            if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzhl)).booleanValue()) {
                h1 h1Var = va.q.B.f17160c;
                ViewParent parent = view.getParent();
                while (parent != null && !(parent instanceof ScrollView)) {
                    parent = parent.getParent();
                }
                if (parent != null) {
                    z10 = true;
                }
            } else {
                h1 h1Var2 = va.q.B.f17160c;
                ViewParent parent2 = view.getParent();
                while (parent2 != null && !(parent2 instanceof AdapterView)) {
                    parent2 = parent2.getParent();
                }
                if ((parent2 == null ? -1 : ((AdapterView) parent2).getPositionForView(view)) != -1) {
                    z10 = true;
                }
            }
            jSONObject.put("contained_in_scroll_view", z10);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0146  */
    public static JSONObject f(Context context, View view) {
        String str;
        byte b10;
        JSONObject jSONObjectI;
        JSONObject jSONObject = new JSONObject();
        if (view == null) {
            return jSONObject;
        }
        int i10 = 0;
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int[] iArr2 = {view.getMeasuredWidth(), view.getMeasuredHeight()};
            for (ViewParent parent = view.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                iArr2[0] = Math.min(viewGroup.getMeasuredWidth(), iArr2[0]);
                iArr2[1] = Math.min(viewGroup.getMeasuredHeight(), iArr2[1]);
            }
            JSONObject jSONObject2 = new JSONObject();
            int measuredWidth = view.getMeasuredWidth();
            wa.s sVar = wa.s.f17771f;
            zzbyt zzbytVar = sVar.f17772a;
            zzbyt zzbytVar2 = sVar.f17772a;
            jSONObject2.put("width", zzbytVar.zzb(context, measuredWidth));
            jSONObject2.put("height", zzbytVar2.zzb(context, view.getMeasuredHeight()));
            jSONObject2.put("x", zzbytVar2.zzb(context, iArr[0]));
            jSONObject2.put("y", zzbytVar2.zzb(context, iArr[1]));
            jSONObject2.put("maximum_visible_width", zzbytVar2.zzb(context, iArr2[0]));
            jSONObject2.put("maximum_visible_height", zzbytVar2.zzb(context, iArr2[1]));
            jSONObject2.put("relative_to", "window");
            jSONObject.put("frame", jSONObject2);
            Rect rect = new Rect();
            if (view.getGlobalVisibleRect(rect)) {
                jSONObjectI = i(context, rect);
            } else {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("width", 0);
                jSONObject3.put("height", 0);
                jSONObject3.put("x", zzbytVar2.zzb(context, iArr[0]));
                jSONObject3.put("y", zzbytVar2.zzb(context, iArr[1]));
                jSONObject3.put("relative_to", "window");
                jSONObjectI = jSONObject3;
            }
            jSONObject.put("visible_bounds", jSONObjectI);
        } catch (Exception unused) {
            zzbza.zzj("Unable to get native ad view bounding box");
        }
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzfN)).booleanValue()) {
            ViewParent parent2 = view.getParent();
            if (parent2 != null) {
                try {
                    str = (String) parent2.getClass().getMethod("getTemplateTypeName", new Class[0]).invoke(parent2, new Object[0]);
                } catch (IllegalAccessException e4) {
                    e = e4;
                    zzbza.zzh("Cannot access method getTemplateTypeName: ", e);
                    str = "";
                } catch (NoSuchMethodException unused2) {
                    str = "";
                } catch (SecurityException e10) {
                    e = e10;
                    zzbza.zzh("Cannot access method getTemplateTypeName: ", e);
                    str = "";
                } catch (InvocationTargetException e11) {
                    e = e11;
                    zzbza.zzh("Cannot access method getTemplateTypeName: ", e);
                    str = "";
                }
            } else {
                str = "";
            }
            try {
                int iHashCode = str.hashCode();
                if (iHashCode != -2066603854) {
                    if (iHashCode == 2019754500 && str.equals("medium_template")) {
                        b10 = 1;
                    } else {
                        b10 = -1;
                    }
                } else if (str.equals("small_template")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
                if (b10 == 0) {
                    i10 = 1;
                } else if (b10 == 1) {
                    i10 = 2;
                }
                jSONObject.put("native_template_type", i10);
            } catch (JSONException e12) {
                zzbza.zzh("Could not log native template signal to JSON", e12);
            }
        }
        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzhn)).booleanValue()) {
            try {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i11 = layoutParams.width;
                jSONObject.put("view_width_layout_type", (i11 != -2 ? i11 != -1 ? 2 : 3 : 4) - 1);
                int i12 = layoutParams.height;
                jSONObject.put("view_height_layout_type", (i12 != -2 ? i12 != -1 ? 2 : 3 : 4) - 1);
            } catch (Exception unused3) {
                x0.a("Unable to get native ad view layout types");
            }
        }
        return jSONObject;
    }

    public static boolean g(Context context, zzeyc zzeycVar) {
        if (!zzeycVar.zzO) {
            return false;
        }
        zzbaj zzbajVar = zzbar.zzhq;
        wa.u uVar = wa.u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return ((Boolean) uVar.f17802c.zzb(zzbar.zzht)).booleanValue();
        }
        String str = (String) uVar.f17802c.zzb(zzbar.zzhr);
        if (!str.isEmpty() && context != null) {
            String packageName = context.getPackageName();
            Iterator it = zzfoh.zzc(zzfng.zzc(';')).zzd(str).iterator();
            while (it.hasNext()) {
                if (((String) it.next()).equals(packageName)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean h(int i10) {
        zzbaj zzbajVar = zzbar.zzcY;
        wa.u uVar = wa.u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            return ((Boolean) uVar.f17802c.zzb(zzbar.zzcZ)).booleanValue() || i10 <= 15299999;
        }
        return true;
    }

    public static JSONObject i(Context context, Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i10 = rect.right - rect.left;
        wa.s sVar = wa.s.f17771f;
        jSONObject.put("width", sVar.f17772a.zzb(context, i10));
        int i11 = rect.bottom - rect.top;
        zzbyt zzbytVar = sVar.f17772a;
        jSONObject.put("height", zzbytVar.zzb(context, i11));
        jSONObject.put("x", zzbytVar.zzb(context, rect.left));
        jSONObject.put("y", zzbytVar.zzb(context, rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }
}
