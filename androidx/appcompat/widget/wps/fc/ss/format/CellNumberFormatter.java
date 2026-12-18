package androidx.appcompat.widget.wps.fc.ss.format;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.util.BitSet;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public class CellNumberFormatter extends CellFormatter {
    private Special afterFractional;
    private Special afterInteger;
    private DecimalFormat decimalFmt;
    private Special decimalPoint;
    private String denominatorFmt;
    private List<Special> denominatorSpecials;
    private final String desc;
    private Special exponent;
    private List<Special> exponentDigitSpecials;
    private List<Special> exponentSpecials;
    private List<Special> fractionalSpecials;
    private boolean improperFraction;
    private boolean integerCommas;
    private List<Special> integerSpecials;
    private int maxDenominator;
    private Special numerator;
    private String numeratorFmt;
    private List<Special> numeratorSpecials;
    private String printfFmt;
    private double scale;
    private Special slash;
    private final List<Special> specials;
    static final CellFormatter SIMPLE_NUMBER = new CellFormatter("General") { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellNumberFormatter.1
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
        public void formatValue(StringBuffer stringBuffer, Object obj) {
            CellFormatter cellFormatter;
            if (obj == null) {
                return;
            }
            if (obj instanceof Number) {
                cellFormatter = ((Number) obj).doubleValue() % 1.0d == 0.0d ? CellNumberFormatter.SIMPLE_INT : CellNumberFormatter.SIMPLE_FLOAT;
            } else {
                cellFormatter = CellTextFormatter.SIMPLE_TEXT;
            }
            cellFormatter.formatValue(stringBuffer, obj);
        }

        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
        public void simpleValue(StringBuffer stringBuffer, Object obj) {
            formatValue(stringBuffer, obj);
        }
    };
    private static final CellFormatter SIMPLE_INT = new CellNumberFormatter("#");
    private static final CellFormatter SIMPLE_FLOAT = new CellNumberFormatter("#.#");

    public static class Fraction {
        private final int denominator;
        private final int numerator;

        private Fraction(double d, double d10, int i10, int i11) {
            long j10;
            long j11;
            long j12;
            int i12;
            long jFloor = (long) Math.floor(d);
            String str = " to fraction (";
            String str2 = "Overflow trying to convert ";
            if (jFloor > 2147483647L) {
                throw new IllegalArgumentException("Overflow trying to convert " + d + " to fraction (" + jFloor + "/1)");
            }
            int i13 = 1;
            if (Math.abs(jFloor - d) < d10) {
                this.numerator = (int) jFloor;
                this.denominator = 1;
                return;
            }
            double d11 = d;
            long j13 = jFloor;
            long j14 = 1;
            long j15 = 0;
            long j16 = 1;
            int i14 = 0;
            boolean z10 = false;
            while (true) {
                int i15 = i14 + i13;
                double d12 = 1.0d / (d11 - jFloor);
                long jFloor2 = (long) Math.floor(d12);
                j10 = (jFloor2 * j13) + j16;
                long j17 = jFloor;
                j11 = (jFloor2 * j14) + j15;
                if (j10 > 2147483647L || j11 > 2147483647L) {
                    break;
                }
                long j18 = j13;
                double d13 = j10 / j11;
                i14 = i15;
                if (i14 >= i11 || Math.abs(d13 - d) <= d10 || j11 >= i10) {
                    j13 = j18;
                    z10 = true;
                    j12 = j14;
                } else {
                    j13 = j10;
                    j15 = j14;
                    d11 = d12;
                    j16 = j18;
                    j17 = jFloor2;
                    j12 = j11;
                }
                if (z10) {
                    if (i14 >= i11) {
                        throw new RuntimeException("Unable to convert " + d + " to fraction after " + i11 + " iterations");
                    }
                    if (j11 < i10) {
                        this.numerator = (int) j10;
                        i12 = (int) j11;
                    } else {
                        this.numerator = (int) j13;
                        i12 = (int) j12;
                    }
                    this.denominator = i12;
                    return;
                }
                jFloor = j17;
                long j19 = j12;
                str = str;
                str2 = str2;
                i13 = 1;
                j14 = j19;
            }
            throw new RuntimeException(str2 + d + str + j10 + PackagingURIHelper.FORWARD_SLASH_STRING + j11 + ")");
        }

        public Fraction(double d, int i10) {
            this(d, 0.0d, i10, 100);
        }

        public int getDenominator() {
            return this.denominator;
        }

        public int getNumerator() {
            return this.numerator;
        }
    }

    public class NumPartHandler implements CellFormatPart.PartHandler {
        private char insertSignForExponent;

        private NumPartHandler() {
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00d0  */
        /* JADX WARN: Code duplicated, block: B:38:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00f3 A[LOOP:0: B:39:0x00ed->B:41:0x00f3, LOOP_END] */
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatPart.PartHandler
        public String handlePart(Matcher matcher, String str, CellFormatType cellFormatType, StringBuffer stringBuffer) {
            List list;
            Special special;
            int length = stringBuffer.length();
            char cCharAt = str.charAt(0);
            if (cCharAt == '#') {
                if (this.insertSignForExponent != 0) {
                    CellNumberFormatter.this.specials.add(new Special(this.insertSignForExponent, length));
                    stringBuffer.append(this.insertSignForExponent);
                    this.insertSignForExponent = (char) 0;
                    length++;
                }
                for (int i10 = 0; i10 < str.length(); i10++) {
                    CellNumberFormatter.this.specials.add(new Special(str.charAt(i10), length + i10));
                }
            } else if (cCharAt == '%') {
                CellNumberFormatter.access$1034(CellNumberFormatter.this, 100.0d);
            } else if (cCharAt == '?') {
                if (this.insertSignForExponent != 0) {
                    CellNumberFormatter.this.specials.add(new Special(this.insertSignForExponent, length));
                    stringBuffer.append(this.insertSignForExponent);
                    this.insertSignForExponent = (char) 0;
                    length++;
                }
                while (i10 < str.length()) {
                    CellNumberFormatter.this.specials.add(new Special(str.charAt(i10), length + i10));
                }
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case '.':
                        if (CellNumberFormatter.this.decimalPoint == null && CellNumberFormatter.this.specials.size() > 0) {
                            list = CellNumberFormatter.this.specials;
                            special = CellNumberFormatter.this.decimalPoint = new Special('.', length);
                            list.add(special);
                        }
                        break;
                    case '/':
                        if (CellNumberFormatter.this.slash == null && CellNumberFormatter.this.specials.size() > 0) {
                            CellNumberFormatter cellNumberFormatter = CellNumberFormatter.this;
                            cellNumberFormatter.numerator = cellNumberFormatter.previousNumber();
                            if (CellNumberFormatter.this.numerator == CellNumberFormatter.firstDigit(CellNumberFormatter.this.specials)) {
                                CellNumberFormatter.this.improperFraction = true;
                            }
                            list = CellNumberFormatter.this.specials;
                            special = CellNumberFormatter.this.slash = new Special('.', length);
                            list.add(special);
                        }
                        break;
                    case '0':
                        if (this.insertSignForExponent != 0) {
                            CellNumberFormatter.this.specials.add(new Special(this.insertSignForExponent, length));
                            stringBuffer.append(this.insertSignForExponent);
                            this.insertSignForExponent = (char) 0;
                            length++;
                        }
                        while (i10 < str.length()) {
                            CellNumberFormatter.this.specials.add(new Special(str.charAt(i10), length + i10));
                        }
                        break;
                    default:
                        return null;
                }
            } else if (CellNumberFormatter.this.exponent == null && CellNumberFormatter.this.specials.size() > 0) {
                CellNumberFormatter.this.specials.add(CellNumberFormatter.this.exponent = new Special('.', length));
                this.insertSignForExponent = str.charAt(1);
                return str.substring(0, 1);
            }
            return str;
        }
    }

    public static class Special {

        /* JADX INFO: renamed from: ch, reason: collision with root package name */
        final char f2529ch;
        int pos;

        public Special(char c4, int i10) {
            this.f2529ch = c4;
            this.pos = i10;
        }

        public String toString() {
            return "'" + this.f2529ch + "' @ " + this.pos;
        }
    }

    public static class StringMod implements Comparable<StringMod> {
        public static final int AFTER = 2;
        public static final int BEFORE = 1;
        public static final int REPLACE = 3;
        Special end;
        boolean endInclusive;
        final int op;
        final Special special;
        boolean startInclusive;
        CharSequence toAdd;

        private StringMod(Special special, CharSequence charSequence, int i10) {
            this.special = special;
            this.toAdd = charSequence;
            this.op = i10;
        }

        public StringMod(Special special, boolean z10, Special special2, boolean z11) {
            this.special = special;
            this.startInclusive = z10;
            this.end = special2;
            this.endInclusive = z11;
            this.op = 3;
            this.toAdd = "";
        }

        public StringMod(Special special, boolean z10, Special special2, boolean z11, char c4) {
            this(special, z10, special2, z11);
            this.toAdd = c4 + "";
        }

        @Override // java.lang.Comparable
        public int compareTo(StringMod stringMod) {
            int i10 = this.special.pos - stringMod.special.pos;
            return i10 != 0 ? i10 : this.op - stringMod.op;
        }

        public boolean equals(Object obj) {
            try {
                return compareTo((StringMod) obj) == 0;
            } catch (RuntimeException unused) {
                return false;
            }
        }

        public int hashCode() {
            return this.special.hashCode() + this.op;
        }
    }

    public CellNumberFormatter(String str) {
        int iInterpretPrecision;
        int i10;
        super(str);
        this.scale = 1.0d;
        LinkedList linkedList = new LinkedList();
        this.specials = linkedList;
        StringBuffer format = CellFormatPart.parseFormat(str, CellFormatType.NUMBER, new NumPartHandler());
        if ((this.decimalPoint != null || this.exponent != null) && this.slash != null) {
            this.slash = null;
            this.numerator = null;
        }
        interpretCommas(format);
        if (this.decimalPoint == null) {
            iInterpretPrecision = 0;
            i10 = 0;
        } else {
            iInterpretPrecision = interpretPrecision();
            i10 = iInterpretPrecision + 1;
            if (iInterpretPrecision == 0) {
                linkedList.remove(this.decimalPoint);
                this.decimalPoint = null;
            }
        }
        boolean z10 = true;
        this.fractionalSpecials = iInterpretPrecision == 0 ? Collections.emptyList() : linkedList.subList(linkedList.indexOf(this.decimalPoint) + 1, fractionalEnd());
        Special special = this.exponent;
        if (special == null) {
            this.exponentSpecials = Collections.emptyList();
        } else {
            int iIndexOf = linkedList.indexOf(special);
            this.exponentSpecials = specialsFor(iIndexOf, 2);
            this.exponentDigitSpecials = specialsFor(iIndexOf + 2);
        }
        if (this.slash == null) {
            this.numeratorSpecials = Collections.emptyList();
            this.denominatorSpecials = Collections.emptyList();
        } else {
            Special special2 = this.numerator;
            this.numeratorSpecials = special2 == null ? Collections.emptyList() : specialsFor(linkedList.indexOf(special2));
            List<Special> listSpecialsFor = specialsFor(linkedList.indexOf(this.slash) + 1);
            this.denominatorSpecials = listSpecialsFor;
            if (listSpecialsFor.isEmpty()) {
                this.numeratorSpecials = Collections.emptyList();
            } else {
                this.maxDenominator = maxValue(this.denominatorSpecials);
                this.numeratorFmt = singleNumberFormat(this.numeratorSpecials);
                this.denominatorFmt = singleNumberFormat(this.denominatorSpecials);
            }
        }
        this.integerSpecials = linkedList.subList(0, integerEnd());
        if (this.exponent == null) {
            StringBuffer stringBuffer = new StringBuffer("%0");
            stringBuffer.append(calculateIntegerPartWidth() + i10);
            stringBuffer.append('.');
            stringBuffer.append(iInterpretPrecision);
            stringBuffer.append("f");
            this.printfFmt = stringBuffer.toString();
        } else {
            StringBuffer stringBuffer2 = new StringBuffer();
            List<Special> list = this.integerSpecials;
            if (list.size() == 1) {
                stringBuffer2.append("0");
                z10 = false;
            } else {
                Iterator<Special> it = list.iterator();
                while (it.hasNext()) {
                    if (isDigitFmt(it.next())) {
                        stringBuffer2.append(z10 ? '#' : '0');
                        z10 = false;
                    }
                }
            }
            if (this.fractionalSpecials.size() > 0) {
                stringBuffer2.append('.');
                Iterator<Special> it2 = this.fractionalSpecials.iterator();
                while (it2.hasNext()) {
                    if (isDigitFmt(it2.next())) {
                        if (!z10) {
                            stringBuffer2.append('0');
                        }
                        z10 = false;
                    }
                }
            }
            stringBuffer2.append('E');
            List<Special> list2 = this.exponentSpecials;
            placeZeros(stringBuffer2, list2.subList(2, list2.size()));
            this.decimalFmt = new DecimalFormat(stringBuffer2.toString());
        }
        if (this.exponent != null) {
            this.scale = 1.0d;
        }
        this.desc = format.toString();
    }

    public static /* synthetic */ double access$1034(CellNumberFormatter cellNumberFormatter, double d) {
        double d10 = cellNumberFormatter.scale * d;
        cellNumberFormatter.scale = d10;
        return d10;
    }

    private int calculateIntegerPartWidth() {
        Special next;
        ListIterator<Special> listIterator = this.specials.listIterator();
        int i10 = 0;
        while (listIterator.hasNext() && (next = listIterator.next()) != this.afterInteger) {
            if (isDigitFmt(next)) {
                i10++;
            }
        }
        return i10;
    }

    public static StringMod deleteMod(Special special, boolean z10, Special special2, boolean z11) {
        return new StringMod(special, z10, special2, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Special firstDigit(List<Special> list) {
        for (Special special : list) {
            if (isDigitFmt(special)) {
                return special;
            }
        }
        return null;
    }

    private int fractionalEnd() {
        Special special = this.exponent;
        if (special == null) {
            Special special2 = this.numerator;
            if (special2 != null) {
                this.afterInteger = special2;
            } else {
                special = null;
                this.afterFractional = special;
            }
        } else {
            this.afterFractional = special;
        }
        Special special3 = this.afterFractional;
        return special3 == null ? this.specials.size() : this.specials.indexOf(special3);
    }

    private static boolean hasChar(char c4, List<Special>... listArr) {
        for (List<Special> list : listArr) {
            Iterator<Special> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().f2529ch == c4) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean hasOnly(char c4, List<Special>... listArr) {
        for (List<Special> list : listArr) {
            Iterator<Special> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().f2529ch != c4) {
                    return false;
                }
            }
        }
        return true;
    }

    public static StringMod insertMod(Special special, CharSequence charSequence, int i10) {
        return new StringMod(special, charSequence, i10);
    }

    private int integerEnd() {
        Special special = this.decimalPoint;
        if (special == null && (special = this.exponent) == null && (special = this.numerator) == null) {
            special = null;
        }
        this.afterInteger = special;
        Special special2 = this.afterInteger;
        return special2 == null ? this.specials.size() : this.specials.indexOf(special2);
    }

    private void interpretCommas(StringBuffer stringBuffer) {
        ListIterator<Special> listIterator = this.specials.listIterator(integerEnd());
        int i10 = 0;
        this.integerCommas = false;
        boolean z10 = true;
        while (listIterator.hasPrevious()) {
            if (listIterator.previous().f2529ch != ',') {
                z10 = false;
            } else if (z10) {
                this.scale /= 1000.0d;
            } else {
                this.integerCommas = true;
            }
        }
        if (this.decimalPoint != null) {
            ListIterator<Special> listIterator2 = this.specials.listIterator(fractionalEnd());
            while (listIterator2.hasPrevious() && listIterator2.previous().f2529ch == ',') {
                this.scale /= 1000.0d;
            }
        }
        ListIterator<Special> listIterator3 = this.specials.listIterator();
        while (listIterator3.hasNext()) {
            Special next = listIterator3.next();
            next.pos -= i10;
            if (next.f2529ch == ',') {
                i10++;
                listIterator3.remove();
                stringBuffer.deleteCharAt(next.pos);
            }
        }
    }

    private int interpretPrecision() {
        Special special = this.decimalPoint;
        if (special == null) {
            return -1;
        }
        List<Special> list = this.specials;
        ListIterator<Special> listIterator = list.listIterator(list.indexOf(special));
        if (listIterator.hasNext()) {
            listIterator.next();
        }
        int i10 = 0;
        while (listIterator.hasNext() && isDigitFmt(listIterator.next())) {
            i10++;
        }
        return i10;
    }

    private static boolean isDigitFmt(Special special) {
        char c4 = special.f2529ch;
        return c4 == '0' || c4 == '?' || c4 == '#';
    }

    private static int maxValue(List<Special> list) {
        return (int) Math.round(Math.pow(10.0d, list.size()) - 1.0d);
    }

    private static void placeZeros(StringBuffer stringBuffer, List<Special> list) {
        Iterator<Special> it = list.iterator();
        while (it.hasNext()) {
            if (isDigitFmt(it.next())) {
                stringBuffer.append('0');
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Special previousNumber() {
        List<Special> list = this.specials;
        ListIterator<Special> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            Special specialPrevious = listIterator.previous();
            if (isDigitFmt(specialPrevious)) {
                while (listIterator.hasPrevious()) {
                    Special specialPrevious2 = listIterator.previous();
                    if (specialPrevious.pos - specialPrevious2.pos > 1 || !isDigitFmt(specialPrevious2)) {
                        break;
                    }
                    specialPrevious = specialPrevious2;
                }
                return specialPrevious;
            }
        }
        return null;
    }

    public static StringMod replaceMod(Special special, boolean z10, Special special2, boolean z11, char c4) {
        return new StringMod(special, z10, special2, z11, c4);
    }

    private static String singleNumberFormat(List<Special> list) {
        return "%0" + list.size() + "d";
    }

    private List<Special> specialsFor(int i10) {
        return specialsFor(i10, 0);
    }

    private List<Special> specialsFor(int i10, int i11) {
        if (i10 >= this.specials.size()) {
            return Collections.emptyList();
        }
        int i12 = i11 + i10;
        ListIterator<Special> listIterator = this.specials.listIterator(i12);
        Special next = listIterator.next();
        while (listIterator.hasNext()) {
            Special next2 = listIterator.next();
            if (!isDigitFmt(next2) || next2.pos - next.pos > 1) {
                break;
            }
            i12++;
            next = next2;
        }
        return this.specials.subList(i10, i12 + 1);
    }

    private void writeFraction(double d, StringBuffer stringBuffer, double d10, StringBuffer stringBuffer2, Set<StringMod> set) {
        double d11;
        int numerator;
        int denominator = 1;
        if (this.improperFraction) {
            d11 = 0.0d;
        } else {
            if (d10 == 0.0d && !hasChar('0', this.numeratorSpecials)) {
                writeInteger(stringBuffer, stringBuffer2, this.integerSpecials, set, false);
                List<Special> list = this.integerSpecials;
                Special special = list.get(list.size() - 1);
                List<Special> list2 = this.denominatorSpecials;
                Special special2 = list2.get(list2.size() - 1);
                set.add(hasChar('?', this.integerSpecials, this.numeratorSpecials, this.denominatorSpecials) ? replaceMod(special, false, special2, true, ' ') : deleteMod(special, false, special2, true));
                return;
            }
            boolean z10 = d == 0.0d && d10 == 0.0d;
            boolean z11 = d10 != 0.0d || hasChar('0', this.numeratorSpecials);
            boolean z12 = z10 && (hasOnly('#', this.integerSpecials) || !hasChar('0', this.numeratorSpecials));
            boolean z13 = !z10 && d == 0.0d && z11 && !hasChar('0', this.integerSpecials);
            if (z12 || z13) {
                List<Special> list3 = this.integerSpecials;
                Special special3 = list3.get(list3.size() - 1);
                set.add(hasChar('?', this.integerSpecials, this.numeratorSpecials) ? replaceMod(special3, true, this.numerator, false, ' ') : deleteMod(special3, true, this.numerator, false));
            } else {
                writeInteger(stringBuffer, stringBuffer2, this.integerSpecials, set, false);
            }
            d11 = 0.0d;
        }
        if (d10 != d11) {
            try {
                if (this.improperFraction && d10 % 1.0d == d11) {
                    numerator = (int) Math.round(d10);
                } else {
                    Fraction fraction = new Fraction(d10, this.maxDenominator);
                    numerator = fraction.getNumerator();
                    denominator = fraction.getDenominator();
                }
            } catch (RuntimeException e4) {
                e4.printStackTrace();
                return;
            }
        } else {
            numerator = (int) Math.round(d10);
        }
        if (this.improperFraction) {
            numerator = (int) (((long) numerator) + Math.round(((double) denominator) * d));
        }
        writeSingleInteger(this.numeratorFmt, numerator, stringBuffer2, this.numeratorSpecials, set);
        writeSingleInteger(this.denominatorFmt, denominator, stringBuffer2, this.denominatorSpecials, set);
    }

    private void writeFractional(StringBuffer stringBuffer, StringBuffer stringBuffer2) {
        int i10;
        char c4;
        if (this.fractionalSpecials.size() > 0) {
            int iIndexOf = stringBuffer.indexOf(".") + 1;
            int iIndexOf2 = this.exponent != null ? stringBuffer.indexOf("e") : stringBuffer.length();
            do {
                iIndexOf2--;
                if (iIndexOf2 <= iIndexOf) {
                    break;
                }
            } while (stringBuffer.charAt(iIndexOf2) == '0');
            ListIterator<Special> listIterator = this.fractionalSpecials.listIterator();
            while (listIterator.hasNext()) {
                Special next = listIterator.next();
                char cCharAt = stringBuffer.charAt(iIndexOf);
                if (cCharAt != '0' || (c4 = next.f2529ch) == '0' || iIndexOf < iIndexOf2) {
                    i10 = next.pos;
                } else {
                    if (c4 == '?') {
                        i10 = next.pos;
                        cCharAt = ' ';
                    }
                    iIndexOf++;
                }
                stringBuffer2.setCharAt(i10, cCharAt);
                iIndexOf++;
            }
        }
    }

    private void writeInteger(StringBuffer stringBuffer, StringBuffer stringBuffer2, List<Special> list, Set<StringMod> set, boolean z10) {
        boolean z11;
        char c4;
        char cCharAt;
        int iIndexOf = stringBuffer.indexOf(".") - 1;
        if (iIndexOf < 0) {
            iIndexOf = ((this.exponent == null || list != this.integerSpecials) ? stringBuffer.length() : stringBuffer.indexOf("E")) - 1;
        }
        int i10 = 0;
        while (i10 < iIndexOf && ((cCharAt = stringBuffer.charAt(i10)) == '0' || cCharAt == ',')) {
            i10++;
        }
        ListIterator<Special> listIterator = list.listIterator(list.size());
        Special special = null;
        int i11 = 0;
        while (listIterator.hasPrevious()) {
            char cCharAt2 = iIndexOf >= 0 ? stringBuffer.charAt(iIndexOf) : '0';
            Special specialPrevious = listIterator.previous();
            boolean z12 = z10 && i11 > 0 && i11 % 3 == 0;
            if (cCharAt2 != '0' || (c4 = specialPrevious.f2529ch) == '0' || c4 == '?' || iIndexOf >= i10) {
                z11 = specialPrevious.f2529ch == '?' && iIndexOf < i10;
                int i12 = specialPrevious.pos;
                if (z11) {
                    cCharAt2 = ' ';
                }
                stringBuffer2.setCharAt(i12, cCharAt2);
                special = specialPrevious;
            } else {
                z11 = false;
            }
            if (z12) {
                set.add(insertMod(specialPrevious, z11 ? " " : ",", 2));
            }
            i11++;
            iIndexOf--;
        }
        if (iIndexOf >= 0) {
            int i13 = iIndexOf + 1;
            StringBuffer stringBuffer3 = new StringBuffer(stringBuffer.substring(0, i13));
            if (z10) {
                while (i13 > 0) {
                    if (i11 > 0 && i11 % 3 == 0) {
                        stringBuffer3.insert(i13, ',');
                    }
                    i11++;
                    i13--;
                }
            }
            set.add(insertMod(special, stringBuffer3, 1));
        }
    }

    private void writeScientific(double d, StringBuffer stringBuffer, Set<StringMod> set) {
        StringBuffer stringBuffer2 = new StringBuffer();
        FieldPosition fieldPosition = new FieldPosition(1);
        this.decimalFmt.format(d, stringBuffer2, fieldPosition);
        writeInteger(stringBuffer2, stringBuffer, this.integerSpecials, set, this.integerCommas);
        writeFractional(stringBuffer2, stringBuffer);
        int endIndex = fieldPosition.getEndIndex() + 1;
        char cCharAt = stringBuffer2.charAt(endIndex);
        if (cCharAt != '-') {
            stringBuffer2.insert(endIndex, '+');
            cCharAt = '+';
        }
        Special next = this.exponentSpecials.listIterator(1).next();
        set.add((cCharAt == '-' || next.f2529ch == '+') ? replaceMod(next, true, next, true, cCharAt) : deleteMod(next, true, next, true));
        writeInteger(new StringBuffer(stringBuffer2.substring(endIndex + 1)), stringBuffer, this.exponentDigitSpecials, set, false);
    }

    private void writeSingleInteger(String str, int i10, StringBuffer stringBuffer, List<Special> list, Set<StringMod> set) {
        StringBuffer stringBuffer2 = new StringBuffer();
        new Formatter(stringBuffer2).format(CellFormatter.LOCALE, str, Integer.valueOf(i10));
        writeInteger(stringBuffer2, stringBuffer, list, set, false);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0154  */
    /* JADX WARN: Code duplicated, block: B:77:0x015b  */
    @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
    public void formatValue(StringBuffer stringBuffer, Object obj) {
        double d;
        double d10;
        StringBuffer stringBuffer2;
        int i10;
        double dDoubleValue = ((Number) obj).doubleValue() * this.scale;
        int i11 = 1;
        double d11 = 0.0d;
        boolean z10 = dDoubleValue < 0.0d;
        if (z10) {
            dDoubleValue = -dDoubleValue;
        }
        if (this.slash == null) {
            d = d11;
            d10 = dDoubleValue;
        } else if (this.improperFraction) {
            d = dDoubleValue;
            d10 = 0.0d;
        } else {
            d11 = dDoubleValue % 1.0d;
            dDoubleValue = (long) dDoubleValue;
            d = d11;
            d10 = dDoubleValue;
        }
        TreeSet treeSet = new TreeSet();
        StringBuffer stringBuffer3 = new StringBuffer(this.desc);
        if (this.exponent != null) {
            writeScientific(d10, stringBuffer3, treeSet);
        } else {
            if (this.improperFraction) {
                stringBuffer2 = null;
            } else {
                stringBuffer2 = new StringBuffer();
                new Formatter(stringBuffer2).format(CellFormatter.LOCALE, this.printfFmt, Double.valueOf(d10));
                if (this.numerator == null) {
                    writeFractional(stringBuffer2, stringBuffer3);
                    writeInteger(stringBuffer2, stringBuffer3, this.integerSpecials, treeSet, this.integerCommas);
                }
            }
            writeFraction(d10, stringBuffer2, d, stringBuffer3, treeSet);
        }
        ListIterator<Special> listIterator = this.specials.listIterator();
        Iterator it = treeSet.iterator();
        StringMod stringMod = it.hasNext() ? (StringMod) it.next() : null;
        BitSet bitSet = new BitSet();
        int length = 0;
        while (listIterator.hasNext()) {
            Special next = listIterator.next();
            int i12 = next.pos;
            int i13 = i12 + length;
            if (!bitSet.get(i12) && stringBuffer3.charAt(i13) == '#') {
                stringBuffer3.deleteCharAt(i13);
                length--;
                bitSet.set(next.pos);
            }
            while (stringMod != null && next == stringMod.special) {
                int length2 = stringBuffer3.length();
                int i14 = next.pos;
                int i15 = i14 + length;
                int i16 = stringMod.op;
                if (i16 != i11) {
                    if (i16 == 2) {
                        i10 = (stringMod.toAdd.equals(",") && bitSet.get(next.pos)) ? 0 : 1;
                    } else {
                        if (i16 != 3) {
                            throw new IllegalStateException("Unknown op: " + stringMod.op);
                        }
                        if (!stringMod.startInclusive) {
                            i14++;
                            i15++;
                        }
                        while (bitSet.get(i14)) {
                            i14++;
                            i15++;
                        }
                        int i17 = stringMod.end.pos;
                        if (stringMod.endInclusive) {
                            i17++;
                        }
                        int i18 = i17 + length;
                        if (i15 < i18) {
                            CharSequence charSequence = stringMod.toAdd;
                            if (charSequence == "") {
                                stringBuffer3.delete(i15, i18);
                            } else {
                                char cCharAt = charSequence.charAt(0);
                                while (i15 < i18) {
                                    stringBuffer3.setCharAt(i15, cCharAt);
                                    i15++;
                                }
                            }
                            bitSet.set(i14, i17);
                        }
                    }
                    length += stringBuffer3.length() - length2;
                    if (it.hasNext()) {
                        stringMod = (StringMod) it.next();
                    } else {
                        stringMod = null;
                    }
                    i11 = 1;
                }
                stringBuffer3.insert(i15 + i10, stringMod.toAdd);
                length += stringBuffer3.length() - length2;
                if (it.hasNext()) {
                    stringMod = (StringMod) it.next();
                } else {
                    stringMod = null;
                }
                i11 = 1;
            }
            i11 = 1;
        }
        if (z10) {
            stringBuffer.append('-');
        }
        stringBuffer.append(stringBuffer3);
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
    public void simpleValue(StringBuffer stringBuffer, Object obj) {
        SIMPLE_NUMBER.formatValue(stringBuffer, obj);
    }
}
