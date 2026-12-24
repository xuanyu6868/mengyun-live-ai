package com.dcloud.zxing2.aztec;

import com.dcloud.zxing2.BarcodeFormat;
import com.dcloud.zxing2.BinaryBitmap;
import com.dcloud.zxing2.DecodeHintType;
import com.dcloud.zxing2.FormatException;
import com.dcloud.zxing2.NotFoundException;
import com.dcloud.zxing2.Reader;
import com.dcloud.zxing2.Result;
import com.dcloud.zxing2.ResultMetadataType;
import com.dcloud.zxing2.ResultPoint;
import com.dcloud.zxing2.ResultPointCallback;
import com.dcloud.zxing2.aztec.decoder.Decoder;
import com.dcloud.zxing2.aztec.detector.Detector;
import com.dcloud.zxing2.common.DecoderResult;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-88b31a2baf8f8710a0a1c7e0038da6d8f97e7b88c05ed585fde27f42362ed8fc */
/* loaded from: classes.dex */
public final class AztecReader implements Reader {
    @Override // com.dcloud.zxing2.Reader
    public Result decode(BinaryBitmap binaryBitmap) throws FormatException, NotFoundException {
        return decode(binaryBitmap, null);
    }

    @Override // com.dcloud.zxing2.Reader
    public void reset() {
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005d A[LOOP:0: B:32:0x005b->B:33:0x005d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    @Override // com.dcloud.zxing2.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Result decode(BinaryBitmap binaryBitmap, Map<DecodeHintType, ?> map) throws FormatException, NotFoundException {
        ResultPoint[] points;
        ResultPoint[] points2;
        FormatException formatException;
        List<byte[]> byteSegments;
        String eCLevel;
        ResultPointCallback resultPointCallback;
        AztecDetectorResult aztecDetectorResultDetect;
        Detector detector = new Detector(binaryBitmap.getBlackMatrix());
        DecoderResult decoderResultDecode = null;
        try {
            aztecDetectorResultDetect = detector.detect(false);
            points = aztecDetectorResultDetect.getPoints();
        } catch (FormatException e) {
            e = e;
            points = null;
        } catch (NotFoundException e2) {
            e = e2;
            points = null;
        }
        try {
            points2 = points;
            formatException = null;
            decoderResultDecode = new Decoder().decode(aztecDetectorResultDetect);
            e = null;
        } catch (FormatException e3) {
            e = e3;
            points2 = points;
            formatException = e;
            e = null;
            if (decoderResultDecode == null) {
            }
            if (map != null) {
                while (i < r0) {
                }
            }
            Result result = new Result(decoderResultDecode.getText(), decoderResultDecode.getRawBytes(), points2, BarcodeFormat.AZTEC);
            byteSegments = decoderResultDecode.getByteSegments();
            if (byteSegments != null) {
            }
            eCLevel = decoderResultDecode.getECLevel();
            if (eCLevel != null) {
            }
            return result;
        } catch (NotFoundException e4) {
            e = e4;
            points2 = points;
            formatException = null;
            if (decoderResultDecode == null) {
            }
            if (map != null) {
            }
            Result result2 = new Result(decoderResultDecode.getText(), decoderResultDecode.getRawBytes(), points2, BarcodeFormat.AZTEC);
            byteSegments = decoderResultDecode.getByteSegments();
            if (byteSegments != null) {
            }
            eCLevel = decoderResultDecode.getECLevel();
            if (eCLevel != null) {
            }
            return result2;
        }
        if (decoderResultDecode == null) {
            try {
                AztecDetectorResult aztecDetectorResultDetect2 = detector.detect(true);
                points2 = aztecDetectorResultDetect2.getPoints();
                decoderResultDecode = new Decoder().decode(aztecDetectorResultDetect2);
            } catch (FormatException | NotFoundException e5) {
                if (e != null) {
                    throw e;
                }
                if (formatException != null) {
                    throw formatException;
                }
                throw e5;
            }
        }
        if (map != null && (resultPointCallback = (ResultPointCallback) map.get(DecodeHintType.NEED_RESULT_POINT_CALLBACK)) != null) {
            for (ResultPoint resultPoint : points2) {
                resultPointCallback.foundPossibleResultPoint(resultPoint);
            }
        }
        Result result22 = new Result(decoderResultDecode.getText(), decoderResultDecode.getRawBytes(), points2, BarcodeFormat.AZTEC);
        byteSegments = decoderResultDecode.getByteSegments();
        if (byteSegments != null) {
            result22.putMetadata(ResultMetadataType.BYTE_SEGMENTS, byteSegments);
        }
        eCLevel = decoderResultDecode.getECLevel();
        if (eCLevel != null) {
            result22.putMetadata(ResultMetadataType.ERROR_CORRECTION_LEVEL, eCLevel);
        }
        return result22;
    }
}
