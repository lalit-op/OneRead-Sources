package androidx.appcompat.widget.wps.fc.ss.format;

/* JADX INFO: loaded from: classes.dex */
public enum CellFormatType {
    GENERAL { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellFormatType.1
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public CellFormatter formatter(String str) {
            return new CellGeneralFormatter();
        }

        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public boolean isSpecial(char c4) {
            return false;
        }
    },
    NUMBER { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellFormatType.2
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public CellFormatter formatter(String str) {
            return new CellNumberFormatter(str);
        }

        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public boolean isSpecial(char c4) {
            return false;
        }
    },
    DATE { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellFormatType.3
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public CellFormatter formatter(String str) {
            return new CellDateFormatter(str);
        }

        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public boolean isSpecial(char c4) {
            return c4 == '\'' || (c4 <= 127 && Character.isLetter(c4));
        }
    },
    ELAPSED { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellFormatType.4
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public CellFormatter formatter(String str) {
            return new CellElapsedFormatter(str);
        }

        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public boolean isSpecial(char c4) {
            return false;
        }
    },
    TEXT { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellFormatType.5
        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public CellFormatter formatter(String str) {
            return new CellTextFormatter(str);
        }

        @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatType
        public boolean isSpecial(char c4) {
            return false;
        }
    };

    public abstract CellFormatter formatter(String str);

    public abstract boolean isSpecial(char c4);
}
