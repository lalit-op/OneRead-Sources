package androidx.appcompat.widget.wps.fc.openxml4j.opc;

import androidx.appcompat.widget.wps.fc.EncryptedDocumentException;
import androidx.appcompat.widget.wps.fc.fs.storage.LittleEndian;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.InvalidFormatException;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.InvalidOperationException;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.OpenXML4JException;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.OpenXML4JRuntimeException;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.ContentType;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.ContentTypeManager;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.FileHelper;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.PackagePropertiesPart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.PartMarshaller;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.PartUnmarshaller;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.ZipHelper;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.marshallers.DefaultMarshaller;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.marshallers.ZipPackagePropertiesMarshaller;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.marshallers.ZipPartMarshaller;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.unmarshallers.PackagePropertiesUnmarshaller;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.internal.unmarshallers.UnmarshallContext;
import androidx.appcompat.widget.wps.fc.openxml4j.util.ZipEntrySource;
import androidx.appcompat.widget.wps.fc.openxml4j.util.ZipFileZipEntrySource;
import androidx.appcompat.widget.wps.fc.openxml4j.util.ZipInputStreamZipEntrySource;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class ZipPackage implements RelationshipSource, Closeable {
    protected ContentTypeManager contentTypeManager;
    protected PartMarshaller defaultPartMarshaller;
    protected boolean isDirty = false;
    protected String originalPackagePath;
    protected OutputStream output;
    protected PackagePropertiesPart packageProperties;
    protected PackagePartCollection partList;
    protected Hashtable<ContentType, PartMarshaller> partMarshallers;
    protected Hashtable<ContentType, PartUnmarshaller> partUnmarshallers;
    protected PackageRelationshipCollection relationships;
    private ZipEntrySource zipArchive;

    public ZipPackage(InputStream inputStream) {
        try {
            init();
            this.zipArchive = new ZipInputStreamZipEntrySource(new ZipInputStream(inputStream));
            getParts();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public ZipPackage(String str) {
        if (str == null || "".equals(str.trim()) || (new File(str).exists() && new File(str).isDirectory())) {
            throw new IllegalArgumentException("path");
        }
        init();
        try {
            this.zipArchive = new ZipFileZipEntrySource(new ZipFile(new File(str)));
            getParts();
            this.originalPackagePath = new File(str).getAbsolutePath();
        } catch (Exception unused) {
            File file = new File(str);
            if (file.length() == 0) {
                throw new EncryptedDocumentException("Format error");
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr = new byte[16];
                fileInputStream.read(bArr);
                if (LittleEndian.getLong(bArr, 0) == -2226271756974174256L) {
                    throw new EncryptedDocumentException("Cannot process encrypted office files!");
                }
            } catch (IOException unused2) {
            }
            throw new EncryptedDocumentException("Invalid header signature");
        }
    }

    private PackagePartName buildPartName(ZipEntry zipEntry) {
        try {
            if (zipEntry.getName().equalsIgnoreCase(ContentTypeManager.CONTENT_TYPES_PART_NAME)) {
                return null;
            }
            return PackagingURIHelper.createPartName(ZipHelper.getOPCNameFromZipItemName(zipEntry.getName()));
        } catch (Exception unused) {
            return null;
        }
    }

    private synchronized String generateTempFileName(File file) {
        File file2;
        do {
            file2 = new File(file.getAbsoluteFile() + File.separator + "OpenXML4J" + System.nanoTime());
        } while (file2.exists());
        return FileHelper.getFilename(file2.getAbsoluteFile());
    }

    private PackageRelationshipCollection getRelationshipsHelper(String str) {
        ensureRelationships();
        return this.relationships.getRelationships(str);
    }

    private void init() {
        this.partMarshallers = new Hashtable<>(5);
        Hashtable<ContentType, PartUnmarshaller> hashtable = new Hashtable<>(2);
        this.partUnmarshallers = hashtable;
        try {
            hashtable.put(new ContentType(ContentTypes.CORE_PROPERTIES_PART), new PackagePropertiesUnmarshaller());
            this.defaultPartMarshaller = new DefaultMarshaller();
            this.partMarshallers.put(new ContentType(ContentTypes.CORE_PROPERTIES_PART), new ZipPackagePropertiesMarshaller());
        } catch (InvalidFormatException e4) {
            throw new OpenXML4JRuntimeException("Package.init() : this exception should never happen, if you read this message please send a mail to the developers team. : " + e4.getMessage());
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public PackageRelationship addExternalRelationship(String str, String str2) {
        return addExternalRelationship(str, str2, null);
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public PackageRelationship addExternalRelationship(String str, String str2, String str3) {
        if (str == null) {
            throw new IllegalArgumentException("target");
        }
        if (str2 == null) {
            throw new IllegalArgumentException("relationshipType");
        }
        try {
            URI uri = new URI(str);
            ensureRelationships();
            PackageRelationship packageRelationshipAddRelationship = this.relationships.addRelationship(uri, TargetMode.EXTERNAL, str2, str3);
            this.isDirty = true;
            return packageRelationshipAddRelationship;
        } catch (URISyntaxException e4) {
            throw new IllegalArgumentException("Invalid target - " + e4);
        }
    }

    public void addMarshaller(String str, PartMarshaller partMarshaller) {
        try {
            this.partMarshallers.put(new ContentType(str), partMarshaller);
        } catch (InvalidFormatException unused) {
        }
    }

    public PackagePart addPackagePart(PackagePart packagePart) {
        if (packagePart == null) {
            throw new IllegalArgumentException("part");
        }
        if (this.partList.containsKey(packagePart._partName)) {
            if (!this.partList.get(packagePart._partName).isDeleted()) {
                throw new InvalidOperationException("A part with the name '" + packagePart._partName.getName() + "' already exists : Packages shall not contain equivalent part names and package implementers shall neither create nor recognize packages with equivalent part names. [M1.12]");
            }
            packagePart.setDeleted(false);
            this.partList.remove((Object) packagePart._partName);
        }
        this.partList.put(packagePart._partName, packagePart);
        this.isDirty = true;
        return packagePart;
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public PackageRelationship addRelationship(PackagePartName packagePartName, TargetMode targetMode, String str) {
        return addRelationship(packagePartName, targetMode, str, null);
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public PackageRelationship addRelationship(PackagePartName packagePartName, TargetMode targetMode, String str, String str2) {
        if (str.equals(PackageRelationshipTypes.CORE_PROPERTIES) && this.packageProperties != null) {
            throw new InvalidOperationException("OPC Compliance error [M4.1]: can't add another core properties part ! Use the built-in package method instead.");
        }
        if (packagePartName.isRelationshipPartURI()) {
            throw new InvalidOperationException("Rule M1.25: The Relationships part shall not have relationships to any other part.");
        }
        ensureRelationships();
        PackageRelationship packageRelationshipAddRelationship = this.relationships.addRelationship(packagePartName.getURI(), targetMode, str, str2);
        this.isDirty = true;
        return packageRelationshipAddRelationship;
    }

    public void addUnmarshaller(String str, PartUnmarshaller partUnmarshaller) {
        try {
            this.partUnmarshallers.put(new ContentType(str), partUnmarshaller);
        } catch (InvalidFormatException unused) {
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public void clearRelationships() {
        PackageRelationshipCollection packageRelationshipCollection = this.relationships;
        if (packageRelationshipCollection != null) {
            packageRelationshipCollection.clear();
            this.isDirty = true;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        try {
            reentrantReadWriteLock.writeLock().lock();
            String str = this.originalPackagePath;
            if (str == null || "".equals(str.trim())) {
                OutputStream outputStream = this.output;
                if (outputStream != null) {
                    save(outputStream);
                    this.output.close();
                }
            } else {
                File file = new File(this.originalPackagePath);
                if (file.exists() && this.originalPackagePath.equalsIgnoreCase(file.getAbsolutePath())) {
                    closeImpl();
                } else {
                    save(file);
                }
            }
            reentrantReadWriteLock.writeLock().unlock();
            this.contentTypeManager.clearAll();
        } catch (Throwable th2) {
            reentrantReadWriteLock.writeLock().unlock();
            throw th2;
        }
    }

    public void closeImpl() throws IOException {
        flush();
        String str = this.originalPackagePath;
        if (str == null || "".equals(str)) {
            return;
        }
        File file = new File(this.originalPackagePath);
        if (!file.exists()) {
            throw new InvalidOperationException("Can't close a package not previously open with the open() method !");
        }
        File fileCreateTempFile = File.createTempFile(generateTempFileName(FileHelper.getDirectory(file)), ".tmp");
        try {
            save(fileCreateTempFile);
            this.zipArchive.close();
            FileHelper.copyFile(fileCreateTempFile, file);
        } finally {
            fileCreateTempFile.delete();
        }
    }

    public boolean containPart(PackagePartName packagePartName) {
        return getPart(packagePartName) != null;
    }

    public PackagePart createPart(PackagePartName packagePartName, String str) {
        return createPart(packagePartName, str, true);
    }

    public PackagePart createPart(PackagePartName packagePartName, String str, ByteArrayOutputStream byteArrayOutputStream) {
        PackagePart packagePartCreatePart = createPart(packagePartName, str);
        if (packagePartCreatePart != null && byteArrayOutputStream != null) {
            try {
                OutputStream outputStream = packagePartCreatePart.getOutputStream();
                if (outputStream == null) {
                    return null;
                }
                outputStream.write(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                outputStream.close();
                return packagePartCreatePart;
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public PackagePart createPart(PackagePartName packagePartName, String str, boolean z10) {
        if (packagePartName == null) {
            throw new IllegalArgumentException("partName");
        }
        if (str == null || str.equals("")) {
            throw new IllegalArgumentException("contentType");
        }
        if (this.partList.containsKey(packagePartName) && !this.partList.get(packagePartName).isDeleted()) {
            throw new InvalidOperationException("A part with the name '" + packagePartName.getName() + "' already exists : Packages shall not contain equivalent part names and package implementers shall neither create nor recognize packages with equivalent part names. [M1.12]");
        }
        if (str.equals(ContentTypes.CORE_PROPERTIES_PART) && this.packageProperties != null) {
            throw new InvalidOperationException("OPC Compliance error [M4.1]: you try to add more than one core properties relationship in the package !");
        }
        PackagePart packagePartCreatePartImpl = createPartImpl(packagePartName, str, z10);
        this.contentTypeManager.addContentType(packagePartName, str);
        this.partList.put(packagePartName, packagePartCreatePartImpl);
        this.isDirty = true;
        return packagePartCreatePartImpl;
    }

    public PackagePart createPartImpl(PackagePartName packagePartName, String str, boolean z10) {
        return null;
    }

    public void deletePart(PackagePartName packagePartName) {
        if (packagePartName == null) {
            throw new IllegalArgumentException("partName");
        }
        removePart(packagePartName);
        removePart(PackagingURIHelper.getRelationshipPartName(packagePartName));
    }

    public void deletePartRecursive(PackagePartName packagePartName) {
        if (packagePartName == null || !containPart(packagePartName)) {
            throw new IllegalArgumentException("partName");
        }
        PackagePart part = getPart(packagePartName);
        removePart(packagePartName);
        try {
            Iterator<PackageRelationship> it = part.getRelationships().iterator();
            while (it.hasNext()) {
                deletePartRecursive(PackagingURIHelper.createPartName(PackagingURIHelper.resolvePartUri(packagePartName.getURI(), it.next().getTargetURI())));
            }
            PackagePartName relationshipPartName = PackagingURIHelper.getRelationshipPartName(packagePartName);
            if (relationshipPartName == null || !containPart(relationshipPartName)) {
                return;
            }
            removePart(relationshipPartName);
        } catch (InvalidFormatException unused) {
        }
    }

    public void ensureRelationships() {
        if (this.relationships == null) {
            try {
                this.relationships = new PackageRelationshipCollection(this);
            } catch (InvalidFormatException unused) {
                this.relationships = new PackageRelationshipCollection();
            }
        }
    }

    public void flush() {
        PackagePropertiesPart packagePropertiesPart = this.packageProperties;
        if (packagePropertiesPart != null) {
            packagePropertiesPart.flush();
        }
    }

    public PackageProperties getPackageProperties() {
        if (this.packageProperties == null) {
            this.packageProperties = new PackagePropertiesPart(this, PackagingURIHelper.CORE_PROPERTIES_PART_NAME);
        }
        return this.packageProperties;
    }

    public PackagePart getPart(PackagePartName packagePartName) {
        if (packagePartName == null) {
            throw new IllegalArgumentException("partName");
        }
        if (this.partList == null) {
            try {
                getParts();
            } catch (InvalidFormatException unused) {
                return null;
            }
        }
        return getPartImpl(packagePartName);
    }

    public PackagePart getPart(PackageRelationship packageRelationship) {
        ensureRelationships();
        for (PackageRelationship packageRelationship2 : this.relationships) {
            if (packageRelationship2.getRelationshipType().equals(packageRelationship.getRelationshipType())) {
                try {
                    return getPart(PackagingURIHelper.createPartName(packageRelationship2.getTargetURI()));
                } catch (InvalidFormatException unused) {
                }
            }
        }
        return null;
    }

    public PackagePart getPart(URI uri) {
        if (uri == null) {
            throw new IllegalArgumentException("partName");
        }
        try {
            if (this.partList == null) {
                getParts();
            }
            return getPartImpl(PackagingURIHelper.createPartName(uri));
        } catch (InvalidFormatException unused) {
            return null;
        }
    }

    public PackagePart getPartImpl(PackagePartName packagePartName) {
        if (this.partList.containsKey(packagePartName)) {
            return this.partList.get(packagePartName);
        }
        return null;
    }

    public ArrayList<PackagePart> getParts() {
        String contentType;
        if (this.partList == null) {
            try {
                this.partList = new PackagePartCollection();
                Enumeration<? extends ZipEntry> entries = this.zipArchive.getEntries();
                while (entries.hasMoreElements()) {
                    ZipEntry zipEntryNextElement = entries.nextElement();
                    if (zipEntryNextElement.getName().equalsIgnoreCase(ContentTypeManager.CONTENT_TYPES_PART_NAME)) {
                        InputStream inputStream = this.zipArchive.getInputStream(zipEntryNextElement);
                        this.contentTypeManager = new ContentTypeManager(inputStream, this);
                        inputStream.close();
                        break;
                    }
                }
                Enumeration<? extends ZipEntry> entries2 = this.zipArchive.getEntries();
                while (entries2.hasMoreElements()) {
                    ZipEntry zipEntryNextElement2 = entries2.nextElement();
                    PackagePartName packagePartNameBuildPartName = buildPartName(zipEntryNextElement2);
                    if (packagePartNameBuildPartName != null && (contentType = this.contentTypeManager.getContentType(packagePartNameBuildPartName)) != null) {
                        ZipPackagePart zipPackagePart = new ZipPackagePart(this, zipEntryNextElement2, packagePartNameBuildPartName, contentType);
                        if (contentType.equals(ContentTypes.CORE_PROPERTIES_PART)) {
                            PartUnmarshaller partUnmarshaller = this.partUnmarshallers.get(contentType);
                            if (partUnmarshaller != null) {
                                PackagePart packagePartUnmarshall = partUnmarshaller.unmarshall(new UnmarshallContext(this, zipPackagePart._partName), zipPackagePart.getInputStream());
                                this.partList.put(packagePartUnmarshall._partName, packagePartUnmarshall);
                                if (packagePartUnmarshall instanceof PackagePropertiesPart) {
                                    this.packageProperties = (PackagePropertiesPart) packagePartUnmarshall;
                                }
                            }
                        } else {
                            this.partList.put(packagePartNameBuildPartName, (PackagePart) zipPackagePart);
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
        ArrayList<PackagePart> arrayList = new ArrayList<>(this.partList.values());
        Iterator<PackagePart> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().loadRelationships();
        }
        return arrayList;
    }

    public ArrayList<PackagePart> getPartsByContentType(String str) {
        ArrayList<PackagePart> arrayList = new ArrayList<>();
        for (PackagePart packagePart : this.partList.values()) {
            if (packagePart.getContentType().equals(str)) {
                arrayList.add(packagePart);
            }
        }
        return arrayList;
    }

    public List<PackagePart> getPartsByName(Pattern pattern) {
        if (pattern == null) {
            throw new IllegalArgumentException("name pattern must not be null");
        }
        ArrayList arrayList = new ArrayList();
        for (PackagePart packagePart : this.partList.values()) {
            if (pattern.matcher(packagePart.getPartName().getName()).matches()) {
                arrayList.add(packagePart);
            }
        }
        return arrayList;
    }

    public ArrayList<PackagePart> getPartsByRelationshipType(String str) {
        if (str == null) {
            throw new IllegalArgumentException("relationshipType");
        }
        ArrayList<PackagePart> arrayList = new ArrayList<>();
        Iterator<PackageRelationship> it = getRelationshipsByType(str).iterator();
        while (it.hasNext()) {
            arrayList.add(getPart(it.next()));
        }
        return arrayList;
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public PackageRelationship getRelationship(String str) {
        return this.relationships.getRelationshipByID(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public PackageRelationshipCollection getRelationships() {
        return getRelationshipsHelper(null);
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public PackageRelationshipCollection getRelationshipsByType(String str) {
        if (str != null) {
            return getRelationshipsHelper(str);
        }
        throw new IllegalArgumentException("relationshipType");
    }

    public ZipEntrySource getZipArchive() {
        return this.zipArchive;
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public boolean hasRelationships() {
        return this.relationships.size() > 0;
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public boolean isRelationshipExists(PackageRelationship packageRelationship) {
        Iterator<PackageRelationship> it = getRelationships().iterator();
        while (it.hasNext()) {
            if (it.next() == packageRelationship) {
                return true;
            }
        }
        return false;
    }

    public void removeMarshaller(String str) {
        this.partMarshallers.remove(str);
    }

    public void removePart(PackagePart packagePart) {
        if (packagePart != null) {
            removePart(packagePart.getPartName());
        }
    }

    public void removePart(PackagePartName packagePartName) {
        PackagePart part;
        if (packagePartName == null || !containPart(packagePartName)) {
            throw new IllegalArgumentException("partName");
        }
        if (this.partList.containsKey(packagePartName)) {
            this.partList.get(packagePartName).setDeleted(true);
            this.partList.remove((Object) packagePartName);
        }
        this.contentTypeManager.removeContentType(packagePartName);
        if (packagePartName.isRelationshipPartURI()) {
            try {
                PackagePartName packagePartNameCreatePartName = PackagingURIHelper.createPartName(PackagingURIHelper.getSourcePartUriFromRelationshipPartUri(packagePartName.getURI()));
                if (packagePartNameCreatePartName.getURI().equals(PackagingURIHelper.PACKAGE_ROOT_URI)) {
                    clearRelationships();
                } else if (containPart(packagePartNameCreatePartName) && (part = getPart(packagePartNameCreatePartName)) != null) {
                    part.clearRelationships();
                }
            } catch (InvalidFormatException unused) {
                return;
            }
        }
        this.isDirty = true;
    }

    public void removePartRecursive(PackagePartName packagePartName) {
        PackagePart packagePart = this.partList.get(PackagingURIHelper.getRelationshipPartName(packagePartName));
        PackagePart packagePart2 = this.partList.get(packagePartName);
        if (packagePart != null) {
            for (PackageRelationship packageRelationship : new PackageRelationshipCollection(packagePart2)) {
                removePart(PackagingURIHelper.createPartName(PackagingURIHelper.resolvePartUri(packageRelationship.getSourceURI(), packageRelationship.getTargetURI())));
            }
            removePart(packagePart._partName);
        }
        removePart(packagePart2._partName);
    }

    @Override // androidx.appcompat.widget.wps.fc.openxml4j.opc.RelationshipSource
    public void removeRelationship(String str) {
        PackageRelationshipCollection packageRelationshipCollection = this.relationships;
        if (packageRelationshipCollection != null) {
            packageRelationshipCollection.removeRelationship(str);
            this.isDirty = true;
        }
    }

    public void removeUnmarshaller(String str) {
        this.partUnmarshallers.remove(str);
    }

    public void revert() {
        revertImpl();
    }

    public void revertImpl() {
        try {
            ZipEntrySource zipEntrySource = this.zipArchive;
            if (zipEntrySource != null) {
                zipEntrySource.close();
            }
        } catch (IOException unused) {
        }
    }

    public void save(File file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("targetFile");
        }
        if (file.exists() && file.getAbsolutePath().equals(this.originalPackagePath)) {
            throw new InvalidOperationException("You can't call save(File) to save to the currently open file. To save to the current file, please just call close()");
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            save(fileOutputStream);
            fileOutputStream.close();
        } catch (FileNotFoundException e4) {
            throw new IOException(e4.getLocalizedMessage());
        }
    }

    public void save(OutputStream outputStream) {
        saveImpl(outputStream);
    }

    public void saveImpl(OutputStream outputStream) {
        try {
            ZipOutputStream zipOutputStream = !(outputStream instanceof ZipOutputStream) ? new ZipOutputStream(outputStream) : (ZipOutputStream) outputStream;
            if (getPartsByRelationshipType(PackageRelationshipTypes.CORE_PROPERTIES).size() == 0 && getPartsByRelationshipType(PackageRelationshipTypes.CORE_PROPERTIES_ECMA376).size() == 0) {
                new ZipPackagePropertiesMarshaller().marshall(this.packageProperties, zipOutputStream);
                this.relationships.addRelationship(this.packageProperties.getPartName().getURI(), TargetMode.INTERNAL, PackageRelationshipTypes.CORE_PROPERTIES, null);
                if (!this.contentTypeManager.isContentTypeRegister(ContentTypes.CORE_PROPERTIES_PART)) {
                    this.contentTypeManager.addContentType(this.packageProperties.getPartName(), ContentTypes.CORE_PROPERTIES_PART);
                }
            }
            ZipPartMarshaller.marshallRelationshipPart(getRelationships(), PackagingURIHelper.PACKAGE_RELATIONSHIPS_ROOT_PART_NAME, zipOutputStream);
            this.contentTypeManager.save(zipOutputStream);
            for (PackagePart packagePart : getParts()) {
                if (!packagePart.isRelationshipPart()) {
                    PartMarshaller partMarshaller = this.partMarshallers.get(packagePart._contentType);
                    if (partMarshaller != null) {
                        if (!partMarshaller.marshall(packagePart, zipOutputStream)) {
                            throw new OpenXML4JException("The part " + packagePart.getPartName().getURI() + " fail to be saved in the stream with marshaller " + partMarshaller);
                        }
                    } else if (!this.defaultPartMarshaller.marshall(packagePart, zipOutputStream)) {
                        throw new OpenXML4JException("The part " + packagePart.getPartName().getURI() + " fail to be saved in the stream with marshaller " + this.defaultPartMarshaller);
                    }
                }
            }
            zipOutputStream.close();
        } catch (Exception e4) {
            throw new OpenXML4JRuntimeException("Fail to save: an error occurs while saving the package : " + e4.getMessage(), e4);
        }
    }

    public boolean validatePackage(ZipPackage zipPackage) {
        throw new InvalidOperationException("Not implemented yet !!!");
    }
}
