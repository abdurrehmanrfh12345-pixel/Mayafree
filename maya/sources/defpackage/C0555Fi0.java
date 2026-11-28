package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.Serializable;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import org.json.JSONObject;

/* renamed from: Fi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0555Fi0 implements InterfaceC3764eD1, OT, InterfaceC4551hM {
    public static int a(PM0 pm0, int i) {
        if (i < 0 || i >= 51) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        return ((pm0.ordinal() * 13) + i) % 52;
    }

    public static final C1257Mc c(int i, String str) {
        WeakHashMap weakHashMap = C6273oE2.v;
        return new C1257Mc(i, str);
    }

    public static final C6937qt2 d(int i, String str) {
        WeakHashMap weakHashMap = C6273oE2.v;
        return new C6937qt2(new C0615Fx0(0, 0, 0, 0), str);
    }

    public static String e(String str) {
        Object rk1;
        String str2;
        if (str == null) {
            str = "";
        }
        try {
            rk1 = Instant.parse(str);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        Instant instant = (Instant) rk1;
        if (instant == null) {
            return "";
        }
        Duration between = Duration.between(instant, Instant.now());
        long minutes = between.toMinutes();
        if (minutes < 2) {
            return "abhi";
        }
        if (minutes < 60) {
            str2 = " min pehle";
        } else if (minutes < 1440) {
            minutes = between.toHours();
            str2 = " ghante pehle";
        } else if (between.toDays() < 30) {
            minutes = between.toDays();
            str2 = " din pehle";
        } else if (between.toDays() < 365) {
            minutes = between.toDays() / 30;
            str2 = " mahine pehle";
        } else {
            minutes = between.toDays() / 365;
            str2 = " saal pehle";
        }
        return AbstractC5894mj.g(minutes, str2);
    }

    public static String f(String str, int i, String str2) {
        if (str.length() <= i) {
            return str;
        }
        String p0 = AbstractC1564Pa2.p0(i, str);
        int P = AbstractC1564Pa2.P(p0, '\n', 0, 6);
        if (P > i / 2) {
            p0 = AbstractC1564Pa2.p0(P, p0);
        }
        return AbstractC3830eU.j(p0, "\n", str2);
    }

    public static List g(int i) {
        if (i == 2) {
            return TK.m(PM0.Q, PM0.S);
        }
        if (i == 3) {
            return TK.m(PM0.Q, PM0.R, PM0.S);
        }
        if (i == 4) {
            return SK.q0(PM0.V);
        }
        throw new IllegalArgumentException(AbstractC4244g8.j("players ", i));
    }

    public static C6273oE2 h(TO to) {
        C6273oE2 c6273oE2;
        View view = (View) to.l(AndroidCompositionLocals_androidKt.f);
        WeakHashMap weakHashMap = C6273oE2.v;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new C6273oE2(view);
                    weakHashMap.put(view, obj);
                }
                c6273oE2 = (C6273oE2) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        boolean i = to.i(c6273oE2) | to.i(view);
        Object Q = to.Q();
        if (i || Q == OO.a) {
            Q = new C6401ok2(16, c6273oE2, view);
            to.l0(Q);
        }
        AbstractC6793qJ2.b(c6273oE2, (InterfaceC0543Ff0) Q, to);
        return c6273oE2;
    }

    public static EnumC0392Dt1 j(String str) {
        Object obj;
        C2980b50 c2980b50 = EnumC0392Dt1.V;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((EnumC0392Dt1) obj).N, str)) {
                break;
            }
        }
        EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) obj;
        if (enumC0392Dt1 != null) {
            return enumC0392Dt1;
        }
        EnumC0392Dt1 enumC0392Dt12 = (EnumC0392Dt1) EnumC0392Dt1.P.get(str);
        return enumC0392Dt12 == null ? EnumC0392Dt1.Q : enumC0392Dt12;
    }

    public static C0332De1 r(LinkedHashSet linkedHashSet) {
        int i;
        C0779Hm0 c0779Hm0 = C0332De1.f;
        C2498Ya0 f = XT1.f(new C0893Io2(new C6390oi(linkedHashSet, 1), C3995f81.o0), C3995f81.p0);
        TreeSet treeSet = new TreeSet();
        Iterator it = f.iterator();
        while (true) {
            C2394Xa0 c2394Xa0 = (C2394Xa0) it;
            if (!c2394Xa0.hasNext()) {
                break;
            }
            treeSet.add(c2394Xa0.next());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Boolean.FALSE);
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = treeSet.iterator();
        String str = "";
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String str2 = (String) it2.next();
            int i2 = 0;
            while (i2 < str2.length() && i2 < str.length() && str2.charAt(i2) == str.charAt(i2)) {
                i2++;
            }
            while (arrayList4.size() > i2) {
                arrayList4.remove(arrayList4.size() - 1);
            }
            i = i2 != 0 ? ((Number) arrayList4.get(i2 - 1)).intValue() : 0;
            int length = str2.length();
            while (i2 < length) {
                int size = arrayList3.size();
                arrayList3.add(Boolean.FALSE);
                arrayList.add(Long.valueOf((i << 16) | str2.charAt(i2)));
                arrayList2.add(Integer.valueOf(size));
                arrayList4.add(Integer.valueOf(size));
                i2++;
                i = size;
            }
            arrayList3.set(i, Boolean.TRUE);
            str = str2;
        }
        List k0 = SK.k0(TK.k(arrayList), new F10(arrayList, 6));
        int size2 = k0.size();
        long[] jArr = new long[size2];
        for (int i3 = 0; i3 < size2; i3++) {
            jArr[i3] = ((Number) arrayList.get(((Number) k0.get(i3)).intValue())).longValue();
        }
        int size3 = k0.size();
        int[] iArr = new int[size3];
        for (int i4 = 0; i4 < size3; i4++) {
            iArr[i4] = ((Number) arrayList2.get(((Number) k0.get(i4)).intValue())).intValue();
        }
        int size4 = arrayList3.size();
        boolean[] zArr = new boolean[size4];
        while (i < size4) {
            zArr[i] = ((Boolean) arrayList3.get(i)).booleanValue();
            i++;
        }
        return new C0332De1(jArr, iArr, zArr, treeSet.size(), c0779Hm0);
    }

    public static String s(String str, JSONObject jSONObject) {
        String optString = jSONObject.optString(str);
        if (optString == null || !(!AbstractC2396Xa2.p(optString)) || optString.equals("null")) {
            return null;
        }
        return optString;
    }

    public static C8060vO0 t(int i) {
        Set set = C8060vO0.g;
        if (2 > i || i >= 5 || i <= 0) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        int[][] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int[] iArr2 = new int[4];
            for (int i3 = 0; i3 < 4; i3++) {
                iArr2[i3] = -1;
            }
            iArr[i2] = iArr2;
        }
        return new C8060vO0(i, iArr, 0, 0, -1, M30.N);
    }

    public static Integer u(int i, int i2) {
        int i3;
        if (i == -1) {
            return i2 == 6 ? 0 : null;
        }
        if (i != 56 && (i3 = i + i2) <= 56) {
            return Integer.valueOf(i3);
        }
        return null;
    }

    @Override // defpackage.InterfaceC3764eD1
    public void b(int i, Serializable serializable) {
        if (i == 6 || i == 7 || i == 8) {
        }
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        return new C7812uO2((WQ2) ok1.e(WQ2.class), (X50) ok1.e(X50.class), (C0732Ha1) ok1.e(C0732Ha1.class));
    }

    public CP k(Context context) {
        CP cp = CP.U;
        if (cp == null) {
            synchronized (this) {
                cp = CP.U;
                if (cp == null) {
                    cp = new CP(context.getApplicationContext());
                    CP.U = cp;
                }
            }
        }
        return cp;
    }

    public C4265gD0 l(Context context) {
        C4265gD0 c4265gD0 = C4265gD0.j;
        if (c4265gD0 == null) {
            synchronized (this) {
                c4265gD0 = C4265gD0.j;
                if (c4265gD0 == null) {
                    c4265gD0 = new C4265gD0(context.getApplicationContext());
                    C4265gD0.j = c4265gD0;
                }
            }
        }
        return c4265gD0;
    }

    public G81 m(Context context) {
        G81 g81 = G81.p;
        if (g81 == null) {
            synchronized (this) {
                g81 = G81.p;
                if (g81 == null) {
                    g81 = new G81(context.getApplicationContext());
                    G81.p = g81;
                }
            }
        }
        return g81;
    }

    public C0204By1 n(Context context) {
        C0204By1 c0204By1 = C0204By1.a0;
        if (c0204By1 == null) {
            synchronized (this) {
                c0204By1 = C0204By1.a0;
                if (c0204By1 == null) {
                    c0204By1 = new C0204By1(context.getApplicationContext());
                    C0204By1.a0 = c0204By1;
                }
            }
        }
        return c0204By1;
    }

    public C4282gH1 o(Context context) {
        C4282gH1 c4282gH1 = C4282gH1.g;
        if (c4282gH1 == null) {
            synchronized (this) {
                c4282gH1 = C4282gH1.g;
                if (c4282gH1 == null) {
                    c4282gH1 = new C4282gH1(context.getApplicationContext());
                    C4282gH1.g = c4282gH1;
                }
            }
        }
        return c4282gH1;
    }

    public CJ1 p(Context context) {
        CJ1 cj1 = CJ1.g;
        if (cj1 == null) {
            synchronized (this) {
                cj1 = CJ1.g;
                if (cj1 == null) {
                    cj1 = new CJ1(context.getApplicationContext());
                    CJ1.g = cj1;
                }
            }
        }
        return cj1;
    }

    public C2360Wr2 q(Context context) {
        C2360Wr2 c2360Wr2 = C2360Wr2.n;
        if (c2360Wr2 == null) {
            synchronized (this) {
                c2360Wr2 = C2360Wr2.n;
                if (c2360Wr2 == null) {
                    c2360Wr2 = new C2360Wr2(context.getApplicationContext());
                    C2360Wr2.n = c2360Wr2;
                }
            }
        }
        return c2360Wr2;
    }
}
