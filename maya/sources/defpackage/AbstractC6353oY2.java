package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: oY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6353oY2 {
    public static AbstractC5759mB0 a(boolean z, boolean z2, int i, boolean z3, boolean z4, C5008jB0 c5008jB0, String str, long j) {
        if (c5008jB0 != null && TX2.b(c5008jB0.b, str)) {
            long j2 = j - c5008jB0.c;
            if (0 <= j2 && j2 < 86400000) {
                return new C5259kB0(c5008jB0.a);
            }
        }
        C5509lB0 c5509lB0 = C5509lB0.a;
        if (z) {
            return c5509lB0;
        }
        EnumC4759iB0 enumC4759iB0 = EnumC4759iB0.MISSING;
        if (!z3) {
            return z4 ? c5509lB0 : new C5259kB0(enumC4759iB0);
        }
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return z2 ? c5509lB0 : new C5259kB0(enumC4759iB0);
        }
        if (C == 1 || C == 2) {
            return c5509lB0;
        }
        if (C == 3) {
            return new C5259kB0(EnumC4759iB0.SERVER_HAS_NONE);
        }
        throw new RuntimeException();
    }

    public static C6522pE1 b(C7199rx c7199rx) {
        ArrayList arrayList = new ArrayList();
        CameraCharacteristics.Key key = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        Integer num = (Integer) c7199rx.a(key);
        if (num != null && num.intValue() == 2) {
            arrayList.add(new X4(c7199rx));
        }
        HashSet hashSet = C6755qA0.a;
        String str = Build.DEVICE;
        Locale locale = Locale.US;
        if (hashSet.contains(str.toLowerCase(locale))) {
            arrayList.add(new C6755qA0());
        }
        Integer num2 = (Integer) c7199rx.a(key);
        if (num2 != null && num2.intValue() == 2) {
            arrayList.add(new C3191bw(c7199rx));
        }
        List list = C6185nt0.a;
        String str2 = Build.MODEL;
        if (C6185nt0.a.contains(str2.toUpperCase(locale)) && ((Integer) c7199rx.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new C6185nt0());
        }
        List list2 = C5704ly.a;
        if (C5704ly.a.contains(str2.toUpperCase(locale)) && ((Integer) c7199rx.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new C5704ly());
        }
        String str3 = Build.BRAND;
        if (("motorola".equalsIgnoreCase(str3) && "MotoG3".equalsIgnoreCase(str2)) || (("samsung".equalsIgnoreCase(str3) && "SM-G532F".equalsIgnoreCase(str2)) || ("samsung".equalsIgnoreCase(str3) && "SM-J700F".equalsIgnoreCase(str2)))) {
            arrayList.add(new C2779aH2());
        }
        Iterator it = C8112vb0.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Build.MODEL.toUpperCase(Locale.US).startsWith((String) it.next())) {
                if (((Integer) c7199rx.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    arrayList.add(new C8112vb0());
                }
            }
        }
        if (Build.BRAND.equalsIgnoreCase("SAMSUNG") && Build.VERSION.SDK_INT < 33 && ((Integer) c7199rx.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            arrayList.add(new C3480d5());
        }
        CameraCharacteristics.Key key2 = CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL;
        Integer num3 = (Integer) c7199rx.a(key2);
        if (num3 != null && num3.intValue() == 2) {
            arrayList.add(new C7813uP());
        }
        Integer num4 = (Integer) c7199rx.a(key2);
        if (num4 != null && num4.intValue() == 2) {
            arrayList.add(new C3259cC1());
        }
        Integer num5 = (Integer) c7199rx.a(key2);
        if (num5 != null && num5.intValue() == 2) {
            arrayList.add(new C8207vz());
        }
        List list3 = C4933it0.a;
        String str4 = Build.MODEL;
        Locale locale2 = Locale.US;
        boolean z = C4933it0.b.contains(str4.toLowerCase(locale2)) && ((Integer) c7199rx.a(CameraCharacteristics.LENS_FACING)).intValue() == 0;
        boolean contains = C4933it0.a.contains(str4.toLowerCase(locale2));
        if (z || contains) {
            arrayList.add(new C4933it0());
        }
        List list4 = C6435ot0.a;
        if (C6435ot0.a.contains(str4.toLowerCase(locale2)) && ((Integer) c7199rx.a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
            arrayList.add(new C6435ot0());
        }
        List list5 = C4433gt0.a;
        if (C4433gt0.a.contains(str4.toLowerCase(locale2)) && ((Integer) c7199rx.a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
            arrayList.add(new C4433gt0());
        }
        return new C6522pE1(arrayList);
    }

    public static String c(String str) {
        if (str.length() == 0) {
            return "";
        }
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(GC.a));
        StringBuilder sb = new StringBuilder(16);
        int i = 0;
        while (i < 8) {
            byte b = digest[i];
            sb.append("0123456789abcdef".charAt((b & 255) >>> 4));
            i = AbstractC5894mj.c("0123456789abcdef", b & 15, sb, i, 1);
        }
        return sb.toString();
    }
}
