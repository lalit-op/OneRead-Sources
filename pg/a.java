package pg;

import com.google.ads.ADRequestList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ADRequestList f15364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f15365b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15366c = false;
    public String d = "";

    public final og.b a() {
        JSONArray orderList;
        int i10;
        ADRequestList aDRequestList = this.f15364a;
        if (aDRequestList == null || aDRequestList.size() == 0 || (orderList = this.f15364a.getOrderList()) == null || orderList.length() != this.f15364a.size() || (i10 = this.f15365b - 1) < 0) {
            return null;
        }
        try {
            return new og.b(i10, this.f15364a.size(), orderList.getString(i10));
        } catch (JSONException e4) {
            e4.printStackTrace();
            return null;
        }
    }
}
