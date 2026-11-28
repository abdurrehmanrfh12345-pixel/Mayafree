package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* renamed from: rX2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7098rX2 {
    public static Double a(ArrayList arrayList, int i) {
        if (i <= 0 || arrayList.size() < i + 1) {
            return null;
        }
        return b(((Number) arrayList.get((arrayList.size() - 1) - i)).doubleValue(), ((Number) SK.S(arrayList)).doubleValue());
    }

    public static Double b(double d, double d2) {
        if (d == 0.0d) {
            return null;
        }
        return Double.valueOf(((d2 - d) / d) * 100.0d);
    }

    public static List c(ArrayList arrayList, int i) {
        if (i <= 0 || arrayList.size() < i) {
            return H30.N;
        }
        double d = 2.0d / (i + 1);
        ArrayList arrayList2 = new ArrayList((arrayList.size() - i) + 1);
        double C = SK.C(SK.l0(arrayList, i));
        arrayList2.add(Double.valueOf(C));
        int size = arrayList.size();
        while (i < size) {
            C = ((1 - d) * C) + (((Number) arrayList.get(i)).doubleValue() * d);
            arrayList2.add(Double.valueOf(C));
            i++;
        }
        return arrayList2;
    }

    public static String d(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x0502, code lost:
    
        if (r8 < (-1.5d)) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x048e, code lost:
    
        if (r8 < (-2.0d)) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0491, code lost:
    
        r2 = r4;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0470  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7634tg2 e(C5040jJ0 c5040jJ0, Double d, Double d2) {
        double d3;
        Double d4;
        Double d5;
        List m0;
        Double d6;
        Double d7;
        Double d8;
        Double d9;
        C1727Qp1 c1727Qp1;
        Double d10;
        int i;
        boolean z;
        boolean z2;
        Double d11;
        Double valueOf;
        List c;
        boolean z3;
        int i2;
        PO0 po0;
        Double f;
        C3409co c3409co;
        double d12;
        EnumC3666dp2 enumC3666dp2;
        Double d13 = null;
        if (c5040jJ0.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(UK.t(c5040jJ0, 10));
        ListIterator listIterator = c5040jJ0.listIterator(0);
        while (true) {
            C7910un0 c7910un0 = (C7910un0) listIterator;
            if (!c7910un0.hasNext()) {
                break;
            }
            arrayList.add(Double.valueOf(((C2281Vy) c7910un0.next()).e));
        }
        double doubleValue = ((Number) SK.S(arrayList)).doubleValue();
        Double f2 = f(arrayList, 20);
        Double f3 = f(arrayList, 50);
        Double f4 = f(arrayList, 200);
        int i3 = 1;
        if (c5040jJ0.d() < 15) {
            d3 = doubleValue;
            d4 = f2;
        } else {
            C9204zy0 v = BU2.v(1, c5040jJ0.d());
            ArrayList arrayList2 = new ArrayList(UK.t(v, 10));
            C8954yy0 it = v.iterator();
            while (it.P) {
                int a = it.a();
                C2281Vy c2281Vy = (C2281Vy) c5040jJ0.get(a);
                double d14 = ((C2281Vy) c5040jJ0.get(a - i3)).e;
                double d15 = c2281Vy.c;
                double d16 = c2281Vy.d;
                arrayList2.add(Double.valueOf(Math.max(d15 - d16, Math.max(Math.abs(d15 - d14), Math.abs(d16 - d14)))));
                f2 = f2;
                doubleValue = doubleValue;
                i3 = 1;
            }
            d3 = doubleValue;
            d4 = f2;
            double C = SK.C(SK.l0(arrayList2, 14));
            int size = arrayList2.size();
            for (int i4 = 14; i4 < size; i4++) {
                C = (((Number) arrayList2.get(i4)).doubleValue() + (C * 13)) / 14;
            }
            d13 = Double.valueOf(C);
        }
        ArrayList arrayList3 = new ArrayList(UK.t(c5040jJ0, 10));
        ListIterator listIterator2 = c5040jJ0.listIterator(0);
        while (true) {
            C7910un0 c7910un02 = (C7910un0) listIterator2;
            if (!c7910un02.hasNext()) {
                break;
            }
            arrayList3.add(Long.valueOf(((C2281Vy) c7910un02.next()).f));
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (((Number) next).longValue() > 0) {
                arrayList4.add(next);
            }
        }
        if (arrayList4.size() >= 21) {
            Iterator it3 = SK.m0(20, SK.G(arrayList4)).iterator();
            int i5 = 0;
            double d17 = 0.0d;
            while (it3.hasNext()) {
                d17 += ((Number) it3.next()).longValue();
                i5++;
                if (i5 < 0) {
                    TK.r();
                    throw null;
                }
            }
            double d18 = i5 == 0 ? Double.NaN : d17 / i5;
            if (d18 > 0.0d) {
                d5 = Double.valueOf(((Number) SK.S(arrayList4)).doubleValue() / d18);
                m0 = SK.m0(90, c5040jJ0);
                if (m0.size() >= 9) {
                    c1727Qp1 = new C1727Qp1(null, null);
                    d6 = d13;
                    d7 = d5;
                    d8 = d4;
                    d9 = f4;
                } else {
                    double d19 = ((C2281Vy) SK.S(m0)).e;
                    int size2 = m0.size() - 3;
                    Double d20 = null;
                    int i6 = 3;
                    Double d21 = null;
                    while (i6 < size2) {
                        Double d22 = f4;
                        int i7 = size2;
                        double d23 = ((C2281Vy) m0.get(i6)).d;
                        Double d24 = d13;
                        Double d25 = d5;
                        double d26 = ((C2281Vy) m0.get(i6)).c;
                        int i8 = i6 - 3;
                        int i9 = i6 + 3;
                        if (i8 <= i9) {
                            int i10 = i8;
                            z = true;
                            z2 = true;
                            while (true) {
                                if (i10 != i6) {
                                    boolean z4 = z;
                                    d10 = d4;
                                    i = i6;
                                    if (((C2281Vy) m0.get(i10)).d < d23) {
                                        z4 = false;
                                    }
                                    z = z4;
                                    if (((C2281Vy) m0.get(i10)).c > d26) {
                                        z2 = false;
                                    }
                                } else {
                                    d10 = d4;
                                    i = i6;
                                }
                                if (i10 == i9) {
                                    break;
                                }
                                i10++;
                                d4 = d10;
                                i6 = i;
                            }
                        } else {
                            d10 = d4;
                            i = i6;
                            z = true;
                            z2 = true;
                        }
                        if (z && d23 < d19 && (d21 == null || d23 > d21.doubleValue())) {
                            d21 = Double.valueOf(d23);
                        }
                        if (z2 && d26 > d19 && (d20 == null || d26 < d20.doubleValue())) {
                            d20 = Double.valueOf(d26);
                        }
                        i6 = i + 1;
                        f4 = d22;
                        size2 = i7;
                        d13 = d24;
                        d5 = d25;
                        d4 = d10;
                    }
                    d6 = d13;
                    d7 = d5;
                    d8 = d4;
                    d9 = f4;
                    c1727Qp1 = new C1727Qp1(d21, d20);
                }
                Double d27 = (Double) c1727Qp1.N;
                Double d28 = (Double) c1727Qp1.O;
                int i11 = 15;
                if (arrayList.size() >= 15) {
                    d11 = d28;
                    valueOf = null;
                } else {
                    int i12 = 1;
                    double d29 = 0.0d;
                    double d30 = 0.0d;
                    while (true) {
                        double doubleValue2 = ((Number) arrayList.get(i12)).doubleValue() - ((Number) arrayList.get(i12 - 1)).doubleValue();
                        if (doubleValue2 >= 0.0d) {
                            d30 += doubleValue2;
                        } else {
                            d29 -= doubleValue2;
                        }
                        if (i12 == 14) {
                            break;
                        }
                        i12++;
                    }
                    double d31 = 14;
                    double d32 = d30 / d31;
                    double d33 = d29 / d31;
                    int size3 = arrayList.size();
                    while (i11 < size3) {
                        double doubleValue3 = ((Number) arrayList.get(i11)).doubleValue() - ((Number) arrayList.get(i11 - 1)).doubleValue();
                        Double d34 = d28;
                        int i13 = size3;
                        double d35 = 13;
                        d32 = ((d32 * d35) + (doubleValue3 > 0.0d ? doubleValue3 : 0.0d)) / d31;
                        d33 = ((d33 * d35) + (doubleValue3 < 0.0d ? -doubleValue3 : 0.0d)) / d31;
                        i11++;
                        size3 = i13;
                        d28 = d34;
                    }
                    d11 = d28;
                    valueOf = d33 == 0.0d ? d32 == 0.0d ? Double.valueOf(50.0d) : Double.valueOf(100.0d) : Double.valueOf(100.0d - (100.0d / ((d32 / d33) + 1.0d)));
                }
                c = c(arrayList, 12);
                List c2 = c(arrayList, 26);
                if (!c.isEmpty() || c2.isEmpty()) {
                    z3 = false;
                    i2 = 20;
                    po0 = null;
                } else {
                    int min = Math.min(c.size(), c2.size());
                    z3 = false;
                    C9204zy0 v2 = BU2.v(0, min);
                    ArrayList arrayList5 = new ArrayList(UK.t(v2, 10));
                    C8954yy0 it4 = v2.iterator();
                    while (it4.P) {
                        int a2 = it4.a();
                        arrayList5.add(Double.valueOf(((Number) c.get((c.size() - min) + a2)).doubleValue() - ((Number) c2.get((c2.size() - min) + a2)).doubleValue()));
                    }
                    Double d36 = (Double) SK.T(c(arrayList5, 9));
                    po0 = new PO0(((Number) SK.S(arrayList5)).doubleValue(), d36, d36 != null ? Double.valueOf(((Number) SK.S(arrayList5)).doubleValue() - d36.doubleValue()) : null);
                    i2 = 20;
                }
                f = f(arrayList, i2);
                if (f == null) {
                    double doubleValue4 = f.doubleValue();
                    Iterator it5 = SK.m0(i2, arrayList).iterator();
                    double d37 = 0.0d;
                    while (it5.hasNext()) {
                        double doubleValue5 = ((Number) it5.next()).doubleValue() - doubleValue4;
                        d37 += doubleValue5 * doubleValue5;
                    }
                    double sqrt = Math.sqrt(d37 / 20) * 2.0d;
                    c3409co = new C3409co(doubleValue4 - sqrt, doubleValue4, doubleValue4 + sqrt);
                } else {
                    c3409co = null;
                }
                Double valueOf2 = d6 == null ? d3 == 0.0d ? null : Double.valueOf((d6.doubleValue() / d3) * 100.0d) : null;
                Double valueOf3 = (d != null || d2 == null || d.doubleValue() <= d2.doubleValue()) ? null : Double.valueOf(BU2.j(((d3 - d2.doubleValue()) / (d.doubleValue() - d2.doubleValue())) * 100.0d, 0.0d, 100.0d));
                Double a3 = a(arrayList, 5);
                Double a4 = a(arrayList, 21);
                Double a5 = a(arrayList, 63);
                EnumC3666dp2 enumC3666dp22 = EnumC3666dp2.DOWN;
                EnumC3666dp2 enumC3666dp23 = EnumC3666dp2.UP;
                EnumC3666dp2 enumC3666dp24 = EnumC3666dp2.SIDEWAYS;
                if (f3 != null) {
                    if (d8 != null) {
                        d12 = d3;
                        Double b = b(d8.doubleValue(), d12);
                        if (b != null) {
                            double doubleValue6 = b.doubleValue();
                            if (doubleValue6 <= 2.0d) {
                            }
                            enumC3666dp22 = enumC3666dp23;
                            enumC3666dp2 = enumC3666dp22;
                            return new C7634tg2(d12, d8, f3, d9, valueOf, po0, c3409co, d6, valueOf2, d, d2, valueOf3, a3, a4, a5, d27, d11, d7, enumC3666dp2, c5040jJ0.d());
                        }
                    } else {
                        d12 = d3;
                    }
                    enumC3666dp2 = enumC3666dp24;
                    return new C7634tg2(d12, d8, f3, d9, valueOf, po0, c3409co, d6, valueOf2, d, d2, valueOf3, a3, a4, a5, d27, d11, d7, enumC3666dp2, c5040jJ0.d());
                }
                d12 = d3;
                Double b2 = b(f3.doubleValue(), d12);
                if (b2 != null) {
                    double doubleValue7 = b2.doubleValue();
                    boolean z5 = (d8 == null || d8.doubleValue() <= f3.doubleValue() || (d9 != null && f3.doubleValue() <= d9.doubleValue())) ? z3 : true;
                    if (d8 != null && d8.doubleValue() < f3.doubleValue() && (d9 == null || f3.doubleValue() < d9.doubleValue())) {
                        z3 = true;
                    }
                    if (doubleValue7 <= 1.5d || !z5) {
                        if (doubleValue7 <= 1.5d) {
                            if (doubleValue7 < -1.5d && z3) {
                                enumC3666dp22 = EnumC3666dp2.STRONG_DOWN;
                            }
                        }
                        enumC3666dp22 = enumC3666dp23;
                    } else {
                        enumC3666dp22 = EnumC3666dp2.STRONG_UP;
                    }
                    enumC3666dp2 = enumC3666dp22;
                    return new C7634tg2(d12, d8, f3, d9, valueOf, po0, c3409co, d6, valueOf2, d, d2, valueOf3, a3, a4, a5, d27, d11, d7, enumC3666dp2, c5040jJ0.d());
                }
                enumC3666dp2 = enumC3666dp24;
                return new C7634tg2(d12, d8, f3, d9, valueOf, po0, c3409co, d6, valueOf2, d, d2, valueOf3, a3, a4, a5, d27, d11, d7, enumC3666dp2, c5040jJ0.d());
            }
        }
        d5 = null;
        m0 = SK.m0(90, c5040jJ0);
        if (m0.size() >= 9) {
        }
        Double d272 = (Double) c1727Qp1.N;
        Double d282 = (Double) c1727Qp1.O;
        int i112 = 15;
        if (arrayList.size() >= 15) {
        }
        c = c(arrayList, 12);
        List c22 = c(arrayList, 26);
        if (c.isEmpty()) {
        }
        z3 = false;
        i2 = 20;
        po0 = null;
        f = f(arrayList, i2);
        if (f == null) {
        }
        if (d6 == null) {
        }
        if (d != null) {
        }
        Double a32 = a(arrayList, 5);
        Double a42 = a(arrayList, 21);
        Double a52 = a(arrayList, 63);
        EnumC3666dp2 enumC3666dp222 = EnumC3666dp2.DOWN;
        EnumC3666dp2 enumC3666dp232 = EnumC3666dp2.UP;
        EnumC3666dp2 enumC3666dp242 = EnumC3666dp2.SIDEWAYS;
        if (f3 != null) {
        }
    }

    public static Double f(ArrayList arrayList, int i) {
        if (i <= 0 || arrayList.size() < i) {
            return null;
        }
        return Double.valueOf(SK.C(SK.m0(i, arrayList)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if (r3 <= 1.0000008f) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x000b, code lost:
    
        if (r3 >= (-8.34465E-7f)) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x000d, code lost:
    
        r3 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x000f, code lost:
    
        r3 = Float.NaN;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int g(float f, float[] fArr, int i) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f > 1.0f) {
            }
        }
        fArr[i] = f;
        return !Float.isNaN(f) ? 1 : 0;
    }

    public static String h(JL2 jl2) {
        StringBuilder sb = new StringBuilder(jl2.g());
        for (int i = 0; i < jl2.g(); i++) {
            byte d = jl2.d(i);
            if (d == 34) {
                sb.append("\\\"");
            } else if (d == 39) {
                sb.append("\\'");
            } else if (d != 92) {
                switch (d) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case TYPE_UINT32_VALUE:
                        sb.append("\\r");
                        break;
                    default:
                        if (d < 32 || d > 126) {
                            sb.append('\\');
                            sb.append((char) (((d >>> 6) & 3) + 48));
                            sb.append((char) (((d >>> 3) & 7) + 48));
                            sb.append((char) ((d & 7) + 48));
                            break;
                        } else {
                            sb.append((char) d);
                            break;
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }
}
