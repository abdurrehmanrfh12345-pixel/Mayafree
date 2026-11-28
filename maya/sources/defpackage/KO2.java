package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class KO2 {
    public static final q13 a;

    /* JADX WARN: Type inference failed for: r0v1, types: [q13, java.lang.Object] */
    static {
        C3809eO2 c3809eO2 = C3809eO2.c;
        a = new Object();
    }

    public static void A(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1121Kt2.getClass();
        boolean z2 = list instanceof KM2;
        int i2 = 0;
        PL2 pl2 = (PL2) c1121Kt2.N;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    pl2.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pl2.x(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += PL2.m(((Integer) list.get(i4)).intValue());
            }
            pl2.z(i3);
            while (i2 < list.size()) {
                pl2.v(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        KM2 km2 = (KM2) list;
        if (!z) {
            while (i2 < km2.P) {
                pl2.u(i, km2.g(i2));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < km2.P; i6++) {
            i5 += PL2.m(km2.g(i6));
        }
        pl2.z(i5);
        while (i2 < km2.P) {
            pl2.v(km2.g(i2));
            i2++;
        }
    }

    public static void B(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PL2 pl2 = (PL2) c1121Kt2.N;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pl2.A(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += PL2.m(((Long) list.get(i4)).longValue());
        }
        pl2.z(i3);
        while (i2 < list.size()) {
            pl2.B(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void C(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1121Kt2.getClass();
        boolean z2 = list instanceof KM2;
        int i2 = 0;
        PL2 pl2 = (PL2) c1121Kt2.N;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    pl2.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pl2.x(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            pl2.z(i3);
            while (i2 < list.size()) {
                pl2.r(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        KM2 km2 = (KM2) list;
        if (!z) {
            while (i2 < km2.P) {
                pl2.q(i, km2.g(i2));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < km2.P; i6++) {
            km2.g(i6);
            i5 += 4;
        }
        pl2.z(i5);
        while (i2 < km2.P) {
            pl2.r(km2.g(i2));
            i2++;
        }
    }

    public static void D(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PL2 pl2 = (PL2) c1121Kt2.N;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pl2.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        pl2.z(i3);
        while (i2 < list.size()) {
            pl2.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void a(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1121Kt2.getClass();
        boolean z2 = list instanceof KM2;
        int i2 = 0;
        PL2 pl2 = (PL2) c1121Kt2.N;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    int intValue = ((Integer) list.get(i2)).intValue();
                    pl2.y(i, (intValue >> 31) ^ (intValue + intValue));
                    i2++;
                }
                return;
            }
            pl2.x(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                int intValue2 = ((Integer) list.get(i4)).intValue();
                i3 += PL2.l((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            pl2.z(i3);
            while (i2 < list.size()) {
                int intValue3 = ((Integer) list.get(i2)).intValue();
                pl2.z((intValue3 >> 31) ^ (intValue3 + intValue3));
                i2++;
            }
            return;
        }
        KM2 km2 = (KM2) list;
        if (!z) {
            while (i2 < km2.P) {
                int g = km2.g(i2);
                pl2.y(i, (g >> 31) ^ (g + g));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < km2.P; i6++) {
            int g2 = km2.g(i6);
            i5 += PL2.l((g2 >> 31) ^ (g2 + g2));
        }
        pl2.z(i5);
        while (i2 < km2.P) {
            int g3 = km2.g(i2);
            pl2.z((g3 >> 31) ^ (g3 + g3));
            i2++;
        }
    }

    public static void b(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PL2 pl2 = (PL2) c1121Kt2.N;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                pl2.A(i, (longValue >> 63) ^ (longValue + longValue));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += PL2.m((longValue2 >> 63) ^ (longValue2 + longValue2));
        }
        pl2.z(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            pl2.B((longValue3 >> 63) ^ (longValue3 + longValue3));
            i2++;
        }
    }

    public static void c(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1121Kt2.getClass();
        boolean z2 = list instanceof KM2;
        int i2 = 0;
        PL2 pl2 = (PL2) c1121Kt2.N;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    pl2.y(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pl2.x(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += PL2.l(((Integer) list.get(i4)).intValue());
            }
            pl2.z(i3);
            while (i2 < list.size()) {
                pl2.z(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        KM2 km2 = (KM2) list;
        if (!z) {
            while (i2 < km2.P) {
                pl2.y(i, km2.g(i2));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < km2.P; i6++) {
            i5 += PL2.l(km2.g(i6));
        }
        pl2.z(i5);
        while (i2 < km2.P) {
            pl2.z(km2.g(i2));
            i2++;
        }
    }

    public static void d(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PL2 pl2 = (PL2) c1121Kt2.N;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pl2.A(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += PL2.m(((Long) list.get(i4)).longValue());
        }
        pl2.z(i3);
        while (i2 < list.size()) {
            pl2.B(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int f(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KM2) {
            KM2 km2 = (KM2) list;
            i = 0;
            while (i2 < size) {
                i += PL2.m(km2.g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += PL2.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int g(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PL2.l(i << 3) + 4) * size;
    }

    public static int h(List list) {
        return list.size() * 4;
    }

    public static int i(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PL2.l(i << 3) + 8) * size;
    }

    public static int j(List list) {
        return list.size() * 8;
    }

    public static int k(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KM2) {
            KM2 km2 = (KM2) list;
            i = 0;
            while (i2 < size) {
                i += PL2.m(km2.g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += PL2.m(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += PL2.m(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int m(int i, Object obj, FO2 fo2) {
        return PL2.D((AbstractC4299gL2) obj, fo2) + PL2.l(i << 3);
    }

    public static int n(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KM2) {
            KM2 km2 = (KM2) list;
            i = 0;
            while (i2 < size) {
                int g = km2.g(i2);
                i += PL2.l((g >> 31) ^ (g + g));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                int intValue = ((Integer) list.get(i2)).intValue();
                i += PL2.l((intValue >> 31) ^ (intValue + intValue));
                i2++;
            }
        }
        return i;
    }

    public static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += PL2.m((longValue >> 63) ^ (longValue + longValue));
        }
        return i;
    }

    public static int p(List list) {
        int i;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof KM2) {
            KM2 km2 = (KM2) list;
            i = 0;
            while (i2 < size) {
                i += PL2.l(km2.g(i2));
                i2++;
            }
        } else {
            i = 0;
            while (i2 < size) {
                i += PL2.l(((Integer) list.get(i2)).intValue());
                i2++;
            }
        }
        return i;
    }

    public static int q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += PL2.m(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:0:?, code lost:
    
        r5 = r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object r(Object obj, int i, int i2, Object obj2) {
        Object obj3;
        if (obj2 == null) {
            IM2 im2 = (IM2) obj;
            C6317oP2 c6317oP2 = im2.zzc;
            obj3 = c6317oP2;
            if (c6317oP2 == C6317oP2.f) {
                C6317oP2 b = C6317oP2.b();
                im2.zzc = b;
                obj3 = b;
            }
        }
        ((C6317oP2) obj3).c(i << 3, Long.valueOf(i2));
        return obj3;
    }

    public static void s(Object obj, Object obj2) {
        C6305oM2 c6305oM2 = ((BM2) obj2).zzb;
        if (c6305oM2.a.isEmpty()) {
            return;
        }
        C6305oM2 n = ((BM2) obj).n();
        n.getClass();
        NO2 no2 = c6305oM2.a;
        int i = no2.O;
        for (int i2 = 0; i2 < i; i2++) {
            n.g(no2.d(i2));
        }
        Iterator it = no2.b().iterator();
        while (it.hasNext()) {
            n.g((Map.Entry) it.next());
        }
    }

    public static void t(Object obj, Object obj2) {
        IM2 im2 = (IM2) obj;
        C6317oP2 c6317oP2 = im2.zzc;
        C6317oP2 c6317oP22 = ((IM2) obj2).zzc;
        C6317oP2 c6317oP23 = C6317oP2.f;
        if (!c6317oP23.equals(c6317oP22)) {
            if (c6317oP23.equals(c6317oP2)) {
                int i = c6317oP2.a + c6317oP22.a;
                int[] copyOf = Arrays.copyOf(c6317oP2.b, i);
                System.arraycopy(c6317oP22.b, 0, copyOf, c6317oP2.a, c6317oP22.a);
                Object[] copyOf2 = Arrays.copyOf(c6317oP2.c, i);
                System.arraycopy(c6317oP22.c, 0, copyOf2, c6317oP2.a, c6317oP22.a);
                c6317oP2 = new C6317oP2(i, copyOf, copyOf2, true);
            } else {
                c6317oP2.getClass();
                if (!c6317oP22.equals(c6317oP23)) {
                    if (!c6317oP2.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = c6317oP2.a + c6317oP22.a;
                    c6317oP2.e(i2);
                    System.arraycopy(c6317oP22.b, 0, c6317oP2.b, c6317oP2.a, c6317oP22.a);
                    System.arraycopy(c6317oP22.c, 0, c6317oP2.c, c6317oP2.a, c6317oP22.a);
                    c6317oP2.a = i2;
                }
            }
        }
        im2.zzc = c6317oP2;
    }

    public static void u(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PL2 pl2 = (PL2) c1121Kt2.N;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                boolean booleanValue = ((Boolean) list.get(i2)).booleanValue();
                pl2.z(i << 3);
                pl2.n(booleanValue ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        pl2.z(i3);
        while (i2 < list.size()) {
            pl2.n(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void v(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PL2 pl2 = (PL2) c1121Kt2.N;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pl2.s(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        pl2.z(i3);
        while (i2 < list.size()) {
            pl2.t(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void w(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1121Kt2.getClass();
        boolean z2 = list instanceof KM2;
        int i2 = 0;
        PL2 pl2 = (PL2) c1121Kt2.N;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    pl2.u(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pl2.x(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                i3 += PL2.m(((Integer) list.get(i4)).intValue());
            }
            pl2.z(i3);
            while (i2 < list.size()) {
                pl2.v(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        KM2 km2 = (KM2) list;
        if (!z) {
            while (i2 < km2.P) {
                pl2.u(i, km2.g(i2));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < km2.P; i6++) {
            i5 += PL2.m(km2.g(i6));
        }
        pl2.z(i5);
        while (i2 < km2.P) {
            pl2.v(km2.g(i2));
            i2++;
        }
    }

    public static void x(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1121Kt2.getClass();
        boolean z2 = list instanceof KM2;
        int i2 = 0;
        PL2 pl2 = (PL2) c1121Kt2.N;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    pl2.q(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            pl2.x(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            pl2.z(i3);
            while (i2 < list.size()) {
                pl2.r(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        KM2 km2 = (KM2) list;
        if (!z) {
            while (i2 < km2.P) {
                pl2.q(i, km2.g(i2));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < km2.P; i6++) {
            km2.g(i6);
            i5 += 4;
        }
        pl2.z(i5);
        while (i2 < km2.P) {
            pl2.r(km2.g(i2));
            i2++;
        }
    }

    public static void y(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PL2 pl2 = (PL2) c1121Kt2.N;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pl2.s(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        pl2.z(i3);
        while (i2 < list.size()) {
            pl2.t(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void z(int i, List list, C1121Kt2 c1121Kt2, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c1121Kt2.getClass();
        boolean z2 = list instanceof C7304sM2;
        int i2 = 0;
        PL2 pl2 = (PL2) c1121Kt2.N;
        if (!z2) {
            if (!z) {
                while (i2 < list.size()) {
                    pl2.q(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            pl2.x(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            pl2.z(i3);
            while (i2 < list.size()) {
                pl2.r(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        C7304sM2 c7304sM2 = (C7304sM2) list;
        if (!z) {
            while (i2 < c7304sM2.P) {
                c7304sM2.h(i2);
                pl2.q(i, Float.floatToRawIntBits(c7304sM2.O[i2]));
                i2++;
            }
            return;
        }
        pl2.x(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < c7304sM2.P; i6++) {
            c7304sM2.h(i6);
            float f = c7304sM2.O[i6];
            i5 += 4;
        }
        pl2.z(i5);
        while (i2 < c7304sM2.P) {
            c7304sM2.h(i2);
            pl2.r(Float.floatToRawIntBits(c7304sM2.O[i2]));
            i2++;
        }
    }
}
