package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class L71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ N71 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC1063Kf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L71(N71 n71, String str, String str2, InterfaceC1063Kf0 interfaceC1063Kf0, CS cs) {
        super(2, cs);
        this.S = n71;
        this.T = str;
        this.U = str2;
        this.V = interfaceC1063Kf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((L71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new L71(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            File c = new C2848aZ(this.S.a).c(this.T);
            if (c == null) {
                return null;
            }
            if (c.length() > 15728640) {
                return new C5748m81("file too big");
            }
            String name = c.getName();
            byte[] i2 = AbstractC1250Ma0.i(c);
            this.R = 1;
            obj = this.S.a(name, "", i2, this.U, this.V, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
