package com.my.target;

import com.my.target.common.models.AudioData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class r2 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, m4<AudioData>> f9739b;

    public r2() {
        HashMap<String, m4<AudioData>> map = new HashMap<>();
        this.f9739b = map;
        map.put("preroll", m4.a("preroll"));
        map.put("pauseroll", m4.a("pauseroll"));
        map.put("midroll", m4.a("midroll"));
        map.put("postroll", m4.a("postroll"));
    }

    public static r2 e() {
        return new r2();
    }

    @Override // com.my.target.o
    public int a() {
        Iterator<m4<AudioData>> it = this.f9739b.values().iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += it.next().a();
        }
        return iA;
    }

    public m4<AudioData> a(String str) {
        return this.f9739b.get(str);
    }

    public ArrayList<m4<AudioData>> c() {
        return new ArrayList<>(this.f9739b.values());
    }

    public boolean d() {
        for (m4<AudioData> m4Var : this.f9739b.values()) {
            if (m4Var.a() > 0 || m4Var.i()) {
                return true;
            }
        }
        return false;
    }
}
