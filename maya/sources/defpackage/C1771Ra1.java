package defpackage;

import android.window.BackEvent;

/* renamed from: Ra1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1771Ra1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1569Pc S;
    public final /* synthetic */ BackEvent T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1771Ra1(C1569Pc c1569Pc, BackEvent backEvent, CS cs) {
        super(2, cs);
        this.S = c1569Pc;
        this.T = backEvent;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1771Ra1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1771Ra1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            Float f = new Float(AbstractC6010nB1.a.c(this.T.getProgress()));
            this.R = 1;
            if (this.S.e(this, f) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
