package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class ZY2 {
    public static final EnumC6546pK1 a(C2332Wk2 c2332Wk2, int i) {
        if (c2332Wk2.a.a.length() != 0) {
            int f = c2332Wk2.f(i);
            if ((i != 0 && f == c2332Wk2.f(i - 1)) || (i != c2332Wk2.a.a.N.length() && f == c2332Wk2.f(i + 1))) {
                return c2332Wk2.a(i);
            }
        }
        return c2332Wk2.j(i);
    }

    public static int b(C3299cM1 c3299cM1, String str) {
        if (c3299cM1 == null || !TX2.b(c3299cM1.b, "carrom")) {
            return 1;
        }
        String j = c3299cM1.j(str);
        if (j == null) {
            return 2;
        }
        if (c3299cM1.h != EnumC3550dM1.P) {
            return 3;
        }
        int d = d(c3299cM1);
        if (d != 0) {
            return d;
        }
        String str2 = c3299cM1.e;
        return (str2.length() <= 0 || str2.equals(j)) ? 0 : 4;
    }

    public static final int c(FE0 fe0, EnumC2135Un1 enumC2135Un1) {
        return (int) (enumC2135Un1 == EnumC2135Un1.N ? fe0.q & 4294967295L : fe0.q >> 32);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00af A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int d(C3299cM1 c3299cM1) {
        Object rk1;
        JSONObject jSONObject;
        Integer num;
        int C;
        Set set = AbstractC5003jA.a;
        String str = c3299cM1.d;
        Integer num2 = null;
        if (str != null) {
            try {
                if (!(!AbstractC2396Xa2.p(str))) {
                    str = null;
                }
                if (str == null) {
                }
                rk1 = new JSONObject(str);
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            jSONObject = (JSONObject) rk1;
            if (jSONObject != null) {
                num = 1;
            } else if (!jSONObject.has("physics") || jSONObject.isNull("physics")) {
                num = 1;
            } else {
                Object opt = jSONObject.opt("physics");
                if (opt instanceof Integer) {
                    num2 = (Integer) opt;
                } else if (opt instanceof Long) {
                    Number number = (Number) opt;
                    if (number.longValue() >= -2147483648L && number.longValue() <= 2147483647L) {
                        num2 = Integer.valueOf((int) number.longValue());
                    }
                }
                num = num2;
            }
            int i = 3;
            if (num != null) {
                int intValue = num.intValue();
                Set set2 = AbstractC5003jA.a;
                if (set2.contains(num)) {
                    i = 1;
                } else if (intValue <= ((Number) SK.X(set2)).intValue()) {
                    i = 2;
                }
            }
            C = AbstractC8195vw.C(i);
            if (C != 0) {
                return 0;
            }
            if (C == 1) {
                return 9;
            }
            if (C == 2) {
                return 10;
            }
            throw new RuntimeException();
        }
        str = "{}";
        rk1 = new JSONObject(str);
        if (rk1 instanceof RK1) {
        }
        jSONObject = (JSONObject) rk1;
        if (jSONObject != null) {
        }
        int i2 = 3;
        if (num != null) {
        }
        C = AbstractC8195vw.C(i2);
        if (C != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0006, B:6:0x001b, B:8:0x0028, B:10:0x0030, B:12:0x0036, B:14:0x0048, B:16:0x0052, B:18:0x005d, B:22:0x005f, B:24:0x0067, B:26:0x0070, B:28:0x0078, B:30:0x0082, B:33:0x008b, B:36:0x00a0, B:39:0x00a5, B:42:0x00dd, B:44:0x00e1, B:45:0x00eb, B:47:0x00f3, B:51:0x010b, B:53:0x0119, B:58:0x015b, B:59:0x016c, B:61:0x0172, B:63:0x017e, B:65:0x0187, B:66:0x01a1, B:71:0x0195, B:73:0x019b, B:55:0x0121, B:75:0x00f8, B:77:0x0100, B:80:0x00ab, B:82:0x00b5, B:84:0x00c1, B:86:0x00cd, B:93:0x009b, B:96:0x007c, B:35:0x0094), top: B:3:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0006, B:6:0x001b, B:8:0x0028, B:10:0x0030, B:12:0x0036, B:14:0x0048, B:16:0x0052, B:18:0x005d, B:22:0x005f, B:24:0x0067, B:26:0x0070, B:28:0x0078, B:30:0x0082, B:33:0x008b, B:36:0x00a0, B:39:0x00a5, B:42:0x00dd, B:44:0x00e1, B:45:0x00eb, B:47:0x00f3, B:51:0x010b, B:53:0x0119, B:58:0x015b, B:59:0x016c, B:61:0x0172, B:63:0x017e, B:65:0x0187, B:66:0x01a1, B:71:0x0195, B:73:0x019b, B:55:0x0121, B:75:0x00f8, B:77:0x0100, B:80:0x00ab, B:82:0x00b5, B:84:0x00c1, B:86:0x00cd, B:93:0x009b, B:96:0x007c, B:35:0x0094), top: B:3:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0006, B:6:0x001b, B:8:0x0028, B:10:0x0030, B:12:0x0036, B:14:0x0048, B:16:0x0052, B:18:0x005d, B:22:0x005f, B:24:0x0067, B:26:0x0070, B:28:0x0078, B:30:0x0082, B:33:0x008b, B:36:0x00a0, B:39:0x00a5, B:42:0x00dd, B:44:0x00e1, B:45:0x00eb, B:47:0x00f3, B:51:0x010b, B:53:0x0119, B:58:0x015b, B:59:0x016c, B:61:0x0172, B:63:0x017e, B:65:0x0187, B:66:0x01a1, B:71:0x0195, B:73:0x019b, B:55:0x0121, B:75:0x00f8, B:77:0x0100, B:80:0x00ab, B:82:0x00b5, B:84:0x00c1, B:86:0x00cd, B:93:0x009b, B:96:0x007c, B:35:0x0094), top: B:3:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121 A[Catch: all -> 0x0023, LOOP:2: B:31:0x0088->B:55:0x0121, LOOP_END, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0006, B:6:0x001b, B:8:0x0028, B:10:0x0030, B:12:0x0036, B:14:0x0048, B:16:0x0052, B:18:0x005d, B:22:0x005f, B:24:0x0067, B:26:0x0070, B:28:0x0078, B:30:0x0082, B:33:0x008b, B:36:0x00a0, B:39:0x00a5, B:42:0x00dd, B:44:0x00e1, B:45:0x00eb, B:47:0x00f3, B:51:0x010b, B:53:0x0119, B:58:0x015b, B:59:0x016c, B:61:0x0172, B:63:0x017e, B:65:0x0187, B:66:0x01a1, B:71:0x0195, B:73:0x019b, B:55:0x0121, B:75:0x00f8, B:77:0x0100, B:80:0x00ab, B:82:0x00b5, B:84:0x00c1, B:86:0x00cd, B:93:0x009b, B:96:0x007c, B:35:0x0094), top: B:3:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f8 A[Catch: all -> 0x0023, TryCatch #0 {all -> 0x0023, blocks: (B:4:0x0006, B:6:0x001b, B:8:0x0028, B:10:0x0030, B:12:0x0036, B:14:0x0048, B:16:0x0052, B:18:0x005d, B:22:0x005f, B:24:0x0067, B:26:0x0070, B:28:0x0078, B:30:0x0082, B:33:0x008b, B:36:0x00a0, B:39:0x00a5, B:42:0x00dd, B:44:0x00e1, B:45:0x00eb, B:47:0x00f3, B:51:0x010b, B:53:0x0119, B:58:0x015b, B:59:0x016c, B:61:0x0172, B:63:0x017e, B:65:0x0187, B:66:0x01a1, B:71:0x0195, B:73:0x019b, B:55:0x0121, B:75:0x00f8, B:77:0x0100, B:80:0x00ab, B:82:0x00b5, B:84:0x00c1, B:86:0x00cd, B:93:0x009b, B:96:0x007c, B:35:0x0094), top: B:3:0x0006, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static WA e(String str, List list) {
        ArrayList arrayList;
        C6758qB b;
        C6758qB c6758qB;
        WA wa;
        Object obj;
        Integer c;
        KY1 ky1;
        Integer valueOf;
        C2752aB c2752aB;
        AbstractC3253cB a;
        synchronized (XA.a) {
            try {
                List k0 = SK.k0(list, new C6108na(15));
                if (!TX2.b(XA.b, str)) {
                    XA.b = str;
                    XA.c.clear();
                }
                boolean z = false;
                int i = 0;
                while (true) {
                    ArrayList arrayList2 = XA.c;
                    if (i >= arrayList2.size() || i >= k0.size()) {
                        break;
                    }
                    SA sa = (SA) arrayList2.get(i);
                    OL1 ol1 = (OL1) k0.get(i);
                    if (sa.a != ol1.a || !TX2.b(sa.b, ol1.b) || !TX2.b(sa.c, ol1.c)) {
                        break;
                    }
                    i++;
                }
                while (true) {
                    arrayList = XA.c;
                    if (arrayList.size() <= i) {
                        break;
                    }
                    arrayList.remove(arrayList.size() - 1);
                }
                SA sa2 = (SA) SK.T(arrayList);
                if (sa2 == null || (b = sa2.d) == null) {
                    List list2 = C3504dB.a;
                    b = C3504dB.b();
                }
                int size = k0.size();
                C6758qB c6758qB2 = b;
                int i2 = i;
                while (true) {
                    c6758qB = null;
                    if (i2 >= size) {
                        z = true;
                        break;
                    }
                    OL1 ol12 = (OL1) k0.get(i2);
                    try {
                        obj = new JSONObject(ol12.c);
                    } catch (Throwable th) {
                        obj = new RK1(th);
                    }
                    boolean z2 = obj instanceof RK1;
                    Object obj2 = obj;
                    if (z2) {
                        obj2 = null;
                    }
                    JSONObject jSONObject = (JSONObject) obj2;
                    if (jSONObject != null && (c = EZ2.c("x", jSONObject)) != null) {
                        int intValue = c.intValue();
                        Integer c2 = EZ2.c("angle", jSONObject);
                        if (c2 != null) {
                            int intValue2 = c2.intValue();
                            Integer c3 = EZ2.c("power", jSONObject);
                            if (c3 != null) {
                                KY1 ky12 = new KY1(intValue, intValue2, c3.intValue());
                                if (!ky12.a()) {
                                    ky12 = null;
                                }
                                ky1 = ky12;
                                String str2 = ol12.b;
                                String obj3 = str2 == null ? AbstractC1564Pa2.s0(str2).toString() : null;
                                valueOf = !TX2.b(obj3, "0") ? Integer.valueOf(z ? 1 : 0) : TX2.b(obj3, "1") ? 1 : null;
                                if (ky1 != null && valueOf != null) {
                                    List list3 = C3504dB.a;
                                    a = C3504dB.a(c6758qB2, valueOf.intValue(), ky1, z);
                                    if (a instanceof C2752aB) {
                                        c2752aB = (C2752aB) a;
                                        if (c2752aB == null) {
                                            break;
                                        }
                                        ArrayList arrayList3 = XA.c;
                                        int i3 = ol12.a;
                                        arrayList3.add(new SA(i3, ol12.b, ol12.c, c2752aB.a, new C3049bM1(i3, valueOf.intValue(), ky1, ol12.e, c2752aB.b)));
                                        c6758qB2 = c2752aB.a;
                                        i2++;
                                        z = false;
                                    }
                                }
                                c2752aB = null;
                                if (c2752aB == null) {
                                }
                            }
                        }
                    }
                    ky1 = null;
                    String str22 = ol12.b;
                    if (str22 == null) {
                    }
                    if (!TX2.b(obj3, "0")) {
                    }
                    if (ky1 != null) {
                        List list32 = C3504dB.a;
                        a = C3504dB.a(c6758qB2, valueOf.intValue(), ky1, z);
                        if (a instanceof C2752aB) {
                        }
                    }
                    c2752aB = null;
                    if (c2752aB == null) {
                    }
                }
                ArrayList arrayList4 = XA.c;
                ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    arrayList5.add(((SA) it.next()).e);
                }
                ArrayList arrayList6 = XA.c;
                if (arrayList6.size() >= 2) {
                    c6758qB = ((SA) arrayList6.get(arrayList6.size() - 2)).d;
                } else if (arrayList6.size() == 1) {
                    List list4 = C3504dB.a;
                    c6758qB = C3504dB.b();
                }
                wa = new WA(c6758qB2, z, arrayList5, c6758qB);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return wa;
    }

    public static final int f(int i, int i2) {
        int C = AbstractC8195vw.C(i2);
        if (C == 0) {
            return 1;
        }
        if (C == 1) {
            int C2 = AbstractC8195vw.C(i);
            if (C2 == 0) {
                return 1;
            }
            if (C2 == 1) {
                return 2;
            }
            if (C2 != 2) {
                throw new RuntimeException();
            }
        } else if (C != 2) {
            throw new RuntimeException();
        }
        return 3;
    }
}
