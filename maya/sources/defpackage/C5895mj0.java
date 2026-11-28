package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: mj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5895mj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6145nj0 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5895mj0(C6145nj0 c6145nj0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6145nj0;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5895mj0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5895mj0 c5895mj0 = new C5895mj0(this.S, this.T, cs);
        c5895mj0.R = obj;
        return c5895mj0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        List list = C6145nj0.e;
        C6145nj0 c6145nj0 = this.S;
        c6145nj0.getClass();
        String g = C0659Gi0.g(c0659Gi0, this.T);
        C3390cj0 l = c6145nj0.f().l(g);
        if (l == null) {
            JSONObject s = AbstractC8195vw.s("success", "message", g.concat(" phone pe clone hi nahi hai - pehle github_clone_repo bolo."), false);
            if (AbstractC2396Xa2.p("not_found")) {
                return s;
            }
            s.put("_reason", "not_found");
            return s;
        }
        c6145nj0.f().getClass();
        C8890yi0 c8890yi0 = c0659Gi0.a;
        String str = l.b;
        HS2 j = C3891ej0.j(c8890yi0, g, str);
        if (!(j instanceof C1802Ri0)) {
            if (j.equals(C2010Ti0.a)) {
                JSONObject s2 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' branch GitHub pe mili nahi — ya wo delete ho gayi, ya token ke paas is repo ka access nahi hai (GitHub dono ke liye 404 hi bhejta hai). Phone ki copy safe hai."), false);
                if (AbstractC2396Xa2.p("not_found")) {
                    return s2;
                }
                s2.put("_reason", "not_found");
                return s2;
            }
            if (!(j instanceof C1906Si0)) {
                throw new RuntimeException();
            }
            JSONObject i = IB0.i("success", false);
            i.put("message", ((C1906Si0) j).a);
            if (!AbstractC2396Xa2.p("unreachable")) {
                i.put("_reason", "unreachable");
            }
            return i;
        }
        C1802Ri0 c1802Ri0 = (C1802Ri0) j;
        C1386Ni0 a = c6145nj0.f().a(g);
        String i2 = a.d ? "Yahan local badlaav hain ya nahi, wo main check nahi kar paayi." : a.b() ? "Yahan koi local badlaav nahi hai." : AbstractC5894mj.i("Yahan ", a.a(), " local badlaav pade hain.");
        String str2 = c1802Ri0.a;
        String str3 = l.c;
        if (TX2.b(str2, str3)) {
            if (str2 == null) {
                str2 = "";
            }
            return AbstractC8195vw.s("success", "message", AbstractC3830eU.l(g, " up to date hai (", AbstractC1564Pa2.p0(7, str2), "). ", i2), true);
        }
        if (str3 == null) {
            str3 = "";
        }
        String p0 = AbstractC1564Pa2.p0(7, str3);
        if (str2 == null) {
            str2 = "";
        }
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.n(AbstractC8232w42.h(g, " pe naya commit hai: yahan ", p0, ", remote pe ", AbstractC1564Pa2.p0(7, str2)), ". ", i2, " ", a.b() ? "github_pull se le sakte ho." : "Pull se local kaam mit jayega - pehle push kar do."), true);
    }
}
