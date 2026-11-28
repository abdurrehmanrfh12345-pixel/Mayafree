package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class RN1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ J92 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RN1(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, CS cs) {
        super(2, cs);
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        RN1 rn1 = (RN1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        rn1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RN1((InterfaceC1367Nd1) this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        J92 j92 = this.R;
        if (!AbstractC2396Xa2.p((String) j92.getValue())) {
            this.S.setValue((String) j92.getValue());
            M92 m92 = MayaForegroundService.g6;
            m92.getClass();
            m92.j(null, "");
        }
        return C0589Fq2.a;
    }
}
