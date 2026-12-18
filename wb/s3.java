package wb;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.ads.ADRequestList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class s3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f18304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f18305c;
    public final /* synthetic */ w3 d;

    public s3(w3 w3Var) {
        this.d = w3Var;
        com.google.android.gms.common.internal.l.e("default_event_parameters");
        this.f18303a = "default_event_parameters";
        this.f18304b = new Bundle();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    public final Bundle a() {
        byte b10;
        if (this.f18305c == null) {
            w3 w3Var = this.d;
            String string = w3Var.g().getString(this.f18303a, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i10);
                            String string2 = jSONObject.getString(ADRequestList.ORDER_NULL);
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode == 115 && string3.equals(ADRequestList.SELF)) {
                                        b10 = 0;
                                    } else {
                                        b10 = -1;
                                    }
                                } else if (string3.equals("l")) {
                                    b10 = 2;
                                } else {
                                    b10 = -1;
                                }
                            } else if (string3.equals("d")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            if (b10 == 0) {
                                bundle.putString(string2, jSONObject.getString("v"));
                            } else if (b10 == 1) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else if (b10 != 2) {
                                i3 i3Var = w3Var.f18367a.f18131i;
                                l4.g(i3Var);
                                i3Var.f18035f.b(string3, "Unrecognized persisted bundle type. Type");
                            } else {
                                bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            i3 i3Var2 = w3Var.f18367a.f18131i;
                            l4.g(i3Var2);
                            i3Var2.f18035f.a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f18305c = bundle;
                } catch (JSONException unused2) {
                    i3 i3Var3 = w3Var.f18367a.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18035f.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f18305c == null) {
                this.f18305c = this.f18304b;
            }
        }
        return this.f18305c;
    }

    public final void b(Bundle bundle) {
        String str;
        if (bundle == null) {
            bundle = new Bundle();
        }
        w3 w3Var = this.d;
        SharedPreferences.Editor editorEdit = w3Var.g().edit();
        int size = bundle.size();
        String str2 = this.f18303a;
        if (size == 0) {
            editorEdit.remove(str2);
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(ADRequestList.ORDER_NULL, str3);
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            str = ADRequestList.SELF;
                        } else if (obj instanceof Long) {
                            str = "l";
                        } else if (obj instanceof Double) {
                            str = "d";
                        } else {
                            i3 i3Var = w3Var.f18367a.f18131i;
                            l4.g(i3Var);
                            i3Var.f18035f.b(obj.getClass(), "Cannot serialize bundle value to SharedPreferences. Type");
                        }
                        jSONObject.put("t", str);
                        jSONArray.put(jSONObject);
                    } catch (JSONException e4) {
                        i3 i3Var2 = w3Var.f18367a.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18035f.b(e4, "Cannot serialize bundle value to SharedPreferences");
                    }
                }
            }
            editorEdit.putString(str2, jSONArray.toString());
        }
        editorEdit.apply();
        this.f18305c = bundle;
    }
}
