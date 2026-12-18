package kotlin.text;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.internal.FunctionReferenceImpl;
import lh.l;
import lh.p;

/* JADX INFO: loaded from: classes2.dex */
public final class Regex implements Serializable {
    public static final a Companion = new a();
    private Set<? extends RegexOption> _options;
    private final Pattern nativePattern;

    public static final class Serialized implements Serializable {
        public static final a Companion = new a();
        private static final long serialVersionUID = 0;
        private final int flags;
        private final String pattern;

        public static final class a {
        }

        public Serialized(String pattern, int i10) {
            kotlin.jvm.internal.f.f(pattern, "pattern");
            this.pattern = pattern;
            this.flags = i10;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.pattern, this.flags);
            kotlin.jvm.internal.f.e(patternCompile, "compile(pattern, flags)");
            return new Regex(patternCompile);
        }

        public final int getFlags() {
            return this.flags;
        }

        public final String getPattern() {
            return this.pattern;
        }
    }

    public static final class a {
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$findAll$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements l<d, d> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, d.class, "next", "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // lh.l
        public final d invoke(d p10) {
            kotlin.jvm.internal.f.f(p10, "p0");
            return p10.next();
        }
    }

    /* JADX INFO: renamed from: kotlin.text.Regex$splitToSequence$1, reason: invalid class name and case insensitive filesystem */
    @gh.c(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", l = {276, 284, 288}, m = "invokeSuspend")
    public static final class C12011 extends RestrictedSuspendLambda implements p<rh.e<? super String>, kotlin.coroutines.c<? super eh.d>, Object> {
        final /* synthetic */ CharSequence $input;
        final /* synthetic */ int $limit;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12011(CharSequence charSequence, int i10, kotlin.coroutines.c<? super C12011> cVar) {
            super(2, cVar);
            this.$input = charSequence;
            this.$limit = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            C12011 c12011 = Regex.this.new C12011(this.$input, this.$limit, cVar);
            c12011.L$0 = obj;
            return c12011;
        }

        @Override // lh.p
        public final Object invoke(rh.e<? super String> eVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((C12011) create(eVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0070 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x007b  */
        /* JADX WARN: Code duplicated, block: B:27:0x009c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006e -> B:21:0x0071). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C12011 c12011;
            rh.e eVar;
            Matcher matcher;
            int i10;
            String string;
            String string2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.label;
            if (i11 == 0) {
                rb.a.n0(obj);
                rh.e eVar2 = (rh.e) this.L$0;
                Matcher matcher2 = Regex.this.nativePattern.matcher(this.$input);
                if (this.$limit != 1 && matcher2.find()) {
                    c12011 = this;
                    eVar = eVar2;
                    matcher = matcher2;
                    int iEnd = 0;
                    i10 = 0;
                    string = c12011.$input.subSequence(iEnd, matcher.start()).toString();
                    c12011.L$0 = eVar;
                    c12011.L$1 = matcher;
                    c12011.I$0 = i10;
                    c12011.label = 2;
                    if (eVar.a(string, c12011) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    iEnd = matcher.end();
                    i10++;
                    if (i10 != c12011.$limit - 1) {
                    }
                    CharSequence charSequence = c12011.$input;
                    string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                    c12011.L$0 = null;
                    c12011.L$1 = null;
                    c12011.label = 3;
                    if (eVar.a(string2, c12011) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return eh.d.f10775a;
                }
                String string3 = this.$input.toString();
                this.label = 1;
                if (eVar2.a(string3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    if (i11 == 2) {
                        i10 = this.I$0;
                        matcher = (Matcher) this.L$1;
                        eVar = (rh.e) this.L$0;
                        rb.a.n0(obj);
                        c12011 = this;
                        iEnd = matcher.end();
                        i10++;
                        if (i10 != c12011.$limit - 1 || !matcher.find()) {
                            CharSequence charSequence2 = c12011.$input;
                            string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                            c12011.L$0 = null;
                            c12011.L$1 = null;
                            c12011.label = 3;
                            if (eVar.a(string2, c12011) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                        string = c12011.$input.subSequence(iEnd, matcher.start()).toString();
                        c12011.L$0 = eVar;
                        c12011.L$1 = matcher;
                        c12011.I$0 = i10;
                        c12011.label = 2;
                        if (eVar.a(string, c12011) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        iEnd = matcher.end();
                        i10++;
                        if (i10 != c12011.$limit - 1) {
                        }
                        CharSequence charSequence3 = c12011.$input;
                        string2 = charSequence3.subSequence(iEnd, charSequence3.length()).toString();
                        c12011.L$0 = null;
                        c12011.L$1 = null;
                        c12011.label = 3;
                        if (eVar.a(string2, c12011) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        rb.a.n0(obj);
                    }
                    return eh.d.f10775a;
                }
                rb.a.n0(obj);
            }
            return eh.d.f10775a;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern) {
        kotlin.jvm.internal.f.f(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        kotlin.jvm.internal.f.e(patternCompile, "compile(pattern)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern, Set<? extends RegexOption> options) {
        kotlin.jvm.internal.f.f(pattern, "pattern");
        kotlin.jvm.internal.f.f(options, "options");
        a aVar = Companion;
        Iterator<T> it = options.iterator();
        int value = 0;
        while (it.hasNext()) {
            value |= ((c) it.next()).getValue();
        }
        aVar.getClass();
        Pattern patternCompile = Pattern.compile(pattern, (value & 2) != 0 ? value | 64 : value);
        kotlin.jvm.internal.f.e(patternCompile, "compile(pattern, ensureU…odeCase(options.toInt()))");
        this(patternCompile);
    }

    public Regex(Pattern nativePattern) {
        kotlin.jvm.internal.f.f(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    public static /* synthetic */ d find$default(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.find(charSequence, i10);
    }

    public static /* synthetic */ rh.c findAll$default(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.findAll(charSequence, i10);
    }

    public static /* synthetic */ List split$default(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.split(charSequence, i10);
    }

    public static /* synthetic */ rh.c splitToSequence$default(Regex regex, CharSequence charSequence, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        return regex.splitToSequence(charSequence, i10);
    }

    private final Object writeReplace() {
        String strPattern = this.nativePattern.pattern();
        kotlin.jvm.internal.f.e(strPattern, "nativePattern.pattern()");
        return new Serialized(strPattern, this.nativePattern.flags());
    }

    public final boolean containsMatchIn(CharSequence input) {
        kotlin.jvm.internal.f.f(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    public final d find(CharSequence input, int i10) {
        kotlin.jvm.internal.f.f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        kotlin.jvm.internal.f.e(matcher, "nativePattern.matcher(input)");
        if (matcher.find(i10)) {
            return new e(matcher, input);
        }
        return null;
    }

    public final rh.c<d> findAll(final CharSequence input, final int i10) {
        kotlin.jvm.internal.f.f(input, "input");
        if (i10 < 0 || i10 > input.length()) {
            StringBuilder sbI = a.a.i("Start index out of bounds: ", i10, ", input length: ");
            sbI.append(input.length());
            throw new IndexOutOfBoundsException(sbI.toString());
        }
        lh.a<d> aVar = new lh.a<d>() { // from class: kotlin.text.Regex.findAll.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // lh.a
            public final d invoke() {
                return Regex.this.find(input, i10);
            }
        };
        AnonymousClass2 nextFunction = AnonymousClass2.INSTANCE;
        kotlin.jvm.internal.f.f(nextFunction, "nextFunction");
        return new rh.b(aVar, nextFunction);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Set<RegexOption> getOptions() {
        Set set = this._options;
        if (set != null) {
            return set;
        }
        final int iFlags = this.nativePattern.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(RegexOption.class);
        kotlin.jvm.internal.f.e(enumSetAllOf, "");
        l<RegexOption, Boolean> lVar = new l<RegexOption, Boolean>() { // from class: kotlin.text.Regex$special$$inlined$fromInt$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // lh.l
            public final Boolean invoke(RegexOption regexOption) {
                RegexOption regexOption2 = regexOption;
                return Boolean.valueOf((iFlags & regexOption2.getMask()) == regexOption2.getValue());
            }
        };
        Iterator it = enumSetAllOf.iterator();
        while (it.hasNext()) {
            if (!((Boolean) lVar.invoke(it.next())).booleanValue()) {
                it.remove();
            }
        }
        Set<RegexOption> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        kotlin.jvm.internal.f.e(setUnmodifiableSet, "unmodifiableSet(EnumSet.…mask == it.value }\n    })");
        this._options = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    public final String getPattern() {
        String strPattern = this.nativePattern.pattern();
        kotlin.jvm.internal.f.e(strPattern, "nativePattern.pattern()");
        return strPattern;
    }

    public final d matchAt(CharSequence input, int i10) {
        kotlin.jvm.internal.f.f(input, "input");
        Matcher matcherRegion = this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i10, input.length());
        if (matcherRegion.lookingAt()) {
            return new e(matcherRegion, input);
        }
        return null;
    }

    public final d matchEntire(CharSequence input) {
        kotlin.jvm.internal.f.f(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        kotlin.jvm.internal.f.e(matcher, "nativePattern.matcher(input)");
        if (matcher.matches()) {
            return new e(matcher, input);
        }
        return null;
    }

    public final boolean matches(CharSequence input) {
        kotlin.jvm.internal.f.f(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    public final boolean matchesAt(CharSequence input, int i10) {
        kotlin.jvm.internal.f.f(input, "input");
        return this.nativePattern.matcher(input).useAnchoringBounds(false).useTransparentBounds(true).region(i10, input.length()).lookingAt();
    }

    public final String replace(CharSequence input, String replacement) {
        kotlin.jvm.internal.f.f(input, "input");
        kotlin.jvm.internal.f.f(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        kotlin.jvm.internal.f.e(strReplaceAll, "nativePattern.matcher(in…).replaceAll(replacement)");
        return strReplaceAll;
    }

    public final String replace(CharSequence input, l<? super d, ? extends CharSequence> transform) {
        kotlin.jvm.internal.f.f(input, "input");
        kotlin.jvm.internal.f.f(transform, "transform");
        int iIntValue = 0;
        d dVarFind$default = find$default(this, input, 0, 2, null);
        if (dVarFind$default == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb2 = new StringBuilder(length);
        do {
            sb2.append(input, iIntValue, Integer.valueOf(dVarFind$default.a().f15372a).intValue());
            sb2.append(transform.invoke(dVarFind$default));
            iIntValue = Integer.valueOf(dVarFind$default.a().f15373b).intValue() + 1;
            dVarFind$default = dVarFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (dVarFind$default != null);
        if (iIntValue < length) {
            sb2.append(input, iIntValue, length);
        }
        String string = sb2.toString();
        kotlin.jvm.internal.f.e(string, "sb.toString()");
        return string;
    }

    public final String replaceFirst(CharSequence input, String replacement) {
        kotlin.jvm.internal.f.f(input, "input");
        kotlin.jvm.internal.f.f(replacement, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(input).replaceFirst(replacement);
        kotlin.jvm.internal.f.e(strReplaceFirst, "nativePattern.matcher(in…replaceFirst(replacement)");
        return strReplaceFirst;
    }

    public final List<String> split(CharSequence input, int i10) {
        kotlin.jvm.internal.f.f(input, "input");
        j.l0(i10);
        Matcher matcher = this.nativePattern.matcher(input);
        if (i10 == 1 || !matcher.find()) {
            return fd.b.M(input.toString());
        }
        int i11 = 10;
        if (i10 > 0 && i10 <= 10) {
            i11 = i10;
        }
        ArrayList arrayList = new ArrayList(i11);
        int i12 = i10 - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i12 >= 0 && arrayList.size() == i12) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public final rh.c<String> splitToSequence(CharSequence input, int i10) {
        kotlin.jvm.internal.f.f(input, "input");
        j.l0(i10);
        return new rh.g(new C12011(input, i10, null));
    }

    public final Pattern toPattern() {
        return this.nativePattern;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        kotlin.jvm.internal.f.e(string, "nativePattern.toString()");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern, RegexOption option) {
        kotlin.jvm.internal.f.f(pattern, "pattern");
        kotlin.jvm.internal.f.f(option, "option");
        a aVar = Companion;
        int value = option.getValue();
        aVar.getClass();
        Pattern patternCompile = Pattern.compile(pattern, (value & 2) != 0 ? value | 64 : value);
        kotlin.jvm.internal.f.e(patternCompile, "compile(pattern, ensureUnicodeCase(option.value))");
        this(patternCompile);
    }
}
