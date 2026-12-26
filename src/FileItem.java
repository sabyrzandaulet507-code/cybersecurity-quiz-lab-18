public class FileItem {
    private String name;
    private String extension;
    private long sizeBytes;

    public FileItem(String name, String extension, long sizeBytes) {
        this.name = name;
        this.extension = extension;
        this.sizeBytes = sizeBytes;
    }

    public String getName() { return name; }
    public String getExtension() { return extension; }
    public long getSizeBytes() { return sizeBytes; }

    @Override
    public String toString() {
        return name + "." + extension + " (" + sizeBytes + " B)";
    }
}
