package defpackage;

import java.util.Map;

/* renamed from: zP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9064zP0 {
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0054. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0137. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(int i, Object obj, Object obj2) {
        int G;
        int a;
        int E;
        EE2 ee2;
        int a2;
        int E2;
        C8814yP0 c8814yP0 = (C8814yP0) obj;
        C8564xP0 c8564xP0 = (C8564xP0) obj2;
        int i2 = 0;
        if (!c8814yP0.isEmpty()) {
            for (Map.Entry entry : c8814yP0.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                c8564xP0.getClass();
                int C = PK.C(i);
                C1476Oe2 c1476Oe2 = c8564xP0.a;
                EE2 ee22 = (EE2) c1476Oe2.O;
                int i3 = C4859ia0.c;
                int C2 = PK.C(1);
                BE2 be2 = EE2.Q;
                if (ee22 == be2) {
                    C2 *= 2;
                }
                int i4 = 8;
                switch (ee22.ordinal()) {
                    case 0:
                        ((Double) key).getClass();
                        G = 8;
                        int i5 = G + C2;
                        int C3 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                            C3 *= 2;
                        }
                        switch (ee2.ordinal()) {
                            case 0:
                                ((Double) value).getClass();
                                int i6 = i4 + C3 + i5;
                                i2 = IB0.e(i6, i6, C, i2);
                            case 1:
                                ((Float) value).getClass();
                                i4 = 4;
                                int i62 = i4 + C3 + i5;
                                i2 = IB0.e(i62, i62, C, i2);
                            case 2:
                                i4 = PK.G(((Long) value).longValue());
                                int i622 = i4 + C3 + i5;
                                i2 = IB0.e(i622, i622, C, i2);
                            case 3:
                                i4 = PK.G(((Long) value).longValue());
                                int i6222 = i4 + C3 + i5;
                                i2 = IB0.e(i6222, i6222, C, i2);
                            case 4:
                                i4 = PK.u(((Integer) value).intValue());
                                int i62222 = i4 + C3 + i5;
                                i2 = IB0.e(i62222, i62222, C, i2);
                            case 5:
                                ((Long) value).getClass();
                                int i622222 = i4 + C3 + i5;
                                i2 = IB0.e(i622222, i622222, C, i2);
                            case 6:
                                ((Integer) value).getClass();
                                i4 = 4;
                                int i6222222 = i4 + C3 + i5;
                                i2 = IB0.e(i6222222, i6222222, C, i2);
                            case 7:
                                ((Boolean) value).getClass();
                                i4 = 1;
                                int i62222222 = i4 + C3 + i5;
                                i2 = IB0.e(i62222222, i62222222, C, i2);
                            case 8:
                                i4 = value instanceof C2573Yt ? PK.m((C2573Yt) value) : PK.B((String) value);
                                int i622222222 = i4 + C3 + i5;
                                i2 = IB0.e(i622222222, i622222222, C, i2);
                            case 9:
                                i4 = ((AbstractC1382Nh0) ((AbstractC4461h0) value)).b(null);
                                int i6222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i6222222222, i6222222222, C, i2);
                            case 10:
                                a2 = ((AbstractC4461h0) value).a();
                                E2 = PK.E(a2);
                                i4 = E2 + a2;
                                int i62222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i62222222222, i62222222222, C, i2);
                            case 11:
                                if (value instanceof C2573Yt) {
                                    i4 = PK.m((C2573Yt) value);
                                    int i622222222222 = i4 + C3 + i5;
                                    i2 = IB0.e(i622222222222, i622222222222, C, i2);
                                } else {
                                    a2 = ((byte[]) value).length;
                                    E2 = PK.E(a2);
                                    i4 = E2 + a2;
                                    int i6222222222222 = i4 + C3 + i5;
                                    i2 = IB0.e(i6222222222222, i6222222222222, C, i2);
                                }
                            case 12:
                                i4 = PK.E(((Integer) value).intValue());
                                int i62222222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i62222222222222, i62222222222222, C, i2);
                            case TYPE_UINT32_VALUE:
                                i4 = PK.u(((Integer) value).intValue());
                                int i622222222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i622222222222222, i622222222222222, C, i2);
                            case TYPE_ENUM_VALUE:
                                ((Integer) value).getClass();
                                i4 = 4;
                                int i6222222222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i6222222222222222, i6222222222222222, C, i2);
                            case 15:
                                ((Long) value).getClass();
                                int i62222222222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i62222222222222222, i62222222222222222, C, i2);
                            case 16:
                                int intValue = ((Integer) value).intValue();
                                i4 = PK.E((intValue >> 31) ^ (intValue << 1));
                                int i622222222222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i622222222222222222, i622222222222222222, C, i2);
                            case TYPE_SINT32_VALUE:
                                long longValue = ((Long) value).longValue();
                                i4 = PK.G((longValue >> 63) ^ (longValue << 1));
                                int i6222222222222222222 = i4 + C3 + i5;
                                i2 = IB0.e(i6222222222222222222, i6222222222222222222, C, i2);
                            default:
                                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                        }
                    case 1:
                        ((Float) key).getClass();
                        G = 4;
                        int i52 = G + C2;
                        int C32 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 2:
                        G = PK.G(((Long) key).longValue());
                        int i522 = G + C2;
                        int C322 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 3:
                        G = PK.G(((Long) key).longValue());
                        int i5222 = G + C2;
                        int C3222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 4:
                        G = PK.u(((Integer) key).intValue());
                        int i52222 = G + C2;
                        int C32222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 5:
                        ((Long) key).getClass();
                        G = 8;
                        int i522222 = G + C2;
                        int C322222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 6:
                        ((Integer) key).getClass();
                        G = 4;
                        int i5222222 = G + C2;
                        int C3222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 7:
                        ((Boolean) key).getClass();
                        G = 1;
                        int i52222222 = G + C2;
                        int C32222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 8:
                        G = key instanceof C2573Yt ? PK.m((C2573Yt) key) : PK.B((String) key);
                        int i522222222 = G + C2;
                        int C322222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 9:
                        G = ((AbstractC1382Nh0) ((AbstractC4461h0) key)).b(null);
                        int i5222222222 = G + C2;
                        int C3222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 10:
                        a = ((AbstractC4461h0) key).a();
                        E = PK.E(a);
                        G = a + E;
                        int i52222222222 = G + C2;
                        int C32222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 11:
                        if (key instanceof C2573Yt) {
                            G = PK.m((C2573Yt) key);
                            int i522222222222 = G + C2;
                            int C322222222222 = PK.C(2);
                            ee2 = (EE2) c1476Oe2.Q;
                            if (ee2 == be2) {
                            }
                            switch (ee2.ordinal()) {
                            }
                        } else {
                            a = ((byte[]) key).length;
                            E = PK.E(a);
                            G = a + E;
                            int i5222222222222 = G + C2;
                            int C3222222222222 = PK.C(2);
                            ee2 = (EE2) c1476Oe2.Q;
                            if (ee2 == be2) {
                            }
                            switch (ee2.ordinal()) {
                            }
                        }
                    case 12:
                        G = PK.E(((Integer) key).intValue());
                        int i52222222222222 = G + C2;
                        int C32222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case TYPE_UINT32_VALUE:
                        G = PK.u(((Integer) key).intValue());
                        int i522222222222222 = G + C2;
                        int C322222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case TYPE_ENUM_VALUE:
                        ((Integer) key).getClass();
                        G = 4;
                        int i5222222222222222 = G + C2;
                        int C3222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 15:
                        ((Long) key).getClass();
                        G = 8;
                        int i52222222222222222 = G + C2;
                        int C32222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case 16:
                        int intValue2 = ((Integer) key).intValue();
                        G = PK.E((intValue2 >> 31) ^ (intValue2 << 1));
                        int i522222222222222222 = G + C2;
                        int C322222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    case TYPE_SINT32_VALUE:
                        long longValue2 = ((Long) key).longValue();
                        G = PK.G((longValue2 << 1) ^ (longValue2 >> 63));
                        int i5222222222222222222 = G + C2;
                        int C3222222222222222222 = PK.C(2);
                        ee2 = (EE2) c1476Oe2.Q;
                        if (ee2 == be2) {
                        }
                        switch (ee2.ordinal()) {
                        }
                    default:
                        throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
                }
            }
        }
        return i2;
    }

    public static C8814yP0 b(Object obj, Object obj2) {
        C8814yP0 c8814yP0 = (C8814yP0) obj;
        C8814yP0 c8814yP02 = (C8814yP0) obj2;
        if (!c8814yP02.isEmpty()) {
            if (!c8814yP0.N) {
                c8814yP0 = c8814yP0.b();
            }
            c8814yP0.a();
            if (!c8814yP02.isEmpty()) {
                c8814yP0.putAll(c8814yP02);
            }
        }
        return c8814yP0;
    }

    public static void c(Object obj) {
        ((C8814yP0) obj).N = false;
    }
}
