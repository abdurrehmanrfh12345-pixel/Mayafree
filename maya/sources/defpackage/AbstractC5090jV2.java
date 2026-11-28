package defpackage;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Build;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: jV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5090jV2 {
    public static boolean a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : listFiles) {
            z = a(file2) && z;
        }
        return z;
    }

    public static String b(String str, JSONObject jSONObject) {
        List<String> j0 = SK.j0(XT1.m(XT1.d(jSONObject.keys())));
        StringBuilder sb = new StringBuilder(str);
        sb.append('|');
        for (String str2 : j0) {
            sb.append(str2);
            sb.append('=');
            Object opt = jSONObject.opt(str2);
            String obj = opt != null ? opt.toString() : null;
            if (obj == null) {
                obj = "";
            }
            sb.append(AbstractC1564Pa2.s0(obj).toString());
            sb.append((char) 1);
        }
        return sb.toString();
    }

    public static byte[] c(InterfaceC7188ru0 interfaceC7188ru0, Rect rect, int i, int i2) {
        if (interfaceC7188ru0.h() != 35) {
            throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + interfaceC7188ru0.h());
        }
        CP cp = interfaceC7188ru0.k()[0];
        CP cp2 = interfaceC7188ru0.k()[1];
        CP cp3 = interfaceC7188ru0.k()[2];
        ByteBuffer r = cp.r();
        ByteBuffer r2 = cp2.r();
        ByteBuffer r3 = cp3.r();
        r.rewind();
        r2.rewind();
        r3.rewind();
        int remaining = r.remaining();
        byte[] bArr = new byte[((interfaceC7188ru0.a() * interfaceC7188ru0.b()) / 2) + remaining];
        int i3 = 0;
        for (int i4 = 0; i4 < interfaceC7188ru0.a(); i4++) {
            r.get(bArr, i3, interfaceC7188ru0.b());
            i3 += interfaceC7188ru0.b();
            r.position(Math.min(remaining, cp.w() + (r.position() - interfaceC7188ru0.b())));
        }
        int a = interfaceC7188ru0.a() / 2;
        int b = interfaceC7188ru0.b() / 2;
        int w = cp3.w();
        int w2 = cp2.w();
        int v = cp3.v();
        int v2 = cp2.v();
        byte[] bArr2 = new byte[w];
        byte[] bArr3 = new byte[w2];
        for (int i5 = 0; i5 < a; i5++) {
            r3.get(bArr2, 0, Math.min(w, r3.remaining()));
            r2.get(bArr3, 0, Math.min(w2, r2.remaining()));
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < b; i8++) {
                int i9 = i3 + 1;
                bArr[i3] = bArr2[i6];
                i3 += 2;
                bArr[i9] = bArr3[i7];
                i6 += v;
                i7 += v2;
            }
        }
        YuvImage yuvImage = new YuvImage(bArr, 17, interfaceC7188ru0.b(), interfaceC7188ru0.a(), null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C5489l60[] c5489l60Arr = C3485d60.c;
        C3234c60 c3234c60 = new C3234c60(ByteOrder.BIG_ENDIAN);
        String valueOf = String.valueOf(1);
        ArrayList arrayList = c3234c60.a;
        c3234c60.c("Orientation", valueOf, arrayList);
        c3234c60.c("XResolution", "72/1", arrayList);
        c3234c60.c("YResolution", "72/1", arrayList);
        c3234c60.c("ResolutionUnit", String.valueOf(2), arrayList);
        c3234c60.c("YCbCrPositioning", String.valueOf(1), arrayList);
        c3234c60.c("Make", Build.MANUFACTURER, arrayList);
        c3234c60.c("Model", Build.MODEL, arrayList);
        if (interfaceC7188ru0.p() != null) {
            interfaceC7188ru0.p().c(c3234c60);
        }
        c3234c60.d(i2);
        c3234c60.c("ImageWidth", String.valueOf(interfaceC7188ru0.b()), arrayList);
        c3234c60.c("ImageLength", String.valueOf(interfaceC7188ru0.a()), arrayList);
        ArrayList list = Collections.list(new C2984b60(c3234c60));
        if (!((Map) list.get(1)).isEmpty()) {
            c3234c60.b("ExposureProgram", String.valueOf(0), list);
            c3234c60.b("ExifVersion", "0230", list);
            c3234c60.b("ComponentsConfiguration", "1,2,3,0", list);
            c3234c60.b("MeteringMode", String.valueOf(0), list);
            c3234c60.b("LightSource", String.valueOf(0), list);
            c3234c60.b("FlashpixVersion", "0100", list);
            c3234c60.b("FocalPlaneResolutionUnit", String.valueOf(2), list);
            c3234c60.b("FileSource", String.valueOf(3), list);
            c3234c60.b("SceneType", String.valueOf(1), list);
            c3234c60.b("CustomRendered", String.valueOf(0), list);
            c3234c60.b("SceneCaptureType", String.valueOf(0), list);
            c3234c60.b("Contrast", String.valueOf(0), list);
            c3234c60.b("Saturation", String.valueOf(0), list);
            c3234c60.b("Sharpness", String.valueOf(0), list);
        }
        if (!((Map) list.get(2)).isEmpty()) {
            c3234c60.b("GPSVersionID", "2300", list);
            c3234c60.b("GPSSpeedRef", "K", list);
            c3234c60.b("GPSTrackRef", "T", list);
            c3234c60.b("GPSImgDirectionRef", "T", list);
            c3234c60.b("GPSDestBearingRef", "T", list);
            c3234c60.b("GPSDestDistanceRef", "K", list);
        }
        if (yuvImage.compressToJpeg(rect == null ? new Rect(0, 0, interfaceC7188ru0.b(), interfaceC7188ru0.a()) : rect, i, new C5239k60(byteArrayOutputStream, new C3485d60(c3234c60.b, list)))) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new Exception("YuvImage failed to encode jpeg.");
    }

    public static void d(int i, int i2) {
        String d;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                d = AbstractC5591lV2.d("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(AbstractC4244g8.j("negative size: ", i2));
                }
                d = AbstractC5591lV2.d("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(d);
        }
    }

    public static void e(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? f(i, "start index", i3) : (i2 < 0 || i2 > i3) ? f(i2, "end index", i3) : AbstractC5591lV2.d("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static String f(int i, String str, int i2) {
        if (i < 0) {
            return AbstractC5591lV2.d("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return AbstractC5591lV2.d("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("negative size: ", i2));
    }
}
