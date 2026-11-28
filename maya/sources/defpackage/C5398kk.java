package defpackage;

import android.content.Context;

/* renamed from: kk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5398kk extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public InterfaceC1367Nd1 S;
    public int T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5398kk(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context) {
        super(2, cs);
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5398kk) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5398kk(cs, this.V, this.W, this.U);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long j;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            long currentTimeMillis = System.currentTimeMillis();
            LV lv = AbstractC7349sY.b;
            C5147jk c5147jk = new C5147jk(this.U, currentTimeMillis, null);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            this.S = interfaceC1367Nd12;
            this.R = currentTimeMillis;
            this.T = 1;
            obj = KX2.h(lv, c5147jk, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            j = currentTimeMillis;
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.R;
            interfaceC1367Nd1 = this.S;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((C8618xc2) obj);
        this.W.setValue(Long.valueOf(j));
        return C0589Fq2.a;
    }
}
