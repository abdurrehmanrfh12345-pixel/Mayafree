package defpackage;

import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class MX {
    public static final C6522pE1 a;

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0133, code lost:
    
        if ((!"google".equalsIgnoreCase(r2) ? false : defpackage.L60.e.contains(r3.toUpperCase(r5))) != false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0215, code lost:
    
        if (r6.toLowerCase(r2).startsWith("td1a") == false) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x022b  */
    static {
        ArrayList arrayList = new ArrayList();
        List list = C5685lt0.a;
        String str = Build.MODEL;
        if (list.contains(str) && "Google".equals(Build.MANUFACTURER)) {
            arrayList.add(new C5685lt0());
        }
        if (I60.d()) {
            arrayList.add(new I60());
        }
        List list2 = AbstractC6634pg1.a;
        String str2 = Build.BRAND;
        "GOOGLE".equalsIgnoreCase(str2);
        if (("OnePlus".equalsIgnoreCase(str2) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) || (("OnePlus".equalsIgnoreCase(str2) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE)) || (("HUAWEI".equalsIgnoreCase(str2) && "HWANE".equalsIgnoreCase(Build.DEVICE)) || S50.d() || S50.c() || ("REDMI".equalsIgnoreCase(str2) && "joyeuse".equalsIgnoreCase(Build.DEVICE))))) {
            arrayList.add(new S50());
        }
        List list3 = JT.a;
        Locale locale = Locale.US;
        if (JT.a.contains(str.toUpperCase(locale))) {
            arrayList.add(new JT());
        }
        List list4 = C3760eC1.a;
        String str3 = Build.MANUFACTURER;
        if ("Google".equals(str3)) {
            if (C3760eC1.a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()))) {
                arrayList.add(new C3760eC1());
            }
        }
        if ("SAMSUNG".equals(str3.toUpperCase(locale)) && str.toUpperCase(locale).startsWith("SM-A716")) {
            arrayList.add(new C5361ka2());
        }
        C1676Qc2 c1676Qc2 = L60.a;
        String str4 = Build.DEVICE;
        boolean z = false;
        if (!"heroqltevzw".equalsIgnoreCase(str4) && !"heroqltetmo".equalsIgnoreCase(str4)) {
            if (!(!"samsung".equalsIgnoreCase(str2) ? false : L60.d.contains(str.toUpperCase(locale)))) {
            }
        }
        arrayList.add(new L60());
        if (C7862ub0.a.contains(new Pair(str3.toLowerCase(locale), str.toLowerCase(locale)))) {
            arrayList.add(new C7862ub0());
        }
        if ("Huawei".equalsIgnoreCase(str2) && "mha-l29".equalsIgnoreCase(str)) {
            arrayList.add(new C5542lJ1());
        }
        List list5 = C4411gn2.a;
        if (C4411gn2.a.contains(str.toLowerCase(locale))) {
            arrayList.add(new C4411gn2());
        }
        if (("samsung".equalsIgnoreCase(str2) && str.toUpperCase(locale).startsWith("SM-F936")) || ("xiaomi".equalsIgnoreCase(str2) && str.toUpperCase(locale).startsWith("MI 8"))) {
            arrayList.add(new C4785iH2());
        }
        if ("motorola".equalsIgnoreCase(str2) && "moto e5 play".equalsIgnoreCase(str)) {
            z = true;
        }
        if (z) {
            arrayList.add(new J60());
        }
        List list6 = C0103Az0.a;
        if (!"samsung".equalsIgnoreCase(str2) || !Build.ID.toLowerCase(Locale.ROOT).startsWith("tp1a")) {
            Locale locale2 = Locale.ROOT;
            if (C0103Az0.a.contains(str.toLowerCase(locale2))) {
                String str5 = Build.ID;
                if (!str5.toLowerCase(locale2).startsWith("tp1a")) {
                }
            }
            if (C6970r12.a.containsKey(str.toUpperCase(locale))) {
                arrayList.add(new C6970r12());
            }
            a = new C6522pE1(arrayList);
        }
        arrayList.add(new C0103Az0());
        if (C6970r12.a.containsKey(str.toUpperCase(locale))) {
        }
        a = new C6522pE1(arrayList);
    }
}
