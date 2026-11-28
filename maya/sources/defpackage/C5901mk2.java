package defpackage;

import androidx.compose.ui.input.key.a;

/* renamed from: mk2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5901mk2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ C7032rH0 O;
    public final /* synthetic */ C8900yk2 P;
    public final /* synthetic */ C0669Gk2 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC8641xi1 T;
    public final /* synthetic */ C0173Bq2 U;
    public final /* synthetic */ InterfaceC0543Ff0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5901mk2(C7032rH0 c7032rH0, C8900yk2 c8900yk2, C0669Gk2 c0669Gk2, boolean z, boolean z2, InterfaceC8641xi1 interfaceC8641xi1, C0173Bq2 c0173Bq2, US us, int i) {
        super(3);
        this.O = c7032rH0;
        this.P = c8900yk2;
        this.Q = c0669Gk2;
        this.R = z;
        this.S = z2;
        this.T = interfaceC8641xi1;
        this.U = c0173Bq2;
        this.V = us;
        this.W = i;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        ((Number) obj3).intValue();
        to.b0(851809892);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (Q == c0767Hj0) {
            Q = new Object();
            to.l0(Q);
        }
        C4654hl2 c4654hl2 = (C4654hl2) Q;
        Object Q2 = to.Q();
        if (Q2 == c0767Hj0) {
            Q2 = new Object();
            to.l0(Q2);
        }
        C0173Bq2 c0173Bq2 = this.U;
        US us = (US) this.V;
        C5651lk2 c5651lk2 = new C5651lk2(this.O, this.P, this.Q, this.R, this.S, c4654hl2, this.T, c0173Bq2, (C6088nV) Q2, us, this.W);
        C9113zb1 c9113zb1 = C9113zb1.b;
        boolean i = to.i(c5651lk2);
        Object Q3 = to.Q();
        if (i || Q3 == c0767Hj0) {
            Q3 = new U9(1, c5651lk2, C5651lk2.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0, 14);
            to.l0(Q3);
        }
        InterfaceC0216Cb1 a = a.a(c9113zb1, (InterfaceC0543Ff0) ((AbstractC1790Rf0) Q3));
        to.r(false);
        return a;
    }
}
