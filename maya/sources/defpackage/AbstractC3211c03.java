package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: c03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3211c03 {
    public static volatile Boolean a;

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r2 < 4718592000L) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(Context context) {
        Object rk1;
        Object rk12;
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            try {
                rk12 = Boolean.valueOf(Log.isLoggable("MayaLowRam", 2));
            } catch (Throwable th) {
                rk12 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj;
            }
            boolean z = true;
            if (!((Boolean) rk12).booleanValue()) {
                Object systemService = context.getApplicationContext().getSystemService("activity");
                ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                if (activityManager != null) {
                    if (!activityManager.isLowRamDevice()) {
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        activityManager.getMemoryInfo(memoryInfo);
                        long j = memoryInfo.totalMem;
                        if (1 <= j) {
                        }
                    }
                }
                z = false;
            }
            rk1 = Boolean.valueOf(z);
        } catch (Throwable th2) {
            rk1 = new RK1(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        Boolean bool2 = (Boolean) rk1;
        boolean booleanValue = bool2.booleanValue();
        a = bool2;
        return booleanValue;
    }

    public static Set b(C3299cM1 c3299cM1) {
        Set set = c3299cM1.x;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Integer d = Q42.d((String) it.next());
            if (d != null) {
                arrayList.add(d);
            }
        }
        return SK.t0(arrayList);
    }

    public static int c(C3299cM1 c3299cM1, String str) {
        if (c3299cM1 == null || !TX2.b(c3299cM1.b, "snakes")) {
            return 1;
        }
        String j = c3299cM1.j(str);
        if (j == null) {
            return 2;
        }
        if (c3299cM1.h != EnumC3550dM1.P || c3299cM1.x.contains(j)) {
            return 3;
        }
        Integer b = Q42.b(c3299cM1);
        if (b == null) {
            return 5;
        }
        int intValue = b.intValue();
        String str2 = c3299cM1.e;
        if (str2.length() > 0 && !str2.equals(j)) {
            return 4;
        }
        C6982r42 e = e(intValue, c3299cM1.g, b(c3299cM1));
        if (!e.d) {
            return 6;
        }
        A42 a42 = e.a;
        if (a42.b()) {
            return 3;
        }
        return !TX2.b(String.valueOf(a42.c), j) ? 4 : 0;
    }

    public static AbstractC2961b03 d(C3299cM1 c3299cM1, String str, int i, boolean z) {
        int c;
        if (z) {
            c = c(c3299cM1, str);
            if (c == 0) {
                c = c3299cM1.d() ? 7 : 0;
            }
        } else {
            c = c(c3299cM1, str);
        }
        if (c != 0) {
            return new C6733q42(c);
        }
        AbstractC4465h03 f = C7363sb1.f(e(Q42.b(c3299cM1).intValue(), c3299cM1.g, b(c3299cM1)).a, i, null);
        C7732u42 c7732u42 = f instanceof C7732u42 ? (C7732u42) f : null;
        if (c7732u42 == null) {
            return new C6733q42(8);
        }
        int i2 = c3299cM1.f + 1;
        String jSONObject = new JSONObject().put("roll", i).toString();
        C3857ea2 c3857ea2 = c7732u42.a;
        return new C6483p42(c3299cM1.a, i2, jSONObject, c3857ea2.j.c(), String.valueOf(c3857ea2.j.c), c3857ea2.i ? new C0740Hc1(String.valueOf(c3857ea2.a), "hundred") : null, c3857ea2, z);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, UG1] */
    public static C6982r42 e(int i, List list, Set set) {
        ?? obj = new Object();
        C5229k32 c5229k32 = C5229k32.c;
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(0);
        }
        obj.N = new A42(i, arrayList, 0, 0, null, c5229k32, M30.N);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : set) {
            int intValue = ((Number) obj2).intValue();
            if (intValue >= 0 && intValue < i) {
                arrayList2.add(obj2);
            }
        }
        Set s0 = SK.s0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (OL1 ol1 : SK.k0(list, new C8403wl1(29))) {
            C6534pH1 c6534pH1 = Q42.a;
            Integer c = Q42.c(ol1.c);
            if (c == null) {
                return f(obj, s0, arrayList3, arrayList4, false);
            }
            int intValue2 = c.intValue();
            Integer d = Q42.d(ol1.b);
            if (d == null) {
                return f(obj, s0, arrayList3, arrayList4, false);
            }
            int intValue3 = d.intValue();
            while (true) {
                int i3 = ((A42) obj.N).c;
                if (intValue3 == i3 || !s0.contains(Integer.valueOf(i3))) {
                    break;
                }
                s0.remove(Integer.valueOf(((A42) obj.N).c));
                A42 a42 = (A42) obj.N;
                obj.N = a42.e(a42.c);
            }
            AbstractC4465h03 f = C7363sb1.f((A42) obj.N, intValue2, d);
            C7732u42 c7732u42 = f instanceof C7732u42 ? (C7732u42) f : null;
            if (c7732u42 == null) {
                return f(obj, s0, arrayList3, arrayList4, false);
            }
            C3857ea2 c3857ea2 = c7732u42.a;
            arrayList3.add(c3857ea2);
            arrayList4.add(ol1);
            obj.N = c3857ea2.j;
        }
        return f(obj, s0, arrayList3, arrayList4, true);
    }

    public static final C6982r42 f(UG1 ug1, Set set, ArrayList arrayList, ArrayList arrayList2, boolean z) {
        A42 a42 = (A42) ug1.N;
        Iterator it = SK.j0(set).iterator();
        while (it.hasNext()) {
            a42 = a42.e(((Number) it.next()).intValue());
        }
        return new C6982r42(a42, arrayList, arrayList2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Double g(Context context) {
        Object rk1;
        ActivityManager activityManager;
        try {
            Object systemService = context.getApplicationContext().getSystemService("activity");
            activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            if (memoryInfo.totalMem > 0) {
                rk1 = Double.valueOf(Math.round((r1 / 1.073741824E9d) * 10.0d) / 10.0d);
                return (Double) (rk1 instanceof RK1 ? null : rk1);
            }
        }
        rk1 = null;
        return (Double) (rk1 instanceof RK1 ? null : rk1);
    }
}
