package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class LX {
    public static final C6522pE1 a;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003a, code lost:
    
        if ("OP4E75L1".equalsIgnoreCase(android.os.Build.DEVICE) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if ("Q706F".equalsIgnoreCase(android.os.Build.DEVICE) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if ("Q2Q".equalsIgnoreCase(r3) == false) goto L11;
     */
    static {
        ArrayList arrayList = new ArrayList();
        if (Build.VERSION.SDK_INT < 33) {
            String str = Build.MANUFACTURER;
            if ("SAMSUNG".equalsIgnoreCase(str)) {
                String str2 = Build.DEVICE;
                if (!"F2Q".equalsIgnoreCase(str2)) {
                }
                arrayList.add(new C6873qd2());
            }
            if ("OPPO".equalsIgnoreCase(str)) {
            }
            if ("LENOVO".equalsIgnoreCase(str)) {
            }
        }
        if ("XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) && "M2101K7AG".equalsIgnoreCase(Build.MODEL)) {
            arrayList.add(new C6623pd2());
        }
        a = new C6522pE1(arrayList);
    }
}
