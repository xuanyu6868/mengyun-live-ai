package io.dcloud.p038p;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.content.Context;
import android.media.ExifInterface;
import android.os.LocaleList;
import java.io.InputStream;
import java.lang.reflect.Parameter;
import java.nio.file.FileSystemException;
import java.nio.file.FileSystemLoopException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Path;
import java.nio.file.SecureDirectoryStream;
import java.nio.file.attribute.BasicFileAttributeView;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Locale;

/* compiled from: D8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h4$$ExternalSyntheticApiModelOutline0 {
    /* renamed from: m */
    public static /* synthetic */ Notification.Builder m2088m(Context context, String str) {
        return new Notification.Builder(context, str);
    }

    /* renamed from: m */
    public static /* synthetic */ NotificationChannel m2089m(String str, CharSequence charSequence, int i) {
        return new NotificationChannel(str, charSequence, i);
    }

    /* renamed from: m */
    public static /* synthetic */ NotificationChannelGroup m2090m(String str, CharSequence charSequence) {
        return new NotificationChannelGroup(str, charSequence);
    }

    /* renamed from: m */
    public static /* synthetic */ ExifInterface m2094m(InputStream inputStream) {
        return new ExifInterface(inputStream);
    }

    /* renamed from: m */
    public static /* synthetic */ LocaleList m2098m(Locale[] localeArr) {
        return new LocaleList(localeArr);
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Class m2105m() {
        return BasicFileAttributes.class;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Parameter m2114m(Object obj) {
        return (Parameter) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ FileSystemException m2116m(Object obj) {
        return (FileSystemException) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ FileSystemException m2117m(String str) {
        return new FileSystemException(str);
    }

    /* renamed from: m */
    public static /* synthetic */ FileSystemLoopException m2118m(String str) {
        return new FileSystemLoopException(str);
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ FileVisitResult m2121m(Object obj) {
        return (FileVisitResult) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ FileVisitor m2122m(Object obj) {
        return (FileVisitor) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ Path m2124m(Object obj) {
        return (Path) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ SecureDirectoryStream m2135m(Object obj) {
        return (SecureDirectoryStream) obj;
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ BasicFileAttributeView m2138m(Object obj) {
        return (BasicFileAttributeView) obj;
    }

    /* renamed from: m */
    public static /* synthetic */ void m2145m() {
    }

    /* renamed from: m */
    public static /* bridge */ /* synthetic */ boolean m2162m(Object obj) {
        return obj instanceof SecureDirectoryStream;
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return BasicFileAttributeView.class;
    }

    /* renamed from: m$1, reason: collision with other method in class */
    public static /* synthetic */ void m3730m$1() {
    }

    public static /* synthetic */ void m$2() {
    }

    public static /* synthetic */ void m$3() {
    }

    public static /* synthetic */ void m$4() {
    }

    public static /* synthetic */ void m$5() {
    }

    public static /* synthetic */ void m$6() {
    }
}
