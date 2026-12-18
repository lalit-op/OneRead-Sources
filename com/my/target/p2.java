package com.my.target;

import android.content.Context;
import com.my.target.common.models.AudioData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class p2 extends m<r2> {
    public static m<r2> a() {
        return new p2();
    }

    public static r2 a(String str, p pVar, r2 r2Var, j jVar) {
        f9 f9VarA = f9.a(jVar, pVar);
        f9VarA.c(str);
        String strU = pVar.u();
        if (strU == null) {
            strU = "preroll";
        }
        if (r2Var == null) {
            r2Var = r2.e();
        }
        m4<AudioData> m4VarA = r2Var.a(strU);
        if (m4VarA == null) {
            return r2Var;
        }
        if (f9VarA.c().isEmpty()) {
            p pVarD = f9VarA.d();
            if (pVarD != null) {
                pVarD.e(m4VarA.h());
                int iA = pVar.A();
                if (iA < 0) {
                    iA = m4VarA.a();
                }
                pVarD.d(iA);
                m4VarA.a(pVarD);
            }
        } else {
            a(f9VarA, m4VarA, pVar);
        }
        return r2Var;
    }

    public static r2 a(String str, p pVar, r2 r2Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectA = m.a(str, aVar, y4Var, list);
        if (jSONObjectA == null || (jSONObjectOptJSONObject = jSONObjectA.optJSONObject(jVar.getFormat())) == null) {
            return r2Var;
        }
        if (r2Var == null) {
            r2Var = r2.e();
        }
        s2.a().a(jSONObjectOptJSONObject, r2Var);
        v vVarA = v.a(pVar, jVar, context);
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("sections");
        if (jSONObjectOptJSONObject2 != null) {
            String strU = pVar.u();
            if (strU != null) {
                m4<AudioData> m4VarA = r2Var.a(strU);
                if (m4VarA != null) {
                    a(jSONObjectOptJSONObject2, vVarA, m4VarA, a0.a(pVar, jVar, context), pVar);
                }
            } else {
                Iterator<m4<AudioData>> it = r2Var.c().iterator();
                while (it.hasNext()) {
                    a(jSONObjectOptJSONObject2, vVarA, it.next(), a0.a(pVar, jVar, context), pVar);
                }
            }
        }
        return r2Var;
    }

    public static void a(f9<AudioData> f9Var, m4<AudioData> m4Var, p pVar) {
        int iA = pVar.A();
        for (k4<T> k4Var : f9Var.c()) {
            float fE = pVar.e();
            if (fE >= 0.0f) {
                k4Var.setAllowCloseDelay(fE);
            }
            c cVarA = pVar.a();
            if (cVarA != null) {
                k4Var.setAdChoices(cVarA);
            }
            String strB = pVar.b();
            if (strB != null) {
                k4Var.setAdvertisingLabel(strB);
            }
            Boolean boolD = pVar.d();
            if (boolD != null) {
                k4Var.setAllowClose(boolD.booleanValue());
            }
            Boolean boolF = pVar.f();
            if (boolF != null) {
                k4Var.setAllowPause(boolF.booleanValue());
            }
            Boolean boolH = pVar.h();
            if (boolH != null) {
                k4Var.setAllowSeek(boolH.booleanValue());
            }
            Boolean boolI = pVar.i();
            if (boolI != null) {
                k4Var.setAllowSkip(boolI.booleanValue());
            }
            Boolean boolJ = pVar.j();
            if (boolJ != null) {
                k4Var.setAllowTrackChange(boolJ.booleanValue());
            }
            Boolean boolQ = pVar.q();
            if (boolQ != null) {
                k4Var.setDirectLink(boolQ.booleanValue());
            }
            Boolean boolX = pVar.x();
            if (boolX != null) {
                k4Var.setOpenInBrowser(boolX.booleanValue());
            }
            Boolean boolG = pVar.g();
            if (boolG != null) {
                k4Var.setAllowReplay(boolG.booleanValue());
            }
            k4Var.setCloseActionText("Close");
            float fY = pVar.y();
            if (fY >= 0.0f) {
                k4Var.setPoint(fY);
            }
            float fZ = pVar.z();
            if (fZ >= 0.0f) {
                k4Var.setPointP(fZ);
            }
            if (iA >= 0) {
                m4Var.a(k4Var, iA);
                iA++;
            } else {
                m4Var.a(k4Var);
            }
        }
    }

    public static void a(p pVar, v vVar, JSONObject jSONObject, m4 m4Var, ArrayList<p> arrayList, ArrayList<p> arrayList2) {
        p pVarA = vVar.a(jSONObject);
        if (pVarA == null) {
            return;
        }
        pVarA.e(m4Var.h());
        if (pVarA.r() != -1) {
            arrayList2.add(pVarA);
            return;
        }
        arrayList.add(pVarA);
        if (!pVarA.H() && !pVarA.F()) {
            pVar.a(pVarA);
            int iA = pVar.A();
            if (iA < 0) {
                iA = m4Var.a();
            }
            pVarA.d(iA);
        }
        m4Var.a(pVarA);
    }

    public static void a(ArrayList<p> arrayList, ArrayList<p> arrayList2) {
        for (p pVar : arrayList2) {
            for (p pVar2 : arrayList) {
                if (pVar.r() == pVar2.s()) {
                    pVar2.b(pVar);
                    break;
                }
            }
        }
    }

    public static void a(JSONObject jSONObject, v vVar, m4<AudioData> m4Var, a0 a0Var, p pVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(m4Var.h());
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        int iA = pVar.A();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < jSONArrayOptJSONArray.length(); i10++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i10);
            if (jSONObjectOptJSONObject != null) {
                if ("additionalData".equals(jSONObjectOptJSONObject.optString("type"))) {
                    a(pVar, vVar, jSONObjectOptJSONObject, m4Var, arrayList2, arrayList);
                } else {
                    k4<AudioData> k4VarNewAudioBanner = k4.newAudioBanner();
                    if (a0Var.f(jSONObjectOptJSONObject, k4VarNewAudioBanner)) {
                        if (pVar.H()) {
                            k4VarNewAudioBanner.setPoint(pVar.y());
                            k4VarNewAudioBanner.setPointP(pVar.z());
                        }
                        if (iA >= 0) {
                            m4Var.a(k4VarNewAudioBanner, iA);
                            iA++;
                        } else {
                            m4Var.a(k4VarNewAudioBanner);
                        }
                    }
                }
            }
        }
        a((ArrayList<p>) arrayList2, (ArrayList<p>) arrayList);
    }

    @Override // com.my.target.m
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r2 a(String str, p pVar, r2 r2Var, j jVar, y4.a aVar, y4 y4Var, List<String> list, Context context) {
        return m.isVast(str) ? a(str, pVar, r2Var, jVar) : a(str, pVar, r2Var, jVar, aVar, y4Var, list, context);
    }
}
