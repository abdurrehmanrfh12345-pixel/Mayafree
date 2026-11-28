package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class OO1 {
    public static final Class a;
    public static final C0797Hq2 b;
    public static final C0797Hq2 c;
    public static final C0797Hq2 d;

    /* JADX WARN: Type inference failed for: r0v6, types: [Hq2, java.lang.Object] */
    static {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = A(false);
        c = A(true);
        d = new Object();
    }

    public static C0797Hq2 A(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (C0797Hq2) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void B(C0797Hq2 c0797Hq2, Object obj, Object obj2) {
        c0797Hq2.getClass();
        AbstractC1382Nh0 abstractC1382Nh0 = (AbstractC1382Nh0) obj;
        C0693Gq2 c0693Gq2 = abstractC1382Nh0.unknownFields;
        C0693Gq2 c0693Gq22 = ((AbstractC1382Nh0) obj2).unknownFields;
        C0693Gq2 c0693Gq23 = C0693Gq2.f;
        if (!c0693Gq23.equals(c0693Gq22)) {
            if (c0693Gq23.equals(c0693Gq2)) {
                int i = c0693Gq2.a + c0693Gq22.a;
                int[] copyOf = Arrays.copyOf(c0693Gq2.b, i);
                System.arraycopy(c0693Gq22.b, 0, copyOf, c0693Gq2.a, c0693Gq22.a);
                Object[] copyOf2 = Arrays.copyOf(c0693Gq2.c, i);
                System.arraycopy(c0693Gq22.c, 0, copyOf2, c0693Gq2.a, c0693Gq22.a);
                c0693Gq2 = new C0693Gq2(i, copyOf, copyOf2, true);
            } else {
                c0693Gq2.getClass();
                if (!c0693Gq22.equals(c0693Gq23)) {
                    if (!c0693Gq2.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = c0693Gq2.a + c0693Gq22.a;
                    c0693Gq2.a(i2);
                    System.arraycopy(c0693Gq22.b, 0, c0693Gq2.b, c0693Gq2.a, c0693Gq22.a);
                    System.arraycopy(c0693Gq22.c, 0, c0693Gq2.c, c0693Gq2.a, c0693Gq22.a);
                    c0693Gq2.a = i2;
                }
            }
        }
        abstractC1382Nh0.unknownFields = c0693Gq2;
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static void D(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.M(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            Logger logger = PK.g;
            i3++;
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.K(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public static void E(int i, List list, CP cp) {
        if (list == null || list.isEmpty()) {
            return;
        }
        cp.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((PK) cp.O).O(i, (C2573Yt) list.get(i2));
        }
    }

    public static void F(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                pk.getClass();
                pk.S(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            Logger logger = PK.g;
            i3 += 8;
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.T(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public static void G(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.U(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += PK.u(((Integer) list.get(i4)).intValue());
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.V(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void H(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.Q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = PK.g;
            i3 += 4;
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.R(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void I(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.S(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = PK.g;
            i3 += 8;
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.T(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void J(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                pk.getClass();
                pk.Q(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            Logger logger = PK.g;
            i3 += 4;
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.R(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public static void K(int i, List list, CP cp, KO1 ko1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        cp.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            cp.P(i, list.get(i2), ko1);
        }
    }

    public static void L(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.U(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += PK.u(((Integer) list.get(i4)).intValue());
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.V(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void M(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.d0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += PK.G(((Long) list.get(i4)).longValue());
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.e0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void N(int i, List list, CP cp, KO1 ko1) {
        if (list == null || list.isEmpty()) {
            return;
        }
        cp.getClass();
        for (int i2 = 0; i2 < list.size(); i2++) {
            cp.S(i, list.get(i2), ko1);
        }
    }

    public static void O(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.Q(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            Logger logger = PK.g;
            i3 += 4;
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.R(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void P(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.S(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            Logger logger = PK.g;
            i3 += 8;
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.T(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static void Q(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                pk.b0(i, (intValue >> 31) ^ (intValue << 1));
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            int intValue2 = ((Integer) list.get(i4)).intValue();
            i3 += PK.E((intValue2 >> 31) ^ (intValue2 << 1));
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            int intValue3 = ((Integer) list.get(i2)).intValue();
            pk.c0((intValue3 >> 31) ^ (intValue3 << 1));
            i2++;
        }
    }

    public static void R(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                pk.d0(i, (longValue >> 63) ^ (longValue << 1));
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            long longValue2 = ((Long) list.get(i4)).longValue();
            i3 += PK.G((longValue2 >> 63) ^ (longValue2 << 1));
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            long longValue3 = ((Long) list.get(i2)).longValue();
            pk.e0((longValue3 >> 63) ^ (longValue3 << 1));
            i2++;
        }
    }

    public static void S(int i, List list, CP cp) {
        if (list == null || list.isEmpty()) {
            return;
        }
        cp.getClass();
        boolean z = list instanceof TF0;
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.Y(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        TF0 tf0 = (TF0) list;
        while (i2 < list.size()) {
            Object raw = tf0.getRaw(i2);
            if (raw instanceof String) {
                pk.Y(i, (String) raw);
            } else {
                pk.O(i, (C2573Yt) raw);
            }
            i2++;
        }
    }

    public static void T(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.b0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += PK.E(((Integer) list.get(i4)).intValue());
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.c0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public static void U(int i, List list, CP cp, boolean z) {
        if (list == null || list.isEmpty()) {
            return;
        }
        PK pk = (PK) cp.O;
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                pk.d0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        pk.a0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += PK.G(((Long) list.get(i4)).longValue());
        }
        pk.c0(i3);
        while (i2 < list.size()) {
            pk.e0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public static int a(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return PK.k(i) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int C = PK.C(i) * size;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C += PK.m((C2573Yt) list.get(i2));
        }
        return C;
    }

    public static int d(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PK.C(i) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += PK.u(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int f(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return PK.p(i) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return PK.q(i) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i, List list, KO1 ko1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            i2 += PK.s(i, (AbstractC4461h0) list.get(i3), ko1);
        }
        return i2;
    }

    public static int k(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PK.C(i) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += PK.u(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int m(int i, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (PK.C(i) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += PK.G(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int o(int i, Object obj, KO1 ko1) {
        int C = PK.C(i);
        int b2 = ((AbstractC4461h0) obj).b(ko1);
        return PK.E(b2) + b2 + C;
    }

    public static int p(int i, List list, KO1 ko1) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int C = PK.C(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            int b2 = ((AbstractC4461h0) list.get(i2)).b(ko1);
            C += PK.E(b2) + b2;
        }
        return C;
    }

    public static int q(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PK.C(i) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            int intValue = ((Integer) list.get(i2)).intValue();
            i += PK.E((intValue >> 31) ^ (intValue << 1));
        }
        return i;
    }

    public static int s(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PK.C(i) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            long longValue = ((Long) list.get(i2)).longValue();
            i += PK.G((longValue >> 63) ^ (longValue << 1));
        }
        return i;
    }

    public static int u(int i, List list) {
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int C = PK.C(i) * size;
        if (list instanceof TF0) {
            TF0 tf0 = (TF0) list;
            while (i2 < size) {
                Object raw = tf0.getRaw(i2);
                C = (raw instanceof C2573Yt ? PK.m((C2573Yt) raw) : PK.B((String) raw)) + C;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                C = (obj instanceof C2573Yt ? PK.m((C2573Yt) obj) : PK.B((String) obj)) + C;
                i2++;
            }
        }
        return C;
    }

    public static int v(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PK.C(i) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += PK.E(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int x(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (PK.C(i) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += PK.G(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static Object z(Object obj, int i, List list, Object obj2, C0797Hq2 c0797Hq2) {
        return obj2;
    }
}
