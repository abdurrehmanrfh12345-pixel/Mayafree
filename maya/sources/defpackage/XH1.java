package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class XH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3534dI1 R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XH1(CS cs, C3534dI1 c3534dI1, String str) {
        super(2, cs);
        this.R = c3534dI1;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((XH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new XH1(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AbstractC4100fY2 abstractC4100fY2 = this.R.B;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c0918Iv != null && c0918Iv.d.b() && c0918Iv.d.g) {
            C3534dI1 c3534dI1 = this.R;
            if (c3534dI1.F == 0) {
                c3534dI1.F = c3534dI1.E.incrementAndGet();
            }
            this.R.C(new JSONObject().put("to_device", c0918Iv.d.a).put("type", "voice.call.line").put("payload", new JSONObject().put("call_id", c0918Iv.a).put("seq", this.R.F).put("text", this.S).put("final", false).put("cut", false)));
        }
        return c0589Fq2;
    }
}
