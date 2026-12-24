package io.dcloud.feature.barcode2.camera;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import io.dcloud.feature.barcode2.decoding.IBarHandler;
import io.dcloud.feature.barcode2.view.DetectorViewConfig;
import io.dcloud.feature.p034gg.dcloud.ADSim;
import java.io.IOException;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public final class CameraManager {
    private static final int MAX_FRAME_HEIGHT = 640;
    private static final int MAX_FRAME_WIDTH = 640;
    private static final int MIN_FRAME_HEIGHT = 240;
    private static final int MIN_FRAME_WIDTH = 240;
    static final int SDK_INT;
    private static final String TAG = "CameraManager";
    private static CameraManager cameraManager;
    private static boolean mIsVerticalScreen;
    private static Camera.Parameters parameters;
    public static int sScreenAllHeight;
    public static int sScreenWidth;
    private final AutoFocusCallback autoFocusCallback;
    private Camera camera;
    private final CameraConfigurationManager configManager;
    private final Context context;
    private Rect framingRect;
    private boolean horizontalOrientation = false;
    private boolean initialized;
    private final PreviewCallback previewCallback;
    private boolean previewing;
    private boolean useOneShotPreviewCallback;

    static {
        int i;
        try {
            i = Integer.parseInt(Build.VERSION.SDK);
        } catch (NumberFormatException unused) {
            i = ADSim.INTISPLSH;
        }
        SDK_INT = i;
        mIsVerticalScreen = true;
        parameters = null;
    }

    private CameraManager(Context context) {
        this.context = context;
        CameraConfigurationManager cameraConfigurationManager = new CameraConfigurationManager(context);
        this.configManager = cameraConfigurationManager;
        this.useOneShotPreviewCallback = Integer.parseInt(Build.VERSION.SDK) > 3;
        this.previewCallback = new PreviewCallback(cameraConfigurationManager, this.useOneShotPreviewCallback);
        this.useOneShotPreviewCallback = false;
        this.autoFocusCallback = new AutoFocusCallback();
    }

    public static CameraManager get() {
        return cameraManager;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Point getCR(int i, int i2) {
        Camera cameraOpen;
        Point cameraResolution;
        Camera camera = null;
        try {
            cameraOpen = Camera.open();
            try {
                if (parameters == null) {
                    parameters = cameraOpen.getParameters();
                }
                Point cameraResolution2 = CameraConfigurationManager.getCameraResolution(parameters, new Point(i, i2));
                try {
                    cameraOpen.release();
                    return cameraResolution2;
                } catch (Exception e) {
                    cameraResolution = cameraResolution2;
                    e = e;
                    Point point = new Point(i, i2);
                    Camera.Parameters parameters2 = parameters;
                    if (parameters2 == null) {
                        if (cameraOpen != null) {
                            try {
                                Camera.Parameters parameters3 = cameraOpen.getParameters();
                                parameters = parameters3;
                                cameraResolution = CameraConfigurationManager.getCameraResolution(parameters3, point);
                                cameraOpen.release();
                            } catch (Exception unused) {
                                camera = cameraOpen;
                                if (camera != null) {
                                }
                                e.printStackTrace();
                                return cameraResolution;
                            }
                        }
                        if (camera != null) {
                            camera.release();
                        }
                        e.printStackTrace();
                        return cameraResolution;
                    }
                    cameraResolution = CameraConfigurationManager.getCameraResolution(parameters2, point);
                    camera = cameraOpen;
                    if (camera != null) {
                    }
                    e.printStackTrace();
                    return cameraResolution;
                }
            } catch (Exception e2) {
                e = e2;
                cameraResolution = null;
            }
        } catch (Exception e3) {
            e = e3;
            cameraOpen = null;
            cameraResolution = null;
        }
    }

    public static void init(Context context) {
        if (cameraManager == null) {
            cameraManager = new CameraManager(context);
        }
    }

    public PlanarYUVLuminanceSource buildLuminanceSource(byte[] bArr, int i, int i2) {
        Rect framingRectInPreview = getFramingRectInPreview();
        int previewFormat = this.configManager.getPreviewFormat();
        String previewFormatString = this.configManager.getPreviewFormatString();
        if (previewFormat == 16 || previewFormat == 17) {
            return new PlanarYUVLuminanceSource(bArr, i, i2, framingRectInPreview.left, framingRectInPreview.top, framingRectInPreview.width(), framingRectInPreview.height());
        }
        if ("yuv420p".equals(previewFormatString)) {
            return new PlanarYUVLuminanceSource(bArr, i, i2, framingRectInPreview.left, framingRectInPreview.top, framingRectInPreview.width(), framingRectInPreview.height());
        }
        throw new IllegalArgumentException("Unsupported picture format: " + previewFormat + '/' + previewFormatString);
    }

    public void clearLastBitmapData() {
        PreviewCallback previewCallback = this.previewCallback;
        if (previewCallback != null) {
            previewCallback.setLastBitmapData(null);
        }
    }

    public void closeDriver() {
        if (this.camera != null) {
            FlashlightManager.disableFlashlight();
            this.camera.setPreviewCallback(null);
            this.camera.release();
            this.camera = null;
        }
    }

    public AutoFocusCallback getAutoFocusCallback() {
        return this.autoFocusCallback;
    }

    public Camera getCameraHandler() {
        return this.camera;
    }

    public Rect getFramingRectInPreview() {
        return mIsVerticalScreen ? getPortraitFramingRectInPreview() : getLandscapeFramingRectInPreview();
    }

    public Rect getLandscapeFramingRectInPreview() {
        Point cameraResolution = this.configManager.getCameraResolution();
        Rect detectorRect = DetectorViewConfig.getInstance().getDetectorRect();
        Rect rect = DetectorViewConfig.getInstance().surfaceViewRect;
        int iWidth = rect.width() / cameraResolution.y;
        int iWidth2 = ((detectorRect.left - DetectorViewConfig.detectorRectOffestLeft) * cameraResolution.x) / rect.width();
        int iHeight = ((detectorRect.height() * cameraResolution.y) / rect.height()) + iWidth2;
        int iHeight2 = ((rect.bottom - detectorRect.bottom) * cameraResolution.y) / rect.height();
        return new Rect(iWidth2, iHeight2, iHeight, ((detectorRect.width() * cameraResolution.y) / rect.height()) + iHeight2);
    }

    public byte[] getLastBitmapData() {
        PreviewCallback previewCallback = this.previewCallback;
        if (previewCallback == null) {
            return null;
        }
        return previewCallback.getLastBitmapData();
    }

    public Rect getPortraitFramingRectInPreview() {
        Point cameraResolution = this.configManager.getCameraResolution();
        Rect detectorRect = DetectorViewConfig.getInstance().getDetectorRect();
        Rect rect = DetectorViewConfig.getInstance().surfaceViewRect;
        int iWidth = rect.width() / cameraResolution.y;
        int iHeight = ((detectorRect.top - DetectorViewConfig.detectorRectOffestTop) * cameraResolution.x) / rect.height();
        int iHeight2 = ((detectorRect.height() * cameraResolution.x) / rect.height()) + iHeight;
        int iWidth2 = ((rect.right - detectorRect.right) * cameraResolution.y) / rect.width();
        return new Rect(iHeight, iWidth2, iHeight2, ((detectorRect.width() * cameraResolution.x) / rect.height()) + iWidth2);
    }

    public void openDriver(SurfaceTexture surfaceTexture) throws IOException, RuntimeException {
        if (this.camera == null) {
            try {
                Camera cameraOpen = Camera.open();
                this.camera = cameraOpen;
                if (cameraOpen == null) {
                    throw new IOException();
                }
                cameraOpen.setPreviewTexture(surfaceTexture);
                if (mIsVerticalScreen) {
                    this.camera.setDisplayOrientation(90);
                } else {
                    this.camera.setDisplayOrientation(this.horizontalOrientation ? 180 : 0);
                }
                this.configManager.initFromCameraParameters(this.camera);
                this.configManager.setDesiredCameraParameters(this.camera);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void removeAutoFocus() {
        Camera camera = this.camera;
        if (camera != null) {
            try {
                camera.cancelAutoFocus();
            } catch (Exception unused) {
            }
        }
    }

    public void requestAutoFocus(Handler handler, int i) {
        if (this.camera == null || !this.previewing) {
            return;
        }
        this.autoFocusCallback.setHandler(handler, i);
        try {
            this.camera.autoFocus(this.autoFocusCallback);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void requestPreviewFrame(IBarHandler iBarHandler, Handler handler, int i) {
        if (this.camera == null || !this.previewing) {
            return;
        }
        this.previewCallback.setHandler(iBarHandler, handler, i, mIsVerticalScreen);
        if (this.useOneShotPreviewCallback) {
            this.camera.setOneShotPreviewCallback(this.previewCallback);
        } else {
            this.camera.setPreviewCallback(this.previewCallback);
        }
    }

    public void setFlashlight(boolean z) {
        if (z) {
            FlashlightManager.enableFlashlight();
        } else {
            FlashlightManager.disableFlashlight();
        }
    }

    public void setHorizontalOrientation(boolean z) {
        this.horizontalOrientation = z;
    }

    public void startPreview() {
        try {
            Camera camera = this.camera;
            if (camera == null || this.previewing) {
                return;
            }
            camera.startPreview();
            this.previewing = true;
        } catch (Exception unused) {
        }
    }

    public void stopPreview() {
        try {
            Camera camera = this.camera;
            if (camera == null || !this.previewing) {
                return;
            }
            if (!this.useOneShotPreviewCallback) {
                camera.setPreviewCallback(null);
            }
            this.camera.stopPreview();
            this.previewCallback.setHandler(null, null, 0, mIsVerticalScreen);
            this.autoFocusCallback.setHandler(null, 0);
            this.previewing = false;
        } catch (Exception unused) {
        }
    }

    public static void init(Context context, boolean z) {
        mIsVerticalScreen = z;
        init(context);
    }
}
