package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class K71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ N71 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ InterfaceC1063Kf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K71(N71 n71, String str, InterfaceC1063Kf0 interfaceC1063Kf0, CS cs) {
        super(2, cs);
        this.S = n71;
        this.T = str;
        this.U = interfaceC1063Kf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((K71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new K71(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1727Qp1 c1727Qp1 = N71.e;
            if (c1727Qp1 == null) {
                return null;
            }
            String str = (String) c1727Qp1.N;
            String str2 = (String) c1727Qp1.O;
            File file = new File(this.S.a.getCacheDir(), "memory_last_attach.bin");
            if (!file.isFile()) {
                return null;
            }
            N71 n71 = this.S;
            byte[] i2 = AbstractC1250Ma0.i(file);
            String str3 = this.T;
            InterfaceC1063Kf0 interfaceC1063Kf0 = this.U;
            this.R = 1;
            obj = n71.a(str, str2, i2, str3, interfaceC1063Kf0, this);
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
