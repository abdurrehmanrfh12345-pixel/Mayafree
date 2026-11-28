package defpackage;

import java.util.regex.Matcher;

/* loaded from: classes.dex */
public abstract class YV2 {
    public static WV2 a;

    public static final C3577dT0 a(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new C3577dT0(matcher, charSequence);
        }
        return null;
    }

    public static boolean b(int i, StringBuilder sb) {
        if (sb.length() == 0 || sb.charAt(sb.length() - 1) != 2375) {
            return false;
        }
        sb.setCharAt(sb.length() - 1, (char) i);
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object, UG1] */
    public static final Object c(C1882Sc0 c1882Sc0, int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int i2;
        Object obj;
        AbstractC0112Bb1 abstractC0112Bb1;
        YE0 ye0;
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb12 = c1882Sc0.N;
        if (!abstractC0112Bb12.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb12.R;
        UD0 g = AbstractC4793iJ2.g(c1882Sc0);
        loop0: while (true) {
            i2 = 1;
            obj = null;
            if (g == null) {
                abstractC0112Bb1 = null;
                break;
            }
            if ((((AbstractC0112Bb1) g.j0.f).Q & 1024) != 0) {
                while (abstractC0112Bb13 != null) {
                    if ((abstractC0112Bb13.P & 1024) != 0) {
                        abstractC0112Bb1 = abstractC0112Bb13;
                        C2199Vd1 c2199Vd1 = null;
                        while (abstractC0112Bb1 != null) {
                            if (abstractC0112Bb1 instanceof C1882Sc0) {
                                break loop0;
                            }
                            if ((abstractC0112Bb1.P & 1024) != 0 && (abstractC0112Bb1 instanceof AbstractC9091zW)) {
                                int i3 = 0;
                                for (AbstractC0112Bb1 abstractC0112Bb14 = ((AbstractC9091zW) abstractC0112Bb1).b0; abstractC0112Bb14 != null; abstractC0112Bb14 = abstractC0112Bb14.S) {
                                    if ((abstractC0112Bb14.P & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            abstractC0112Bb1 = abstractC0112Bb14;
                                        } else {
                                            if (c2199Vd1 == null) {
                                                c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                            }
                                            if (abstractC0112Bb1 != null) {
                                                c2199Vd1.c(abstractC0112Bb1);
                                                abstractC0112Bb1 = null;
                                            }
                                            c2199Vd1.c(abstractC0112Bb14);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            abstractC0112Bb1 = AbstractC4793iJ2.b(c2199Vd1);
                        }
                    }
                    abstractC0112Bb13 = abstractC0112Bb13.R;
                }
            }
            g = g.s();
            abstractC0112Bb13 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
        C1882Sc0 c1882Sc02 = (C1882Sc0) abstractC0112Bb1;
        if (c1882Sc02 != null) {
            QD1 qd1 = AbstractC2137Uo.a;
            if (TX2.b((XE0) c1882Sc02.f(qd1), (XE0) c1882Sc0.f(qd1))) {
                return null;
            }
        }
        XE0 xe0 = (XE0) c1882Sc0.f(AbstractC2137Uo.a);
        if (xe0 == null) {
            return null;
        }
        int i4 = 5;
        if (!C8866yc0.a(i, 5)) {
            i4 = 6;
            if (!C8866yc0.a(i, 6)) {
                i4 = 3;
                if (!C8866yc0.a(i, 3)) {
                    i4 = 4;
                    if (!C8866yc0.a(i, 4)) {
                        if (C8866yc0.a(i, 1)) {
                            i2 = 2;
                        } else if (!C8866yc0.a(i, 2)) {
                            throw new IllegalStateException("Unsupported direction for beyond bounds layout".toString());
                        }
                        ye0 = xe0.b;
                        if (ye0.b() > 0 || !ye0.d()) {
                            return interfaceC0543Ff0.l(XE0.g);
                        }
                        int c = xe0.n(i2) ? ye0.c() : ye0.f();
                        ?? obj2 = new Object();
                        C0123Be0 c0123Be0 = xe0.c;
                        c0123Be0.getClass();
                        UE0 ue0 = new UE0(c, c);
                        C2199Vd1 c2199Vd12 = (C2199Vd1) c0123Be0.O;
                        c2199Vd12.c(ue0);
                        obj2.N = ue0;
                        while (obj == null && xe0.m((UE0) obj2.N, i2)) {
                            UE0 ue02 = (UE0) obj2.N;
                            int i5 = ue02.a;
                            boolean n = xe0.n(i2);
                            int i6 = ue02.b;
                            if (n) {
                                i6++;
                            } else {
                                i5--;
                            }
                            UE0 ue03 = new UE0(i5, i6);
                            c2199Vd12.c(ue03);
                            c2199Vd12.n((UE0) obj2.N);
                            obj2.N = ue03;
                            ye0.e();
                            obj = interfaceC0543Ff0.l(new WE0(xe0, obj2, i2));
                        }
                        c2199Vd12.n((UE0) obj2.N);
                        ye0.e();
                        return obj;
                    }
                }
            }
        }
        i2 = i4;
        ye0 = xe0.b;
        if (ye0.b() > 0) {
        }
        return interfaceC0543Ff0.l(XE0.g);
    }

    public static String d(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (2432 <= charAt && charAt < 2944) {
                StringBuilder sb = new StringBuilder(str.length() + 4);
                int length = str.length();
                boolean z = false;
                for (int i2 = 0; i2 < length; i2++) {
                    char charAt2 = str.charAt(i2);
                    if (2432 > charAt2 || charAt2 >= 2944) {
                        sb.append(charAt2);
                    } else {
                        if (Character.getType((int) charAt2) == 0) {
                            return null;
                        }
                        if (charAt2 != 2510) {
                            if (charAt2 != 2519) {
                                if (charAt2 != 2677) {
                                    if (charAt2 != 2929) {
                                        if (charAt2 == 2544) {
                                            sb.append((char) 2352);
                                        } else if (charAt2 != 2545) {
                                            if (charAt2 == 2672) {
                                                sb.append((char) 2306);
                                            } else if (charAt2 == 2673) {
                                                z = true;
                                            } else if (charAt2 == 2902) {
                                                if (!b(2376, sb)) {
                                                    return null;
                                                }
                                            } else if (charAt2 != 2903) {
                                                int i3 = charAt2 - (65408 & charAt2);
                                                if ((1 > i3 || i3 >= 4) && ((5 > i3 || i3 >= 58) && ((60 > i3 || i3 >= 78) && i3 != 80 && ((88 > i3 || i3 >= 100) && (102 > i3 || i3 >= 112))))) {
                                                    return null;
                                                }
                                                int i4 = i3 + 2304;
                                                if (Character.getType(i4) == 0) {
                                                    return null;
                                                }
                                                if (z && ((2325 <= i4 && i4 < 2362) || (2392 <= i4 && i4 < 2400))) {
                                                    sb.append((char) i4);
                                                    sb.append((char) 2381);
                                                }
                                                if ((2325 <= i4 && i4 < 2362) || (2392 <= i4 && i4 < 2400)) {
                                                    z = false;
                                                }
                                                sb.append((char) i4);
                                            }
                                        }
                                    }
                                    sb.append((char) 2357);
                                } else {
                                    sb.append((char) 2381);
                                    sb.append((char) 2351);
                                }
                            }
                            if (!b(2380, sb)) {
                                return null;
                            }
                        } else {
                            sb.append((char) 2340);
                            sb.append((char) 2381);
                        }
                    }
                }
                return sb.toString();
            }
        }
        return str;
    }

    public static int e(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            case TYPE_UINT32_VALUE:
                return 14;
            default:
                return 0;
        }
    }
}
