package com.my.target;

import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class j2 extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap<String, m4<VideoData>> f9296b;

    public j2() {
        HashMap<String, m4<VideoData>> map = new HashMap<>();
        this.f9296b = map;
        map.put("preroll", m4.c("preroll"));
        map.put("pauseroll", m4.c("pauseroll"));
        map.put("midroll", m4.c("midroll"));
        map.put("postroll", m4.c("postroll"));
    }

    public static j2 e() {
        return new j2();
    }

    @Override // com.my.target.o
    public int a() {
        Iterator<m4<VideoData>> it = this.f9296b.values().iterator();
        int iA = 0;
        while (it.hasNext()) {
            iA += it.next().a();
        }
        return iA;
    }

    public m4<VideoData> a(String str) {
        return this.f9296b.get(str);
    }

    public ArrayList<m4<VideoData>> c() {
        return new ArrayList<>(this.f9296b.values());
    }

    public boolean d() {
        for (m4<VideoData> m4Var : this.f9296b.values()) {
            if (m4Var.a() > 0 || m4Var.i()) {
                return true;
            }
        }
        return false;
    }
}
