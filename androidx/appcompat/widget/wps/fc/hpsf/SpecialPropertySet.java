package androidx.appcompat.widget.wps.fc.hpsf;

import androidx.appcompat.widget.wps.fc.poifs.filesystem.DirectoryEntry;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class SpecialPropertySet extends MutablePropertySet {
    private MutablePropertySet delegate;

    public SpecialPropertySet(MutablePropertySet mutablePropertySet) {
        this.delegate = mutablePropertySet;
    }

    public SpecialPropertySet(PropertySet propertySet) {
        this.delegate = new MutablePropertySet(propertySet);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void addSection(Section section) {
        this.delegate.addSection(section);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void clearSections() {
        this.delegate.clearSections();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public boolean equals(Object obj) {
        return this.delegate.equals(obj);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public int getByteOrder() {
        return this.delegate.getByteOrder();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public ClassID getClassID() {
        return this.delegate.getClassID();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public Section getFirstSection() {
        return this.delegate.getFirstSection();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public int getFormat() {
        return this.delegate.getFormat();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public int getOSVersion() {
        return this.delegate.getOSVersion();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public Property[] getProperties() {
        return this.delegate.getProperties();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public Object getProperty(int i10) {
        return this.delegate.getProperty(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public boolean getPropertyBooleanValue(int i10) {
        return this.delegate.getPropertyBooleanValue(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public int getPropertyIntValue(int i10) {
        return this.delegate.getPropertyIntValue(i10);
    }

    public abstract PropertyIDMap getPropertySetIDMap();

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public int getSectionCount() {
        return this.delegate.getSectionCount();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public List getSections() {
        return this.delegate.getSections();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public int hashCode() {
        return this.delegate.hashCode();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public boolean isDocumentSummaryInformation() {
        return this.delegate.isDocumentSummaryInformation();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public boolean isSummaryInformation() {
        return this.delegate.isSummaryInformation();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void setByteOrder(int i10) {
        this.delegate.setByteOrder(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void setClassID(ClassID classID) {
        this.delegate.setClassID(classID);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void setFormat(int i10) {
        this.delegate.setFormat(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void setOSVersion(int i10) {
        this.delegate.setOSVersion(i10);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public InputStream toInputStream() {
        return this.delegate.toInputStream();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public String toString() {
        return this.delegate.toString();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.PropertySet
    public boolean wasNull() {
        return this.delegate.wasNull();
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void write(DirectoryEntry directoryEntry, String str) {
        this.delegate.write(directoryEntry, str);
    }

    @Override // androidx.appcompat.widget.wps.fc.hpsf.MutablePropertySet
    public void write(OutputStream outputStream) throws IOException {
        this.delegate.write(outputStream);
    }
}
