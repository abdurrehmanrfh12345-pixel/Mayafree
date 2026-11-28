package defpackage;

import android.util.Range;
import android.util.Rational;
import androidx.security.crypto.MasterKey;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* renamed from: Fu2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0605Fu2 {
    public static final HashMap a;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        HashMap hashMap2 = new HashMap();
        C2437Xl c2437Xl = C2437Xl.d;
        hashMap2.put(1, c2437Xl);
        C2437Xl c2437Xl2 = C2437Xl.f;
        hashMap2.put(2, c2437Xl2);
        C2437Xl c2437Xl3 = C2437Xl.g;
        hashMap2.put(4096, c2437Xl3);
        hashMap2.put(8192, c2437Xl3);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(1, c2437Xl);
        hashMap3.put(2, c2437Xl2);
        hashMap3.put(4096, c2437Xl3);
        hashMap3.put(8192, c2437Xl3);
        HashMap hashMap4 = new HashMap();
        hashMap4.put(1, c2437Xl);
        hashMap4.put(4, c2437Xl2);
        hashMap4.put(4096, c2437Xl3);
        hashMap4.put(16384, c2437Xl3);
        hashMap4.put(2, c2437Xl);
        hashMap4.put(8, c2437Xl2);
        hashMap4.put(8192, c2437Xl3);
        hashMap4.put(32768, c2437Xl3);
        HashMap hashMap5 = new HashMap();
        hashMap5.put(Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE), c2437Xl2);
        hashMap5.put(512, C2437Xl.e);
        hashMap.put("video/hevc", hashMap2);
        hashMap.put("video/av01", hashMap3);
        hashMap.put("video/x-vnd.on2.vp9", hashMap4);
        hashMap.put("video/dolby-vision", hashMap5);
    }

    public static C2437Xl a(int i, String str) {
        C2437Xl c2437Xl;
        Map map = (Map) a.get(str);
        if (map != null && (c2437Xl = (C2437Xl) map.get(Integer.valueOf(i))) != null) {
            return c2437Xl;
        }
        String.format("Unsupported mime type %s or profile level %d. Data space is unspecified.", str, Integer.valueOf(i));
        return C2437Xl.d;
    }

    public static C2541Yl b(C7401sl c7401sl, V10 v10, C2900am c2900am) {
        AbstractC9082zT2.h("Dynamic range must be a fully specified dynamic range [provided dynamic range: " + v10 + "]", v10.b());
        int i = c7401sl.c;
        String str = "video/avc";
        String str2 = i != 1 ? "video/avc" : "video/x-vnd.on2.vp8";
        int i2 = v10.a;
        if (c2900am != null) {
            Set set = (Set) Y10.b.get(Integer.valueOf(i2));
            if (set == null) {
                set = Collections.emptySet();
            }
            Set set2 = (Set) Y10.a.get(Integer.valueOf(v10.b));
            if (set2 == null) {
                set2 = Collections.emptySet();
            }
            for (C3898el c3898el : c2900am.d) {
                if (set.contains(Integer.valueOf(c3898el.j)) && set2.contains(Integer.valueOf(c3898el.h))) {
                    String str3 = c3898el.b;
                    if (!str2.equals(str3)) {
                        if (i == -1) {
                            v10.toString();
                        }
                    }
                    str2 = str3;
                    break;
                }
            }
        }
        c3898el = null;
        if (c3898el == null) {
            if (i == -1) {
                if (i2 != 1) {
                    if (i2 == 3 || i2 == 4 || i2 == 5) {
                        str = "video/hevc";
                    } else {
                        if (i2 != 6) {
                            throw new UnsupportedOperationException("Unsupported dynamic range: " + v10 + "\nNo supported default mime type available.");
                        }
                        str = "video/dolby-vision";
                    }
                }
                str2 = str;
            }
            if (c2900am == null) {
                v10.toString();
            } else {
                v10.toString();
            }
        }
        if (str2 != null) {
            return new C2541Yl(str2, -1, c3898el != null ? c3898el : null);
        }
        throw new NullPointerException("Null mimeType");
    }

    public static int c(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, Range range) {
        Rational rational = new Rational(i2, i3);
        Rational rational2 = new Rational(i4, i5);
        Rational rational3 = new Rational(i6, i7);
        int doubleValue = (int) (new Rational(i8, i9).doubleValue() * rational3.doubleValue() * rational2.doubleValue() * rational.doubleValue() * i);
        if (YZ2.a(3, "VideoConfigUtil")) {
            String.format("Base Bitrate(%dbps) * Bit Depth Ratio (%d / %d) * Frame Rate Ratio(%d / %d) * Width Ratio(%d / %d) * Height Ratio(%d / %d) = %d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(doubleValue));
        }
        if (C2645Zl.f.equals(range)) {
            return doubleValue;
        }
        Integer num = (Integer) range.clamp(Integer.valueOf(doubleValue));
        int intValue = num.intValue();
        if (YZ2.a(3, "VideoConfigUtil")) {
            String.format("\nClamped to range %s -> %dbps", range, num);
        }
        return intValue;
    }
}
