package androidx.appcompat.widget.wps.fc.ss.util;

import a.j;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
final class NormalisedDecimal {
    private static final BigDecimal BD_2_POW_24 = new BigDecimal(BigInteger.ONE.shiftLeft(24));
    private static final int C_2_POW_19 = 524288;
    private static final int EXPONENT_OFFSET = 14;
    private static final int FRAC_HALF = 8388608;
    private static final int LOG_BASE_10_OF_2_TIMES_2_POW_20 = 315653;
    private static final long MAX_REP_WHOLE_PART = 1000000000000000L;
    private final int _fractionalPart;
    private final int _relativeDecimalExponent;
    private final long _wholePart;

    public NormalisedDecimal(long j10, int i10, int i11) {
        this._wholePart = j10;
        this._fractionalPart = i10;
        this._relativeDecimalExponent = i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:23:0x0057  */
    public static NormalisedDecimal create(BigInteger bigInteger, int i10) {
        int i11 = (i10 > 49 || i10 < 46) ? -(((15204352 - (LOG_BASE_10_OF_2_TIMES_2_POW_20 * i10)) + C_2_POW_19) >> 20) : 0;
        MutableFPNumber mutableFPNumber = new MutableFPNumber(bigInteger, i10);
        if (i11 != 0) {
            mutableFPNumber.multiplyByPowerOfTen(-i11);
        }
        switch (mutableFPNumber.get64BitNormalisedExponent()) {
            case 44:
            case 45:
                mutableFPNumber.multiplyByPowerOfTen(1);
                i11--;
                mutableFPNumber.normalise64bit();
                return mutableFPNumber.createNormalisedDecimal(i11);
            case 46:
                if (!mutableFPNumber.isAboveMinRep()) {
                    mutableFPNumber.multiplyByPowerOfTen(1);
                    i11--;
                }
                mutableFPNumber.normalise64bit();
                return mutableFPNumber.createNormalisedDecimal(i11);
            case 47:
            case 48:
                mutableFPNumber.normalise64bit();
                return mutableFPNumber.createNormalisedDecimal(i11);
            case 49:
                if (!mutableFPNumber.isBelowMaxRep()) {
                    mutableFPNumber.multiplyByPowerOfTen(-1);
                    i11++;
                }
                mutableFPNumber.normalise64bit();
                return mutableFPNumber.createNormalisedDecimal(i11);
            case 50:
                mutableFPNumber.multiplyByPowerOfTen(-1);
                i11++;
                mutableFPNumber.normalise64bit();
                return mutableFPNumber.createNormalisedDecimal(i11);
            default:
                throw new IllegalStateException(j.j(new StringBuilder("Bad binary exp "), mutableFPNumber.get64BitNormalisedExponent(), "."));
        }
    }

    private String getFractionalDigits() {
        return this._fractionalPart == 0 ? "0" : getFractionalPart().toString().substring(2);
    }

    public int compareNormalised(NormalisedDecimal normalisedDecimal) {
        int i10 = this._relativeDecimalExponent - normalisedDecimal._relativeDecimalExponent;
        if (i10 != 0) {
            return i10;
        }
        long j10 = this._wholePart;
        long j11 = normalisedDecimal._wholePart;
        if (j10 > j11) {
            return 1;
        }
        if (j10 < j11) {
            return -1;
        }
        return this._fractionalPart - normalisedDecimal._fractionalPart;
    }

    public BigInteger composeFrac() {
        long j10 = this._wholePart;
        int i10 = this._fractionalPart;
        return new BigInteger(new byte[]{(byte) (j10 >> 56), (byte) (j10 >> 48), (byte) (j10 >> 40), (byte) (j10 >> 32), (byte) (j10 >> 24), (byte) (j10 >> 16), (byte) (j10 >> 8), (byte) (j10 >> 0), (byte) (i10 >> 16), (byte) (i10 >> 8), (byte) (i10 >> 0)});
    }

    public int getDecimalExponent() {
        return this._relativeDecimalExponent + 14;
    }

    public BigDecimal getFractionalPart() {
        return new BigDecimal(this._fractionalPart).divide(BD_2_POW_24);
    }

    public String getSignificantDecimalDigits() {
        return Long.toString(this._wholePart);
    }

    public String getSignificantDecimalDigitsLastDigitRounded() {
        long j10 = this._wholePart + 5;
        StringBuilder sb2 = new StringBuilder(24);
        sb2.append(j10);
        sb2.setCharAt(sb2.length() - 1, '0');
        return sb2.toString();
    }

    public ExpandedDouble normaliseBaseTwo() {
        MutableFPNumber mutableFPNumber = new MutableFPNumber(composeFrac(), 39);
        mutableFPNumber.multiplyByPowerOfTen(this._relativeDecimalExponent);
        mutableFPNumber.normalise64bit();
        return mutableFPNumber.createExpandedDouble();
    }

    public NormalisedDecimal roundUnits() {
        long j10 = this._wholePart;
        if (this._fractionalPart >= FRAC_HALF) {
            j10++;
        }
        int i10 = this._relativeDecimalExponent;
        return j10 < MAX_REP_WHOLE_PART ? new NormalisedDecimal(j10, 0, i10) : new NormalisedDecimal(j10 / 10, 0, i10 + 1);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(NormalisedDecimal.class.getName());
        sb2.append(" [");
        String strValueOf = String.valueOf(this._wholePart);
        sb2.append(strValueOf.charAt(0));
        sb2.append('.');
        sb2.append(strValueOf.substring(1));
        sb2.append(' ');
        sb2.append(getFractionalDigits());
        sb2.append("E");
        return j.j(sb2, getDecimalExponent(), "]");
    }
}
