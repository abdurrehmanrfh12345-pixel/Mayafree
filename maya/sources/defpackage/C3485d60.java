package defpackage;

import androidx.security.crypto.MasterKey;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* renamed from: d60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3485d60 {
    public static final C5489l60[] c;
    public static final C5489l60[][] d;
    public static final HashSet e;
    public final List a;
    public final ByteOrder b;

    static {
        C5489l60[] c5489l60Arr = {new C5489l60(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 3, 4, "ImageWidth"), new C5489l60(257, 3, 4, "ImageLength"), new C5489l60("Make", 271, 2), new C5489l60("Model", 272, 2), new C5489l60("Orientation", 274, 3), new C5489l60("XResolution", 282, 5), new C5489l60("YResolution", 283, 5), new C5489l60("ResolutionUnit", 296, 3), new C5489l60("Software", 305, 2), new C5489l60("DateTime", 306, 2), new C5489l60("YCbCrPositioning", 531, 3), new C5489l60("SubIFDPointer", 330, 4), new C5489l60("ExifIFDPointer", 34665, 4), new C5489l60("GPSInfoIFDPointer", 34853, 4)};
        C5489l60[] c5489l60Arr2 = {new C5489l60("ExposureTime", 33434, 5), new C5489l60("FNumber", 33437, 5), new C5489l60("ExposureProgram", 34850, 3), new C5489l60("PhotographicSensitivity", 34855, 3), new C5489l60("SensitivityType", 34864, 3), new C5489l60("ExifVersion", 36864, 2), new C5489l60("DateTimeOriginal", 36867, 2), new C5489l60("DateTimeDigitized", 36868, 2), new C5489l60("ComponentsConfiguration", 37121, 7), new C5489l60("ShutterSpeedValue", 37377, 10), new C5489l60("ApertureValue", 37378, 5), new C5489l60("BrightnessValue", 37379, 10), new C5489l60("ExposureBiasValue", 37380, 10), new C5489l60("MaxApertureValue", 37381, 5), new C5489l60("MeteringMode", 37383, 3), new C5489l60("LightSource", 37384, 3), new C5489l60("Flash", 37385, 3), new C5489l60("FocalLength", 37386, 5), new C5489l60("SubSecTime", 37520, 2), new C5489l60("SubSecTimeOriginal", 37521, 2), new C5489l60("SubSecTimeDigitized", 37522, 2), new C5489l60("FlashpixVersion", 40960, 7), new C5489l60("ColorSpace", 40961, 3), new C5489l60(40962, 3, 4, "PixelXDimension"), new C5489l60(40963, 3, 4, "PixelYDimension"), new C5489l60("InteroperabilityIFDPointer", 40965, 4), new C5489l60("FocalPlaneResolutionUnit", 41488, 3), new C5489l60("SensingMethod", 41495, 3), new C5489l60("FileSource", 41728, 7), new C5489l60("SceneType", 41729, 7), new C5489l60("CustomRendered", 41985, 3), new C5489l60("ExposureMode", 41986, 3), new C5489l60("WhiteBalance", 41987, 3), new C5489l60("SceneCaptureType", 41990, 3), new C5489l60("Contrast", 41992, 3), new C5489l60("Saturation", 41993, 3), new C5489l60("Sharpness", 41994, 3)};
        C5489l60[] c5489l60Arr3 = {new C5489l60("GPSVersionID", 0, 1), new C5489l60("GPSLatitudeRef", 1, 2), new C5489l60(2, 5, 10, "GPSLatitude"), new C5489l60("GPSLongitudeRef", 3, 2), new C5489l60(4, 5, 10, "GPSLongitude"), new C5489l60("GPSAltitudeRef", 5, 1), new C5489l60("GPSAltitude", 6, 5), new C5489l60("GPSTimeStamp", 7, 5), new C5489l60("GPSSpeedRef", 12, 2), new C5489l60("GPSTrackRef", 14, 2), new C5489l60("GPSImgDirectionRef", 16, 2), new C5489l60("GPSDestBearingRef", 23, 2), new C5489l60("GPSDestDistanceRef", 25, 2)};
        c = new C5489l60[]{new C5489l60("SubIFDPointer", 330, 4), new C5489l60("ExifIFDPointer", 34665, 4), new C5489l60("GPSInfoIFDPointer", 34853, 4), new C5489l60("InteroperabilityIFDPointer", 40965, 4)};
        d = new C5489l60[][]{c5489l60Arr, c5489l60Arr2, c5489l60Arr3, new C5489l60[]{new C5489l60("InteroperabilityIndex", 1, 2)}};
        e = new HashSet(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    public C3485d60(ByteOrder byteOrder, ArrayList arrayList) {
        AbstractC9082zT2.h("Malformed attributes list. Number of IFDs mismatch.", arrayList.size() == 4);
        this.b = byteOrder;
        this.a = arrayList;
    }

    public final Map a(int i) {
        AbstractC9082zT2.f(i, 0, 4, AbstractC5894mj.i("Invalid IFD index: ", i, ". Index should be between [0, EXIF_TAGS.length] "));
        return (Map) this.a.get(i);
    }
}
