package defpackage;

import android.content.Context;

/* renamed from: u90, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7750u90 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8610xa2 S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ C6986r52 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7750u90(C8610xa2 c8610xa2, AS as, C6986r52 c6986r52, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c8610xa2;
        this.T = as;
        this.U = c6986r52;
        this.V = context;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7750u90) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6986r52 c6986r52 = this.U;
        return new C7750u90(this.S, (AS) this.T, c6986r52, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C7500t90 c7500t90 = new C7500t90(this.S, null);
            this.R = 1;
            if (KX2.h(lv, c7500t90, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        I90.e(this.T, this.U, this.V, this.W);
        return C0589Fq2.a;
    }
}
