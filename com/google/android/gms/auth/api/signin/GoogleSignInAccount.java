package com.google.android.gms.auth.api.signin;

import a.j;
import a.m;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.l;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import nb.a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class GoogleSignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new ib.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7206c;
    public final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7207e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f7208f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f7209g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f7210h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f7211i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List<Scope> f7212j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f7213k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f7214l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashSet f7215m = new HashSet();

    public GoogleSignInAccount(int i10, String str, String str2, String str3, String str4, Uri uri, String str5, long j10, String str6, ArrayList arrayList, String str7, String str8) {
        this.f7204a = i10;
        this.f7205b = str;
        this.f7206c = str2;
        this.d = str3;
        this.f7207e = str4;
        this.f7208f = uri;
        this.f7209g = str5;
        this.f7210h = j10;
        this.f7211i = str6;
        this.f7212j = arrayList;
        this.f7213k = str7;
        this.f7214l = str8;
    }

    public static GoogleSignInAccount t(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j10 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            hashSet.add(new Scope(1, jSONArray.getString(i10)));
        }
        String strOptString2 = jSONObject.optString(FacebookMediationAdapter.KEY_ID);
        String strOptString3 = jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null;
        String strOptString4 = jSONObject.has("email") ? jSONObject.optString("email") : null;
        String strOptString5 = jSONObject.has("displayName") ? jSONObject.optString("displayName") : null;
        String strOptString6 = jSONObject.has("givenName") ? jSONObject.optString("givenName") : null;
        String strOptString7 = jSONObject.has("familyName") ? jSONObject.optString("familyName") : null;
        Long lValueOf = Long.valueOf(j10);
        String string = jSONObject.getString("obfuscatedIdentifier");
        long jLongValue = lValueOf.longValue();
        l.e(string);
        GoogleSignInAccount googleSignInAccount = new GoogleSignInAccount(3, strOptString2, strOptString3, strOptString4, strOptString5, uri, null, jLongValue, string, new ArrayList(hashSet), strOptString6, strOptString7);
        googleSignInAccount.f7209g = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccount;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f7211i.equals(this.f7211i) && googleSignInAccount.s().equals(s());
    }

    public final int hashCode() {
        return s().hashCode() + j.g(this.f7211i, 527, 31);
    }

    public final HashSet s() {
        HashSet hashSet = new HashSet(this.f7212j);
        hashSet.addAll(this.f7215m);
        return hashSet;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = m.Q0(parcel, 20293);
        m.I0(parcel, 1, this.f7204a);
        m.L0(parcel, 2, this.f7205b);
        m.L0(parcel, 3, this.f7206c);
        m.L0(parcel, 4, this.d);
        m.L0(parcel, 5, this.f7207e);
        m.K0(parcel, 6, this.f7208f, i10);
        m.L0(parcel, 7, this.f7209g);
        m.J0(parcel, 8, this.f7210h);
        m.L0(parcel, 9, this.f7211i);
        m.P0(parcel, 10, this.f7212j);
        m.L0(parcel, 11, this.f7213k);
        m.L0(parcel, 12, this.f7214l);
        m.T0(parcel, iQ0);
    }
}
