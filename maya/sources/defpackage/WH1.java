package defpackage;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class WH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3534dI1 R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WH1(C3534dI1 c3534dI1, String str, boolean z, CS cs) {
        super(2, cs);
        this.R = c3534dI1;
        this.S = str;
        this.T = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((WH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new WH1(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AbstractC4100fY2 abstractC4100fY2 = this.R.B;
        C0918Iv c0918Iv = abstractC4100fY2 instanceof C0918Iv ? (C0918Iv) abstractC4100fY2 : null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (c0918Iv == null || !c0918Iv.d.b()) {
            return c0589Fq2;
        }
        C3534dI1 c3534dI1 = this.R;
        int i = c3534dI1.F;
        if (i == 0) {
            i = c3534dI1.E.incrementAndGet();
        }
        C3534dI1 c3534dI12 = this.R;
        c3534dI12.F = 0;
        c3534dI12.C(new JSONObject().put("to_device", c0918Iv.d.a).put("type", "voice.call.line").put("payload", new JSONObject().put("call_id", c0918Iv.a).put("seq", i).put("text", this.S).put("final", true).put("cut", this.T)));
        return c0589Fq2;
    }
}
