package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: wx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC8452wx2 {
    public static final boolean a(int i) {
        return i == 3 || i == 4 || i == 6;
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "none";
        }
        if (i == 2) {
            return "no_mic_type";
        }
        if (i == 3) {
            return "silenced";
        }
        throw null;
    }

    public static int c(int i, int i2, int i3) {
        return PL2.l(i) + i2 + i3;
    }

    public static C4106fa0 d(int i, C6510pB1 c6510pB1) {
        c6510pB1.u(new C5559lN2(i));
        return c6510pB1.j();
    }

    public static AccessibilityNodeInfo e(C9014zC2 c9014zC2, String str, MayaAccessibilityService mayaAccessibilityService) {
        return mayaAccessibilityService.q(c9014zC2.k().concat(str));
    }

    public static HashMap f(Class cls, C6539pI2 c6539pI2) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, c6539pI2);
        return hashMap;
    }

    public static HashMap g(Class cls, C5559lN2 c5559lN2) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, c5559lN2);
        return hashMap;
    }

    public static Map h(HashMap hashMap) {
        return Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static C6539pI2 i(HashMap hashMap, int i) {
        Collections.unmodifiableMap(new HashMap(hashMap));
        return new C6539pI2(i);
    }

    public static C5559lN2 j(HashMap hashMap, int i) {
        Collections.unmodifiableMap(new HashMap(hashMap));
        return new C5559lN2(i);
    }

    public static void k(StringBuilder sb, boolean z) {
        sb.append(z);
        W5.c(sb.toString());
    }

    public static void l(HashMap hashMap) {
        Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static /* synthetic */ void m(VM2 vm2) {
        if (vm2 != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ String n(int i) {
        if (i == 1) {
            return "KEY";
        }
        if (i == 2) {
            return "PERMISSIONS";
        }
        if (i == 3) {
            return "PERMISSIONS_FIRST";
        }
        if (i == 4) {
            return "HOME";
        }
        throw null;
    }
}
