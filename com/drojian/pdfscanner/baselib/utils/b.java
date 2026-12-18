package com.drojian.pdfscanner.baselib.utils;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.text.j;
import kotlin.text.k;

/* JADX INFO: loaded from: classes.dex */
public final class b implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<Character> f5677a = fd.b.N('.', '-', ' ');

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i10, int i11, Spanned dest, int i12, int i13) {
        f.f(source, "source");
        f.f(dest, "dest");
        if (source.length() == 0) {
            return null;
        }
        if (f5677a.contains(Character.valueOf(k.s0(source)))) {
            return "";
        }
        if ((dest.length() == 0) && j.n0(source, "0")) {
            return "";
        }
        return null;
    }
}
