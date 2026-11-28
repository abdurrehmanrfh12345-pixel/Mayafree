package defpackage;

import android.content.Context;

/* renamed from: x90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8500x90 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8610xa2 S;
    public final /* synthetic */ C1851Ru1 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ C6986r52 V;
    public final /* synthetic */ Context W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8500x90(C8610xa2 c8610xa2, C1851Ru1 c1851Ru1, AS as, C6986r52 c6986r52, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c8610xa2;
        this.T = c1851Ru1;
        this.U = as;
        this.V = c6986r52;
        this.W = context;
        this.X = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8500x90) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6986r52 c6986r52 = this.V;
        return new C8500x90(this.S, this.T, (AS) this.U, c6986r52, this.W, this.X, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C8250w90 c8250w90 = new C8250w90(this.S, this.T, null);
            this.R = 1;
            if (KX2.h(lv, c8250w90, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        I90.e(this.U, this.V, this.W, this.X);
        return C0589Fq2.a;
    }
}
