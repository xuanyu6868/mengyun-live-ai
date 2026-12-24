package kotlin.streams.jdk8;

import java.nio.file.DirectoryStream;
import java.nio.file.FileSystemException;
import java.nio.file.NoSuchFileException;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.FileAttributeView;
import java.nio.file.attribute.PosixFileAttributeView;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.BiFunction;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class StreamsKt$$ExternalSyntheticApiModelOutline0 {
    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Class m3382m() {
        return FileAttributeView.class;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ DirectoryStream m3390m(Object obj) {
        return (DirectoryStream) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ FileSystemException m3394m(String str, String str2, String str3) {
        return new FileSystemException(str, str2, str3);
    }

    /* renamed from: m */
    public static /* synthetic */ NoSuchFileException m3396m(String str, String str2, String str3) {
        return new NoSuchFileException(str, str2, str3);
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ BasicFileAttributes m3414m(Object obj) {
        return (BasicFileAttributes) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ DosFileAttributeView m3415m(Object obj) {
        return (DosFileAttributeView) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ FileAttributeView m3417m(Object obj) {
        return (FileAttributeView) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ PosixFileAttributeView m3420m(Object obj) {
        return (PosixFileAttributeView) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ CompletableFuture m3435m() {
        return new CompletableFuture();
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ CompletionException m3438m(Object obj) {
        return (CompletionException) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ BiFunction m3440m(Object obj) {
        return (BiFunction) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ void m3443m() {
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ boolean m3447m(Object obj) {
        return obj instanceof CompletionException;
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return PosixFileAttributeView.class;
    }
}
