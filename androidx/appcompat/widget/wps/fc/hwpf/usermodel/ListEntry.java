package androidx.appcompat.widget.wps.fc.hwpf.usermodel;

import androidx.appcompat.widget.wps.fc.hwpf.model.ListFormatOverride;
import androidx.appcompat.widget.wps.fc.hwpf.model.ListFormatOverrideLevel;
import androidx.appcompat.widget.wps.fc.hwpf.model.ListTables;
import androidx.appcompat.widget.wps.fc.hwpf.model.PAPX;
import androidx.appcompat.widget.wps.fc.hwpf.model.POIListLevel;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;

/* JADX INFO: loaded from: classes.dex */
public final class ListEntry extends Paragraph {
    private static POILogger log = POILogFactory.getLogger(ListEntry.class);
    POIListLevel _level;
    ListFormatOverrideLevel _overrideLevel;

    public ListEntry(PAPX papx, Range range, ListTables listTables) {
        super(papx, range);
        if (listTables == null || this._props.getIlfo() >= listTables.getOverrideCount()) {
            log.log(POILogger.WARN, "No ListTables found for ListEntry - document probably partly corrupt, and you may experience problems");
            return;
        }
        ListFormatOverride override = listTables.getOverride(this._props.getIlfo());
        this._overrideLevel = override.getOverrideLevel(this._props.getIlvl());
        this._level = listTables.getLevel(override.getLsid(), this._props.getIlvl());
    }

    @Override // androidx.appcompat.widget.wps.fc.hwpf.usermodel.Paragraph, androidx.appcompat.widget.wps.fc.hwpf.usermodel.Range
    public int type() {
        return 4;
    }
}
