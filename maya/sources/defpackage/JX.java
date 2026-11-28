package defpackage;

import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class JX {
    public static final C6522pE1 a;

    static {
        ArrayList arrayList = new ArrayList();
        String str = Build.BRAND;
        if (("HUAWEI".equalsIgnoreCase(str) && "SNE-LX1".equalsIgnoreCase(Build.MODEL)) || ("HONOR".equalsIgnoreCase(str) && "STK-LX1".equalsIgnoreCase(Build.MODEL))) {
            arrayList.add(new C5935mt0());
        } else {
            String str2 = Build.FINGERPRINT;
            if (!str2.startsWith("generic") && !str2.startsWith("unknown")) {
                String str3 = Build.MODEL;
                if (!str3.contains("google_sdk") && !str3.contains("Emulator") && !str3.contains("Cuttlefish") && !str3.contains("Android SDK built for x86") && !Build.MANUFACTURER.contains("Genymotion") && ((!str.startsWith("generic") || !Build.DEVICE.startsWith("generic")) && !Build.PRODUCT.equals("google_sdk"))) {
                    Build.HARDWARE.contains("ranchu");
                }
            }
        }
        arrayList.add(new C3368cd2());
        HashSet hashSet = C5708lz.a;
        Locale locale = Locale.US;
        String upperCase = str.toUpperCase(locale);
        String str4 = Build.MODEL;
        if (C5708lz.a.contains(Pair.create(upperCase, str4.toUpperCase(locale)))) {
            arrayList.add(new C5708lz());
        }
        if (C9052zM0.a.contains(str4.toUpperCase(locale))) {
            arrayList.add(new C9052zM0());
        }
        if (C8016vD0.a.contains(str4.toUpperCase(locale))) {
            arrayList.add(new C8016vD0());
        }
        HashSet hashSet2 = C7946uw0.a;
        if ("Samsung".equalsIgnoreCase(str) && C7946uw0.a.contains(Build.DEVICE.toUpperCase(locale))) {
            arrayList.add(new C7946uw0());
        }
        a = new C6522pE1(arrayList);
    }
}
