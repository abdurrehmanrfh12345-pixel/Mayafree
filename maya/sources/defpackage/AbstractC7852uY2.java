package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: uY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7852uY2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, RG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C3816eQ1 c3816eQ1, float f, InterfaceC6370od interfaceC6370od, CS cs) {
        UP1 up1;
        int i;
        RG1 rg1;
        if (cs instanceof UP1) {
            UP1 up12 = (UP1) cs;
            int i2 = up12.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                up12.S = i2 - Integer.MIN_VALUE;
                up1 = up12;
                Object obj = up1.R;
                Object obj2 = EnumC7579tT.N;
                i = up1.S;
                if (i != 0) {
                    LX2.c(obj);
                    ?? obj3 = new Object();
                    InterfaceC0959Jf0 vp1 = new VP1(f, interfaceC6370od, obj3, null);
                    up1.Q = obj3;
                    up1.S = 1;
                    if (c3816eQ1.e(EnumC2407Xd1.N, vp1, up1) == obj2) {
                        return obj2;
                    }
                    rg1 = obj3;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    rg1 = up1.Q;
                    LX2.c(obj);
                }
                return new Float(rg1.N);
            }
        }
        up1 = new DS(cs);
        Object obj4 = up1.R;
        Object obj22 = EnumC7579tT.N;
        i = up1.S;
        if (i != 0) {
        }
        return new Float(rg1.N);
    }

    public static List b(int i, String str) {
        Integer d = d(str);
        if (d == null) {
            return H30.N;
        }
        int intValue = d.intValue();
        int l = 32 - BU2.l(i, 24, 30);
        int i2 = 1 << l;
        int i3 = ((-1) << l) & intValue;
        C9204zy0 v = BU2.v(1, i2 - 1);
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        C8954yy0 it = v.iterator();
        while (it.P) {
            arrayList.add(Integer.valueOf(it.a() + i3));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Number) next).intValue() != intValue) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            int intValue2 = ((Number) it3.next()).intValue();
            arrayList3.add(((intValue2 >>> 24) & 255) + "." + ((intValue2 >>> 16) & 255) + "." + ((intValue2 >>> 8) & 255) + "." + (intValue2 & 255));
        }
        return arrayList3;
    }

    public static void c(InterfaceC0959Jf0 interfaceC0959Jf0, M m, M m2) {
        try {
            AbstractC5042jJ2.d(UX2.b(UX2.a(m2, interfaceC0959Jf0, m)), C0589Fq2.a, null);
        } catch (Throwable th) {
            m2.k(new RK1(th));
            throw th;
        }
    }

    public static Integer d(String str) {
        int intValue;
        int i = 0;
        List<String> d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(str).toString(), new char[]{'.'}, 0, 6);
        if (d0.size() != 4) {
            return null;
        }
        for (String str2 : d0) {
            Integer k = AbstractC2292Wa2.k(10, str2);
            if (k == null || (intValue = k.intValue()) < 0 || intValue >= 256 || str2.length() > 3) {
                return null;
            }
            i = (i << 8) | intValue;
        }
        return Integer.valueOf(i);
    }
}
