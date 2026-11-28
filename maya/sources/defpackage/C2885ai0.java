package defpackage;

import java.util.Iterator;
import java.util.Locale;
import java.util.Set;

/* renamed from: ai0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2885ai0 {
    public volatile int b;
    public volatile WW d;
    public final InterfaceC0439Ef0 a = C1378Ng0.U;
    public volatile InterfaceC0439Ef0 c = C1378Ng0.V;
    public C3887ei0 e = new C3887ei0(0, 0, 511);

    /* JADX WARN: Removed duplicated region for block: B:81:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4138fi0 a(C2885ai0 c2885ai0, String str, String str2, boolean z, int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C0025Af2 u;
        C0025Af2 c0025Af2;
        Object rk1;
        C3887ei0 c3887ei0;
        C3136bi0 a;
        String str3;
        String c;
        String str4;
        String str5;
        String R;
        Object obj;
        C4138fi0 c4138fi0;
        String str6;
        String str7;
        String str8;
        synchronized (c2885ai0) {
            try {
                long longValue = ((Number) c2885ai0.a.a()).longValue();
                if (z) {
                    WW ww = c2885ai0.d;
                    if (ww != null) {
                        u = ww.p(longValue);
                        c0025Af2 = u;
                    }
                    c0025Af2 = null;
                } else {
                    WW ww2 = c2885ai0.d;
                    if (ww2 != null) {
                        u = ww2.u(longValue);
                        c0025Af2 = u;
                    }
                    c0025Af2 = null;
                }
                try {
                    rk1 = (Boolean) c2885ai0.c.a();
                    rk1.getClass();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj2 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                C3386ci0 c3386ci0 = new C3386ci0(str2, str, longValue, ((Boolean) rk1).booleanValue(), c2885ai0.b, c0025Af2);
                Set set = AbstractC4389gi0.a;
                if (z) {
                    c3887ei0 = c2885ai0.e;
                } else {
                    C3887ei0 c3887ei02 = c2885ai0.e;
                    c3887ei0 = new C3887ei0(c3887ei02.a, c3887ei02.b, c3887ei02.c, c3887ei02.d, c3887ei02.e, c3887ei02.f, c3887ei02.g, c3887ei02.h, c3887ei02.i);
                }
                a = AbstractC4389gi0.a(c3887ei0, c3386ci0);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        int i2 = a.a;
        if (i2 == 1 && a.b == 1) {
            return null;
        }
        switch (AbstractC8195vw.C(i2)) {
            case 0:
                str3 = null;
                break;
            case 1:
                C6909qm2 c6909qm2 = C6909qm2.a;
                str3 = C6909qm2.c("gfFight", new C1727Qp1[0]);
                break;
            case 2:
                C6909qm2 c6909qm22 = C6909qm2.a;
                str3 = C6909qm2.c("gfHold", new C1727Qp1[0]);
                break;
            case 3:
                C6909qm2 c6909qm23 = C6909qm2.a;
                str3 = C6909qm2.c("gfHalfSorry", new C1727Qp1[0]);
                break;
            case 4:
                C6909qm2 c6909qm24 = C6909qm2.a;
                str3 = C6909qm2.c("gfMakeUp", new C1727Qp1[0]);
                break;
            case 5:
                C6909qm2 c6909qm25 = C6909qm2.a;
                str3 = C6909qm2.c("gfFade", new C1727Qp1[0]);
                break;
            case 6:
                C6909qm2 c6909qm26 = C6909qm2.a;
                str3 = C6909qm2.c("gfStopFight", new C1727Qp1[0]);
                break;
            case 7:
                C6909qm2 c6909qm27 = C6909qm2.a;
                str3 = C6909qm2.c("gfCare", new C1727Qp1[0]);
                break;
            case 8:
                C6909qm2 c6909qm28 = C6909qm2.a;
                str3 = C6909qm2.c("gfCrisis", new C1727Qp1[0]);
                break;
            case 9:
                C6909qm2 c6909qm29 = C6909qm2.a;
                str3 = C6909qm2.c("gfTease", new C1727Qp1[0]);
                break;
            case 10:
                C6909qm2 c6909qm210 = C6909qm2.a;
                str3 = C6909qm2.c("gfLongGap", new C1727Qp1("days", String.valueOf(a.c)));
                break;
            default:
                throw new RuntimeException();
        }
        int i3 = a.b;
        if (i3 == 1) {
            c = null;
        } else {
            C6909qm2 c6909qm211 = C6909qm2.a;
            c = C6909qm2.c("gfTears", new C1727Qp1("kind", AbstractC3637di0.b(i3)));
        }
        if (str3 == null && c == null) {
            R = null;
        } else {
            EnumC2630Zh0 enumC2630Zh0 = (EnumC2630Zh0) a.e;
            enumC2630Zh0.getClass();
            int C = AbstractC8195vw.C(i);
            if (C != 0 && C != 1) {
                if (C == 2) {
                    EnumC2630Zh0.Q.getClass();
                    Set set2 = AbstractC3953ey2.a.g;
                    Iterator it = enumC2630Zh0.O.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (set2.contains((String) obj)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    String str9 = (String) obj;
                    if (str9 != null) {
                        str4 = AbstractC1815Rl1.g("[", str9, "]");
                    }
                } else {
                    if (C != 3) {
                        throw new RuntimeException();
                    }
                    str4 = enumC2630Zh0.P;
                }
                if (str4 == null) {
                    C6909qm2 c6909qm212 = C6909qm2.a;
                    str5 = C6909qm2.c("gfMoodTag", new C1727Qp1("tag", str4));
                } else {
                    str5 = null;
                }
                R = SK.R(AbstractC6140ni.v(new String[]{str3, c, str5}), "\n", null, null, null, 62);
            }
            str4 = null;
            if (str4 == null) {
            }
            R = SK.R(AbstractC6140ni.v(new String[]{str3, c, str5}), "\n", null, null, null, 62);
        }
        if (!z || interfaceC0543Ff0 == null) {
            c4138fi0 = null;
        } else {
            switch (a.a) {
                case 1:
                    str6 = "NONE";
                    break;
                case 2:
                    str6 = "FIGHT";
                    break;
                case 3:
                    str6 = "HOLD";
                    break;
                case 4:
                    str6 = "HALF_SORRY";
                    break;
                case 5:
                    str6 = "MAKE_UP";
                    break;
                case 6:
                    str6 = "FADE";
                    break;
                case 7:
                    str6 = "STOP";
                    break;
                case 8:
                    str6 = "CARE";
                    break;
                case 9:
                    str6 = "CRISIS";
                    break;
                case 10:
                    str6 = "TEASE";
                    break;
                case 11:
                    str6 = "LONG_GAP";
                    break;
                default:
                    throw null;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = str6.toLowerCase(locale);
            String str10 = ((EnumC2630Zh0) a.e).N;
            String b = AbstractC3637di0.b(a.b);
            String str11 = (String) a.f;
            int i4 = c2885ai0.b;
            if (i4 != 0) {
                if (i4 == 1) {
                    c4138fi0 = null;
                    str8 = "HIGH";
                } else {
                    if (i4 != 2) {
                        throw null;
                    }
                    str8 = "MEDIUM";
                    c4138fi0 = null;
                }
                str7 = str8.toLowerCase(locale);
            } else {
                c4138fi0 = null;
                str7 = null;
            }
            String lowerCase2 = AT0.n(i).toLowerCase(locale);
            boolean z2 = R != null;
            StringBuilder o = AbstractC8195vw.o("GF tone=", lowerCase, " mood=", str10, " tears=");
            AbstractC3637di0.o(o, b, " why=", str11, " knob=");
            AbstractC3637di0.o(o, str7, " voice=", lowerCase2, " bundle=");
            o.append(z2);
            interfaceC0543Ff0.l(o.toString());
        }
        if (R != null) {
            c4138fi0 = new C4138fi0(R, a.d);
        }
        return c4138fi0;
    }

    public final boolean b() {
        Object rk1;
        Set set = AbstractC4389gi0.a;
        if (this.b != 0) {
            try {
                rk1 = (Boolean) this.c.a();
                rk1.getClass();
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (((Boolean) rk1).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
