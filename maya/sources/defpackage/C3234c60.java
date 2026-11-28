package defpackage;

import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: c60, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3234c60 {
    public static final Pattern c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final Pattern e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    public static final ArrayList f;
    public final ArrayList a;
    public final ByteOrder b;

    static {
        C2733a60 c2733a60 = new C2733a60(0);
        c2733a60.b = 0;
        f = Collections.list(c2733a60);
    }

    public C3234c60(ByteOrder byteOrder) {
        C2733a60 c2733a60 = new C2733a60(1);
        c2733a60.b = 0;
        this.a = Collections.list(c2733a60);
        this.b = byteOrder;
    }

    public static Pair a(String str) {
        if (str.contains(",")) {
            String[] split = str.split(",", -1);
            Pair a = a(split[0]);
            if (((Integer) a.first).intValue() == 2) {
                return a;
            }
            for (int i = 1; i < split.length; i++) {
                Pair a2 = a(split[i]);
                int intValue = (((Integer) a2.first).equals(a.first) || ((Integer) a2.second).equals(a.first)) ? ((Integer) a.first).intValue() : -1;
                int intValue2 = (((Integer) a.second).intValue() == -1 || !(((Integer) a2.first).equals(a.second) || ((Integer) a2.second).equals(a.second))) ? -1 : ((Integer) a.second).intValue();
                if (intValue == -1 && intValue2 == -1) {
                    return new Pair(2, -1);
                }
                if (intValue == -1) {
                    a = new Pair(Integer.valueOf(intValue2), -1);
                } else if (intValue2 == -1) {
                    a = new Pair(Integer.valueOf(intValue), -1);
                }
            }
            return a;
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

    public final void b(String str, String str2, ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return;
            }
        }
        c(str, str2, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x013b, code lost:
    
        if (r12 != r7) goto L40;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:48:0x0145. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(String str, String str2, List list) {
        char c2;
        int i;
        int i2;
        int i3;
        Z50 z50;
        String str3 = str;
        String str4 = str2;
        int i4 = 0;
        int i5 = 1;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && str4 != null) {
            boolean find = d.matcher(str4).find();
            boolean find2 = e.matcher(str4).find();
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
        char c3 = 3;
        int i6 = 2;
        if (str4 != null && C3485d60.e.contains(str3)) {
            if (str3.equals("GPSTimeStamp")) {
                Matcher matcher = c.matcher(str4);
                if (!matcher.find()) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                String group = matcher.group(1);
                group.getClass();
                sb.append(Integer.parseInt(group));
                sb.append("/1,");
                String group2 = matcher.group(2);
                group2.getClass();
                sb.append(Integer.parseInt(group2));
                sb.append("/1,");
                String group3 = matcher.group(3);
                group3.getClass();
                sb.append(Integer.parseInt(group3));
                sb.append("/1");
                str4 = sb.toString();
            } else {
                try {
                    str4 = ((long) (Double.parseDouble(str4) * 10000.0d)) + "/10000";
                } catch (NumberFormatException unused) {
                    return;
                }
            }
        }
        int i7 = 0;
        while (true) {
            C5489l60[] c5489l60Arr = C3485d60.c;
            if (i7 >= 4) {
                return;
            }
            C5489l60 c5489l60 = (C5489l60) ((HashMap) f.get(i7)).get(str3);
            if (c5489l60 != null) {
                if (str4 == null) {
                    ((Map) list.get(i7)).remove(str3);
                } else {
                    Pair a = a(str4);
                    int intValue = ((Integer) a.first).intValue();
                    int i8 = -1;
                    int i9 = c5489l60.c;
                    if (i9 != intValue && i9 != ((Integer) a.second).intValue()) {
                        int i10 = c5489l60.d;
                        if (i10 != -1 && (i10 == ((Integer) a.first).intValue() || i10 == ((Integer) a.second).intValue())) {
                            i9 = i10;
                        } else if (i9 != i5) {
                            if (i9 != 7) {
                            }
                        }
                    }
                    String str5 = "/";
                    ByteOrder byteOrder = this.b;
                    switch (i9) {
                        case 1:
                            c2 = c3;
                            i = i6;
                            Map map = (Map) list.get(i7);
                            Charset charset = Z50.d;
                            i2 = 1;
                            if (str4.length() == 1) {
                                i3 = 0;
                                if (str4.charAt(0) >= '0' && str4.charAt(0) <= '1') {
                                    z50 = new Z50(new byte[]{(byte) (str4.charAt(0) - '0')}, 1, 1);
                                    map.put(str3, z50);
                                    break;
                                }
                            } else {
                                i3 = 0;
                            }
                            byte[] bytes = str4.getBytes(Z50.d);
                            z50 = new Z50(bytes, 1, bytes.length);
                            map.put(str3, z50);
                            break;
                        case 2:
                        case 7:
                            c2 = c3;
                            Map map2 = (Map) list.get(i7);
                            Charset charset2 = Z50.d;
                            byte[] bytes2 = str4.concat("\u0000").getBytes(Z50.d);
                            i = 2;
                            map2.put(str3, new Z50(bytes2, 2, bytes2.length));
                            i3 = 0;
                            i2 = 1;
                            break;
                        case 3:
                            String[] split = str4.split(",", -1);
                            int length = split.length;
                            int[] iArr = new int[length];
                            for (int i11 = 0; i11 < split.length; i11++) {
                                iArr[i11] = Integer.parseInt(split[i11]);
                            }
                            Map map3 = (Map) list.get(i7);
                            ByteBuffer wrap = ByteBuffer.wrap(new byte[Z50.f[3] * length]);
                            wrap.order(byteOrder);
                            for (int i12 = 0; i12 < length; i12++) {
                                wrap.putShort((short) iArr[i12]);
                            }
                            c2 = 3;
                            map3.put(str3, new Z50(wrap.array(), 3, length));
                            i3 = 0;
                            i2 = 1;
                            i = 2;
                            break;
                        case 4:
                            String[] split2 = str4.split(",", -1);
                            long[] jArr = new long[split2.length];
                            for (int i13 = 0; i13 < split2.length; i13++) {
                                jArr[i13] = Long.parseLong(split2[i13]);
                            }
                            ((Map) list.get(i7)).put(str3, Z50.b(jArr, byteOrder));
                            i3 = 0;
                            i2 = 1;
                            c2 = 3;
                            i = 2;
                            break;
                        case 5:
                            int i14 = -1;
                            String[] split3 = str4.split(",", -1);
                            int length2 = split3.length;
                            C3230c50[] c3230c50Arr = new C3230c50[length2];
                            int i15 = 0;
                            while (i15 < split3.length) {
                                String[] split4 = split3[i15].split(str5, i14);
                                c3230c50Arr[i15] = new C3230c50((long) Double.parseDouble(split4[0]), (long) Double.parseDouble(split4[1]));
                                i15++;
                                i14 = -1;
                                str5 = str5;
                            }
                            Map map4 = (Map) list.get(i7);
                            ByteBuffer wrap2 = ByteBuffer.wrap(new byte[Z50.f[5] * length2]);
                            wrap2.order(byteOrder);
                            for (int i16 = 0; i16 < length2; i16++) {
                                C3230c50 c3230c50 = c3230c50Arr[i16];
                                wrap2.putInt((int) c3230c50.b);
                                wrap2.putInt((int) c3230c50.c);
                            }
                            map4.put(str3, new Z50(wrap2.array(), 5, length2));
                            i3 = 0;
                            i2 = 1;
                            c2 = 3;
                            i = 2;
                            break;
                        case 9:
                            String[] split5 = str4.split(",", -1);
                            int length3 = split5.length;
                            int[] iArr2 = new int[length3];
                            for (int i17 = 0; i17 < split5.length; i17++) {
                                iArr2[i17] = Integer.parseInt(split5[i17]);
                            }
                            Map map5 = (Map) list.get(i7);
                            ByteBuffer wrap3 = ByteBuffer.wrap(new byte[Z50.f[9] * length3]);
                            wrap3.order(byteOrder);
                            for (int i18 = 0; i18 < length3; i18++) {
                                wrap3.putInt(iArr2[i18]);
                            }
                            map5.put(str3, new Z50(wrap3.array(), 9, length3));
                            i3 = 0;
                            i2 = 1;
                            c2 = 3;
                            i = 2;
                            break;
                        case 10:
                            String[] split6 = str4.split(",", -1);
                            int length4 = split6.length;
                            C3230c50[] c3230c50Arr2 = new C3230c50[length4];
                            int i19 = i4;
                            while (i19 < split6.length) {
                                String[] split7 = split6[i19].split("/", i8);
                                C3230c50[] c3230c50Arr3 = c3230c50Arr2;
                                c3230c50Arr3[i19] = new C3230c50((long) Double.parseDouble(split7[i4]), (long) Double.parseDouble(split7[i5]));
                                i19++;
                                i5 = 1;
                                c3230c50Arr2 = c3230c50Arr3;
                                i4 = 0;
                                i8 = -1;
                            }
                            C3230c50[] c3230c50Arr4 = c3230c50Arr2;
                            Map map6 = (Map) list.get(i7);
                            ByteBuffer wrap4 = ByteBuffer.wrap(new byte[Z50.f[10] * length4]);
                            wrap4.order(byteOrder);
                            for (int i20 = 0; i20 < length4; i20++) {
                                C3230c50 c3230c502 = c3230c50Arr4[i20];
                                wrap4.putInt((int) c3230c502.b);
                                wrap4.putInt((int) c3230c502.c);
                            }
                            map6.put(str3, new Z50(wrap4.array(), 10, length4));
                            i3 = 0;
                            i2 = 1;
                            c2 = 3;
                            i = 2;
                            break;
                        case 12:
                            String[] split8 = str4.split(",", -1);
                            int length5 = split8.length;
                            double[] dArr = new double[length5];
                            for (int i21 = i4; i21 < split8.length; i21 += i5) {
                                dArr[i21] = Double.parseDouble(split8[i21]);
                            }
                            Map map7 = (Map) list.get(i7);
                            ByteBuffer wrap5 = ByteBuffer.wrap(new byte[Z50.f[12] * length5]);
                            wrap5.order(byteOrder);
                            for (int i22 = i4; i22 < length5; i22 += i5) {
                                wrap5.putDouble(dArr[i22]);
                            }
                            map7.put(str3, new Z50(wrap5.array(), 12, length5));
                            i2 = i5;
                            c2 = 3;
                            i = 2;
                            i3 = i4;
                            break;
                    }
                    i7 += i2;
                    i4 = i3;
                    i5 = i2;
                    c3 = c2;
                    i6 = i;
                }
            }
            c2 = c3;
            i = i6;
            i2 = i5;
            i3 = i4;
            i7 += i2;
            i4 = i3;
            i5 = i2;
            c3 = c2;
            i6 = i;
        }
    }

    public final void d(int i) {
        c("Orientation", String.valueOf(i != 0 ? i != 90 ? i != 180 ? i != 270 ? 0 : 8 : 3 : 6 : 1), this.a);
    }
}
