package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class DP0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ Double S;
    public final /* synthetic */ Integer T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DP0(List list, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, Double d, Integer num, InterfaceC0543Ff0 interfaceC0543Ff0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = list;
        this.Q = z;
        this.R = interfaceC0216Cb1;
        this.S = d;
        this.T = num;
        this.U = interfaceC0543Ff0;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.V | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = this.R;
                Double d = this.S;
                AbstractC7966v03.b(this.P, this.Q, interfaceC0216Cb1, d, this.T, this.U, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.V | 1);
                InterfaceC0216Cb1 interfaceC0216Cb12 = this.R;
                Double d2 = this.S;
                AbstractC7966v03.b(this.P, this.Q, interfaceC0216Cb12, d2, this.T, this.U, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
