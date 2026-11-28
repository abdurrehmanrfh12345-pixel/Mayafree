package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class OR0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OR0(int i, C2663Zp1 c2663Zp1) {
        super(0);
        this.P = i;
        this.Q = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        int i = this.P;
        Object obj = this.Q;
        switch (this.O) {
            case 0:
                Map map = WR0.a;
                ((C2663Zp1) obj).i(i);
                return C0589Fq2.a;
            default:
                return Integer.valueOf(((SR1) obj).f.f(i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OR0(SR1 sr1, int i) {
        super(0);
        this.Q = sr1;
        this.P = i;
    }
}
