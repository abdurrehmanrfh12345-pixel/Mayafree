package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class QG0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ QG0(int i, long j, Object obj, Object obj2, Object obj3, Object obj4) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.P = j;
        this.T = obj4;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                ((InterfaceC1367Nd1) this.R).setValue(null);
                KX2.d((InterfaceC7329sT) this.Q, null, 0, new PG0((C6029nG0) this.S, this.P, (Context) this.T, null), 3);
                return C0589Fq2.a;
            default:
                C0204By1 c0204By1 = (C0204By1) this.Q;
                c0204By1.M(JS2.g((C0308Cy1) c0204By1.d.getValue(), new LY((String) this.R, true, (String) this.S, this.P, ((C4199fx1) ((AbstractC4701hx1) this.T)).a.optLong("seq", 0L))), false);
                return C0589Fq2.a;
        }
    }
}
