package kotlin.text;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matcher f13533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f13534b;

    public e(Matcher matcher, CharSequence input) {
        kotlin.jvm.internal.f.f(input, "input");
        this.f13533a = matcher;
        this.f13534b = input;
    }

    @Override // kotlin.text.d
    public final ph.c a() {
        Matcher matcher = this.f13533a;
        int iStart = matcher.start();
        int iEnd = matcher.end();
        return iEnd <= Integer.MIN_VALUE ? ph.c.d : new ph.c(iStart, iEnd - 1);
    }

    @Override // kotlin.text.d
    public final e next() {
        Matcher matcher = this.f13533a;
        int iEnd = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f13534b;
        if (iEnd > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        kotlin.jvm.internal.f.e(matcher2, "matcher.pattern().matcher(input)");
        if (matcher2.find(iEnd)) {
            return new e(matcher2, charSequence);
        }
        return null;
    }
}
