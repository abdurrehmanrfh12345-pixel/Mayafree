package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class Y31 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y31(Object obj, long j, Serializable serializable, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, int i, int i2) {
        super(2);
        this.O = i2;
        this.T = obj;
        this.P = j;
        this.R = serializable;
        this.Q = interfaceC0439Ef0;
        this.U = interfaceC0439Ef02;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                C8036vI0 c8036vI0 = (C8036vI0) ((InterfaceC0543Ff0) this.R);
                Q03.d((R31) this.T, this.P, c8036vI0, this.Q, (InterfaceC0439Ef0) this.U, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.Q;
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.R;
                Q03.b((String) this.T, (String) this.U, this.P, interfaceC0439Ef0, interfaceC0543Ff0, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.S | 1);
                VZ1 vz1 = (VZ1) this.Q;
                C6614pb1 c6614pb1 = (C6614pb1) ((InterfaceC0439Ef0) this.U);
                AbstractC2127Ul1.e((VC1) this.T, this.P, (String) this.R, vz1, c6614pb1, (TO) obj, h3);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.S | 1);
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.Q;
                InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) this.U;
                FU2.k((O71) this.T, this.P, (String) this.R, interfaceC0439Ef02, interfaceC0439Ef03, (TO) obj, h4);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y31(String str, String str2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, int i) {
        super(2);
        this.O = 1;
        this.T = str;
        this.U = str2;
        this.P = j;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0543Ff0;
        this.S = i;
    }
}
