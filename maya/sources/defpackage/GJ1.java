package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class GJ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MJ1 R;
    public final /* synthetic */ JSONObject S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GJ1(MJ1 mj1, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.R = mj1;
        this.S = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GJ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GJ1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String k = AbstractC8195vw.k("name", this.S);
        MJ1 mj1 = this.R;
        mj1.getClass();
        if (k.length() == 0) {
            return AbstractC8195vw.s("success", "message", "Kaunsi report delete karni hai?", false);
        }
        CJ1 cj1 = mj1.a;
        DJ1 b = cj1.b(k);
        if (b == null) {
            return AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", k, "' naam ka koi format nahi mila."), false);
        }
        boolean a = cj1.a(b.a);
        String str = b.b;
        return a ? AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' format hata diya."), true) : AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str, "' hata nahi payi."), false);
    }
}
