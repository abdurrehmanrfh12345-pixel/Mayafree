package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* renamed from: aZ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2851aZ2 {
    public static final long a(int i) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException("The span value should be higher than 0".toString());
    }

    public static final Object b(C6332oT1 c6332oT1, AT1 at1) {
        Object obj = c6332oT1.N.get(at1);
        if (obj == null) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        if (r2.equals(r5.intValue() == 1 ? "1" : "0") != false) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0116 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ZA c(C3299cM1 c3299cM1, String str) {
        boolean z;
        int ordinal;
        YA ya;
        YA ya2;
        Iterator it;
        Object obj;
        boolean z2;
        Long l;
        String str2;
        String str3;
        Integer b = AbstractC3603dZ2.b(c3299cM1.j(str));
        RL1 g = c3299cM1.g(str);
        WA e = ZY2.e(c3299cM1.a, c3299cM1.g);
        int d = ZY2.d(c3299cM1);
        EnumC3550dM1 enumC3550dM1 = EnumC3550dM1.P;
        EnumC3550dM1 enumC3550dM12 = c3299cM1.h;
        boolean z3 = e.b;
        C6758qB c6758qB = e.a;
        if (enumC3550dM12 == enumC3550dM1 && b != null && z3 && !c6758qB.b() && d == 0) {
            if (c6758qB.f == b.intValue()) {
                String str4 = c3299cM1.e;
                if (str4.length() != 0) {
                }
                z = true;
                ordinal = enumC3550dM12.ordinal();
                if (ordinal == 0) {
                    String str5 = "";
                    String str6 = c3299cM1.j;
                    ZL1 zl1 = c3299cM1.o;
                    if (ordinal == 1) {
                        if ((zl1 != null ? zl1.a : null) != null) {
                            ya = new YA(zl1.b, TX2.b(AbstractC3603dZ2.b(zl1.a), b) ? 1 : 2, false);
                        } else if (c6758qB.b()) {
                            if (b != null) {
                                if (c6758qB.g == b.intValue()) {
                                    r11 = 1;
                                }
                            }
                            ya = new YA("pocketed", r11, false);
                        } else {
                            if (zl1 != null && (str2 = zl1.b) != null) {
                                str5 = str2;
                            } else if (str6 != null) {
                                str5 = str6;
                            }
                            ya = new YA(str5, 4, false);
                        }
                    } else if (ordinal != 2) {
                        if (ordinal != 3) {
                            throw new RuntimeException();
                        }
                        ya2 = null;
                    } else {
                        if (zl1 != null && (str3 = zl1.b) != null) {
                            str5 = str3;
                        } else if (str6 != null) {
                            str5 = str6;
                        }
                        ya = new YA(str5, 3, false);
                    }
                    ya2 = ya;
                } else {
                    if (c6758qB.b() && z3) {
                        if (b != null) {
                            if (c6758qB.g == b.intValue()) {
                                r11 = 1;
                            }
                        }
                        ya = new YA("pocketed", r11, true);
                        ya2 = ya;
                    }
                    ya2 = null;
                }
                String str7 = g == null ? g.c : null;
                it = c3299cM1.c.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object next = it.next();
                    if (TX2.b(((RL1) next).a, str)) {
                        obj = next;
                        break;
                    }
                }
                RL1 rl1 = (RL1) obj;
                boolean z4 = str7 == null && c3299cM1.l.contains(str7);
                long longValue = (str7 != null || (l = (Long) c3299cM1.u.get(str7)) == null) ? 0L : l.longValue();
                Set set = c3299cM1.q;
                if (b != null) {
                    if (set.contains(b.intValue() == 1 ? "1" : "0")) {
                        z2 = true;
                        return new ZA(c3299cM1.a, c3299cM1.h, b, rl1, g, c6758qB, (ArrayList) e.c, z, e.b, ya2, z4, longValue, z2, str7 == null && set.contains(str7), c3299cM1.r, c3299cM1.d(), d);
                    }
                }
                z2 = false;
                return new ZA(c3299cM1.a, c3299cM1.h, b, rl1, g, c6758qB, (ArrayList) e.c, z, e.b, ya2, z4, longValue, z2, str7 == null && set.contains(str7), c3299cM1.r, c3299cM1.d(), d);
            }
        }
        z = false;
        ordinal = enumC3550dM12.ordinal();
        if (ordinal == 0) {
        }
        if (g == null) {
        }
        it = c3299cM1.c.iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        RL1 rl12 = (RL1) obj;
        if (str7 == null) {
        }
        if (str7 != null) {
        }
        Set set2 = c3299cM1.q;
        if (b != null) {
        }
        z2 = false;
        return new ZA(c3299cM1.a, c3299cM1.h, b, rl12, g, c6758qB, (ArrayList) e.c, z, e.b, ya2, z4, longValue, z2, str7 == null && set2.contains(str7), c3299cM1.r, c3299cM1.d(), d);
    }
}
