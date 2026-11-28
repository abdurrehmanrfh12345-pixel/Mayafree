package defpackage;

import android.location.Location;
import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class Y50 {
    public static final C6866qc b = new C6866qc(2);
    public static final C6866qc c = new C6866qc(3);
    public static final C6866qc d = new C6866qc(4);
    public static final List e = Arrays.asList("ImageWidth", "ImageLength", "BitsPerSample", "Compression", "PhotometricInterpretation", "Orientation", "SamplesPerPixel", "PlanarConfiguration", "YCbCrSubSampling", "YCbCrPositioning", "XResolution", "YResolution", "ResolutionUnit", "StripOffsets", "RowsPerStrip", "StripByteCounts", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "TransferFunction", "WhitePoint", "PrimaryChromaticities", "YCbCrCoefficients", "ReferenceBlackWhite", "DateTime", "ImageDescription", "Make", "Model", "Software", "Artist", "Copyright", "ExifVersion", "FlashpixVersion", "ColorSpace", "Gamma", "PixelXDimension", "PixelYDimension", "ComponentsConfiguration", "CompressedBitsPerPixel", "MakerNote", "UserComment", "RelatedSoundFile", "DateTimeOriginal", "DateTimeDigitized", "OffsetTime", "OffsetTimeOriginal", "OffsetTimeDigitized", "SubSecTime", "SubSecTimeOriginal", "SubSecTimeDigitized", "ExposureTime", "FNumber", "ExposureProgram", "SpectralSensitivity", "PhotographicSensitivity", "OECF", "SensitivityType", "StandardOutputSensitivity", "RecommendedExposureIndex", "ISOSpeed", "ISOSpeedLatitudeyyy", "ISOSpeedLatitudezzz", "ShutterSpeedValue", "ApertureValue", "BrightnessValue", "ExposureBiasValue", "MaxApertureValue", "SubjectDistance", "MeteringMode", "LightSource", "Flash", "SubjectArea", "FocalLength", "FlashEnergy", "SpatialFrequencyResponse", "FocalPlaneXResolution", "FocalPlaneYResolution", "FocalPlaneResolutionUnit", "SubjectLocation", "ExposureIndex", "SensingMethod", "FileSource", "SceneType", "CFAPattern", "CustomRendered", "ExposureMode", "WhiteBalance", "DigitalZoomRatio", "FocalLengthIn35mmFilm", "SceneCaptureType", "GainControl", "Contrast", "Saturation", "Sharpness", "DeviceSettingDescription", "SubjectDistanceRange", "ImageUniqueID", "CameraOwnerName", "BodySerialNumber", "LensSpecification", "LensMake", "LensModel", "LensSerialNumber", "GPSVersionID", "GPSLatitudeRef", "GPSLatitude", "GPSLongitudeRef", "GPSLongitude", "GPSAltitudeRef", "GPSAltitude", "GPSTimeStamp", "GPSSatellites", "GPSStatus", "GPSMeasureMode", "GPSDOP", "GPSSpeedRef", "GPSSpeed", "GPSTrackRef", "GPSTrack", "GPSImgDirectionRef", "GPSImgDirection", "GPSMapDatum", "GPSDestLatitudeRef", "GPSDestLatitude", "GPSDestLongitudeRef", "GPSDestLongitude", "GPSDestBearingRef", "GPSDestBearing", "GPSDestDistanceRef", "GPSDestDistance", "GPSProcessingMethod", "GPSAreaInformation", "GPSDateStamp", "GPSDifferential", "GPSHPositioningError", "InteroperabilityIndex", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation", "DNGVersion", "DefaultCropSize", "ThumbnailImage", "PreviewImageStart", "PreviewImageLength", "AspectFrame", "SensorBottomBorder", "SensorLeftBorder", "SensorRightBorder", "SensorTopBorder", "ISO", "JpgFromRaw", "Xmp", "NewSubfileType", "SubfileType");
    public static final List f = Arrays.asList("ImageWidth", "ImageLength", "PixelXDimension", "PixelYDimension", "Compression", "JPEGInterchangeFormat", "JPEGInterchangeFormatLength", "ThumbnailImageLength", "ThumbnailImageWidth", "ThumbnailOrientation");
    public final C4988j60 a;

    public Y50(C4988j60 c4988j60) {
        this.a = c4988j60;
    }

    public final void a(Y50 y50) {
        ArrayList arrayList = new ArrayList(e);
        arrayList.removeAll(f);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            String i = this.a.i(str);
            C4988j60 c4988j60 = y50.a;
            String i2 = c4988j60.i(str);
            if (i != null && !i.equals(i2)) {
                c4988j60.I(str, i);
            }
        }
    }

    public final int b() {
        switch (this.a.j(0, "Orientation")) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public final void c(int i) {
        int i2 = i % 90;
        C4988j60 c4988j60 = this.a;
        if (i2 != 0) {
            Locale locale = Locale.US;
            c4988j60.I("Orientation", String.valueOf(0));
            return;
        }
        int i3 = i % 360;
        int j = c4988j60.j(0, "Orientation");
        while (i3 < 0) {
            i3 += 90;
            switch (j) {
                case 2:
                    j = 5;
                    break;
                case 3:
                case 8:
                    j = 6;
                    break;
                case 4:
                    j = 7;
                    break;
                case 5:
                    j = 4;
                    break;
                case 6:
                    j = 1;
                    break;
                case 7:
                    j = 2;
                    break;
                default:
                    j = 8;
                    break;
            }
        }
        while (i3 > 0) {
            i3 -= 90;
            switch (j) {
                case 2:
                    j = 7;
                    break;
                case 3:
                    j = 8;
                    break;
                case 4:
                    j = 5;
                    break;
                case 5:
                    j = 2;
                    break;
                case 6:
                    j = 3;
                    break;
                case 7:
                    j = 4;
                    break;
                case 8:
                    j = 1;
                    break;
                default:
                    j = 6;
                    break;
            }
        }
        c4988j60.I("Orientation", String.valueOf(j));
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0114 A[Catch: all -> 0x0124, Exception -> 0x0127, TryCatch #19 {Exception -> 0x0127, all -> 0x0124, blocks: (B:60:0x0110, B:62:0x0114, B:64:0x0132, B:68:0x012a), top: B:59:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012a A[Catch: all -> 0x0124, Exception -> 0x0127, TryCatch #19 {Exception -> 0x0127, all -> 0x0124, blocks: (B:60:0x0110, B:62:0x0114, B:64:0x0132, B:68:0x012a), top: B:59:0x0110 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        FileOutputStream fileOutputStream;
        InputStream fileInputStream;
        Closeable closeable;
        FileOutputStream fileOutputStream2;
        InputStream fileInputStream2;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream3;
        Object obj;
        long currentTimeMillis = System.currentTimeMillis();
        C6866qc c6866qc = d;
        String i = AbstractC3830eU.i(currentTimeMillis, (SimpleDateFormat) c6866qc.get());
        C4988j60 c4988j60 = this.a;
        c4988j60.I("DateTime", i);
        try {
            c4988j60.I("SubSecTime", Long.toString(currentTimeMillis - ((SimpleDateFormat) c6866qc.get()).parse(i).getTime()));
        } catch (ParseException unused) {
        }
        int i2 = c4988j60.d;
        if (i2 != 4 && i2 != 13 && i2 != 14) {
            throw new IOException("ExifInterface only supports saving attributes on JPEG, PNG, or WebP formats.");
        }
        if (c4988j60.b == null && c4988j60.a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        int i3 = c4988j60.m;
        InputStream inputStream = null;
        c4988j60.l = (i3 == 6 || i3 == 7) ? c4988j60.t() : null;
        try {
            File createTempFile = File.createTempFile("temp", "tmp");
            if (c4988j60.a != null) {
                fileInputStream = new FileInputStream(c4988j60.a);
            } else {
                Os.lseek(c4988j60.b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(c4988j60.b);
            }
            try {
                fileOutputStream = new FileOutputStream(createTempFile);
                try {
                    C4988j60.f(fileInputStream, fileOutputStream);
                    C4988j60.c(fileInputStream);
                    C4988j60.c(fileOutputStream);
                    try {
                        try {
                            try {
                                fileInputStream3 = new FileInputStream(createTempFile);
                                try {
                                    if (c4988j60.a != null) {
                                        fileOutputStream2 = new FileOutputStream(c4988j60.a);
                                    } else {
                                        Os.lseek(c4988j60.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream2 = new FileOutputStream(c4988j60.b);
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    fileOutputStream2 = null;
                                    obj = null;
                                }
                            } catch (Throwable th) {
                                th = th;
                                closeable = null;
                                C4988j60.c(inputStream);
                                C4988j60.c(closeable);
                                if (0 == 0) {
                                    createTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e3) {
                            e = e3;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                        try {
                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                            try {
                                int i4 = c4988j60.d;
                                if (i4 == 4) {
                                    c4988j60.F(bufferedInputStream, bufferedOutputStream);
                                } else if (i4 == 13) {
                                    c4988j60.G(bufferedInputStream, bufferedOutputStream);
                                } else if (i4 == 14) {
                                    c4988j60.H(bufferedInputStream, bufferedOutputStream);
                                }
                                C4988j60.c(bufferedInputStream);
                                C4988j60.c(bufferedOutputStream);
                                createTempFile.delete();
                                c4988j60.l = null;
                            } catch (Exception e4) {
                                e = e4;
                                inputStream = fileInputStream3;
                                try {
                                    try {
                                        fileInputStream2 = new FileInputStream(createTempFile);
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                }
                                try {
                                    if (c4988j60.a != null) {
                                        Os.lseek(c4988j60.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(c4988j60.b);
                                    } else {
                                        fileOutputStream3 = new FileOutputStream(c4988j60.a);
                                    }
                                    fileOutputStream2 = fileOutputStream3;
                                    C4988j60.f(fileInputStream2, fileOutputStream2);
                                    C4988j60.c(fileInputStream2);
                                    C4988j60.c(fileOutputStream2);
                                    throw new IOException("Failed to save new file", e);
                                } catch (Exception e6) {
                                    e = e6;
                                    inputStream = fileInputStream2;
                                    throw new IOException("Failed to save new file. Original file is stored in " + createTempFile.getAbsolutePath(), e);
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = fileInputStream2;
                                    C4988j60.c(inputStream);
                                    C4988j60.c(fileOutputStream2);
                                    throw th;
                                }
                            }
                        } catch (Exception e7) {
                            e = e7;
                        } catch (Throwable th5) {
                            th = th5;
                            closeable = null;
                            inputStream = bufferedInputStream;
                            C4988j60.c(inputStream);
                            C4988j60.c(closeable);
                            if (0 == 0) {
                            }
                            throw th;
                        }
                    } catch (Exception e8) {
                        e = e8;
                        obj = null;
                        inputStream = fileInputStream3;
                        fileInputStream2 = new FileInputStream(createTempFile);
                        if (c4988j60.a != null) {
                        }
                        fileOutputStream2 = fileOutputStream3;
                        C4988j60.f(fileInputStream2, fileOutputStream2);
                        C4988j60.c(fileInputStream2);
                        C4988j60.c(fileOutputStream2);
                        throw new IOException("Failed to save new file", e);
                    }
                } catch (Exception e9) {
                    e = e9;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th6) {
                        th = th6;
                        C4988j60.c(inputStream);
                        C4988j60.c(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    inputStream = fileInputStream;
                    C4988j60.c(inputStream);
                    C4988j60.c(fileOutputStream);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                fileOutputStream = null;
            } catch (Throwable th8) {
                th = th8;
                fileOutputStream = null;
            }
        } catch (Exception e11) {
            e = e11;
            fileOutputStream = null;
        } catch (Throwable th9) {
            th = th9;
            fileOutputStream = null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(30:1|(1:130)(1:7)|8|(1:10)(1:129)|11|(24:16|17|18|(2:20|21)|22|(1:123)(3:25|(1:27)(1:122)|28)|29|(15:118|119|32|(1:34)|35|(11:102|(1:104)(1:(1:108)(12:109|(11:113|114|112|(1:40)(8:(1:67)|68|(1:70)|71|(2:73|(2:75|(7:77|(5:81|82|(3:84|(1:86)(1:88)|87)|89|90)|91|82|(0)|89|90)(7:92|(5:94|82|(0)|89|90)|91|82|(0)|89|90))(7:95|(5:97|82|(0)|89|90)|91|82|(0)|89|90))|98|(1:100)|101)|41|(6:62|63|44|(3:46|(5:49|50|(3:53|55|51)|56|57)|48)|59|60)|43|44|(0)|59|60)|111|112|(0)(0)|41|(0)|43|44|(0)|59|60))|105|(0)(0)|41|(0)|43|44|(0)|59|60)|38|(0)(0)|41|(0)|43|44|(0)|59|60)|31|32|(0)|35|(0)|102|(0)(0)|105|(0)(0)|41|(0)|43|44|(0)|59|60)|128|18|(0)|22|(0)|123|29|(0)|31|32|(0)|35|(0)|102|(0)(0)|105|(0)(0)|41|(0)|43|44|(0)|59|60) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00e8 A[Catch: ParseException -> 0x00e0, TRY_ENTER, TryCatch #0 {ParseException -> 0x00e0, blocks: (B:104:0x00e8, B:108:0x0102), top: B:102:0x00e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0198  */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        double[] dArr;
        C4237g60 k;
        double d2;
        Locale locale;
        double d3;
        C4237g60 k2;
        double g;
        String i;
        String i2;
        String i3;
        Boolean bool;
        long time;
        Object obj;
        long j;
        long time2;
        Integer num;
        Integer num2;
        Object obj2;
        Location location;
        char c2;
        String i4;
        long time3;
        Locale locale2 = Locale.ENGLISH;
        C4988j60 c4988j60 = this.a;
        Integer valueOf = Integer.valueOf(c4988j60.j(0, "ImageWidth"));
        Integer valueOf2 = Integer.valueOf(c4988j60.j(0, "ImageLength"));
        Integer valueOf3 = Integer.valueOf(b());
        int j2 = c4988j60.j(0, "Orientation");
        ?? valueOf4 = Boolean.valueOf(j2 == 4 || j2 == 5 || j2 == 7);
        Boolean valueOf5 = Boolean.valueOf(c4988j60.j(0, "Orientation") == 2);
        String i5 = c4988j60.i("GPSProcessingMethod");
        String i6 = c4988j60.i("GPSLatitude");
        String i7 = c4988j60.i("GPSLatitudeRef");
        String i8 = c4988j60.i("GPSLongitude");
        String i9 = c4988j60.i("GPSLongitudeRef");
        if (i6 != null && i7 != null && i8 != null && i9 != null) {
            try {
                dArr = new double[]{C4988j60.d(i6, i7), C4988j60.d(i8, i9)};
            } catch (IllegalArgumentException unused) {
            }
            k = c4988j60.k("GPSAltitude");
            d2 = -1.0d;
            if (k != null) {
                try {
                    d2 = k.g(c4988j60.g);
                } catch (NumberFormatException unused2) {
                }
            }
            int j3 = c4988j60.j(-1, "GPSAltitudeRef");
            if (d2 >= 0.0d || j3 < 0) {
                locale = locale2;
                d3 = 0.0d;
            } else {
                locale = locale2;
                d3 = d2 * (j3 == 1 ? -1 : 1);
            }
            k2 = c4988j60.k("GPSSpeed");
            if (k2 != null) {
                try {
                    g = k2.g(c4988j60.g);
                } catch (NumberFormatException unused3) {
                }
                i = c4988j60.i("GPSSpeedRef");
                if (i == null) {
                    i = "K";
                }
                i2 = c4988j60.i("GPSDateStamp");
                i3 = c4988j60.i("GPSTimeStamp");
                C6866qc c6866qc = d;
                long j4 = -1;
                if (i2 == null || i3 != null) {
                    if (i3 == null) {
                        time2 = ((SimpleDateFormat) b.get()).parse(i2).getTime();
                    } else {
                        if (i2 != null) {
                            bool = valueOf5;
                            String j5 = AbstractC3830eU.j(i2, " ", i3);
                            if (j5 != null) {
                                try {
                                    time = ((SimpleDateFormat) c6866qc.get()).parse(j5).getTime();
                                } catch (ParseException unused4) {
                                }
                                obj = valueOf4;
                                j = time;
                                if (dArr != null) {
                                    obj2 = obj;
                                    num2 = valueOf3;
                                    location = null;
                                    num = valueOf2;
                                } else {
                                    if (i5 == null) {
                                        i5 = "Y50";
                                    }
                                    Location location2 = new Location(i5);
                                    num = valueOf2;
                                    num2 = valueOf3;
                                    location2.setLatitude(dArr[0]);
                                    obj2 = obj;
                                    location2.setLongitude(dArr[1]);
                                    if (d3 != 0.0d) {
                                        location2.setAltitude(d3);
                                    }
                                    if (g != 0.0d) {
                                        int hashCode = i.hashCode();
                                        if (hashCode == 75) {
                                            if (i.equals("K")) {
                                                c2 = 2;
                                                if (c2 != 0) {
                                                }
                                                location2.setSpeed((float) (g / 2.23694d));
                                            }
                                            c2 = 65535;
                                            if (c2 != 0) {
                                            }
                                            location2.setSpeed((float) (g / 2.23694d));
                                        } else if (hashCode != 77) {
                                            if (hashCode == 78 && i.equals("N")) {
                                                c2 = 1;
                                                if (c2 != 0) {
                                                    g *= c2 != 1 ? 0.621371d : 1.15078d;
                                                }
                                                location2.setSpeed((float) (g / 2.23694d));
                                            }
                                            c2 = 65535;
                                            if (c2 != 0) {
                                            }
                                            location2.setSpeed((float) (g / 2.23694d));
                                        } else {
                                            if (i.equals("M")) {
                                                c2 = 0;
                                                if (c2 != 0) {
                                                }
                                                location2.setSpeed((float) (g / 2.23694d));
                                            }
                                            c2 = 65535;
                                            if (c2 != 0) {
                                            }
                                            location2.setSpeed((float) (g / 2.23694d));
                                        }
                                    }
                                    if (j != -1) {
                                        location2.setTime(j);
                                    }
                                    location = location2;
                                }
                                i4 = c4988j60.i("DateTimeOriginal");
                                if (i4 != null) {
                                    try {
                                        time3 = ((SimpleDateFormat) c6866qc.get()).parse(i4).getTime();
                                    } catch (ParseException unused5) {
                                    }
                                    if (time3 != -1) {
                                        String i10 = c4988j60.i("SubSecTimeOriginal");
                                        if (i10 != null) {
                                            try {
                                                long parseLong = Long.parseLong(i10);
                                                while (parseLong > 1000) {
                                                    parseLong /= 10;
                                                }
                                                time3 += parseLong;
                                            } catch (NumberFormatException unused6) {
                                            }
                                        }
                                        j4 = time3;
                                    }
                                    return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", valueOf, num, num2, obj2, bool, location, Long.valueOf(j4), c4988j60.i("ImageDescription"));
                                }
                                time3 = -1;
                                if (time3 != -1) {
                                }
                                return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", valueOf, num, num2, obj2, bool, location, Long.valueOf(j4), c4988j60.i("ImageDescription"));
                            }
                            time = -1;
                            obj = valueOf4;
                            j = time;
                            if (dArr != null) {
                            }
                            i4 = c4988j60.i("DateTimeOriginal");
                            if (i4 != null) {
                            }
                            time3 = -1;
                            if (time3 != -1) {
                            }
                            return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", valueOf, num, num2, obj2, bool, location, Long.valueOf(j4), c4988j60.i("ImageDescription"));
                        }
                        time2 = ((SimpleDateFormat) c.get()).parse(i3).getTime();
                    }
                    obj = valueOf4;
                    long j6 = time2;
                    bool = valueOf5;
                    valueOf4 = j6;
                    j = valueOf4;
                    if (dArr != null) {
                    }
                    i4 = c4988j60.i("DateTimeOriginal");
                    if (i4 != null) {
                    }
                    time3 = -1;
                    if (time3 != -1) {
                    }
                    return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", valueOf, num, num2, obj2, bool, location, Long.valueOf(j4), c4988j60.i("ImageDescription"));
                }
                obj = valueOf4;
                bool = valueOf5;
                j = -1;
                if (dArr != null) {
                }
                i4 = c4988j60.i("DateTimeOriginal");
                if (i4 != null) {
                }
                time3 = -1;
                if (time3 != -1) {
                }
                return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", valueOf, num, num2, obj2, bool, location, Long.valueOf(j4), c4988j60.i("ImageDescription"));
            }
            g = 0.0d;
            i = c4988j60.i("GPSSpeedRef");
            if (i == null) {
            }
            i2 = c4988j60.i("GPSDateStamp");
            i3 = c4988j60.i("GPSTimeStamp");
            C6866qc c6866qc2 = d;
            long j42 = -1;
            if (i2 == null) {
            }
            if (i3 == null) {
            }
            obj = valueOf4;
            long j62 = time2;
            bool = valueOf5;
            valueOf4 = j62;
            j = valueOf4;
            if (dArr != null) {
            }
            i4 = c4988j60.i("DateTimeOriginal");
            if (i4 != null) {
            }
            time3 = -1;
            if (time3 != -1) {
            }
            return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", valueOf, num, num2, obj2, bool, location, Long.valueOf(j42), c4988j60.i("ImageDescription"));
        }
        dArr = null;
        k = c4988j60.k("GPSAltitude");
        d2 = -1.0d;
        if (k != null) {
        }
        int j32 = c4988j60.j(-1, "GPSAltitudeRef");
        if (d2 >= 0.0d) {
        }
        locale = locale2;
        d3 = 0.0d;
        k2 = c4988j60.k("GPSSpeed");
        if (k2 != null) {
        }
        g = 0.0d;
        i = c4988j60.i("GPSSpeedRef");
        if (i == null) {
        }
        i2 = c4988j60.i("GPSDateStamp");
        i3 = c4988j60.i("GPSTimeStamp");
        C6866qc c6866qc22 = d;
        long j422 = -1;
        if (i2 == null) {
        }
        if (i3 == null) {
        }
        obj = valueOf4;
        long j622 = time2;
        bool = valueOf5;
        valueOf4 = j622;
        j = valueOf4;
        if (dArr != null) {
        }
        i4 = c4988j60.i("DateTimeOriginal");
        if (i4 != null) {
        }
        time3 = -1;
        if (time3 != -1) {
        }
        return String.format(locale, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", valueOf, num, num2, obj2, bool, location, Long.valueOf(j422), c4988j60.i("ImageDescription"));
    }
}
