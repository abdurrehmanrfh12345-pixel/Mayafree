package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class FJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MJ1 R;
    public final /* synthetic */ JSONObject S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FJ1(MJ1 mj1, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = mj1;
        this.S = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((FJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new FJ1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        MJ1 mj1 = this.R;
        mj1.getClass();
        JSONObject jSONObject = this.S;
        String k = AbstractC8195vw.k("name", jSONObject);
        String k2 = AbstractC8195vw.k("target", jSONObject);
        String k3 = AbstractC8195vw.k("format", jSONObject);
        if (k.length() == 0 || k2.length() == 0 || k3.length() == 0) {
            return AbstractC8195vw.s("success", "message", "Report save karne ke liye name, target group aur format teeno chahiye.", false);
        }
        if (k3.length() > 1500) {
            return AbstractC8195vw.s("success", "message", "Format bahut lamba hai (1500 character tak chalega).", false);
        }
        CJ1 cj1 = mj1.a;
        if (cj1.h().size() >= 20 && cj1.b(k) == null) {
            return AbstractC8195vw.s("success", "message", "Report format ki limit (20) full hai — pehle koi delete karo.", false);
        }
        DJ1 g = cj1.g(new DJ1(AbstractC8791yJ1.f(k), k, k2, k3, jSONObject.optBoolean("is_group", true)));
        List e = AbstractC8791yJ1.e(g.e);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : e) {
            if (AbstractC8791yJ1.a((String) obj2) == null) {
                arrayList.add(obj2);
            }
        }
        String g2 = arrayList.isEmpty() ? "Isme koi {placeholder} nahi hai, to message har baar same jayega. Jo value roz badalti hai use {curly braces} me rakhwa lo." : AbstractC1815Rl1.g("Har baar ye poochhungi: ", SK.R(arrayList, ", ", null, null, null, 62), ".");
        StringBuilder sb = new StringBuilder("Format yaad rakh liya ✅ '");
        sb.append(g.b);
        sb.append("' → ");
        return AbstractC8195vw.s("success", "message", AbstractC5894mj.k(g.c, ". ", g2, sb), true);
    }
}
