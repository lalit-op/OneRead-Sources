package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class x7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<z7> f10031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<a7> f10032b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10033c = -1;

    public x7(x8 x8Var) {
        ArrayList<z7> arrayList = new ArrayList<>();
        for (w8 w8Var : x8Var.b("playheadTimerValue")) {
            if (w8Var instanceof z7) {
                arrayList.add((z7) w8Var);
            }
        }
        this.f10031a = arrayList;
        ArrayList<a7> arrayList2 = new ArrayList<>();
        this.f10032b = arrayList2;
        x8Var.b(arrayList2);
    }

    public static x7 a(x8 x8Var) {
        return new x7(x8Var);
    }

    public void a(int i10, int i11, Context context) {
        if (i11 < 0 || i10 < 0 || i10 == this.f10033c) {
            return;
        }
        this.f10033c = i10;
        if (!this.f10031a.isEmpty() && i10 != 0) {
            Iterator<z7> it = this.f10031a.iterator();
            while (it.hasNext()) {
                a(i10, it.next(), context);
            }
        }
        ArrayList arrayList = new ArrayList();
        while (!this.f10032b.isEmpty()) {
            ArrayList<a7> arrayList2 = this.f10032b;
            if (arrayList2.get(arrayList2.size() - 1).e() > i10) {
                break;
            }
            ArrayList<a7> arrayList3 = this.f10032b;
            arrayList.add(arrayList3.remove(arrayList3.size() - 1));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        y8.a(arrayList, context);
    }

    public final void a(int i10, z7 z7Var, Context context) {
        int iF = z7Var.f();
        int iD = z7Var.d();
        if ((iF <= i10 && (iD == 0 || iD >= i10)) && (i10 - iF) % z7Var.e() == 0) {
            String strReplace = z7Var.b().replace("[CONTENTPLAYHEAD]", String.valueOf(i10));
            if (TextUtils.isEmpty(strReplace)) {
                return;
            }
            y8.c(strReplace, context);
        }
    }
}
