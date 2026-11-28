package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: jw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5198jw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ C3233c6 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5198jw2(String str, C3233c6 c3233c6, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.R = str;
        this.S = c3233c6;
        this.T = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5198jw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5198jw2(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i;
        K7 k7;
        LX2.c(obj);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        ArrayList arrayList = AbstractC1444Nw2.a;
        String str = (String) interfaceC1367Nd1.getValue();
        String str2 = this.R;
        String str3 = (String) this.U.getValue();
        C3233c6 c3233c6 = this.S;
        boolean z = c3233c6.e;
        String str4 = c3233c6.m;
        int[] D = AbstractC8195vw.D(2);
        int length = D.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = D[i2];
            if (YK1.a(i).equals(str4)) {
                break;
            }
            i2++;
        }
        int i3 = i == 0 ? 1 : i;
        String str5 = (String) this.U.getValue();
        O7 o7 = new O7(str, str2, str3, z, i3, AbstractC2396Xa2.m(str5, ":free", false) || str5.equals("openrouter/free"), null, null, 0L, null, 960);
        IW1.g.getClass();
        if (!UU1.f(str2)) {
            return new K7(false, "The API key is empty or has spaces in it.");
        }
        JSONObject put = AbstractC8195vw.q("type", "function").put("function", AbstractC8195vw.A("name", "ping", "description", "Does nothing.").put("parameters", AbstractC8195vw.q("type", "object").put("properties", new JSONObject())));
        for (int i4 = 0; i4 < 3; i4++) {
            List list = AbstractC7803uM1.a;
            JSONObject b = AbstractC7803uM1.b(o7.p, o7.o.d, o7.k, o7.d);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("model", o7.b);
            jSONObject.put(o7.o.b, 32);
            jSONObject.put("messages", new JSONArray().put(new JSONObject().put("role", "system").put("content", "Reply with the single word: OK")).put(new JSONObject().put("role", "user").put("content", "ping")));
            jSONObject.put("tools", new JSONArray().put(put));
            JSONObject f = o7.f();
            if (f != null) {
                jSONObject.put("reasoning", f);
            }
            String str6 = (!o7.l || o7.c || o7.o.a) ? null : "low";
            if (str6 != null) {
                jSONObject.put("reasoning_effort", str6);
            }
            JSONObject g = o7.g();
            if (g != null) {
                jSONObject.put("thinking", g);
            }
            if (b != null) {
                jSONObject.put("provider", b);
            }
            try {
                List list2 = O7.q;
                JK1 f2 = LR2.e().b(o7.h(jSONObject.toString().getBytes(GC.a), false, o7.a, false)).f();
                try {
                    YE1 ye1 = f2.T;
                    String y = ye1 != null ? ye1.y() : null;
                    if (y == null) {
                        y = "";
                    }
                    if (f2.c()) {
                        k7 = new K7(true, o7.b + " answered and accepts tools.");
                        PZ2.s(f2, null);
                    } else {
                        int a = AbstractC7803uM1.a(b, f2.Q, y);
                        if (a != 0) {
                            o7.o.d = a;
                            PZ2.s(f2, null);
                        } else {
                            C6534pH1 c6534pH1 = EnumC5044jK0.N;
                            k7 = new K7(false, O7.c(NZ2.a(f2.Q, y)) + " (HTTP " + f2.Q + ": " + AbstractC1564Pa2.p0(140, O7.d(y)) + ")");
                            PZ2.s(f2, null);
                        }
                    }
                } finally {
                }
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getSimpleName();
                }
                k7 = new K7(false, "Could not reach the server: ".concat(message));
            }
            return k7;
        }
        return new K7(false, "The server kept rejecting the request.");
    }
}
