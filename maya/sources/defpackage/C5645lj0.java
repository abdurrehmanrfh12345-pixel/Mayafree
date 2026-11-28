package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: lj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5645lj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6145nj0 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5645lj0(C6145nj0 c6145nj0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6145nj0;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5645lj0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5645lj0 c5645lj0 = new C5645lj0(this.S, this.T, cs);
        c5645lj0.R = obj;
        return c5645lj0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object c2218Vi0;
        Object c2114Ui0;
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        List list = C6145nj0.e;
        C6145nj0 c6145nj0 = this.S;
        c6145nj0.getClass();
        String g = C0659Gi0.g(c0659Gi0, this.T);
        C3891ej0 f = c6145nj0.f();
        C3390cj0 l = f.l(g);
        C2322Wi0 c2322Wi0 = C2322Wi0.b;
        if (l == null) {
            c2218Vi0 = c2322Wi0;
        } else {
            C8890yi0 c8890yi0 = c0659Gi0.a;
            String str = l.b;
            HS2 j = C3891ej0.j(c8890yi0, g, str);
            if (j instanceof C1802Ri0) {
                String str2 = ((C1802Ri0) j).a;
                String str3 = l.c;
                if (TX2.b(str2, str3)) {
                    c2218Vi0 = new C2426Xi0(str2);
                } else {
                    C1386Ni0 a = f.a(g);
                    if (a.d) {
                        c2218Vi0 = new C2218Vi0(g.concat(" me 4000 se zyada files hain — main pakka nahi kar sakti ki yahan koi local badlaav pada hai ya nahi, aur pull poora folder replace karta hai. Isliye ruk gayi. Chahiye to github_discard_clone karke dobara clone karo."));
                    } else if (a.b()) {
                        DS2 b = f.b(c8890yi0, g, l.b, str2, true);
                        if (b instanceof C1490Oi0) {
                            c2114Ui0 = new C2530Yi0(str3, ((C1490Oi0) b).b, str2);
                        } else if (b instanceof C1698Qi0) {
                            c2114Ui0 = new C2114Ui0(str3, str2, ((C1698Qi0) b).a);
                        } else {
                            if (!(b instanceof C1594Pi0)) {
                                throw new RuntimeException();
                            }
                            c2218Vi0 = new C2218Vi0(((C1594Pi0) b).a);
                        }
                        c2218Vi0 = c2114Ui0;
                    } else {
                        c2218Vi0 = new C2114Ui0(str3, str2, a);
                    }
                }
            } else if (j.equals(C2010Ti0.a)) {
                c2218Vi0 = new C2218Vi0(AbstractC1815Rl1.g("'", str, "' branch GitHub pe mili nahi. Ya to repo/branch delete ho gayi, ya token ke paas is repo ka access nahi hai — GitHub dono ke liye 404 hi bhejta hai. Phone ki copy jaisi thi waisi hai."));
            } else {
                if (!(j instanceof C1906Si0)) {
                    throw new RuntimeException();
                }
                c2218Vi0 = new C2218Vi0(AbstractC6454oy.g(new StringBuilder(), ((C1906Si0) j).a, " Phone ki copy ko main chhui bhi nahi."));
            }
        }
        if (c2218Vi0 instanceof C2426Xi0) {
            String str4 = ((C2426Xi0) c2218Vi0).b;
            return AbstractC8195vw.s("success", "message", AbstractC2628Zg2.l(g, " pehle se up to date hai (", AbstractC1564Pa2.p0(7, str4 != null ? str4 : ""), "). Kuch naya nahi aaya."), true);
        }
        if (c2218Vi0 instanceof C2530Yi0) {
            C2530Yi0 c2530Yi0 = (C2530Yi0) c2218Vi0;
            String str5 = c2530Yi0.b;
            if (str5 == null) {
                str5 = "";
            }
            String p0 = AbstractC1564Pa2.p0(7, str5);
            String str6 = c2530Yi0.c;
            StringBuilder h = AbstractC8232w42.h(g, " update ho gaya - ", p0, " se ", AbstractC1564Pa2.p0(7, str6 != null ? str6 : ""));
            h.append(" tak, ");
            return AbstractC8195vw.s("success", "message", AbstractC5894mj.m(h, c2530Yi0.d, " files aayi hain."), true);
        }
        if (!(c2218Vi0 instanceof C2114Ui0)) {
            if (c2218Vi0.equals(c2322Wi0)) {
                JSONObject s = AbstractC8195vw.s("success", "message", g.concat(" phone pe clone hi nahi hai - pehle github_clone_repo bolo."), false);
                if (AbstractC2396Xa2.p("not_found")) {
                    return s;
                }
                s.put("_reason", "not_found");
                return s;
            }
            if (!(c2218Vi0 instanceof C2218Vi0)) {
                throw new RuntimeException();
            }
            JSONObject i = IB0.i("success", false);
            i.put("message", ((C2218Vi0) c2218Vi0).b);
            return i;
        }
        C2114Ui0 c2114Ui02 = (C2114Ui0) c2218Vi0;
        String str7 = c2114Ui02.b;
        if (str7 == null) {
            str7 = "";
        }
        String p02 = AbstractC1564Pa2.p0(7, str7);
        String str8 = c2114Ui02.c;
        String p03 = AbstractC1564Pa2.p0(7, str8 != null ? str8 : "");
        C1386Ni0 c1386Ni0 = c2114Ui02.d;
        int a2 = c1386Ni0.a();
        String R = SK.R(SK.l0(SK.d0(c1386Ni0.c, SK.d0(c1386Ni0.b, c1386Ni0.a)), 8), ", ", null, null, null, 62);
        StringBuilder h2 = AbstractC8232w42.h(g, " remote pe aage nikal gaya hai (", p02, " -> ", p03);
        h2.append("), par yahan ");
        h2.append(a2);
        h2.append(" local badlaav pade hain: ");
        h2.append(R);
        h2.append(". Pull karne se wo mit jaate, isliye kiya nahi. Pehle github_push_changes se apna kaam bhej do, ya github_discard_clone se yahan ka kaam chhod ke dobara clone karo.");
        JSONObject s2 = AbstractC8195vw.s("success", "message", h2.toString(), false);
        if (AbstractC2396Xa2.p("blocked_by_policy")) {
            return s2;
        }
        s2.put("_reason", "blocked_by_policy");
        return s2;
    }
}
