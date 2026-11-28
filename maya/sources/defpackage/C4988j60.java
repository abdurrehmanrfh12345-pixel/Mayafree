package defpackage;

import android.content.res.AssetManager;
import android.media.MediaMetadataRetriever;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import androidx.security.crypto.MasterKey;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/* renamed from: j60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4988j60 {
    public static final C4488h60 T;
    public static final C4488h60[][] U;
    public static final C4488h60[] V;
    public static final C4488h60 W;
    public static final C4488h60 X;
    public static final HashMap[] Y;
    public static final HashMap[] Z;
    public static final HashSet a0;
    public static final HashMap b0;
    public static final Charset c0;
    public static final byte[] d0;
    public static final byte[] e0;
    public static final Pattern f0;
    public static final Pattern g0;
    public static final Pattern h0;
    public final String a;
    public final FileDescriptor b;
    public final AssetManager.AssetInputStream c;
    public int d;
    public final HashMap[] e;
    public final HashSet f;
    public ByteOrder g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public byte[] l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public boolean r;
    public static final boolean s = Log.isLoggable("ExifInterface", 3);
    public static final List t = Arrays.asList(1, 6, 3, 8);
    public static final List u = Arrays.asList(2, 7, 4, 5);
    public static final int[] v = {8, 8, 8};
    public static final int[] w = {8};
    public static final byte[] x = {-1, -40, -1};
    public static final byte[] y = {102, 116, 121, 112};
    public static final byte[] z = {109, 105, 102, 49};
    public static final byte[] A = {104, 101, 105, 99};
    public static final byte[] B = {79, 76, 89, 77, 80, 0};
    public static final byte[] C = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    public static final byte[] D = {-119, 80, 78, 71, 13, 10, 26, 10};
    public static final byte[] E = {101, 88, 73, 102};
    public static final byte[] F = {73, 72, 68, 82};
    public static final byte[] G = {73, 69, 78, 68};
    public static final byte[] H = {82, 73, 70, 70};
    public static final byte[] I = {87, 69, 66, 80};
    public static final byte[] J = {69, 88, 73, 70};
    public static final byte[] K = {-99, 1, 42};
    public static final byte[] L = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] M = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] N = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] O = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] P = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] Q = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] R = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] S = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        C4488h60[] c4488h60Arr = {new C4488h60("NewSubfileType", 254, 4), new C4488h60("SubfileType", 255, 4), new C4488h60(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 3, 4, "ImageWidth"), new C4488h60(257, 3, 4, "ImageLength"), new C4488h60("BitsPerSample", 258, 3), new C4488h60("Compression", 259, 3), new C4488h60("PhotometricInterpretation", 262, 3), new C4488h60("ImageDescription", 270, 2), new C4488h60("Make", 271, 2), new C4488h60("Model", 272, 2), new C4488h60(273, 3, 4, "StripOffsets"), new C4488h60("Orientation", 274, 3), new C4488h60("SamplesPerPixel", 277, 3), new C4488h60(278, 3, 4, "RowsPerStrip"), new C4488h60(279, 3, 4, "StripByteCounts"), new C4488h60("XResolution", 282, 5), new C4488h60("YResolution", 283, 5), new C4488h60("PlanarConfiguration", 284, 3), new C4488h60("ResolutionUnit", 296, 3), new C4488h60("TransferFunction", 301, 3), new C4488h60("Software", 305, 2), new C4488h60("DateTime", 306, 2), new C4488h60("Artist", 315, 2), new C4488h60("WhitePoint", 318, 5), new C4488h60("PrimaryChromaticities", 319, 5), new C4488h60("SubIFDPointer", 330, 4), new C4488h60("JPEGInterchangeFormat", 513, 4), new C4488h60("JPEGInterchangeFormatLength", 514, 4), new C4488h60("YCbCrCoefficients", 529, 5), new C4488h60("YCbCrSubSampling", 530, 3), new C4488h60("YCbCrPositioning", 531, 3), new C4488h60("ReferenceBlackWhite", 532, 5), new C4488h60("Copyright", 33432, 2), new C4488h60("ExifIFDPointer", 34665, 4), new C4488h60("GPSInfoIFDPointer", 34853, 4), new C4488h60("SensorTopBorder", 4, 4), new C4488h60("SensorLeftBorder", 5, 4), new C4488h60("SensorBottomBorder", 6, 4), new C4488h60("SensorRightBorder", 7, 4), new C4488h60("ISO", 23, 3), new C4488h60("JpgFromRaw", 46, 7), new C4488h60("Xmp", 700, 1)};
        C4488h60[] c4488h60Arr2 = {new C4488h60("ExposureTime", 33434, 5), new C4488h60("FNumber", 33437, 5), new C4488h60("ExposureProgram", 34850, 3), new C4488h60("SpectralSensitivity", 34852, 2), new C4488h60("PhotographicSensitivity", 34855, 3), new C4488h60("OECF", 34856, 7), new C4488h60("SensitivityType", 34864, 3), new C4488h60("StandardOutputSensitivity", 34865, 4), new C4488h60("RecommendedExposureIndex", 34866, 4), new C4488h60("ISOSpeed", 34867, 4), new C4488h60("ISOSpeedLatitudeyyy", 34868, 4), new C4488h60("ISOSpeedLatitudezzz", 34869, 4), new C4488h60("ExifVersion", 36864, 2), new C4488h60("DateTimeOriginal", 36867, 2), new C4488h60("DateTimeDigitized", 36868, 2), new C4488h60("OffsetTime", 36880, 2), new C4488h60("OffsetTimeOriginal", 36881, 2), new C4488h60("OffsetTimeDigitized", 36882, 2), new C4488h60("ComponentsConfiguration", 37121, 7), new C4488h60("CompressedBitsPerPixel", 37122, 5), new C4488h60("ShutterSpeedValue", 37377, 10), new C4488h60("ApertureValue", 37378, 5), new C4488h60("BrightnessValue", 37379, 10), new C4488h60("ExposureBiasValue", 37380, 10), new C4488h60("MaxApertureValue", 37381, 5), new C4488h60("SubjectDistance", 37382, 5), new C4488h60("MeteringMode", 37383, 3), new C4488h60("LightSource", 37384, 3), new C4488h60("Flash", 37385, 3), new C4488h60("FocalLength", 37386, 5), new C4488h60("SubjectArea", 37396, 3), new C4488h60("MakerNote", 37500, 7), new C4488h60("UserComment", 37510, 7), new C4488h60("SubSecTime", 37520, 2), new C4488h60("SubSecTimeOriginal", 37521, 2), new C4488h60("SubSecTimeDigitized", 37522, 2), new C4488h60("FlashpixVersion", 40960, 7), new C4488h60("ColorSpace", 40961, 3), new C4488h60(40962, 3, 4, "PixelXDimension"), new C4488h60(40963, 3, 4, "PixelYDimension"), new C4488h60("RelatedSoundFile", 40964, 2), new C4488h60("InteroperabilityIFDPointer", 40965, 4), new C4488h60("FlashEnergy", 41483, 5), new C4488h60("SpatialFrequencyResponse", 41484, 7), new C4488h60("FocalPlaneXResolution", 41486, 5), new C4488h60("FocalPlaneYResolution", 41487, 5), new C4488h60("FocalPlaneResolutionUnit", 41488, 3), new C4488h60("SubjectLocation", 41492, 3), new C4488h60("ExposureIndex", 41493, 5), new C4488h60("SensingMethod", 41495, 3), new C4488h60("FileSource", 41728, 7), new C4488h60("SceneType", 41729, 7), new C4488h60("CFAPattern", 41730, 7), new C4488h60("CustomRendered", 41985, 3), new C4488h60("ExposureMode", 41986, 3), new C4488h60("WhiteBalance", 41987, 3), new C4488h60("DigitalZoomRatio", 41988, 5), new C4488h60("FocalLengthIn35mmFilm", 41989, 3), new C4488h60("SceneCaptureType", 41990, 3), new C4488h60("GainControl", 41991, 3), new C4488h60("Contrast", 41992, 3), new C4488h60("Saturation", 41993, 3), new C4488h60("Sharpness", 41994, 3), new C4488h60("DeviceSettingDescription", 41995, 7), new C4488h60("SubjectDistanceRange", 41996, 3), new C4488h60("ImageUniqueID", 42016, 2), new C4488h60("CameraOwnerName", 42032, 2), new C4488h60("BodySerialNumber", 42033, 2), new C4488h60("LensSpecification", 42034, 5), new C4488h60("LensMake", 42035, 2), new C4488h60("LensModel", 42036, 2), new C4488h60("Gamma", 42240, 5), new C4488h60("DNGVersion", 50706, 1), new C4488h60(50720, 3, 4, "DefaultCropSize")};
        C4488h60[] c4488h60Arr3 = {new C4488h60("GPSVersionID", 0, 1), new C4488h60("GPSLatitudeRef", 1, 2), new C4488h60(2, 5, 10, "GPSLatitude"), new C4488h60("GPSLongitudeRef", 3, 2), new C4488h60(4, 5, 10, "GPSLongitude"), new C4488h60("GPSAltitudeRef", 5, 1), new C4488h60("GPSAltitude", 6, 5), new C4488h60("GPSTimeStamp", 7, 5), new C4488h60("GPSSatellites", 8, 2), new C4488h60("GPSStatus", 9, 2), new C4488h60("GPSMeasureMode", 10, 2), new C4488h60("GPSDOP", 11, 5), new C4488h60("GPSSpeedRef", 12, 2), new C4488h60("GPSSpeed", 13, 5), new C4488h60("GPSTrackRef", 14, 2), new C4488h60("GPSTrack", 15, 5), new C4488h60("GPSImgDirectionRef", 16, 2), new C4488h60("GPSImgDirection", 17, 5), new C4488h60("GPSMapDatum", 18, 2), new C4488h60("GPSDestLatitudeRef", 19, 2), new C4488h60("GPSDestLatitude", 20, 5), new C4488h60("GPSDestLongitudeRef", 21, 2), new C4488h60("GPSDestLongitude", 22, 5), new C4488h60("GPSDestBearingRef", 23, 2), new C4488h60("GPSDestBearing", 24, 5), new C4488h60("GPSDestDistanceRef", 25, 2), new C4488h60("GPSDestDistance", 26, 5), new C4488h60("GPSProcessingMethod", 27, 7), new C4488h60("GPSAreaInformation", 28, 7), new C4488h60("GPSDateStamp", 29, 2), new C4488h60("GPSDifferential", 30, 3), new C4488h60("GPSHPositioningError", 31, 5)};
        C4488h60[] c4488h60Arr4 = {new C4488h60("InteroperabilityIndex", 1, 2)};
        C4488h60[] c4488h60Arr5 = {new C4488h60("NewSubfileType", 254, 4), new C4488h60("SubfileType", 255, 4), new C4488h60(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 3, 4, "ThumbnailImageWidth"), new C4488h60(257, 3, 4, "ThumbnailImageLength"), new C4488h60("BitsPerSample", 258, 3), new C4488h60("Compression", 259, 3), new C4488h60("PhotometricInterpretation", 262, 3), new C4488h60("ImageDescription", 270, 2), new C4488h60("Make", 271, 2), new C4488h60("Model", 272, 2), new C4488h60(273, 3, 4, "StripOffsets"), new C4488h60("ThumbnailOrientation", 274, 3), new C4488h60("SamplesPerPixel", 277, 3), new C4488h60(278, 3, 4, "RowsPerStrip"), new C4488h60(279, 3, 4, "StripByteCounts"), new C4488h60("XResolution", 282, 5), new C4488h60("YResolution", 283, 5), new C4488h60("PlanarConfiguration", 284, 3), new C4488h60("ResolutionUnit", 296, 3), new C4488h60("TransferFunction", 301, 3), new C4488h60("Software", 305, 2), new C4488h60("DateTime", 306, 2), new C4488h60("Artist", 315, 2), new C4488h60("WhitePoint", 318, 5), new C4488h60("PrimaryChromaticities", 319, 5), new C4488h60("SubIFDPointer", 330, 4), new C4488h60("JPEGInterchangeFormat", 513, 4), new C4488h60("JPEGInterchangeFormatLength", 514, 4), new C4488h60("YCbCrCoefficients", 529, 5), new C4488h60("YCbCrSubSampling", 530, 3), new C4488h60("YCbCrPositioning", 531, 3), new C4488h60("ReferenceBlackWhite", 532, 5), new C4488h60("Copyright", 33432, 2), new C4488h60("ExifIFDPointer", 34665, 4), new C4488h60("GPSInfoIFDPointer", 34853, 4), new C4488h60("DNGVersion", 50706, 1), new C4488h60(50720, 3, 4, "DefaultCropSize")};
        T = new C4488h60("StripOffsets", 273, 3);
        U = new C4488h60[][]{c4488h60Arr, c4488h60Arr2, c4488h60Arr3, c4488h60Arr4, c4488h60Arr5, c4488h60Arr, new C4488h60[]{new C4488h60("ThumbnailImage", MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE, 7), new C4488h60("CameraSettingsIFDPointer", 8224, 4), new C4488h60("ImageProcessingIFDPointer", 8256, 4)}, new C4488h60[]{new C4488h60("PreviewImageStart", 257, 4), new C4488h60("PreviewImageLength", 258, 4)}, new C4488h60[]{new C4488h60("AspectFrame", 4371, 3)}, new C4488h60[]{new C4488h60("ColorSpace", 55, 3)}};
        V = new C4488h60[]{new C4488h60("SubIFDPointer", 330, 4), new C4488h60("ExifIFDPointer", 34665, 4), new C4488h60("GPSInfoIFDPointer", 34853, 4), new C4488h60("InteroperabilityIFDPointer", 40965, 4), new C4488h60("CameraSettingsIFDPointer", 8224, 1), new C4488h60("ImageProcessingIFDPointer", 8256, 1)};
        W = new C4488h60("JPEGInterchangeFormat", 513, 4);
        X = new C4488h60("JPEGInterchangeFormatLength", 514, 4);
        Y = new HashMap[10];
        Z = new HashMap[10];
        a0 = new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        b0 = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        c0 = forName;
        d0 = "Exif\u0000\u0000".getBytes(forName);
        e0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale).setTimeZone(TimeZone.getTimeZone("UTC"));
        int i = 0;
        while (true) {
            C4488h60[][] c4488h60Arr6 = U;
            if (i >= c4488h60Arr6.length) {
                HashMap hashMap = b0;
                C4488h60[] c4488h60Arr7 = V;
                hashMap.put(Integer.valueOf(c4488h60Arr7[0].a), 5);
                hashMap.put(Integer.valueOf(c4488h60Arr7[1].a), 1);
                hashMap.put(Integer.valueOf(c4488h60Arr7[2].a), 2);
                hashMap.put(Integer.valueOf(c4488h60Arr7[3].a), 3);
                hashMap.put(Integer.valueOf(c4488h60Arr7[4].a), 7);
                hashMap.put(Integer.valueOf(c4488h60Arr7[5].a), 8);
                Pattern.compile(".*[1-9].*");
                f0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                g0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                h0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            Y[i] = new HashMap();
            Z[i] = new HashMap();
            for (C4488h60 c4488h60 : c4488h60Arr6[i]) {
                Y[i].put(Integer.valueOf(c4488h60.a), c4488h60);
                Z[i].put(c4488h60.b, c4488h60);
            }
            i++;
        }
    }

    public C4988j60(String str) {
        FileInputStream fileInputStream;
        boolean z2;
        C4488h60[][] c4488h60Arr = U;
        this.e = new HashMap[c4488h60Arr.length];
        this.f = new HashSet(c4488h60Arr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            FileInputStream fileInputStream2 = null;
            this.c = null;
            this.a = str;
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                    Os.lseek(fileInputStream.getFD(), 0L, OsConstants.SEEK_CUR);
                    z2 = true;
                } catch (Exception unused) {
                    z2 = false;
                }
                if (z2) {
                    this.b = fileInputStream.getFD();
                } else {
                    this.b = null;
                }
                y(fileInputStream);
                c(fileInputStream);
                return;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                c(fileInputStream2);
                throw th;
            }
        }
        throw new NullPointerException("filename cannot be null");
    }

    public static ByteOrder B(C3986f60 c3986f60) {
        short readShort = c3986f60.readShort();
        if (readShort == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b)));
        }
        return sb.toString();
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static double d(String str, String str2) {
        try {
            String[] split = str.split(",", -1);
            String[] split2 = split[0].split("/", -1);
            double parseDouble = Double.parseDouble(split2[0].trim()) / Double.parseDouble(split2[1].trim());
            String[] split3 = split[1].split("/", -1);
            double parseDouble2 = Double.parseDouble(split3[0].trim()) / Double.parseDouble(split3[1].trim());
            String[] split4 = split[2].split("/", -1);
            double parseDouble3 = ((Double.parseDouble(split4[0].trim()) / Double.parseDouble(split4[1].trim())) / 3600.0d) + (parseDouble2 / 60.0d) + parseDouble;
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return parseDouble3;
            }
            return -parseDouble3;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] e(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            jArr[i] = iArr[i];
        }
        return jArr;
    }

    public static void f(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return;
            } else {
                outputStream.write(bArr, 0, read);
            }
        }
    }

    public static void g(InputStream inputStream, OutputStream outputStream, int i) {
        byte[] bArr = new byte[8192];
        while (i > 0) {
            int min = Math.min(i, 8192);
            int read = inputStream.read(bArr, 0, min);
            if (read != min) {
                throw new IOException("Failed to copy the given amount of bytes from the inputstream to the output stream.");
            }
            i -= read;
            outputStream.write(bArr, 0, read);
        }
    }

    public static void h(C3986f60 c3986f60, C2157Ut c2157Ut, byte[] bArr, byte[] bArr2) {
        while (true) {
            byte[] bArr3 = new byte[4];
            if (c3986f60.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = c0;
                sb.append(new String(bArr, charset));
                sb.append(bArr2 == null ? "" : " or ".concat(new String(bArr2, charset)));
                throw new IOException(sb.toString());
            }
            int readInt = c3986f60.readInt();
            c2157Ut.write(bArr3);
            c2157Ut.d(readInt);
            if (readInt % 2 == 1) {
                readInt++;
            }
            g(c3986f60, c2157Ut, readInt);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    public static Pair v(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair v2 = v(split[0]);
            if (((Integer) v2.first).intValue() == 2) {
                return v2;
            }
            for (int i = 1; i < split.length; i++) {
                Pair v3 = v(split[i]);
                int intValue = (((Integer) v3.first).equals(v2.first) || ((Integer) v3.second).equals(v2.first)) ? ((Integer) v2.first).intValue() : -1;
                int intValue2 = (((Integer) v2.second).intValue() == -1 || !(((Integer) v3.first).equals(v2.second) || ((Integer) v3.second).equals(v2.second))) ? -1 : ((Integer) v2.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (intValue == -1) {
                    v2 = new Pair(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    v2 = new Pair(Integer.valueOf(intValue), -1);
                }
            }
            return v2;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long parseLong = Long.parseLong(str);
                    return (parseLong < 0 || parseLong > 65535) ? parseLong < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair(12, -1);
            }
        }
        String[] split2 = str.split("/", -1);
        if (split2.length == 2) {
            try {
                long parseDouble = (long) Double.parseDouble(split2[0]);
                long parseDouble2 = (long) Double.parseDouble(split2[1]);
                if (parseDouble >= 0 && parseDouble2 >= 0) {
                    if (parseDouble <= 2147483647L && parseDouble2 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    public final void A() {
        int i = 0;
        while (true) {
            HashMap[] hashMapArr = this.e;
            if (i >= hashMapArr.length) {
                return;
            }
            hashMapArr[i].size();
            for (Map.Entry entry : hashMapArr[i].entrySet()) {
                C4237g60 c4237g60 = (C4237g60) entry.getValue();
                c4237g60.toString();
                c4237g60.i(this.g);
            }
            i++;
        }
    }

    public final void C(int i, byte[] bArr) {
        C3986f60 c3986f60 = new C3986f60(bArr);
        z(c3986f60, bArr.length);
        D(c3986f60, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(C3986f60 c3986f60, int i) {
        boolean z2;
        HashMap[] hashMapArr;
        short s2;
        HashSet hashSet;
        short s3;
        int i2;
        long j;
        boolean z3;
        boolean z4;
        String str;
        int i3;
        int i4;
        HashSet hashSet2;
        int readUnsignedShort;
        long j2;
        long j3;
        int i5;
        int i6 = i;
        Integer valueOf = Integer.valueOf(c3986f60.Q);
        HashSet hashSet3 = this.f;
        hashSet3.add(valueOf);
        int i7 = c3986f60.Q + 2;
        int i8 = c3986f60.P;
        if (i7 > i8) {
            return;
        }
        short readShort = c3986f60.readShort();
        if ((readShort * 12) + c3986f60.Q > i8 || readShort <= 0) {
            return;
        }
        short s4 = 0;
        while (true) {
            z2 = s;
            hashMapArr = this.e;
            if (s4 >= readShort) {
                break;
            }
            int readUnsignedShort2 = c3986f60.readUnsignedShort();
            int readUnsignedShort3 = c3986f60.readUnsignedShort();
            int readInt = c3986f60.readInt();
            long j4 = c3986f60.Q + 4;
            C4488h60 c4488h60 = (C4488h60) Y[i6].get(Integer.valueOf(readUnsignedShort2));
            if (z2) {
                s2 = readShort;
                s3 = s4;
                hashSet = hashSet3;
                i2 = readUnsignedShort2;
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i), Integer.valueOf(readUnsignedShort2), c4488h60 != null ? c4488h60.b : null, Integer.valueOf(readUnsignedShort3), Integer.valueOf(readInt));
            } else {
                s2 = readShort;
                hashSet = hashSet3;
                s3 = s4;
                i2 = readUnsignedShort2;
            }
            if (c4488h60 != null && readUnsignedShort3 > 0) {
                if (readUnsignedShort3 < R.length) {
                    int i9 = c4488h60.c;
                    if (i9 == 7 || readUnsignedShort3 == 7 || i9 == readUnsignedShort3 || (i5 = c4488h60.d) == readUnsignedShort3 || (((i9 == 4 || i5 == 4) && readUnsignedShort3 == 3) || (((i9 == 9 || i5 == 9) && readUnsignedShort3 == 8) || ((i9 == 12 || i5 == 12) && readUnsignedShort3 == 11)))) {
                        if (readUnsignedShort3 == 7) {
                            readUnsignedShort3 = i9;
                        }
                        j = readInt * r13[readUnsignedShort3];
                        if (j >= 0 && j <= 2147483647L) {
                            z3 = true;
                            if (z3) {
                                if (j > 4) {
                                    int readInt2 = c3986f60.readInt();
                                    z4 = z2;
                                    if (this.d == 7) {
                                        if ("MakerNote".equals(c4488h60.b)) {
                                            this.o = readInt2;
                                        } else if (i6 == 6 && "ThumbnailImage".equals(c4488h60.b)) {
                                            this.p = readInt2;
                                            this.q = readInt;
                                            C4237g60 e = C4237g60.e(6, this.g);
                                            i3 = readUnsignedShort3;
                                            i4 = readInt;
                                            C4237g60 b = C4237g60.b(this.p, this.g);
                                            C4237g60 b2 = C4237g60.b(this.q, this.g);
                                            hashMapArr[4].put("Compression", e);
                                            hashMapArr[4].put("JPEGInterchangeFormat", b);
                                            hashMapArr[4].put("JPEGInterchangeFormatLength", b2);
                                            j3 = readInt2;
                                            str = "Compression";
                                            if (j3 + j > i8) {
                                                c3986f60.c(j3);
                                            } else {
                                                c3986f60.c(j4);
                                            }
                                        }
                                    }
                                    i3 = readUnsignedShort3;
                                    i4 = readInt;
                                    j3 = readInt2;
                                    str = "Compression";
                                    if (j3 + j > i8) {
                                    }
                                } else {
                                    z4 = z2;
                                    str = "Compression";
                                    i3 = readUnsignedShort3;
                                    i4 = readInt;
                                }
                                Integer num = (Integer) b0.get(Integer.valueOf(i2));
                                if (num != null) {
                                    int i10 = i3;
                                    if (i10 != 3) {
                                        if (i10 == 4) {
                                            j2 = c3986f60.readInt() & 4294967295L;
                                        } else if (i10 == 8) {
                                            readUnsignedShort = c3986f60.readShort();
                                        } else if (i10 == 9 || i10 == 13) {
                                            readUnsignedShort = c3986f60.readInt();
                                        } else {
                                            j2 = -1;
                                        }
                                        if (z4) {
                                            String.format("Offset: %d, tagName: %s", Long.valueOf(j2), c4488h60.b);
                                        }
                                        if (j2 > 0 || j2 >= i8) {
                                            hashSet2 = hashSet;
                                        } else {
                                            hashSet2 = hashSet;
                                            if (!hashSet2.contains(Integer.valueOf((int) j2))) {
                                                c3986f60.c(j2);
                                                D(c3986f60, num.intValue());
                                            }
                                        }
                                        c3986f60.c(j4);
                                    } else {
                                        readUnsignedShort = c3986f60.readUnsignedShort();
                                    }
                                    j2 = readUnsignedShort;
                                    if (z4) {
                                    }
                                    if (j2 > 0) {
                                    }
                                    hashSet2 = hashSet;
                                    c3986f60.c(j4);
                                } else {
                                    hashSet2 = hashSet;
                                    int i11 = c3986f60.Q + this.n;
                                    byte[] bArr = new byte[(int) j];
                                    c3986f60.readFully(bArr);
                                    C4237g60 c4237g60 = new C4237g60(i11, bArr, i3, i4);
                                    hashMapArr[i].put(c4488h60.b, c4237g60);
                                    String str2 = c4488h60.b;
                                    if ("DNGVersion".equals(str2)) {
                                        this.d = 3;
                                    }
                                    if ((("Make".equals(str2) || "Model".equals(str2)) && c4237g60.i(this.g).contains("PENTAX")) || (str.equals(str2) && c4237g60.h(this.g) == 65535)) {
                                        this.d = 8;
                                    }
                                    if (c3986f60.Q != j4) {
                                        c3986f60.c(j4);
                                    }
                                }
                                s4 = (short) (s3 + 1);
                                i6 = i;
                                hashSet3 = hashSet2;
                                readShort = s2;
                            } else {
                                c3986f60.c(j4);
                            }
                            hashSet2 = hashSet;
                            s4 = (short) (s3 + 1);
                            i6 = i;
                            hashSet3 = hashSet2;
                            readShort = s2;
                        }
                        z3 = false;
                        if (z3) {
                        }
                        hashSet2 = hashSet;
                        s4 = (short) (s3 + 1);
                        i6 = i;
                        hashSet3 = hashSet2;
                        readShort = s2;
                    } else if (z2) {
                        String str3 = Q[readUnsignedShort3];
                    }
                }
            }
            j = 0;
            z3 = false;
            if (z3) {
            }
            hashSet2 = hashSet;
            s4 = (short) (s3 + 1);
            i6 = i;
            hashSet3 = hashSet2;
            readShort = s2;
        }
        HashSet hashSet4 = hashSet3;
        if (c3986f60.Q + 4 <= i8) {
            int readInt3 = c3986f60.readInt();
            if (z2) {
                String.format("nextIfdOffset: %d", Integer.valueOf(readInt3));
            }
            long j5 = readInt3;
            if (j5 <= 0 || readInt3 >= i8 || hashSet4.contains(Integer.valueOf(readInt3))) {
                return;
            }
            c3986f60.c(j5);
            if (hashMapArr[4].isEmpty()) {
                D(c3986f60, 4);
            } else if (hashMapArr[5].isEmpty()) {
                D(c3986f60, 5);
            }
        }
    }

    public final void E(String str) {
        for (int i = 0; i < U.length; i++) {
            this.e[i].remove(str);
        }
    }

    public final void F(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        if (s) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
        C2157Ut c2157Ut = new C2157Ut(bufferedOutputStream, ByteOrder.BIG_ENDIAN, 1);
        if (dataInputStream.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        c2157Ut.c(-1);
        if (dataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        c2157Ut.c(-40);
        String i = i("Xmp");
        HashMap[] hashMapArr = this.e;
        C4237g60 c4237g60 = (i == null || !this.r) ? null : (C4237g60) hashMapArr[0].remove("Xmp");
        c2157Ut.c(-1);
        c2157Ut.c(-31);
        N(c2157Ut);
        if (c4237g60 != null) {
            hashMapArr[0].put("Xmp", c4237g60);
        }
        byte[] bArr = new byte[4096];
        while (dataInputStream.readByte() == -1) {
            byte readByte = dataInputStream.readByte();
            if (readByte == -39 || readByte == -38) {
                c2157Ut.c(-1);
                c2157Ut.c(readByte);
                f(dataInputStream, c2157Ut);
                return;
            }
            if (readByte != -31) {
                c2157Ut.c(-1);
                c2157Ut.c(readByte);
                int readUnsignedShort = dataInputStream.readUnsignedShort();
                c2157Ut.g((short) readUnsignedShort);
                int i2 = readUnsignedShort - 2;
                if (i2 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i2 > 0) {
                    int read = dataInputStream.read(bArr, 0, Math.min(i2, 4096));
                    if (read >= 0) {
                        c2157Ut.write(bArr, 0, read);
                        i2 -= read;
                    }
                }
            } else {
                int readUnsignedShort2 = dataInputStream.readUnsignedShort();
                int i3 = readUnsignedShort2 - 2;
                if (i3 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i3 >= 6) {
                    if (dataInputStream.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, d0)) {
                        int i4 = readUnsignedShort2 - 8;
                        if (dataInputStream.skipBytes(i4) != i4) {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                c2157Ut.c(-1);
                c2157Ut.c(readByte);
                c2157Ut.g((short) readUnsignedShort2);
                if (i3 >= 6) {
                    i3 = readUnsignedShort2 - 8;
                    c2157Ut.write(bArr2);
                }
                while (i3 > 0) {
                    int read2 = dataInputStream.read(bArr, 0, Math.min(i3, 4096));
                    if (read2 >= 0) {
                        c2157Ut.write(bArr, 0, read2);
                        i3 -= read2;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    public final void G(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        if (s) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        DataInputStream dataInputStream = new DataInputStream(bufferedInputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        C2157Ut c2157Ut = new C2157Ut(bufferedOutputStream, byteOrder, 1);
        g(dataInputStream, c2157Ut, D.length);
        if (this.n == 0) {
            int readInt = dataInputStream.readInt();
            c2157Ut.d(readInt);
            g(dataInputStream, c2157Ut, readInt + 8);
        } else {
            g(dataInputStream, c2157Ut, (r2 - r7.length) - 8);
            dataInputStream.skipBytes(dataInputStream.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                C2157Ut c2157Ut2 = new C2157Ut(byteArrayOutputStream2, byteOrder, 1);
                N(c2157Ut2);
                byte[] byteArray = ((ByteArrayOutputStream) c2157Ut2.O).toByteArray();
                c2157Ut.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                c2157Ut.d((int) crc32.getValue());
                c(byteArrayOutputStream2);
                f(dataInputStream, c2157Ut);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void H(BufferedInputStream bufferedInputStream, BufferedOutputStream bufferedOutputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        C2157Ut c2157Ut;
        int i;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        if (s) {
            Objects.toString(bufferedInputStream);
            Objects.toString(bufferedOutputStream);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        C3986f60 c3986f60 = new C3986f60(bufferedInputStream, byteOrder);
        C2157Ut c2157Ut2 = new C2157Ut(bufferedOutputStream, byteOrder, 1);
        byte[] bArr2 = H;
        g(c3986f60, c2157Ut2, bArr2.length);
        byte[] bArr3 = I;
        c3986f60.skipBytes(bArr3.length + 4);
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            C2157Ut c2157Ut3 = new C2157Ut(byteArrayOutputStream, byteOrder, 1);
            int i5 = this.n;
            if (i5 != 0) {
                g(c3986f60, c2157Ut3, (i5 - ((bArr2.length + 4) + bArr3.length)) - 8);
                c3986f60.skipBytes(4);
                c3986f60.skipBytes(c3986f60.readInt());
                N(c2157Ut3);
            } else {
                byte[] bArr4 = new byte[4];
                if (c3986f60.read(bArr4) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunk type");
                }
                byte[] bArr5 = L;
                boolean equals = Arrays.equals(bArr4, bArr5);
                byte[] bArr6 = N;
                byte[] bArr7 = M;
                if (equals) {
                    int readInt = c3986f60.readInt();
                    byte[] bArr8 = new byte[readInt % 2 == 1 ? readInt + 1 : readInt];
                    c3986f60.read(bArr8);
                    byte b = (byte) (bArr8[0] | 8);
                    bArr8[0] = b;
                    boolean z2 = ((b >> 1) & 1) == 1;
                    c2157Ut3.write(bArr5);
                    c2157Ut3.d(readInt);
                    c2157Ut3.write(bArr8);
                    if (z2) {
                        h(c3986f60, c2157Ut3, O, null);
                        while (true) {
                            byte[] bArr9 = new byte[4];
                            bufferedInputStream.read(bArr9);
                            if (!Arrays.equals(bArr9, P)) {
                                break;
                            }
                            int readInt2 = c3986f60.readInt();
                            c2157Ut3.write(bArr9);
                            c2157Ut3.d(readInt2);
                            if (readInt2 % 2 == 1) {
                                readInt2++;
                            }
                            g(c3986f60, c2157Ut3, readInt2);
                        }
                        N(c2157Ut3);
                    } else {
                        h(c3986f60, c2157Ut3, bArr6, bArr7);
                        N(c2157Ut3);
                    }
                } else if (Arrays.equals(bArr4, bArr6) || Arrays.equals(bArr4, bArr7)) {
                    int readInt3 = c3986f60.readInt();
                    int i6 = readInt3 % 2 == 1 ? readInt3 + 1 : readInt3;
                    byte[] bArr10 = new byte[3];
                    boolean equals2 = Arrays.equals(bArr4, bArr6);
                    byte[] bArr11 = K;
                    if (equals2) {
                        c3986f60.read(bArr10);
                        byte[] bArr12 = new byte[3];
                        c2157Ut = c2157Ut2;
                        if (c3986f60.read(bArr12) != 3 || !Arrays.equals(bArr11, bArr12)) {
                            throw new IOException("Encountered error while checking VP8 signature");
                        }
                        i = c3986f60.readInt();
                        i2 = (i << 18) >> 18;
                        i3 = (i << 2) >> 18;
                        i6 -= 10;
                        i4 = 0;
                    } else {
                        c2157Ut = c2157Ut2;
                        if (!Arrays.equals(bArr4, bArr7)) {
                            i = 0;
                            i2 = 0;
                            i3 = 0;
                            i4 = 0;
                        } else {
                            if (c3986f60.readByte() != 47) {
                                throw new IOException("Encountered error while checking VP8L signature");
                            }
                            i = c3986f60.readInt();
                            i2 = ((i << 18) >> 18) + 1;
                            i3 = ((i << 4) >> 18) + 1;
                            i4 = i & 8;
                            i6 -= 5;
                        }
                    }
                    c2157Ut3.write(bArr5);
                    c2157Ut3.d(10);
                    byte[] bArr13 = new byte[10];
                    bArr = bArr3;
                    byte b2 = (byte) (bArr13[0] | 8);
                    bArr13[0] = b2;
                    bArr13[0] = (byte) (b2 | (i4 << 4));
                    int i7 = i2 - 1;
                    int i8 = i3 - 1;
                    bArr13[4] = (byte) i7;
                    bArr13[5] = (byte) (i7 >> 8);
                    bArr13[6] = (byte) (i7 >> 16);
                    bArr13[7] = (byte) i8;
                    bArr13[8] = (byte) (i8 >> 8);
                    bArr13[9] = (byte) (i8 >> 16);
                    c2157Ut3.write(bArr13);
                    c2157Ut3.write(bArr4);
                    c2157Ut3.d(readInt3);
                    if (Arrays.equals(bArr4, bArr6)) {
                        c2157Ut3.write(bArr10);
                        c2157Ut3.write(bArr11);
                        c2157Ut3.d(i);
                    } else if (Arrays.equals(bArr4, bArr7)) {
                        c2157Ut3.write(47);
                        c2157Ut3.d(i);
                    }
                    g(c3986f60, c2157Ut3, i6);
                    N(c2157Ut3);
                    f(c3986f60, c2157Ut3);
                    byte[] bArr14 = bArr;
                    C2157Ut c2157Ut4 = c2157Ut;
                    c2157Ut4.d(byteArrayOutputStream.size() + bArr14.length);
                    c2157Ut4.write(bArr14);
                    byteArrayOutputStream.writeTo(c2157Ut4);
                    c(byteArrayOutputStream);
                }
            }
            c2157Ut = c2157Ut2;
            bArr = bArr3;
            f(c3986f60, c2157Ut3);
            byte[] bArr142 = bArr;
            C2157Ut c2157Ut42 = c2157Ut;
            c2157Ut42.d(byteArrayOutputStream.size() + bArr142.length);
            c2157Ut42.write(bArr142);
            byteArrayOutputStream.writeTo(c2157Ut42);
            c(byteArrayOutputStream);
        } catch (Exception e2) {
            e = e2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            throw new IOException("Failed to save WebP file", e);
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream2 = byteArrayOutputStream;
            c(byteArrayOutputStream2);
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:64:0x0163. Please report as an issue. */
    public final void I(String str, String str2) {
        C4488h60 c4488h60;
        int i;
        int i2;
        C4237g60 c4237g60;
        String str3 = str;
        String str4 = str2;
        int i3 = 0;
        int i4 = 1;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && str4 != null) {
            boolean find = g0.matcher(str4).find();
            boolean find2 = h0.matcher(str4).find();
            if (str2.length() != 19) {
                return;
            }
            if (!find && !find2) {
                return;
            }
            if (find2) {
                str4 = str4.replaceAll("-", ":");
            }
        }
        if ("ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        int i5 = 2;
        if (str4 != null && a0.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = f0.matcher(str4);
                if (!matcher.find()) {
                    return;
                }
                str4 = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    str4 = new C4739i60((long) (Double.parseDouble(str4) * 10000.0d), 10000L).toString();
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i6 = 0;
        while (i6 < U.length) {
            if ((i6 != 4 || this.h) && (c4488h60 = (C4488h60) Z[i6].get(str3)) != null) {
                HashMap[] hashMapArr = this.e;
                if (str4 == null) {
                    hashMapArr[i6].remove(str3);
                } else {
                    Pair v2 = v(str4);
                    int intValue = ((Integer) v2.first).intValue();
                    int i7 = -1;
                    int i8 = c4488h60.c;
                    if (i8 != intValue && i8 != ((Integer) v2.second).intValue()) {
                        int i9 = c4488h60.d;
                        if (i9 != -1 && (i9 == ((Integer) v2.first).intValue() || i9 == ((Integer) v2.second).intValue())) {
                            i8 = i9;
                        } else if (i8 != i4 && i8 != 7 && i8 != i5) {
                            if (s) {
                                String[] strArr = Q;
                                String str5 = strArr[i8];
                                if (i9 != -1) {
                                    String str6 = strArr[i9];
                                }
                                String str7 = strArr[((Integer) v2.first).intValue()];
                                if (((Integer) v2.second).intValue() != -1) {
                                    String str8 = strArr[((Integer) v2.second).intValue()];
                                }
                            }
                        }
                    }
                    int[] iArr = R;
                    switch (i8) {
                        case 1:
                            HashMap hashMap = hashMapArr[i6];
                            i = 1;
                            if (str4.length() == 1) {
                                i2 = 0;
                                if (str4.charAt(0) >= '0' && str4.charAt(0) <= '1') {
                                    c4237g60 = new C4237g60(new byte[]{(byte) (str4.charAt(0) - '0')}, 1, 1);
                                    hashMap.put(str3, c4237g60);
                                    break;
                                }
                            } else {
                                i2 = 0;
                            }
                            byte[] bytes = str4.getBytes(c0);
                            c4237g60 = new C4237g60(bytes, 1, bytes.length);
                            hashMap.put(str3, c4237g60);
                            break;
                        case 2:
                        case 7:
                            hashMapArr[i6].put(str3, C4237g60.a(str4));
                            i2 = 0;
                            i = 1;
                            break;
                        case 3:
                            String[] split = str4.split(",", -1);
                            int[] iArr2 = new int[split.length];
                            for (int i10 = 0; i10 < split.length; i10++) {
                                iArr2[i10] = Integer.parseInt(split[i10]);
                            }
                            hashMapArr[i6].put(str3, C4237g60.f(iArr2, this.g));
                            i2 = 0;
                            i = 1;
                            break;
                        case 4:
                            String[] split2 = str4.split(",", -1);
                            long[] jArr = new long[split2.length];
                            for (int i11 = 0; i11 < split2.length; i11++) {
                                jArr[i11] = Long.parseLong(split2[i11]);
                            }
                            hashMapArr[i6].put(str3, C4237g60.c(jArr, this.g));
                            i2 = 0;
                            i = 1;
                            break;
                        case 5:
                            int i12 = -1;
                            String[] split3 = str4.split(",", -1);
                            C4739i60[] c4739i60Arr = new C4739i60[split3.length];
                            int i13 = 0;
                            while (i13 < split3.length) {
                                String[] split4 = split3[i13].split("/", i12);
                                c4739i60Arr[i13] = new C4739i60((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                i13++;
                                i12 = -1;
                            }
                            hashMapArr[i6].put(str3, C4237g60.d(c4739i60Arr, this.g));
                            i2 = 0;
                            i = 1;
                            break;
                        case 9:
                            String[] split5 = str4.split(",", -1);
                            int length = split5.length;
                            int[] iArr3 = new int[length];
                            for (int i14 = 0; i14 < split5.length; i14++) {
                                iArr3[i14] = Integer.parseInt(split5[i14]);
                            }
                            HashMap hashMap2 = hashMapArr[i6];
                            ByteOrder byteOrder = this.g;
                            ByteBuffer wrap = ByteBuffer.wrap(new byte[iArr[9] * length]);
                            wrap.order(byteOrder);
                            for (int i15 = 0; i15 < length; i15++) {
                                wrap.putInt(iArr3[i15]);
                            }
                            hashMap2.put(str3, new C4237g60(wrap.array(), 9, length));
                            i2 = 0;
                            i = 1;
                            break;
                        case 10:
                            String[] split6 = str4.split(",", -1);
                            int length2 = split6.length;
                            C4739i60[] c4739i60Arr2 = new C4739i60[length2];
                            int i16 = i3;
                            while (i16 < split6.length) {
                                String[] split7 = split6[i16].split("/", i7);
                                c4739i60Arr2[i16] = new C4739i60((long) Double.parseDouble(split7[i3]), (long) Double.parseDouble(split7[i4]));
                                i16++;
                                i4 = 1;
                                length2 = length2;
                                i3 = 0;
                                i7 = -1;
                            }
                            int i17 = length2;
                            HashMap hashMap3 = hashMapArr[i6];
                            ByteOrder byteOrder2 = this.g;
                            ByteBuffer wrap2 = ByteBuffer.wrap(new byte[iArr[10] * i17]);
                            wrap2.order(byteOrder2);
                            for (int i18 = 0; i18 < i17; i18++) {
                                C4739i60 c4739i60 = c4739i60Arr2[i18];
                                wrap2.putInt((int) c4739i60.a);
                                wrap2.putInt((int) c4739i60.b);
                            }
                            hashMap3.put(str3, new C4237g60(wrap2.array(), 10, i17));
                            i2 = 0;
                            i = 1;
                            break;
                        case 12:
                            String[] split8 = str4.split(",", -1);
                            int length3 = split8.length;
                            double[] dArr = new double[length3];
                            for (int i19 = i3; i19 < split8.length; i19 += i4) {
                                dArr[i19] = Double.parseDouble(split8[i19]);
                            }
                            HashMap hashMap4 = hashMapArr[i6];
                            ByteOrder byteOrder3 = this.g;
                            ByteBuffer wrap3 = ByteBuffer.wrap(new byte[iArr[12] * length3]);
                            wrap3.order(byteOrder3);
                            for (int i20 = i3; i20 < length3; i20 += i4) {
                                wrap3.putDouble(dArr[i20]);
                            }
                            hashMap4.put(str3, new C4237g60(wrap3.array(), 12, length3));
                            break;
                    }
                    i6 += i;
                    i3 = i2;
                    i4 = i;
                    i5 = 2;
                }
            }
            i = i4;
            i2 = i3;
            i6 += i;
            i3 = i2;
            i4 = i;
            i5 = 2;
        }
    }

    public final void J(C3986f60 c3986f60) {
        C4237g60 c4237g60;
        HashMap hashMap = this.e[4];
        C4237g60 c4237g602 = (C4237g60) hashMap.get("Compression");
        if (c4237g602 == null) {
            this.m = 6;
            w(c3986f60, hashMap);
            return;
        }
        int h = c4237g602.h(this.g);
        this.m = h;
        if (h != 1) {
            if (h == 6) {
                w(c3986f60, hashMap);
                return;
            } else if (h != 7) {
                return;
            }
        }
        C4237g60 c4237g603 = (C4237g60) hashMap.get("BitsPerSample");
        if (c4237g603 != null) {
            int[] iArr = (int[]) c4237g603.j(this.g);
            int[] iArr2 = v;
            if (!Arrays.equals(iArr2, iArr)) {
                if (this.d != 3 || (c4237g60 = (C4237g60) hashMap.get("PhotometricInterpretation")) == null) {
                    return;
                }
                int h2 = c4237g60.h(this.g);
                if ((h2 != 1 || !Arrays.equals(iArr, w)) && (h2 != 6 || !Arrays.equals(iArr, iArr2))) {
                    return;
                }
            }
            C4237g60 c4237g604 = (C4237g60) hashMap.get("StripOffsets");
            C4237g60 c4237g605 = (C4237g60) hashMap.get("StripByteCounts");
            if (c4237g604 == null || c4237g605 == null) {
                return;
            }
            long[] e = e(c4237g604.j(this.g));
            long[] e2 = e(c4237g605.j(this.g));
            if (e == null || e.length == 0 || e2 == null || e2.length == 0 || e.length != e2.length) {
                return;
            }
            long j = 0;
            for (long j2 : e2) {
                j += j2;
            }
            int i = (int) j;
            byte[] bArr = new byte[i];
            this.i = true;
            this.h = true;
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < e.length; i4++) {
                int i5 = (int) e[i4];
                int i6 = (int) e2[i4];
                if (i4 < e.length - 1 && i5 + i6 != e[i4 + 1]) {
                    this.i = false;
                }
                int i7 = i5 - i2;
                if (i7 < 0) {
                    return;
                }
                long j3 = i7;
                if (c3986f60.skip(j3) != j3) {
                    return;
                }
                int i8 = i2 + i7;
                byte[] bArr2 = new byte[i6];
                if (c3986f60.read(bArr2) != i6) {
                    return;
                }
                i2 = i8 + i6;
                System.arraycopy(bArr2, 0, bArr, i3, i6);
                i3 += i6;
            }
            this.l = bArr;
            if (this.i) {
                this.j = (int) e[0];
                this.k = i;
            }
        }
    }

    public final void K(int i, int i2) {
        HashMap[] hashMapArr = this.e;
        if (hashMapArr[i].isEmpty() || hashMapArr[i2].isEmpty()) {
            return;
        }
        C4237g60 c4237g60 = (C4237g60) hashMapArr[i].get("ImageLength");
        C4237g60 c4237g602 = (C4237g60) hashMapArr[i].get("ImageWidth");
        C4237g60 c4237g603 = (C4237g60) hashMapArr[i2].get("ImageLength");
        C4237g60 c4237g604 = (C4237g60) hashMapArr[i2].get("ImageWidth");
        if (c4237g60 == null || c4237g602 == null || c4237g603 == null || c4237g604 == null) {
            return;
        }
        int h = c4237g60.h(this.g);
        int h2 = c4237g602.h(this.g);
        int h3 = c4237g603.h(this.g);
        int h4 = c4237g604.h(this.g);
        if (h >= h3 || h2 >= h4) {
            return;
        }
        HashMap hashMap = hashMapArr[i];
        hashMapArr[i] = hashMapArr[i2];
        hashMapArr[i2] = hashMap;
    }

    public final void L(C3986f60 c3986f60, int i) {
        C4237g60 e;
        C4237g60 e2;
        HashMap[] hashMapArr = this.e;
        C4237g60 c4237g60 = (C4237g60) hashMapArr[i].get("DefaultCropSize");
        C4237g60 c4237g602 = (C4237g60) hashMapArr[i].get("SensorTopBorder");
        C4237g60 c4237g603 = (C4237g60) hashMapArr[i].get("SensorLeftBorder");
        C4237g60 c4237g604 = (C4237g60) hashMapArr[i].get("SensorBottomBorder");
        C4237g60 c4237g605 = (C4237g60) hashMapArr[i].get("SensorRightBorder");
        if (c4237g60 != null) {
            if (c4237g60.a == 5) {
                C4739i60[] c4739i60Arr = (C4739i60[]) c4237g60.j(this.g);
                if (c4739i60Arr == null || c4739i60Arr.length != 2) {
                    Arrays.toString(c4739i60Arr);
                    return;
                }
                e = C4237g60.d(new C4739i60[]{c4739i60Arr[0]}, this.g);
                e2 = C4237g60.d(new C4739i60[]{c4739i60Arr[1]}, this.g);
            } else {
                int[] iArr = (int[]) c4237g60.j(this.g);
                if (iArr == null || iArr.length != 2) {
                    Arrays.toString(iArr);
                    return;
                } else {
                    e = C4237g60.e(iArr[0], this.g);
                    e2 = C4237g60.e(iArr[1], this.g);
                }
            }
            hashMapArr[i].put("ImageWidth", e);
            hashMapArr[i].put("ImageLength", e2);
            return;
        }
        if (c4237g602 != null && c4237g603 != null && c4237g604 != null && c4237g605 != null) {
            int h = c4237g602.h(this.g);
            int h2 = c4237g604.h(this.g);
            int h3 = c4237g605.h(this.g);
            int h4 = c4237g603.h(this.g);
            if (h2 <= h || h3 <= h4) {
                return;
            }
            C4237g60 e3 = C4237g60.e(h2 - h, this.g);
            C4237g60 e4 = C4237g60.e(h3 - h4, this.g);
            hashMapArr[i].put("ImageLength", e3);
            hashMapArr[i].put("ImageWidth", e4);
            return;
        }
        C4237g60 c4237g606 = (C4237g60) hashMapArr[i].get("ImageLength");
        C4237g60 c4237g607 = (C4237g60) hashMapArr[i].get("ImageWidth");
        if (c4237g606 == null || c4237g607 == null) {
            C4237g60 c4237g608 = (C4237g60) hashMapArr[i].get("JPEGInterchangeFormat");
            C4237g60 c4237g609 = (C4237g60) hashMapArr[i].get("JPEGInterchangeFormatLength");
            if (c4237g608 == null || c4237g609 == null) {
                return;
            }
            int h5 = c4237g608.h(this.g);
            int h6 = c4237g608.h(this.g);
            c3986f60.c(h5);
            byte[] bArr = new byte[h6];
            c3986f60.read(bArr);
            m(new C3986f60(bArr), h5, i);
        }
    }

    public final void M() {
        K(0, 5);
        K(0, 4);
        K(5, 4);
        HashMap[] hashMapArr = this.e;
        C4237g60 c4237g60 = (C4237g60) hashMapArr[1].get("PixelXDimension");
        C4237g60 c4237g602 = (C4237g60) hashMapArr[1].get("PixelYDimension");
        if (c4237g60 != null && c4237g602 != null) {
            hashMapArr[0].put("ImageWidth", c4237g60);
            hashMapArr[0].put("ImageLength", c4237g602);
        }
        if (hashMapArr[4].isEmpty() && x(hashMapArr[5])) {
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        x(hashMapArr[4]);
    }

    public final void N(C2157Ut c2157Ut) {
        HashMap[] hashMapArr;
        int[] iArr;
        C4488h60[][] c4488h60Arr = U;
        int[] iArr2 = new int[c4488h60Arr.length];
        int[] iArr3 = new int[c4488h60Arr.length];
        C4488h60[] c4488h60Arr2 = V;
        int i = 0;
        for (C4488h60 c4488h60 : c4488h60Arr2) {
            E(c4488h60.b);
        }
        C4488h60 c4488h602 = W;
        E(c4488h602.b);
        C4488h60 c4488h603 = X;
        E(c4488h603.b);
        int i2 = 0;
        while (true) {
            int length = c4488h60Arr.length;
            hashMapArr = this.e;
            if (i2 >= length) {
                break;
            }
            for (Object obj : hashMapArr[i2].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    hashMapArr[i2].remove(entry.getKey());
                }
            }
            i2++;
        }
        if (!hashMapArr[1].isEmpty()) {
            hashMapArr[0].put(c4488h60Arr2[1].b, C4237g60.b(0L, this.g));
        }
        if (!hashMapArr[2].isEmpty()) {
            hashMapArr[0].put(c4488h60Arr2[2].b, C4237g60.b(0L, this.g));
        }
        if (!hashMapArr[3].isEmpty()) {
            hashMapArr[1].put(c4488h60Arr2[3].b, C4237g60.b(0L, this.g));
        }
        boolean z2 = this.h;
        String str = c4488h602.b;
        if (z2) {
            hashMapArr[4].put(str, C4237g60.b(0L, this.g));
            hashMapArr[4].put(c4488h603.b, C4237g60.b(this.k, this.g));
        }
        int i3 = 0;
        while (true) {
            int length2 = c4488h60Arr.length;
            iArr = R;
            if (i3 >= length2) {
                break;
            }
            Iterator it = hashMapArr[i3].entrySet().iterator();
            int i4 = i;
            while (it.hasNext()) {
                C4237g60 c4237g60 = (C4237g60) ((Map.Entry) it.next()).getValue();
                c4237g60.getClass();
                int i5 = iArr[c4237g60.a] * c4237g60.b;
                if (i5 > 4) {
                    i4 += i5;
                }
            }
            iArr3[i3] = iArr3[i3] + i4;
            i3++;
            i = 0;
        }
        int i6 = 8;
        for (int i7 = 0; i7 < c4488h60Arr.length; i7++) {
            if (!hashMapArr[i7].isEmpty()) {
                iArr2[i7] = i6;
                i6 = (hashMapArr[i7].size() * 12) + 6 + iArr3[i7] + i6;
            }
        }
        if (this.h) {
            hashMapArr[4].put(str, C4237g60.b(i6, this.g));
            this.j = i6;
            i6 += this.k;
        }
        if (this.d == 4) {
            i6 += 8;
        }
        if (s) {
            for (int i8 = 0; i8 < c4488h60Arr.length; i8++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i8), Integer.valueOf(iArr2[i8]), Integer.valueOf(hashMapArr[i8].size()), Integer.valueOf(iArr3[i8]), Integer.valueOf(i6));
            }
        }
        if (!hashMapArr[1].isEmpty()) {
            hashMapArr[0].put(c4488h60Arr2[1].b, C4237g60.b(iArr2[1], this.g));
        }
        if (!hashMapArr[2].isEmpty()) {
            hashMapArr[0].put(c4488h60Arr2[2].b, C4237g60.b(iArr2[2], this.g));
        }
        if (!hashMapArr[3].isEmpty()) {
            hashMapArr[1].put(c4488h60Arr2[3].b, C4237g60.b(iArr2[3], this.g));
        }
        int i9 = this.d;
        if (i9 == 4) {
            c2157Ut.g((short) i6);
            c2157Ut.write(d0);
        } else if (i9 == 13) {
            c2157Ut.d(i6);
            c2157Ut.write(E);
        } else if (i9 == 14) {
            c2157Ut.write(J);
            c2157Ut.d(i6);
        }
        c2157Ut.g(this.g == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        c2157Ut.P = this.g;
        c2157Ut.g((short) 42);
        c2157Ut.d((int) 8);
        for (int i10 = 0; i10 < c4488h60Arr.length; i10++) {
            if (!hashMapArr[i10].isEmpty()) {
                c2157Ut.g((short) hashMapArr[i10].size());
                int size = (hashMapArr[i10].size() * 12) + iArr2[i10] + 2 + 4;
                for (Map.Entry entry2 : hashMapArr[i10].entrySet()) {
                    int i11 = ((C4488h60) Z[i10].get(entry2.getKey())).a;
                    C4237g60 c4237g602 = (C4237g60) entry2.getValue();
                    c4237g602.getClass();
                    int i12 = c4237g602.a;
                    int i13 = iArr[i12];
                    int i14 = c4237g602.b;
                    int i15 = i13 * i14;
                    c2157Ut.g((short) i11);
                    c2157Ut.g((short) i12);
                    c2157Ut.d(i14);
                    if (i15 > 4) {
                        c2157Ut.d(size);
                        size += i15;
                    } else {
                        c2157Ut.write(c4237g602.d);
                        if (i15 < 4) {
                            while (i15 < 4) {
                                c2157Ut.c(0);
                                i15++;
                            }
                        }
                    }
                }
                if (i10 != 0 || hashMapArr[4].isEmpty()) {
                    c2157Ut.d((int) 0);
                } else {
                    c2157Ut.d(iArr2[4]);
                }
                Iterator it2 = hashMapArr[i10].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = ((C4237g60) ((Map.Entry) it2.next()).getValue()).d;
                    if (bArr.length > 4) {
                        c2157Ut.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.h) {
            c2157Ut.write(t());
        }
        if (this.d == 14 && i6 % 2 == 1) {
            c2157Ut.c(0);
        }
        c2157Ut.P = ByteOrder.BIG_ENDIAN;
    }

    public final void a() {
        String i = i("DateTimeOriginal");
        HashMap[] hashMapArr = this.e;
        if (i != null && i("DateTime") == null) {
            hashMapArr[0].put("DateTime", C4237g60.a(i));
        }
        if (i("ImageWidth") == null) {
            hashMapArr[0].put("ImageWidth", C4237g60.b(0L, this.g));
        }
        if (i("ImageLength") == null) {
            hashMapArr[0].put("ImageLength", C4237g60.b(0L, this.g));
        }
        if (i("Orientation") == null) {
            hashMapArr[0].put("Orientation", C4237g60.b(0L, this.g));
        }
        if (i("LightSource") == null) {
            hashMapArr[1].put("LightSource", C4237g60.b(0L, this.g));
        }
    }

    public final String i(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        C4237g60 k = k(str);
        if (k != null) {
            if (!a0.contains(str)) {
                return k.i(this.g);
            }
            if (str.equals("GPSTimeStamp")) {
                int i = k.a;
                if (i != 5 && i != 10) {
                    return null;
                }
                C4739i60[] c4739i60Arr = (C4739i60[]) k.j(this.g);
                if (c4739i60Arr == null || c4739i60Arr.length != 3) {
                    Arrays.toString(c4739i60Arr);
                    return null;
                }
                C4739i60 c4739i60 = c4739i60Arr[0];
                Integer valueOf = Integer.valueOf((int) (((float) c4739i60.a) / ((float) c4739i60.b)));
                C4739i60 c4739i602 = c4739i60Arr[1];
                Integer valueOf2 = Integer.valueOf((int) (((float) c4739i602.a) / ((float) c4739i602.b)));
                C4739i60 c4739i603 = c4739i60Arr[2];
                return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) c4739i603.a) / ((float) c4739i603.b))));
            }
            try {
                return Double.toString(k.g(this.g));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public final int j(int i, String str) {
        C4237g60 k = k(str);
        if (k == null) {
            return i;
        }
        try {
            return k.h(this.g);
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    public final C4237g60 k(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i = 0; i < U.length; i++) {
            C4237g60 c4237g60 = (C4237g60) this.e[i].get(str);
            if (c4237g60 != null) {
                return c4237g60;
            }
        }
        return null;
    }

    public final void l(C3986f60 c3986f60) {
        String str;
        String str2;
        String str3;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(new C3735e60(c3986f60));
            String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
            String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
            if ("yes".equals(extractMetadata3)) {
                str = mediaMetadataRetriever.extractMetadata(29);
                str2 = mediaMetadataRetriever.extractMetadata(30);
                str3 = mediaMetadataRetriever.extractMetadata(31);
            } else if ("yes".equals(extractMetadata4)) {
                str = mediaMetadataRetriever.extractMetadata(18);
                str2 = mediaMetadataRetriever.extractMetadata(19);
                str3 = mediaMetadataRetriever.extractMetadata(24);
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            HashMap[] hashMapArr = this.e;
            if (str != null) {
                hashMapArr[0].put("ImageWidth", C4237g60.e(Integer.parseInt(str), this.g));
            }
            if (str2 != null) {
                hashMapArr[0].put("ImageLength", C4237g60.e(Integer.parseInt(str2), this.g));
            }
            if (str3 != null) {
                int parseInt = Integer.parseInt(str3);
                hashMapArr[0].put("Orientation", C4237g60.e(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.g));
            }
            if (extractMetadata != null && extractMetadata2 != null) {
                int parseInt2 = Integer.parseInt(extractMetadata);
                int parseInt3 = Integer.parseInt(extractMetadata2);
                if (parseInt3 <= 6) {
                    throw new IOException("Invalid exif length");
                }
                c3986f60.c(parseInt2);
                byte[] bArr = new byte[6];
                if (c3986f60.read(bArr) != 6) {
                    throw new IOException("Can't read identifier");
                }
                int i = parseInt2 + 6;
                int i2 = parseInt3 - 6;
                if (!Arrays.equals(bArr, d0)) {
                    throw new IOException("Invalid identifier");
                }
                byte[] bArr2 = new byte[i2];
                if (c3986f60.read(bArr2) != i2) {
                    throw new IOException("Can't read exif");
                }
                this.n = i;
                C(0, bArr2);
            }
            mediaMetadataRetriever.release();
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0163, code lost:
    
        r23.O = r22.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0167, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006d A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(C3986f60 c3986f60, int i, int i2) {
        boolean z2 = s;
        if (z2) {
            Objects.toString(c3986f60);
        }
        c3986f60.mark(0);
        c3986f60.O = ByteOrder.BIG_ENDIAN;
        byte readByte = c3986f60.readByte();
        byte b = -1;
        if (readByte != -1) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        if (c3986f60.readByte() != -40) {
            throw new IOException("Invalid marker: " + Integer.toHexString(readByte & 255));
        }
        int i3 = 2;
        while (true) {
            byte readByte2 = c3986f60.readByte();
            if (readByte2 != b) {
                throw new IOException("Invalid marker:" + Integer.toHexString(readByte2 & 255));
            }
            byte readByte3 = c3986f60.readByte();
            if (z2) {
                Integer.toHexString(readByte3 & 255);
            }
            if (readByte3 != -39 && readByte3 != -38) {
                int readUnsignedShort = c3986f60.readUnsignedShort();
                int i4 = readUnsignedShort - 2;
                int i5 = i3 + 4;
                if (z2) {
                    Integer.toHexString(readByte3 & 255);
                }
                if (i4 < 0) {
                    throw new IOException("Invalid length");
                }
                HashMap[] hashMapArr = this.e;
                if (readByte3 == -31) {
                    byte[] bArr = new byte[i4];
                    c3986f60.readFully(bArr);
                    int i6 = i5 + i4;
                    byte[] bArr2 = d0;
                    if (bArr2 != null && i4 >= bArr2.length) {
                        for (int i7 = 0; i7 < bArr2.length; i7++) {
                            if (bArr[i7] == bArr2[i7]) {
                            }
                        }
                        byte[] copyOfRange = Arrays.copyOfRange(bArr, bArr2.length, i4);
                        this.n = i + i5 + bArr2.length;
                        C(i2, copyOfRange);
                        J(new C3986f60(copyOfRange));
                        i4 = 0;
                        i5 = i6;
                    }
                    byte[] bArr3 = e0;
                    if (bArr3 != null && i4 >= bArr3.length) {
                        int i8 = 0;
                        while (true) {
                            if (i8 >= bArr3.length) {
                                int length = i5 + bArr3.length;
                                byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr3.length, i4);
                                if (i("Xmp") == null) {
                                    hashMapArr[0].put("Xmp", new C4237g60(length, copyOfRange2, 1, copyOfRange2.length));
                                    this.r = true;
                                }
                            } else if (bArr[i8] == bArr3[i8]) {
                                i8++;
                            }
                        }
                    }
                    i4 = 0;
                    i5 = i6;
                } else if (readByte3 != -2) {
                    switch (readByte3) {
                        default:
                            switch (readByte3) {
                                default:
                                    switch (readByte3) {
                                        default:
                                            switch (readByte3) {
                                            }
                                        case -55:
                                        case -54:
                                        case -53:
                                            if (c3986f60.skipBytes(1) != 1) {
                                                throw new IOException("Invalid SOFx");
                                            }
                                            hashMapArr[i2].put("ImageLength", C4237g60.b(c3986f60.readUnsignedShort(), this.g));
                                            hashMapArr[i2].put("ImageWidth", C4237g60.b(c3986f60.readUnsignedShort(), this.g));
                                            i4 = readUnsignedShort - 7;
                                            break;
                                    }
                                case -59:
                                case -58:
                                case -57:
                                    break;
                            }
                        case -64:
                        case -63:
                        case -62:
                        case -61:
                            break;
                    }
                } else {
                    byte[] bArr4 = new byte[i4];
                    if (c3986f60.read(bArr4) != i4) {
                        throw new IOException("Invalid exif");
                    }
                    if (i("UserComment") == null) {
                        hashMapArr[1].put("UserComment", C4237g60.a(new String(bArr4, c0)));
                    }
                    i4 = 0;
                }
                if (i4 < 0) {
                    throw new IOException("Invalid length");
                }
                if (c3986f60.skipBytes(i4) != i4) {
                    throw new IOException("Invalid JPEG segment");
                }
                i3 = i5 + i4;
                b = -1;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x00b6, code lost:
    
        if (r6 == null) goto L140;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0126 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n(BufferedInputStream bufferedInputStream) {
        C3986f60 c3986f60;
        C3986f60 c3986f602;
        C3986f60 c3986f603;
        C3986f60 c3986f604;
        boolean z2;
        C3986f60 c3986f605;
        C3986f60 c3986f606;
        boolean z3;
        boolean z4;
        boolean z5;
        C3986f60 c3986f607;
        long j;
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        int i = 0;
        while (true) {
            byte[] bArr2 = x;
            if (i >= bArr2.length) {
                return 4;
            }
            if (bArr[i] != bArr2[i]) {
                byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
                for (int i2 = 0; i2 < bytes.length; i2++) {
                    if (bArr[i2] != bytes[i2]) {
                        try {
                            c3986f602 = new C3986f60(bArr);
                            try {
                                long readInt = c3986f602.readInt();
                                byte[] bArr3 = new byte[4];
                                c3986f602.read(bArr3);
                                if (Arrays.equals(bArr3, y)) {
                                    if (readInt == 1) {
                                        readInt = c3986f602.readLong();
                                        j = 16;
                                        if (readInt < 16) {
                                        }
                                    } else {
                                        j = 8;
                                    }
                                    long j2 = 5000;
                                    if (readInt > j2) {
                                        readInt = j2;
                                    }
                                    long j3 = readInt - j;
                                    if (j3 >= 8) {
                                        byte[] bArr4 = new byte[4];
                                        boolean z6 = false;
                                        boolean z7 = false;
                                        for (long j4 = 0; j4 < j3 / 4 && c3986f602.read(bArr4) == 4; j4++) {
                                            if (j4 != 1) {
                                                if (Arrays.equals(bArr4, z)) {
                                                    z6 = true;
                                                } else if (Arrays.equals(bArr4, A)) {
                                                    z7 = true;
                                                }
                                                if (z6 && z7) {
                                                    c3986f602.close();
                                                    return 12;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception unused) {
                            } catch (Throwable th) {
                                th = th;
                                c3986f60 = c3986f602;
                                if (c3986f60 != null) {
                                    c3986f60.close();
                                }
                                throw th;
                            }
                        } catch (Exception unused2) {
                            c3986f602 = null;
                        } catch (Throwable th2) {
                            th = th2;
                            c3986f60 = null;
                        }
                        c3986f602.close();
                        try {
                            c3986f604 = new C3986f60(bArr);
                        } catch (Exception unused3) {
                            c3986f604 = null;
                        } catch (Throwable th3) {
                            th = th3;
                            c3986f603 = null;
                        }
                        try {
                            ByteOrder B2 = B(c3986f604);
                            this.g = B2;
                            c3986f604.O = B2;
                            short readShort = c3986f604.readShort();
                            z2 = readShort == 20306 || readShort == 21330;
                            c3986f604.close();
                        } catch (Exception unused4) {
                            if (c3986f604 != null) {
                                c3986f604.close();
                            }
                            z2 = false;
                            if (!z2) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            c3986f603 = c3986f604;
                            if (c3986f603 != null) {
                                c3986f603.close();
                            }
                            throw th;
                        }
                        if (!z2) {
                            return 7;
                        }
                        try {
                            c3986f607 = new C3986f60(bArr);
                        } catch (Exception unused5) {
                            c3986f606 = null;
                        } catch (Throwable th5) {
                            th = th5;
                            c3986f605 = null;
                        }
                        try {
                            ByteOrder B3 = B(c3986f607);
                            this.g = B3;
                            c3986f607.O = B3;
                            z3 = c3986f607.readShort() == 85;
                            c3986f607.close();
                        } catch (Exception unused6) {
                            c3986f606 = c3986f607;
                            if (c3986f606 != null) {
                                c3986f606.close();
                            }
                            z3 = false;
                            if (!z3) {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            c3986f605 = c3986f607;
                            if (c3986f605 != null) {
                                c3986f605.close();
                            }
                            throw th;
                        }
                        if (!z3) {
                            return 10;
                        }
                        int i3 = 0;
                        while (true) {
                            byte[] bArr5 = D;
                            if (i3 >= bArr5.length) {
                                z4 = true;
                                break;
                            }
                            if (bArr[i3] != bArr5[i3]) {
                                z4 = false;
                                break;
                            }
                            i3++;
                        }
                        if (z4) {
                            return 13;
                        }
                        int i4 = 0;
                        while (true) {
                            byte[] bArr6 = H;
                            if (i4 >= bArr6.length) {
                                int i5 = 0;
                                while (true) {
                                    byte[] bArr7 = I;
                                    if (i5 >= bArr7.length) {
                                        z5 = true;
                                        break;
                                    }
                                    if (bArr[bArr6.length + i5 + 4] != bArr7[i5]) {
                                        break;
                                    }
                                    i5++;
                                }
                            } else {
                                if (bArr[i4] != bArr6[i4]) {
                                    break;
                                }
                                i4++;
                            }
                        }
                        z5 = false;
                        return z5 ? 14 : 0;
                    }
                }
                return 9;
            }
            i++;
        }
    }

    public final void o(C3986f60 c3986f60) {
        int i;
        int i2;
        r(c3986f60);
        HashMap[] hashMapArr = this.e;
        C4237g60 c4237g60 = (C4237g60) hashMapArr[1].get("MakerNote");
        if (c4237g60 != null) {
            C3986f60 c3986f602 = new C3986f60(c4237g60.d);
            c3986f602.O = this.g;
            byte[] bArr = B;
            byte[] bArr2 = new byte[bArr.length];
            c3986f602.readFully(bArr2);
            c3986f602.c(0L);
            byte[] bArr3 = C;
            byte[] bArr4 = new byte[bArr3.length];
            c3986f602.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c3986f602.c(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c3986f602.c(12L);
            }
            D(c3986f602, 6);
            C4237g60 c4237g602 = (C4237g60) hashMapArr[7].get("PreviewImageStart");
            C4237g60 c4237g603 = (C4237g60) hashMapArr[7].get("PreviewImageLength");
            if (c4237g602 != null && c4237g603 != null) {
                hashMapArr[5].put("JPEGInterchangeFormat", c4237g602);
                hashMapArr[5].put("JPEGInterchangeFormatLength", c4237g603);
            }
            C4237g60 c4237g604 = (C4237g60) hashMapArr[8].get("AspectFrame");
            if (c4237g604 != null) {
                int[] iArr = (int[]) c4237g604.j(this.g);
                if (iArr == null || iArr.length != 4) {
                    Arrays.toString(iArr);
                    return;
                }
                int i3 = iArr[2];
                int i4 = iArr[0];
                if (i3 <= i4 || (i = iArr[3]) <= (i2 = iArr[1])) {
                    return;
                }
                int i5 = (i3 - i4) + 1;
                int i6 = (i - i2) + 1;
                if (i5 < i6) {
                    int i7 = i5 + i6;
                    i6 = i7 - i6;
                    i5 = i7 - i6;
                }
                C4237g60 e = C4237g60.e(i5, this.g);
                C4237g60 e2 = C4237g60.e(i6, this.g);
                hashMapArr[0].put("ImageWidth", e);
                hashMapArr[0].put("ImageLength", e2);
            }
        }
    }

    public final void p(C3986f60 c3986f60) {
        if (s) {
            Objects.toString(c3986f60);
        }
        c3986f60.mark(0);
        c3986f60.O = ByteOrder.BIG_ENDIAN;
        byte[] bArr = D;
        c3986f60.skipBytes(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int readInt = c3986f60.readInt();
                byte[] bArr2 = new byte[4];
                if (c3986f60.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i = length + 8;
                if (i == 16 && !Arrays.equals(bArr2, F)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, G)) {
                    return;
                }
                if (Arrays.equals(bArr2, E)) {
                    byte[] bArr3 = new byte[readInt];
                    if (c3986f60.read(bArr3) != readInt) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr2));
                    }
                    int readInt2 = c3986f60.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == readInt2) {
                        this.n = i;
                        C(0, bArr3);
                        M();
                        J(new C3986f60(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt2 + ", calculated CRC value: " + crc32.getValue());
                }
                int i2 = readInt + 4;
                c3986f60.skipBytes(i2);
                length = i + i2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    public final void q(C3986f60 c3986f60) {
        if (s) {
            Objects.toString(c3986f60);
        }
        c3986f60.mark(0);
        c3986f60.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        c3986f60.read(bArr);
        c3986f60.read(bArr2);
        c3986f60.read(bArr3);
        int i = ByteBuffer.wrap(bArr).getInt();
        int i2 = ByteBuffer.wrap(bArr2).getInt();
        int i3 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i2];
        c3986f60.c(i);
        c3986f60.read(bArr4);
        m(new C3986f60(bArr4), i, 5);
        c3986f60.c(i3);
        c3986f60.O = ByteOrder.BIG_ENDIAN;
        int readInt = c3986f60.readInt();
        for (int i4 = 0; i4 < readInt; i4++) {
            int readUnsignedShort = c3986f60.readUnsignedShort();
            int readUnsignedShort2 = c3986f60.readUnsignedShort();
            if (readUnsignedShort == T.a) {
                short readShort = c3986f60.readShort();
                short readShort2 = c3986f60.readShort();
                C4237g60 e = C4237g60.e(readShort, this.g);
                C4237g60 e2 = C4237g60.e(readShort2, this.g);
                HashMap[] hashMapArr = this.e;
                hashMapArr[0].put("ImageLength", e);
                hashMapArr[0].put("ImageWidth", e2);
                return;
            }
            c3986f60.skipBytes(readUnsignedShort2);
        }
    }

    public final void r(C3986f60 c3986f60) {
        z(c3986f60, c3986f60.N.available());
        D(c3986f60, 0);
        L(c3986f60, 0);
        L(c3986f60, 5);
        L(c3986f60, 4);
        M();
        if (this.d == 8) {
            HashMap[] hashMapArr = this.e;
            C4237g60 c4237g60 = (C4237g60) hashMapArr[1].get("MakerNote");
            if (c4237g60 != null) {
                C3986f60 c3986f602 = new C3986f60(c4237g60.d);
                c3986f602.O = this.g;
                c3986f602.c(6L);
                D(c3986f602, 9);
                C4237g60 c4237g602 = (C4237g60) hashMapArr[9].get("ColorSpace");
                if (c4237g602 != null) {
                    hashMapArr[1].put("ColorSpace", c4237g602);
                }
            }
        }
    }

    public final void s(C3986f60 c3986f60) {
        if (s) {
            Objects.toString(c3986f60);
        }
        r(c3986f60);
        HashMap[] hashMapArr = this.e;
        C4237g60 c4237g60 = (C4237g60) hashMapArr[0].get("JpgFromRaw");
        if (c4237g60 != null) {
            m(new C3986f60(c4237g60.d), (int) c4237g60.c, 5);
        }
        C4237g60 c4237g602 = (C4237g60) hashMapArr[0].get("ISO");
        C4237g60 c4237g603 = (C4237g60) hashMapArr[1].get("PhotographicSensitivity");
        if (c4237g602 == null || c4237g603 != null) {
            return;
        }
        hashMapArr[1].put("PhotographicSensitivity", c4237g602);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0068 A[Catch: all -> 0x007f, Exception -> 0x00a0, TRY_ENTER, TryCatch #10 {Exception -> 0x00a0, all -> 0x007f, blocks: (B:16:0x0052, B:19:0x0068, B:21:0x0074, B:29:0x0084, B:30:0x0089, B:31:0x008a, B:32:0x008f), top: B:15:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a A[Catch: all -> 0x007f, Exception -> 0x00a0, TryCatch #10 {Exception -> 0x00a0, all -> 0x007f, blocks: (B:16:0x0052, B:19:0x0068, B:21:0x0074, B:29:0x0084, B:30:0x0089, B:31:0x008a, B:32:0x008f), top: B:15:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] t() {
        Throwable th;
        FileDescriptor fileDescriptor;
        InputStream inputStream;
        Throwable th2;
        InputStream inputStream2 = null;
        if (!this.h) {
            return null;
        }
        byte[] bArr = this.l;
        if (bArr != null) {
            return bArr;
        }
        try {
            inputStream = this.c;
            try {
                if (inputStream != null) {
                    try {
                        if (!inputStream.markSupported()) {
                            c(inputStream);
                            return null;
                        }
                        inputStream.reset();
                    } catch (Exception unused) {
                        fileDescriptor = null;
                        c(inputStream);
                        if (fileDescriptor != null) {
                        }
                        return null;
                    } catch (Throwable th3) {
                        inputStream2 = inputStream;
                        th = th3;
                        fileDescriptor = null;
                        c(inputStream2);
                        if (fileDescriptor == null) {
                        }
                    }
                } else {
                    if (this.a == null) {
                        FileDescriptor dup = Os.dup(this.b);
                        try {
                            Os.lseek(dup, 0L, OsConstants.SEEK_SET);
                            fileDescriptor = dup;
                            inputStream = new FileInputStream(dup);
                            if (inputStream.skip(this.j + this.n) == this.j + this.n) {
                                throw new IOException("Corrupted image");
                            }
                            byte[] bArr2 = new byte[this.k];
                            if (inputStream.read(bArr2) != this.k) {
                                throw new IOException("Corrupted image");
                            }
                            this.l = bArr2;
                            c(inputStream);
                            if (fileDescriptor != null) {
                                try {
                                    Os.close(fileDescriptor);
                                } catch (Exception unused2) {
                                }
                            }
                            return bArr2;
                        } catch (Exception unused3) {
                            fileDescriptor = dup;
                            inputStream = null;
                            c(inputStream);
                            if (fileDescriptor != null) {
                                try {
                                    Os.close(fileDescriptor);
                                } catch (Exception unused4) {
                                }
                            }
                            return null;
                        } catch (Throwable th4) {
                            th2 = th4;
                            fileDescriptor = dup;
                            th = th2;
                            c(inputStream2);
                            if (fileDescriptor == null) {
                                throw th;
                            }
                            try {
                                Os.close(fileDescriptor);
                                throw th;
                            } catch (Exception unused5) {
                                throw th;
                            }
                        }
                    }
                    inputStream = new FileInputStream(this.a);
                }
                if (inputStream.skip(this.j + this.n) == this.j + this.n) {
                }
            } catch (Exception unused6) {
                c(inputStream);
                if (fileDescriptor != null) {
                }
                return null;
            } catch (Throwable th5) {
                th2 = th5;
                inputStream2 = inputStream;
                th = th2;
                c(inputStream2);
                if (fileDescriptor == null) {
                }
            }
            fileDescriptor = null;
        } catch (Exception unused7) {
            inputStream = null;
            fileDescriptor = null;
        } catch (Throwable th6) {
            th = th6;
            fileDescriptor = null;
        }
    }

    public final void u(C3986f60 c3986f60) {
        if (s) {
            Objects.toString(c3986f60);
        }
        c3986f60.mark(0);
        c3986f60.O = ByteOrder.LITTLE_ENDIAN;
        c3986f60.skipBytes(H.length);
        int readInt = c3986f60.readInt() + 8;
        int skipBytes = c3986f60.skipBytes(I.length) + 8;
        while (true) {
            try {
                byte[] bArr = new byte[4];
                if (c3986f60.read(bArr) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int readInt2 = c3986f60.readInt();
                int i = skipBytes + 8;
                if (Arrays.equals(J, bArr)) {
                    byte[] bArr2 = new byte[readInt2];
                    if (c3986f60.read(bArr2) == readInt2) {
                        this.n = i;
                        C(0, bArr2);
                        J(new C3986f60(bArr2));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + b(bArr));
                    }
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                int i2 = i + readInt2;
                if (i2 == readInt) {
                    return;
                }
                if (i2 > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                int skipBytes2 = c3986f60.skipBytes(readInt2);
                if (skipBytes2 != readInt2) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                skipBytes = i + skipBytes2;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    public final void w(C3986f60 c3986f60, HashMap hashMap) {
        C4237g60 c4237g60 = (C4237g60) hashMap.get("JPEGInterchangeFormat");
        C4237g60 c4237g602 = (C4237g60) hashMap.get("JPEGInterchangeFormatLength");
        if (c4237g60 == null || c4237g602 == null) {
            return;
        }
        int h = c4237g60.h(this.g);
        int h2 = c4237g602.h(this.g);
        if (this.d == 7) {
            h += this.o;
        }
        int min = Math.min(h2, c3986f60.P - h);
        if (h <= 0 || min <= 0) {
            return;
        }
        this.h = true;
        if (this.a == null && this.c == null && this.b == null) {
            byte[] bArr = new byte[min];
            c3986f60.skip(h);
            c3986f60.read(bArr);
            this.l = bArr;
        }
        this.j = h;
        this.k = min;
    }

    public final boolean x(HashMap hashMap) {
        C4237g60 c4237g60 = (C4237g60) hashMap.get("ImageLength");
        C4237g60 c4237g602 = (C4237g60) hashMap.get("ImageWidth");
        if (c4237g60 == null || c4237g602 == null) {
            return false;
        }
        return c4237g60.h(this.g) <= 512 && c4237g602.h(this.g) <= 512;
    }

    public final void y(InputStream inputStream) {
        boolean z2 = s;
        for (int i = 0; i < U.length; i++) {
            try {
                this.e[i] = new HashMap();
            } catch (IOException unused) {
                a();
                if (!z2) {
                    return;
                }
            } catch (Throwable th) {
                a();
                if (z2) {
                    A();
                }
                throw th;
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.d = n(bufferedInputStream);
        C3986f60 c3986f60 = new C3986f60(bufferedInputStream);
        switch (this.d) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                r(c3986f60);
                break;
            case 4:
                m(c3986f60, 0, 0);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case 7:
                o(c3986f60);
                break;
            case 9:
                q(c3986f60);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case 10:
                s(c3986f60);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case 12:
                l(c3986f60);
                break;
            case TYPE_UINT32_VALUE:
                p(c3986f60);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
            case TYPE_ENUM_VALUE:
                u(c3986f60);
                a();
                if (z2) {
                    A();
                    return;
                }
                return;
        }
        c3986f60.c(this.n);
        J(c3986f60);
        a();
        if (!z2) {
            return;
        }
        A();
    }

    public final void z(C3986f60 c3986f60, int i) {
        ByteOrder B2 = B(c3986f60);
        this.g = B2;
        c3986f60.O = B2;
        int readUnsignedShort = c3986f60.readUnsignedShort();
        int i2 = this.d;
        if (i2 != 7 && i2 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = c3986f60.readInt();
        if (readInt < 8 || readInt >= i) {
            throw new IOException(AbstractC4244g8.j("Invalid first Ifd offset: ", readInt));
        }
        int i3 = readInt - 8;
        if (i3 > 0 && c3986f60.skipBytes(i3) != i3) {
            throw new IOException(AbstractC4244g8.j("Couldn't jump to first Ifd: ", i3));
        }
    }

    public C4988j60(ByteArrayInputStream byteArrayInputStream) {
        C4488h60[][] c4488h60Arr = U;
        this.e = new HashMap[c4488h60Arr.length];
        this.f = new HashSet(c4488h60Arr.length);
        this.g = ByteOrder.BIG_ENDIAN;
        this.a = null;
        this.c = null;
        this.b = null;
        y(byteArrayInputStream);
    }
}
