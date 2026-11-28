package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* loaded from: classes.dex */
public abstract class HU2 {
    public static boolean a(C1942Sr0 c1942Sr0) {
        if (!c1942Sr0.b) {
            if (c1942Sr0.m != EnumC2046Tr0.O) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r4v11, types: [java.util.List] */
    public static List b(Context context) {
        H30 rk1;
        String string;
        H30 h30 = H30.N;
        try {
            string = context.getApplicationContext().getSharedPreferences("maya_settings_search", 0).getString("recent", null);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (string == null) {
            return h30;
        }
        JSONArray jSONArray = new JSONArray(string);
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            arrayList.add(jSONArray.getString(((AbstractC7704ty0) it).a()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!AbstractC2396Xa2.p((String) next)) {
                arrayList2.add(next);
            }
        }
        rk1 = SK.l0(arrayList2, 8);
        if (!(rk1 instanceof RK1)) {
            h30 = rk1;
        }
        return h30;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C2150Ur0 c(C1942Sr0 c1942Sr0) {
        boolean z;
        String str;
        C2150Ur0 c2150Ur0;
        String str2;
        C2150Ur0 c2150Ur02;
        String str3;
        EnumC2254Vr0 enumC2254Vr0;
        EnumC5169jp1 enumC5169jp1;
        C2150Ur0 c2150Ur03;
        String str4;
        int ordinal;
        String str5;
        HQ1 hq1 = AbstractC3953ey2.a;
        String g = AbstractC5894mj.g(AbstractC3953ey2.a(c1942Sr0.e), " MB");
        InterfaceC0772Hk1 interfaceC0772Hk1 = c1942Sr0.c;
        C0564Fk1 c0564Fk1 = interfaceC0772Hk1 instanceof C0564Fk1 ? (C0564Fk1) interfaceC0772Hk1 : null;
        if (c0564Fk1 != null) {
            EnumC2254Vr0 enumC2254Vr02 = EnumC2254Vr0.X;
            int C = AbstractC8195vw.C(c0564Fk1.a);
            if (C == 0) {
                str5 = "Not available on this phone: it needs a 64-bit phone.";
            } else if (C == 1) {
                str5 = "Not available on this phone: it needs 4 GB of memory (RAM) or more.";
            } else {
                if (C != 2) {
                    throw new RuntimeException();
                }
                str5 = "Not available on this phone: the voice could not be started here.";
            }
            return new C2150Ur0(enumC2254Vr02, str5, 1, "", null);
        }
        boolean z2 = c1942Sr0.i;
        if (z2) {
            z = z2;
            str = ")";
            c2150Ur0 = null;
        } else {
            EnumC5169jp1 enumC5169jp12 = EnumC5169jp1.O;
            EnumC5169jp1 enumC5169jp13 = c1942Sr0.g;
            if (enumC5169jp13 == enumC5169jp12 || !(a(c1942Sr0) || c1942Sr0.l || enumC5169jp13 == EnumC5169jp1.N)) {
                return new C2150Ur0(EnumC2254Vr0.W, "Hunter TTS comes with Pro Max.", 9, "See Pro Max", null);
            }
            if (enumC5169jp13 == EnumC5169jp1.P) {
                return new C2150Ur0(EnumC2254Vr0.a0, "Not available: the licence on this phone was not accepted.", 1, "", null);
            }
            C6654pl1 c6654pl1 = C6654pl1.a;
            InterfaceC7403sl1 interfaceC7403sl1 = c1942Sr0.d;
            if (TX2.b(interfaceC7403sl1, c6654pl1)) {
                enumC5169jp1 = enumC5169jp13;
                z = z2;
                c2150Ur03 = new C2150Ur0(EnumC2254Vr0.O, AbstractC1815Rl1.g("Needs a one-time voice pack download (", g, ")."), 2, AbstractC1815Rl1.g("Download (", g, ")"), null);
                str = ")";
            } else {
                enumC5169jp1 = enumC5169jp13;
                z = z2;
                if (interfaceC7403sl1 instanceof C6154nl1) {
                    C6154nl1 c6154nl1 = (C6154nl1) interfaceC7403sl1;
                    long f = BU2.f(c6154nl1.b, 1L);
                    EnumC2254Vr0 enumC2254Vr03 = EnumC2254Vr0.P;
                    long j = c6154nl1.a;
                    str = ")";
                    c2150Ur0 = new C2150Ur0(enumC2254Vr03, AbstractC5894mj.h(AbstractC3953ey2.a(f), " MB", AbstractC8232w42.f(AbstractC3953ey2.a(j), "Downloading the voice pack… ", " of ")), 3, "Cancel", Float.valueOf(BU2.k(((float) j) / ((float) f), 0.0f, 1.0f)));
                } else {
                    str = ")";
                    if (interfaceC7403sl1 instanceof C7153rl1) {
                        c2150Ur03 = new C2150Ur0(EnumC2254Vr0.Q, AbstractC1815Rl1.g("Waiting for Wi-Fi to download the voice pack (", g, ")."), 3, "Cancel", null);
                    } else if (interfaceC7403sl1 instanceof C5904ml1) {
                        C5904ml1 c5904ml1 = (C5904ml1) interfaceC7403sl1;
                        int C2 = AbstractC8195vw.C(c5904ml1.a);
                        if (C2 == 0) {
                            c2150Ur03 = new C2150Ur0(EnumC2254Vr0.R, AbstractC5894mj.h(AbstractC3953ey2.a(c5904ml1.c), " MB.", AbstractC8232w42.f(AbstractC3953ey2.a(c5904ml1.b), "The voice pack download stopped at ", " of ")), 4, "Resume", null);
                        } else {
                            if (C2 != 1) {
                                throw new RuntimeException();
                            }
                            c2150Ur0 = new C2150Ur0(EnumC2254Vr0.S, "The voice pack is damaged. The damaged part needs to be downloaded again.", 5, "Repair", null);
                        }
                    } else if (interfaceC7403sl1 instanceof C6404ol1) {
                        EnumC2254Vr0 enumC2254Vr04 = EnumC2254Vr0.T;
                        int C3 = AbstractC8195vw.C(((C6404ol1) interfaceC7403sl1).a);
                        if (C3 == 0) {
                            str4 = "Could not reach the server. Check your internet and try again.";
                        } else if (C3 == 1) {
                            str4 = "The voice pack could not be sent right now. Try again in a little while.";
                        } else if (C3 == 2) {
                            str4 = AbstractC1815Rl1.g("Not enough free storage for the voice pack (", g, ").");
                        } else if (C3 == 3) {
                            str4 = "The voice pack did not arrive intact. Try again.";
                        } else if (C3 == 4) {
                            str4 = "The voice pack cannot be downloaded by this build.";
                        } else {
                            if (C3 != 5) {
                                throw new RuntimeException();
                            }
                            str4 = "The download was cancelled.";
                        }
                        c2150Ur03 = new C2150Ur0(enumC2254Vr04, str4, 6, "Try again", null);
                    } else {
                        if (!(interfaceC7403sl1 instanceof C6904ql1)) {
                            throw new RuntimeException();
                        }
                        c2150Ur0 = null;
                    }
                }
                if (c2150Ur0 == null && !c1942Sr0.j) {
                    return c2150Ur0;
                }
                ordinal = enumC5169jp1.ordinal();
                if (ordinal != 3) {
                    return new C2150Ur0(EnumC2254Vr0.Z, "Could not reach the server. Check your internet and try again.", 10, "Try again", null);
                }
                if (ordinal == 4) {
                    return new C2150Ur0(EnumC2254Vr0.b0, "Checking…", 10, "Try again", null);
                }
            }
            c2150Ur0 = c2150Ur03;
            if (c2150Ur0 == null) {
            }
            ordinal = enumC5169jp1.ordinal();
            if (ordinal != 3) {
            }
        }
        boolean z3 = !z && c2150Ur0 == null;
        EnumC2254Vr0 enumC2254Vr05 = EnumC2254Vr0.N;
        InterfaceC2639Zj1 interfaceC2639Zj1 = c1942Sr0.f;
        if (interfaceC2639Zj1 == null) {
            str2 = str;
            c2150Ur02 = new C2150Ur0(EnumC2254Vr0.U, AbstractC1815Rl1.g("Voice pack ready", z3 ? AbstractC1815Rl1.g(" (", g, str2) : "", ". One quick check is left."), 7, "Check now", null);
        } else {
            str2 = str;
            if (interfaceC2639Zj1 instanceof C2327Wj1) {
                c2150Ur02 = new C2150Ur0(EnumC2254Vr0.V, "The check could not be completed.", 7, "Try again", null);
            } else {
                if (!(interfaceC2639Zj1 instanceof C2431Xj1)) {
                    if (!(interfaceC2639Zj1 instanceof C2535Yj1)) {
                        throw new RuntimeException();
                    }
                    String g2 = z3 ? AbstractC1815Rl1.g(" (", g, str2) : "";
                    str3 = str2;
                    c2150Ur02 = new C2150Ur0(enumC2254Vr05, AbstractC1815Rl1.g("Voice pack ready", g2, "."), 1, "", null);
                    enumC2254Vr0 = c2150Ur02.a;
                    if (enumC2254Vr0 == enumC2254Vr05 || a(c1942Sr0) || z || c2150Ur0 != null) {
                        if (c2150Ur0 == null && enumC2254Vr0 == enumC2254Vr05) {
                            if (AbstractC2358Wr0.a[c2150Ur0.a.ordinal()] == 1) {
                                return !c1942Sr0.k ? c2150Ur02 : new C2150Ur0(enumC2254Vr05, AbstractC1815Rl1.g("A new voice pack is ready to download (", g, "). This one keeps working until then."), 2, AbstractC1815Rl1.g("Update (", g, str3), null);
                            }
                            return new C2150Ur0(enumC2254Vr05, c2150Ur0.b, c2150Ur0.c, c2150Ur0.d, c2150Ur0.e);
                        }
                    }
                    String g3 = AbstractC1815Rl1.g("Voice pack ready (", g, "): it says the announcements (calls, charger, reminders) in this voice. ");
                    int ordinal2 = c1942Sr0.m.ordinal();
                    if (ordinal2 == 0 || ordinal2 == 1) {
                        return new C2150Ur0(enumC2254Vr05, AbstractC5894mj.j(g3, "In conversation it comes with Pro Max."), 9, "See Pro Max", null);
                    }
                    if (ordinal2 == 2) {
                        return new C2150Ur0(enumC2254Vr05, AbstractC5894mj.j(g3, "In conversation it comes with your Agentic plan while Maya Agentic Plan is the brain."), 1, "", null);
                    }
                    if (ordinal2 == 3) {
                        return new C2150Ur0(enumC2254Vr05, AbstractC5894mj.j(g3, "In conversation it came with your Agentic plan, which has ended. Renew it to have it back."), 11, "Renew plan", null);
                    }
                    throw new RuntimeException();
                }
                c2150Ur02 = new C2150Ur0(EnumC2254Vr0.Y, "Not available on this phone: it did not pass the speed check.", 8, "Check again", null);
            }
        }
        str3 = str2;
        enumC2254Vr0 = c2150Ur02.a;
        if (enumC2254Vr0 == enumC2254Vr05) {
        }
        return c2150Ur0 == null ? c2150Ur02 : c2150Ur02;
    }

    public static final Object d(DS ds) {
        Object obj;
        InterfaceC5580lT h = ds.h();
        AbstractC3599dY2.d(h);
        CS b = UX2.b(ds);
        C6350oY c6350oY = b instanceof C6350oY ? (C6350oY) b : null;
        Object obj2 = EnumC7579tT.N;
        Object obj3 = C0589Fq2.a;
        if (c6350oY == null) {
            obj = obj3;
        } else {
            AbstractC5830mT abstractC5830mT = c6350oY.Q;
            if (abstractC5830mT.u0()) {
                c6350oY.S = obj3;
                c6350oY.P = 1;
                abstractC5830mT.t0(h, c6350oY);
            } else {
                InterfaceC5580lT I = h.I(new N(C6531pG2.O));
                c6350oY.S = obj3;
                c6350oY.P = 1;
                abstractC5830mT.t0(I, c6350oY);
            }
            obj = obj2;
        }
        return obj == obj2 ? obj : obj3;
    }
}
