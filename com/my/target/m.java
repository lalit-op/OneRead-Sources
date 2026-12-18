package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.o;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m<T extends o> {
    public static JSONObject a(String str, y4.a aVar, y4 y4Var, List<String> list) {
        String str2;
        if (str != null) {
            str = str.trim();
        }
        if (str == null || "".equals(str)) {
            str2 = "AdResponseParser: Parsing ad response: empty data";
        } else {
            c9.a("AdResponseParser: Converting to JSON...");
            try {
                JSONObject jSONObject = new JSONObject(str);
                b(jSONObject);
                if (!a(jSONObject)) {
                    c9.a("AdResponseParser: Invalid json version");
                    return null;
                }
                a(list, jSONObject);
                boolean zOptBoolean = jSONObject.optBoolean("sdk_ms", false);
                aVar.a(zOptBoolean);
                y4Var.a(zOptBoolean);
                c9.a("AdResponseParser: Done");
                return jSONObject;
            } catch (Throwable th2) {
                str2 = "AdResponseParser: Parsing ad response error: " + th2.getMessage();
            }
        }
        c9.a(str2);
        return null;
    }

    public static void a(List<String> list, JSONObject jSONObject) {
        if (list == null) {
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("hosts");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i10, null);
                    if (TextUtils.isEmpty(strOptString)) {
                        c9.a("AdResponseParser: Invalid host-string at position " + i10);
                    } else {
                        list.add(strOptString);
                    }
                }
            }
        } catch (Throwable unused) {
            c9.a("AdResponseParser Error: Exception while handling hosts");
        }
    }

    public static boolean a(String str) {
        String str2;
        String str3;
        if (str == null) {
            str2 = "AdResponseParser: Null data";
        } else {
            String strTrim = str.trim();
            if (strTrim.length() != 0) {
                if (isVast(strTrim)) {
                    str3 = "AdResponseParser: Vast is received";
                } else if (strTrim.startsWith("{") && strTrim.endsWith("}")) {
                    str3 = "AdResponseParser: JSON is received";
                } else {
                    str2 = "AdResponseParser: Unsupported data is received";
                }
                c9.a(str3);
                return true;
            }
            str2 = "AdResponseParser: Empty data";
        }
        c9.a(str2);
        return false;
    }

    public static boolean a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("version");
            c9.a("AdResponseParser: JSON version " + string);
            int iIndexOf = string.indexOf(".");
            return iIndexOf > 0 && Integer.parseInt(string.substring(0, iIndexOf), 10) == 2;
        } catch (Throwable th2) {
            a.j.n(th2, new StringBuilder("AdResponseParser Error: Check version failed - "));
        }
    }

    public static void b(JSONObject jSONObject) {
        if (!c9.f8925a && jSONObject.optBoolean("sdk_debug_mode", false)) {
            c9.f8925a = true;
        }
    }

    public static boolean isVast(String str) {
        String strTrim = str.trim();
        return strTrim.startsWith("<VAST") || strTrim.startsWith("<?xml");
    }

    public abstract T a(String str, p pVar, T t, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context);
}
