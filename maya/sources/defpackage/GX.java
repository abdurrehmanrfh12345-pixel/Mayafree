package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class GX extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ HX S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GX(HX hx, CS cs) {
        super(2, cs);
        this.S = hx;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GX) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GX(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        List q0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(1500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        HX hx = this.S;
        synchronized (hx.i) {
            q0 = SK.q0(hx.i);
            hx.i.clear();
        }
        if (!q0.isEmpty()) {
            this.S.d.l(q0);
        }
        return C0589Fq2.a;
    }
}
