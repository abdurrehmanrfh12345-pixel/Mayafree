package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public final class WT {
    public static final C6534pH1 a;

    static {
        new UT(null, null, 0, false, 15);
        a = new C6534pH1("\\s+");
    }

    public static void a(HashMap hashMap, TT tt, double d, double d2) {
        VT vt = (VT) hashMap.get(tt);
        if (vt == null) {
            hashMap.put(tt, new VT(d, d2));
        } else {
            vt.a = c(vt.a, d);
            vt.b = c(vt.b, d2);
        }
    }

    public static int b(double[] dArr, int i, int[] iArr, int i2) {
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr2[i3] = -1;
        }
        int length = dArr.length;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            double d = dArr[i5];
            if (i4 < i2) {
                int i6 = i4;
                while (i6 > 0) {
                    int i7 = iArr2[i6 - 1];
                    if (dArr[i7] >= d) {
                        break;
                    }
                    iArr2[i6] = i7;
                    i6--;
                }
                iArr2[i6] = i5;
                i4++;
            } else {
                int i8 = i2 - 1;
                if (d > dArr[iArr2[i8]]) {
                    while (i8 > 0) {
                        int i9 = iArr2[i8 - 1];
                        if (dArr[i9] >= d) {
                            break;
                        }
                        iArr2[i8] = i9;
                        i8--;
                    }
                    iArr2[i8] = i5;
                }
            }
        }
        int i10 = 0;
        for (int i11 = 0; i11 < i4; i11++) {
            int i12 = iArr2[i11];
            if (i12 != i && dArr[i12] > -9.0d) {
                iArr[i10] = i12;
                i10++;
            }
        }
        return i10;
    }

    public static double c(double d, double d2) {
        return d > d2 ? Math.log1p(Math.exp(d2 - d)) + d : d2 + Math.log1p(Math.exp(d - d2));
    }

    public static final TT d(List list, C0332De1 c0332De1, double d, double d2, GE2 ge2, HE1 he1, TT tt, int i, boolean z) {
        int i2;
        double d3;
        double d4;
        String str = (String) SK.N(i, list);
        if (str == null || AbstractC2396Xa2.u(str, "<", false)) {
            return null;
        }
        int length = str.length();
        double d5 = tt.i;
        int i3 = tt.h;
        double d6 = tt.f;
        String str2 = tt.c;
        if (length <= 0 || str.charAt(0) != 9601) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            if (c0332De1 == null) {
                return new TT(tt, i, AbstractC5894mj.j(str2, lowerCase), tt.d, tt.e, tt.f, tt.g, 384);
            }
            int a2 = i3 >= 0 ? c0332De1.a(i3, lowerCase) : -1;
            if (a2 <= 0) {
                if (z) {
                    return null;
                }
                return new TT(tt, i, AbstractC5894mj.j(str2, lowerCase), tt.d, tt.e, d6 - d5, tt.g, -1, 0.0d);
            }
            int length2 = lowerCase.length();
            c0332De1.e.getClass();
            double min = Math.min(2.1d, (0.35d * length2) + d5);
            return new TT(tt, i, AbstractC5894mj.j(str2, lowerCase), tt.d, tt.e, (min - d5) + d6, tt.g, a2, min);
        }
        String lowerCase2 = str.substring(1).toLowerCase(Locale.ROOT);
        double d7 = 0.0d;
        if (c0332De1 != null) {
            int a3 = c0332De1.a(0, lowerCase2);
            if (a3 > 0) {
                int length3 = lowerCase2.length();
                c0332De1.e.getClass();
                d4 = Math.min(2.1d, (0.35d * length3) + 0.0d);
            } else {
                d4 = 0.0d;
            }
            if (z && a3 <= 0) {
                return null;
            }
            i2 = a3;
            d3 = d4;
        } else {
            i2 = 0;
            d3 = 0.0d;
        }
        if (str2.length() <= 0) {
            return new TT(tt, i, lowerCase2, tt.d, tt.e, d6 + d3, tt.g, i2, d3);
        }
        int i4 = GE2.l;
        long c = AbstractC4084fU2.c(str2);
        double f = (f(c0332De1, ge2, he1, tt, c) * d) + d6 + d2;
        if (c0332De1 != null) {
            if (i3 <= 0 || !c0332De1.c[i3]) {
                d7 = -d5;
            } else {
                c0332De1.e.getClass();
                d7 = 1.0d;
            }
        }
        return new TT(tt, i, lowerCase2, tt.e, c, d7 + f + d3, Math.min(2, tt.g + 1), i2, d3);
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static RT e(float[] fArr, int i, List list, GE2 ge2, float[] fArr2, UT ut) {
        ArrayList arrayList;
        float[] fArr3;
        int i2;
        int i3;
        double d;
        int i4;
        ArrayList arrayList2;
        int i5;
        int[] iArr;
        double d2;
        C0332De1 c0332De1;
        double d3;
        int[] iArr2;
        C0332De1 c0332De12;
        int i6;
        double[] dArr;
        int[] iArr3;
        int i7;
        TT tt;
        VT vt;
        int i8;
        int i9;
        double[] dArr2;
        C0332De1 c0332De13;
        int i10;
        HashMap hashMap;
        VT vt2;
        int i11;
        double d4;
        int i12;
        int i13;
        double d5;
        double[] dArr3;
        C0332De1 c0332De14;
        TT tt2;
        int i14;
        int[] iArr4;
        int i15;
        double d6;
        float[] fArr4 = fArr;
        int i16 = 1;
        double d7 = ge2.a;
        double d8 = ge2.b;
        int i17 = i + 1;
        int[] iArr5 = null;
        if (i <= 0 || fArr4.length % i17 != 0) {
            return null;
        }
        int length = fArr4.length / i17;
        C0332De1 c0332De15 = (C0332De1) ut.c;
        C0332De1 c0332De16 = (c0332De15 == null || c0332De15.d <= 0) ? null : c0332De15;
        ut.getClass();
        TT tt3 = new TT(null, -1, "", GE2.k, GE2.k, 0.0d, 0, 448);
        HashMap hashMap2 = new HashMap();
        double d9 = d8;
        double d10 = -1.0E30d;
        hashMap2.put(tt3, new VT(0.0d, -1.0E30d));
        double[] dArr4 = new double[i17];
        HashMap hashMap3 = hashMap2;
        int i18 = c0332De16 != null ? 32 : 16;
        int[] iArr6 = new int[i18];
        int i19 = 0;
        while (i19 < length) {
            int i20 = i19 * i17;
            for (int i21 = 0; i21 < i17; i21 += i16) {
                dArr4[i21] = fArr4[i20 + i21] - fArr2[i21];
            }
            int b = b(dArr4, i, iArr6, 16);
            double d11 = dArr4[i];
            HashMap hashMap4 = new HashMap((b + 2) * hashMap3.size());
            for (Map.Entry entry : hashMap3.entrySet()) {
                TT tt4 = (TT) entry.getKey();
                VT vt3 = (VT) entry.getValue();
                double[] dArr5 = dArr4;
                C0332De1 c0332De17 = c0332De16;
                int i22 = i17;
                double c = c(vt3.a, vt3.b);
                a(hashMap4, tt4, c + d11, -1.0E30d);
                int i23 = tt4.b;
                int i24 = 0;
                while (i24 < b) {
                    int i25 = iArr6[i24];
                    double d12 = dArr5[i25];
                    if (SK.N(i25, list) != null) {
                        if (i25 == i23) {
                            i15 = i25;
                            a(hashMap4, tt4, -1.0E30d, vt3.b + d12);
                            d6 = vt3.a + d12;
                        } else {
                            i15 = i25;
                            d6 = c + d12;
                        }
                        if (d6 > -5.0E29d) {
                            hashMap = hashMap4;
                            c0332De14 = c0332De17;
                            i14 = length;
                            vt2 = vt3;
                            i11 = b;
                            d5 = d9;
                            d4 = d7;
                            i12 = i24;
                            TT tt5 = tt4;
                            i13 = i23;
                            dArr3 = dArr5;
                            tt2 = tt4;
                            iArr4 = iArr6;
                            TT d13 = d(list, c0332De14, d7, d5, ge2, null, tt5, i15, false);
                            if (d13 != null) {
                                a(hashMap, d13, -1.0E30d, d6);
                            }
                            i24 = i12 + 1;
                            iArr6 = iArr4;
                            i23 = i13;
                            hashMap4 = hashMap;
                            d9 = d5;
                            tt4 = tt2;
                            length = i14;
                            c0332De17 = c0332De14;
                            vt3 = vt2;
                            b = i11;
                            d7 = d4;
                            dArr5 = dArr3;
                        }
                    }
                    hashMap = hashMap4;
                    vt2 = vt3;
                    i11 = b;
                    d4 = d7;
                    i12 = i24;
                    i13 = i23;
                    d5 = d9;
                    dArr3 = dArr5;
                    c0332De14 = c0332De17;
                    tt2 = tt4;
                    i14 = length;
                    iArr4 = iArr6;
                    i24 = i12 + 1;
                    iArr6 = iArr4;
                    i23 = i13;
                    hashMap4 = hashMap;
                    d9 = d5;
                    tt4 = tt2;
                    length = i14;
                    c0332De17 = c0332De14;
                    vt3 = vt2;
                    b = i11;
                    d7 = d4;
                    dArr5 = dArr3;
                }
                d9 = d9;
                dArr4 = dArr5;
                i17 = i22;
                c0332De16 = c0332De17;
                i16 = 1;
            }
            HashMap hashMap5 = hashMap4;
            int i26 = i17;
            int i27 = length;
            int i28 = b;
            double d14 = d7;
            double[] dArr6 = dArr4;
            int[] iArr7 = iArr6;
            double d15 = d9;
            C0332De1 c0332De18 = c0332De16;
            int i29 = i16;
            if (c0332De18 != null) {
                double[] dArr7 = dArr6;
                int b2 = b(dArr7, i, iArr7, i18);
                int i30 = i28;
                if (b2 > i30) {
                    for (Map.Entry entry2 : hashMap3.entrySet()) {
                        TT tt6 = (TT) entry2.getKey();
                        VT vt4 = (VT) entry2.getValue();
                        double c2 = c(vt4.a, vt4.b);
                        int i31 = i30;
                        while (i31 < b2) {
                            int i32 = iArr7[i31];
                            double d16 = i32 == tt6.b ? vt4.a + dArr7[i32] : c2 + dArr7[i32];
                            if (d16 > -5.0E29d) {
                                i7 = i31;
                                tt = tt6;
                                vt = vt4;
                                i8 = i30;
                                i9 = b2;
                                dArr2 = dArr7;
                                c0332De13 = c0332De18;
                                iArr3 = iArr7;
                                i10 = i29;
                                TT d17 = d(list, c0332De18, d14, d15, ge2, null, tt, i32, true);
                                if (d17 != null) {
                                    a(hashMap5, d17, -1.0E30d, d16);
                                }
                            } else {
                                iArr3 = iArr7;
                                i7 = i31;
                                tt = tt6;
                                vt = vt4;
                                i8 = i30;
                                i9 = b2;
                                dArr2 = dArr7;
                                c0332De13 = c0332De18;
                                i10 = i29;
                            }
                            i31 = i7 + 1;
                            i29 = i10;
                            iArr7 = iArr3;
                            tt6 = tt;
                            vt4 = vt;
                            i30 = i8;
                            b2 = i9;
                            dArr7 = dArr2;
                            c0332De18 = c0332De13;
                        }
                    }
                }
                iArr2 = iArr7;
                dArr = dArr7;
                c0332De12 = c0332De18;
                i6 = i29;
            } else {
                iArr2 = iArr7;
                c0332De12 = c0332De18;
                i6 = i29;
                dArr = dArr6;
            }
            if (hashMap5.size() <= 24) {
                hashMap3 = hashMap5;
            } else {
                List<Map.Entry> l0 = SK.l0(SK.k0(hashMap5.entrySet(), new IT(i6)), 24);
                HashMap hashMap6 = new HashMap(48);
                for (Map.Entry entry3 : l0) {
                    hashMap6.put(entry3.getKey(), entry3.getValue());
                }
                hashMap3 = hashMap6;
            }
            i19 += i6;
            i16 = i6;
            d10 = -1.0E30d;
            iArr6 = iArr2;
            d9 = d15;
            i17 = i26;
            length = i27;
            dArr4 = dArr;
            c0332De16 = c0332De12;
            d7 = d14;
            fArr4 = fArr;
        }
        C0332De1 c0332De19 = c0332De16;
        int i33 = i17;
        double d18 = d7;
        int i34 = i16;
        double d19 = d9;
        double d20 = d10;
        ArrayList arrayList3 = new ArrayList(hashMap3.size());
        for (Map.Entry entry4 : hashMap3.entrySet()) {
            TT tt7 = (TT) entry4.getKey();
            VT vt5 = (VT) entry4.getValue();
            double c3 = c(vt5.a, vt5.b) + tt7.f;
            String str = tt7.c;
            if (str.length() > 0) {
                int i35 = GE2.l;
                double f = (f(c0332De19, ge2, null, tt7, AbstractC4084fU2.c(str)) * d18) + d19;
                c0332De1 = c0332De19;
                if (c0332De1 == null) {
                    d3 = 0.0d;
                } else {
                    int i36 = tt7.h;
                    if (i36 <= 0 || !c0332De1.c[i36]) {
                        d3 = -tt7.i;
                    } else {
                        c0332De1.e.getClass();
                        d3 = 1.0d;
                    }
                }
                c3 += d3 + f;
            } else {
                c0332De1 = c0332De19;
            }
            arrayList3.add(new C1727Qp1(tt7, Double.valueOf(c3)));
            c0332De19 = c0332De1;
        }
        List<C1727Qp1> k0 = SK.k0(arrayList3, new IT(2));
        int max = Math.max(i34, ut.a);
        ArrayList arrayList4 = new ArrayList(max);
        HashSet hashSet = new HashSet();
        for (C1727Qp1 c1727Qp1 : k0) {
            double doubleValue = ((Number) c1727Qp1.O).doubleValue();
            ArrayList arrayList5 = new ArrayList();
            for (TT tt8 = (TT) c1727Qp1.N; tt8 != null; tt8 = tt8.a) {
                int i37 = tt8.b;
                if (i37 < 0) {
                    break;
                }
                arrayList5.add(Integer.valueOf(i37));
            }
            Collections.reverse(arrayList5);
            int[] p0 = SK.p0(arrayList5);
            StringBuilder sb = new StringBuilder();
            int length2 = p0.length;
            for (int i38 = 0; i38 < length2; i38 += i34) {
                sb.append((String) list.get(p0[i38]));
            }
            List h = a.h(0, AbstractC1564Pa2.s0(sb.toString().replace((char) 9601, ' ')).toString());
            ArrayList arrayList6 = new ArrayList();
            for (Object obj : h) {
                if (((String) obj).length() > 0) {
                    arrayList6.add(obj);
                }
            }
            String R = SK.R(arrayList6, " ", null, null, null, 62);
            if (arrayList4.isEmpty()) {
                iArr5 = p0;
            }
            if (((arrayList4.isEmpty() ? 1 : 0) ^ i34) == 0 || (R.length() != 0 && hashSet.add(R))) {
                hashSet.add(R);
                arrayList4.add(new ST(R, doubleValue));
                if (arrayList4.size() >= max) {
                    break;
                }
            }
        }
        int[] iArr8 = iArr5;
        if (!ut.b || iArr8 == null) {
            arrayList = arrayList4;
            fArr3 = new float[0];
        } else {
            float[] fArr5 = fArr;
            int length3 = fArr5.length / i33;
            int length4 = iArr8.length;
            if (length4 == 0 || length3 == 0) {
                arrayList = arrayList4;
                fArr3 = new float[0];
            } else {
                int i39 = length4 * 2;
                int i40 = i39 + 1;
                double[] dArr8 = new double[i40];
                for (int i41 = 0; i41 < i40; i41 += i34) {
                    dArr8[i41] = d20;
                }
                double[] dArr9 = new double[i40];
                byte[] bArr = new byte[length3 * i40];
                dArr8[0] = fArr5[i];
                dArr8[i34] = fArr5[iArr8[0]];
                int i42 = i34;
                while (i42 < length3) {
                    int i43 = i42 * i33;
                    int i44 = 0;
                    while (i44 < i40) {
                        double d21 = dArr8[i44];
                        if (i44 >= i34) {
                            d = dArr8[i44 - 1];
                            if (d > d21) {
                                i4 = i34;
                                if (i44 < 3) {
                                    arrayList2 = arrayList4;
                                    if (i44 % 2 == 1) {
                                        int i45 = i44 / 2;
                                        if (iArr8[i45] != iArr8[i45 - 1]) {
                                            double d22 = dArr8[i44 - 2];
                                            if (d22 > d) {
                                                i5 = 2;
                                                d = d22;
                                                int i46 = i44 % 2 != 0 ? i : iArr8[i44 / 2];
                                                if (d > -5.0E29d) {
                                                    iArr = iArr8;
                                                    d2 = d20;
                                                } else {
                                                    iArr = iArr8;
                                                    d2 = d + fArr5[i46 + i43];
                                                }
                                                dArr9[i44] = d2;
                                                bArr[(i42 * i40) + i44] = (byte) i5;
                                                i34 = 1;
                                                i44++;
                                                fArr5 = fArr;
                                                iArr8 = iArr;
                                                arrayList4 = arrayList2;
                                            }
                                        }
                                    }
                                    i5 = i4;
                                    if (i44 % 2 != 0) {
                                    }
                                    if (d > -5.0E29d) {
                                    }
                                    dArr9[i44] = d2;
                                    bArr[(i42 * i40) + i44] = (byte) i5;
                                    i34 = 1;
                                    i44++;
                                    fArr5 = fArr;
                                    iArr8 = iArr;
                                    arrayList4 = arrayList2;
                                } else {
                                    arrayList2 = arrayList4;
                                }
                                i5 = i4;
                                if (i44 % 2 != 0) {
                                }
                                if (d > -5.0E29d) {
                                }
                                dArr9[i44] = d2;
                                bArr[(i42 * i40) + i44] = (byte) i5;
                                i34 = 1;
                                i44++;
                                fArr5 = fArr;
                                iArr8 = iArr;
                                arrayList4 = arrayList2;
                            }
                        }
                        d = d21;
                        i4 = 0;
                        if (i44 < 3) {
                        }
                        i5 = i4;
                        if (i44 % 2 != 0) {
                        }
                        if (d > -5.0E29d) {
                        }
                        dArr9[i44] = d2;
                        bArr[(i42 * i40) + i44] = (byte) i5;
                        i34 = 1;
                        i44++;
                        fArr5 = fArr;
                        iArr8 = iArr;
                        arrayList4 = arrayList2;
                    }
                    i42 += i34;
                    fArr5 = fArr;
                    arrayList4 = arrayList4;
                    double[] dArr10 = dArr9;
                    dArr9 = dArr8;
                    dArr8 = dArr10;
                }
                arrayList = arrayList4;
                int[] iArr9 = iArr8;
                if (i40 >= 2) {
                    i2 = -1;
                    int i47 = i39 - 1;
                    if (dArr8[i47] > dArr8[i39]) {
                        i39 = i47;
                    }
                } else {
                    i2 = -1;
                }
                if (dArr8[i39] <= -5.0E29d) {
                    fArr3 = new float[0];
                } else {
                    double[] dArr11 = new double[length4];
                    for (int i48 = 0; i48 < length4; i48++) {
                        dArr11[i48] = d20;
                    }
                    int i49 = 1;
                    int i50 = length3 - 1;
                    while (i2 < i50) {
                        if (i39 % 2 == i49) {
                            int i51 = i39 / 2;
                            double d23 = fArr[(i50 * i33) + iArr9[i51]];
                            if (d23 > dArr11[i51]) {
                                dArr11[i51] = d23;
                            }
                        }
                        if (i50 > 0) {
                            i39 -= bArr[(i50 * i40) + i39];
                        }
                        i50 += i2;
                        i49 = 1;
                    }
                    ArrayList arrayList7 = new ArrayList();
                    int i52 = 0;
                    double d24 = Double.NaN;
                    for (int i53 = 0; i53 < length4; i53++) {
                        String str2 = (String) list.get(iArr9[i53]);
                        boolean z = str2.length() > 0 && str2.charAt(0) == 9601;
                        if (z) {
                            if (i52 > 0) {
                                arrayList7.add(Float.valueOf(BU2.k((float) Math.exp(d24), 0.0f, 1.0f)));
                            }
                            i52 = 0;
                            d24 = Double.NaN;
                        }
                        int i54 = 0;
                        int i55 = 0;
                        while (i54 < str2.length()) {
                            char charAt = str2.charAt(i54);
                            if (charAt == 9601 || AbstractC5857mZ2.c(charAt)) {
                                i3 = 1;
                            } else {
                                i3 = 1;
                                i55++;
                            }
                            i54 += i3;
                        }
                        if (i55 > 0 || !z) {
                            if (Double.isNaN(d24) || dArr11[i53] < d24) {
                                d24 = dArr11[i53];
                            }
                            i52 += i55;
                        }
                    }
                    if (i52 > 0) {
                        arrayList7.add(Float.valueOf(BU2.k((float) Math.exp(d24), 0.0f, 1.0f)));
                    }
                    int size = arrayList7.size();
                    float[] fArr6 = new float[size];
                    for (int i56 = 0; i56 < size; i56++) {
                        fArr6[i56] = ((Number) arrayList7.get(i56)).floatValue();
                    }
                    fArr3 = fArr6;
                }
            }
        }
        return new RT(arrayList, fArr3);
    }

    public static final double f(C0332De1 c0332De1, GE2 ge2, HE1 he1, TT tt, long j) {
        int i;
        int i2;
        double b;
        double b2 = ge2.b(tt.d, tt.e, j);
        if (he1 != null && (i2 = tt.g) < 2) {
            if (i2 == 0) {
                long j2 = GE2.k;
                b = ge2.b(j2, j2, j);
            } else {
                b = ge2.b(GE2.k, tt.e, j);
            }
            if (b > b2) {
                b2 = b;
            }
        }
        if (c0332De1 == null || (i = tt.h) <= 0 || !c0332De1.c[i]) {
            return b2;
        }
        c0332De1.e.getClass();
        if (b2 < -4.0d) {
            return -4.0d;
        }
        return b2;
    }
}
