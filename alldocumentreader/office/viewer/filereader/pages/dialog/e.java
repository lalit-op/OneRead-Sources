package alldocumentreader.office.viewer.filereader.pages.dialog;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<Character> f651a = fd.b.N('\"', '*', '/', ':', '<', '>', '?', '\\', '|', (char) 127);

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        kotlin.jvm.internal.f.f(charSequence, fd.b.t("F284cgdl", "GfzIeTrm"));
        kotlin.jvm.internal.f.f(spanned, fd.b.t("AGU+dA==", "PlPoOLdT"));
        if (!(charSequence.length() > 0)) {
            return null;
        }
        if (f651a.contains(Character.valueOf(kotlin.text.k.s0(charSequence)))) {
            return "";
        }
        return null;
    }
}
