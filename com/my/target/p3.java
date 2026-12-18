package com.my.target;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class p3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e4 f9596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b3> f9597b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a4.c f9598c;

    public class a implements s0.b {
        public a() {
        }

        @Override // com.my.target.s0.b
        public void a(b3 b3Var) {
            p3 p3Var = p3.this;
            a4.c cVar = p3Var.f9598c;
            if (cVar != null) {
                cVar.a(b3Var, null, p3Var.f9596a.getView().getContext());
            }
        }

        @Override // com.my.target.s0.b
        public void a(List<b3> list) {
            Context context = p3.this.f9596a.getView().getContext();
            String strD = d9.d(context);
            for (b3 b3Var : list) {
                if (!p3.this.f9597b.contains(b3Var)) {
                    p3.this.f9597b.add(b3Var);
                    x8 statHolder = b3Var.getStatHolder();
                    if (strD != null) {
                        y8.a(statHolder.a(strD), context);
                    }
                    y8.a(statHolder.b("playbackStarted"), context);
                    y8.a(statHolder.b("show"), context);
                }
            }
        }
    }

    public p3(List<b3> list, s0 s0Var) {
        this.f9596a = s0Var;
        s0Var.setCarouselListener(new a());
        for (int i10 : s0Var.getNumbersOfCurrentShowingCards()) {
            if (i10 < list.size() && i10 >= 0) {
                b3 b3Var = list.get(i10);
                this.f9597b.add(b3Var);
                y8.a(b3Var.getStatHolder().b("playbackStarted"), s0Var.getView().getContext());
            }
        }
    }

    public static p3 a(List<b3> list, s0 s0Var) {
        return new p3(list, s0Var);
    }

    public void a(a4.c cVar) {
        this.f9598c = cVar;
    }
}
