package defpackage;

import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: jj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5144jj0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6145nj0 S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5144jj0(C6145nj0 c6145nj0, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6145nj0;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5144jj0) r((CS) obj2, (C0659Gi0) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5144jj0 c5144jj0 = new C5144jj0(this.S, this.T, cs);
        c5144jj0.R = obj;
        return c5144jj0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0659Gi0 c0659Gi0 = (C0659Gi0) this.R;
        List list = C6145nj0.e;
        C6145nj0 c6145nj0 = this.S;
        c6145nj0.getClass();
        JSONObject jSONObject = this.T;
        String g = C0659Gi0.g(c0659Gi0, jSONObject);
        JSONObject d = C0659Gi0.d(c0659Gi0, "/repos/" + g, g);
        String optString = jSONObject.optString("branch");
        if (AbstractC2396Xa2.p(optString)) {
            optString = d.optString("default_branch");
        }
        if (AbstractC2396Xa2.p(optString)) {
            optString = "main";
        }
        C5744m71 c5744m71 = C8890yi0.b;
        String optString2 = C0659Gi0.d(c0659Gi0, AbstractC3830eU.k("/repos/", g, "/commits/", q13.r(optString)), "branch ".concat(optString)).optString("sha");
        if (AbstractC2396Xa2.p(optString2)) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", optString, "' branch ka commit nahi mila."), false);
        }
        int optInt = d.optInt("size");
        if (optInt > 61440) {
            return AbstractC8195vw.s("success", "message", IB0.g(optInt / 1024, g, " lagbhag ", " MB ka hai — phone pe clone karne ke liye bahut bada. File padhne ke liye github_read_file use karo."), false);
        }
        C3891ej0 f = c6145nj0.f();
        Set set = C3891ej0.b;
        DS2 b = f.b(c0659Gi0.a, g, optString, optString2, false);
        if (b instanceof C1594Pi0) {
            JSONObject i = IB0.i("success", false);
            i.put("message", ((C1594Pi0) b).a);
            return i;
        }
        if (!(b instanceof C1698Qi0)) {
            if (!(b instanceof C1490Oi0)) {
                throw new RuntimeException();
            }
            String p0 = AbstractC1564Pa2.p0(7, optString2);
            C1490Oi0 c1490Oi0 = (C1490Oi0) b;
            int i2 = c1490Oi0.c;
            String i3 = i2 > 0 ? AbstractC5894mj.i(", ", i2, " badi/binary chhod di") : "";
            StringBuilder h = AbstractC8232w42.h(g, " (", optString, " @ ", p0);
            h.append(") phone pe aa gaya — ");
            h.append(c1490Oi0.b);
            h.append(" files");
            h.append(i3);
            h.append(".\nAb github_agent_edit se badlaav karwao, ya github_share_repo se poora folder share kar do.");
            return AbstractC8195vw.s("success", "message", h.toString(), true);
        }
        C1386Ni0 c1386Ni0 = ((C1698Qi0) b).a;
        JSONObject s = AbstractC8195vw.s("success", "message", g + " pehle se phone pe hai aur usme " + c1386Ni0.a() + " local badlaav pade hain: " + SK.R(SK.l0(SK.d0(c1386Ni0.c, SK.d0(c1386Ni0.b, c1386Ni0.a)), 8), ", ", null, null, null, 62) + ". Dobara download karne se wo mit jaate, isliye kiya nahi. Pehle github_push_changes se kaam bhej do, ya github_discard_clone se yahan ka kaam chhod do — phir clone karungi.", false);
        if (AbstractC2396Xa2.p("blocked_by_policy")) {
            return s;
        }
        s.put("_reason", "blocked_by_policy");
        return s;
    }
}
