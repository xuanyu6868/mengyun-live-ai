package net.lingala.zip4j.tasks;

import java.io.IOException;
import net.lingala.zip4j.headers.HeaderUtil;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.UnzipParameters;
import net.lingala.zip4j.model.Zip4jConfig;
import net.lingala.zip4j.model.ZipModel;
import net.lingala.zip4j.p049io.inputstream.SplitFileInputStream;
import net.lingala.zip4j.p049io.inputstream.ZipInputStream;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.tasks.AsyncZipTask;
import net.lingala.zip4j.util.UnzipUtil;

/* loaded from: classes2.dex */
public class ExtractAllFilesTask extends AbstractExtractFileTask<ExtractAllFilesTaskParameters> {
    private final char[] password;
    private SplitFileInputStream splitInputStream;

    public ExtractAllFilesTask(ZipModel zipModel, char[] cArr, UnzipParameters unzipParameters, AsyncZipTask.AsyncTaskParameters asyncTaskParameters) {
        super(zipModel, unzipParameters, asyncTaskParameters);
        this.password = cArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[Catch: all -> 0x0076, SYNTHETIC, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:34:0x0075, B:33:0x0072, B:20:0x005c, B:29:0x006c), top: B:45:0x0000, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[SYNTHETIC] */
    @Override // net.lingala.zip4j.tasks.AsyncZipTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void executeTask(ExtractAllFilesTaskParameters extractAllFilesTaskParameters, ProgressMonitor progressMonitor) throws Throwable {
        ExtractAllFilesTask extractAllFilesTask;
        SplitFileInputStream splitFileInputStream;
        Throwable th;
        try {
            try {
                ZipInputStream zipInputStreamPrepareZipInputStream = prepareZipInputStream(extractAllFilesTaskParameters.zip4jConfig);
                try {
                    for (FileHeader fileHeader : getZipModel().getCentralDirectory().getFileHeaders()) {
                        if (fileHeader.getFileName().startsWith("__MACOSX")) {
                            try {
                                progressMonitor.updateWorkCompleted(fileHeader.getUncompressedSize());
                            } catch (Throwable th2) {
                                th = th2;
                                extractAllFilesTask = this;
                                if (zipInputStreamPrepareZipInputStream != null) {
                                }
                            }
                        } else {
                            this.splitInputStream.prepareExtractionForFileHeader(fileHeader);
                            extractAllFilesTask = this;
                            ProgressMonitor progressMonitor2 = progressMonitor;
                            try {
                                extractAllFilesTask.extractFile(zipInputStreamPrepareZipInputStream, fileHeader, extractAllFilesTaskParameters.outputPath, null, progressMonitor2, new byte[extractAllFilesTaskParameters.zip4jConfig.getBufferSize()]);
                                verifyIfTaskIsCancelled();
                                progressMonitor = progressMonitor2;
                            } catch (Throwable th3) {
                                th = th3;
                                th = th;
                                if (zipInputStreamPrepareZipInputStream != null) {
                                    throw th;
                                }
                                try {
                                    zipInputStreamPrepareZipInputStream.close();
                                    throw th;
                                } catch (Throwable th4) {
                                    th.addSuppressed(th4);
                                    throw th;
                                }
                            }
                        }
                    }
                    if (zipInputStreamPrepareZipInputStream != null) {
                        zipInputStreamPrepareZipInputStream.close();
                    }
                    SplitFileInputStream splitFileInputStream2 = this.splitInputStream;
                    if (splitFileInputStream2 != null) {
                        splitFileInputStream2.close();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    extractAllFilesTask = this;
                }
            } catch (Throwable th6) {
                th = th6;
                Throwable th7 = th;
                splitFileInputStream = extractAllFilesTask.splitInputStream;
                if (splitFileInputStream == null) {
                    splitFileInputStream.close();
                    throw th7;
                }
                throw th7;
            }
        } catch (Throwable th8) {
            th = th8;
            extractAllFilesTask = this;
            Throwable th72 = th;
            splitFileInputStream = extractAllFilesTask.splitInputStream;
            if (splitFileInputStream == null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.lingala.zip4j.tasks.AsyncZipTask
    public long calculateTotalWork(ExtractAllFilesTaskParameters extractAllFilesTaskParameters) {
        return HeaderUtil.getTotalUncompressedSizeOfAllFileHeaders(getZipModel().getCentralDirectory().getFileHeaders());
    }

    private ZipInputStream prepareZipInputStream(Zip4jConfig zip4jConfig) throws IOException {
        this.splitInputStream = UnzipUtil.createSplitInputStream(getZipModel());
        FileHeader firstFileHeader = getFirstFileHeader(getZipModel());
        if (firstFileHeader != null) {
            this.splitInputStream.prepareExtractionForFileHeader(firstFileHeader);
        }
        return new ZipInputStream(this.splitInputStream, this.password, zip4jConfig);
    }

    private FileHeader getFirstFileHeader(ZipModel zipModel) {
        if (zipModel.getCentralDirectory() == null || zipModel.getCentralDirectory().getFileHeaders() == null || zipModel.getCentralDirectory().getFileHeaders().size() == 0) {
            return null;
        }
        return zipModel.getCentralDirectory().getFileHeaders().get(0);
    }

    public static class ExtractAllFilesTaskParameters extends AbstractZipTaskParameters {
        private final String outputPath;

        public ExtractAllFilesTaskParameters(String str, Zip4jConfig zip4jConfig) {
            super(zip4jConfig);
            this.outputPath = str;
        }
    }
}
