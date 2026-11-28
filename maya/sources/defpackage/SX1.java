package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class SX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ C4006fB0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SX1(Context context, IW1 iw1, C4006fB0 c4006fB0, C6614pb1 c6614pb1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = iw1;
        this.U = c4006fB0;
        this.V = c6614pb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SX1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SX1(this.S, this.T, this.U, (C6614pb1) this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = AbstractC6603pY2.g(this.S, this.T, this.U, "wizard", this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            this.V.a();
        }
        return C0589Fq2.a;
    }
}
