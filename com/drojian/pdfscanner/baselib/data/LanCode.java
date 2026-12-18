package com.drojian.pdfscanner.baselib.data;

/* JADX INFO: loaded from: classes.dex */
public enum LanCode {
    EN("English"),
    AR("العربية"),
    DE("Deutsch"),
    ES("Español"),
    FA("فارسی"),
    FR("Français"),
    IN("Indonesia"),
    IT("Italiano"),
    JA("日本語"),
    KO("한국어"),
    MS("Melayu"),
    PT_BR("Português (Brasil)"),
    RU("Русский"),
    TR("Türkçe"),
    VI("Tiếng Việt"),
    UZ("O‘zbekcha"),
    TH("ภาษาไทย"),
    FIL("Filipino"),
    UK("Українська"),
    ZH_TW("繁體中文"),
    UR("اردو"),
    ZH_CN("简体中文");

    private final String localName;

    LanCode(String str) {
        this.localName = str;
    }

    public final String getLocalName() {
        return this.localName;
    }
}
