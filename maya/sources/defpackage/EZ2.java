package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class EZ2 {
    public static final C4275gF2 a(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0543Ff0 interfaceC0543Ff0) {
        A8 a8 = new A8(interfaceC0959Jf0, 9);
        AbstractC1416Np2.h(1, interfaceC0543Ff0);
        C4275gF2 c4275gF2 = AbstractC8057vN1.a;
        return new C4275gF2(15, a8, interfaceC0543Ff0);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PE b(C3299cM1 c3299cM1, String str) {
        Object obj;
        int i;
        EnumC3550dM1 enumC3550dM1;
        EnumC3550dM1 enumC3550dM12;
        boolean z;
        int ordinal;
        boolean z2;
        OE oe;
        Long l;
        String str2;
        OE oe2;
        String str3;
        String str4;
        String j = c3299cM1.j(str);
        Iterator it = c3299cM1.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((RL1) obj).a, str)) {
                break;
            }
        }
        RL1 rl1 = (RL1) obj;
        RL1 g = c3299cM1.g(str);
        if (j != null) {
            String obj2 = AbstractC1564Pa2.s0(j).toString();
            Integer num = TX2.b(obj2, "0") ? 0 : TX2.b(obj2, "1") ? 1 : null;
            if (num != null) {
                i = num.intValue();
                NE f = DZ2.f(c3299cM1.g);
                C6633pg0 c6633pg0 = f.a;
                int f2 = c6633pg0.f();
                enumC3550dM1 = EnumC3550dM1.P;
                C4007fB1 c4007fB1 = c6633pg0.b;
                enumC3550dM12 = c3299cM1.h;
                boolean z3 = f.b;
                if (enumC3550dM12 == enumC3550dM1 && j != null && z3 && !AbstractC3830eU.b(f2) && c4007fB1.b == i) {
                    str4 = c3299cM1.e;
                    if (str4.length() != 0 || str4.equals(j)) {
                        z = true;
                        ordinal = enumC3550dM12.ordinal();
                        if (ordinal != 0) {
                            z2 = false;
                            if (AbstractC3830eU.b(f2) && z3) {
                                OE d = d(c6633pg0, i);
                                oe = new OE(d.b, d.a, true);
                                if (g != null) {
                                }
                                int[] iArr = c4007fB1.a;
                                int[] copyOf = Arrays.copyOf(iArr, iArr.length);
                                int i2 = c4007fB1.b;
                                boolean e = c4007fB1.e();
                                List a = z ? c6633pg0.a() : H30.N;
                                if (r3 == null) {
                                }
                                long longValue = (r3 != null || (l = (Long) c3299cM1.u.get(r3)) == null) ? 0L : l.longValue();
                                String str5 = c3299cM1.p;
                                if (str5 == null) {
                                }
                                Set set = c3299cM1.q;
                                return new PE(c3299cM1.a, c3299cM1.h, j, i, rl1, g, copyOf, i2, e, (ArrayList) f.c, a, z, f2, f.b, oe, r21, longValue, r22, (j == null && set.contains(j)) ? true : z2, (r3 == null && set.contains(r3)) ? true : z2, c3299cM1.r, c3299cM1.d());
                            }
                            oe = null;
                            if (g != null) {
                            }
                            int[] iArr2 = c4007fB1.a;
                            int[] copyOf2 = Arrays.copyOf(iArr2, iArr2.length);
                            int i22 = c4007fB1.b;
                            boolean e2 = c4007fB1.e();
                            List a2 = z ? c6633pg0.a() : H30.N;
                            if (r3 == null) {
                            }
                            long longValue2 = (r3 != null || (l = (Long) c3299cM1.u.get(r3)) == null) ? 0L : l.longValue();
                            String str52 = c3299cM1.p;
                            if (str52 == null) {
                            }
                            Set set2 = c3299cM1.q;
                            return new PE(c3299cM1.a, c3299cM1.h, j, i, rl1, g, copyOf2, i22, e2, (ArrayList) f.c, a2, z, f2, f.b, oe, r21, longValue2, r22, (j == null && set2.contains(j)) ? true : z2, (r3 == null && set2.contains(r3)) ? true : z2, c3299cM1.r, c3299cM1.d());
                        }
                        str2 = "";
                        String str6 = c3299cM1.j;
                        ZL1 zl1 = c3299cM1.o;
                        if (ordinal == 1) {
                            if (zl1 != null && zl1.a == null) {
                                oe2 = new OE(zl1.b, 3, false);
                            } else if (zl1 != null) {
                                oe2 = new OE(zl1.b, TX2.b(zl1.a, j) ? 1 : 2, false);
                            } else if (AbstractC3830eU.b(f2)) {
                                oe = d(c6633pg0, i);
                                z2 = false;
                            } else {
                                z2 = false;
                                oe = new OE(str6 != null ? str6 : "", 5, false);
                            }
                            oe = oe2;
                            z2 = false;
                        } else if (ordinal == 2) {
                            if (zl1 != null && (str3 = zl1.b) != null) {
                                str2 = str3;
                            } else if (str6 != null) {
                                str2 = str6;
                            }
                            oe = new OE(str2, 4, false);
                            z2 = false;
                        } else {
                            if (ordinal != 3) {
                                throw new RuntimeException();
                            }
                            z2 = false;
                            oe = null;
                        }
                        String str7 = g != null ? g.c : null;
                        int[] iArr22 = c4007fB1.a;
                        int[] copyOf22 = Arrays.copyOf(iArr22, iArr22.length);
                        int i222 = c4007fB1.b;
                        boolean e22 = c4007fB1.e();
                        List a22 = z ? c6633pg0.a() : H30.N;
                        boolean z4 = (str7 == null && c3299cM1.l.contains(str7)) ? true : z2;
                        long longValue22 = (str7 != null || (l = (Long) c3299cM1.u.get(str7)) == null) ? 0L : l.longValue();
                        String str522 = c3299cM1.p;
                        int i3 = str522 == null ? 1 : str522.equals(j) ? 2 : 3;
                        Set set22 = c3299cM1.q;
                        return new PE(c3299cM1.a, c3299cM1.h, j, i, rl1, g, copyOf22, i222, e22, (ArrayList) f.c, a22, z, f2, f.b, oe, z4, longValue22, i3, (j == null && set22.contains(j)) ? true : z2, (str7 == null && set22.contains(str7)) ? true : z2, c3299cM1.r, c3299cM1.d());
                    }
                }
                z = false;
                ordinal = enumC3550dM12.ordinal();
                if (ordinal != 0) {
                }
            }
        }
        i = 0;
        NE f3 = DZ2.f(c3299cM1.g);
        C6633pg0 c6633pg02 = f3.a;
        int f22 = c6633pg02.f();
        enumC3550dM1 = EnumC3550dM1.P;
        C4007fB1 c4007fB12 = c6633pg02.b;
        enumC3550dM12 = c3299cM1.h;
        boolean z32 = f3.b;
        if (enumC3550dM12 == enumC3550dM1) {
            str4 = c3299cM1.e;
            if (str4.length() != 0) {
            }
            z = true;
            ordinal = enumC3550dM12.ordinal();
            if (ordinal != 0) {
            }
        }
        z = false;
        ordinal = enumC3550dM12.ordinal();
        if (ordinal != 0) {
        }
    }

    public static final Integer c(String str, JSONObject jSONObject) {
        Object opt = jSONObject.opt(str);
        if (opt instanceof Integer) {
            return (Integer) opt;
        }
        if (opt instanceof Long) {
            Number number = (Number) opt;
            long longValue = number.longValue();
            if (-2147483648L <= longValue && longValue <= 2147483647L) {
                return Integer.valueOf((int) number.longValue());
            }
        }
        return null;
    }

    public static OE d(C6633pg0 c6633pg0, int i) {
        String str;
        int f = c6633pg0.f();
        switch (AbstractC8195vw.C(f)) {
            case 0:
            case 6:
                str = null;
                break;
            case 1:
                str = "checkmate";
                break;
            case 2:
                str = "stalemate";
                break;
            case 3:
                str = "fifty_moves";
                break;
            case 4:
                str = "repetition";
                break;
            case 5:
                str = "insufficient_material";
                break;
            default:
                throw new RuntimeException();
        }
        if (str == null) {
            str = "";
        }
        if (f == 2) {
            return new OE(str, c6633pg0.g() == i ? 1 : 2, false);
        }
        return AbstractC3830eU.a(f) ? new OE(str, 3, false) : new OE(str, 5, false);
    }
}
