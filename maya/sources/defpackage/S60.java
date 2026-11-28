package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class S60 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C7958uz0 T;
    public final /* synthetic */ C2663Zp1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S60(Context context, C7958uz0 c7958uz0, C2663Zp1 c2663Zp1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = c7958uz0;
        this.U = c2663Zp1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S60) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new S60(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            R60 r60 = new R60(this.S, this.T, null);
            this.R = 1;
            if (KX2.h(lv, r60, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC4244g8.o(1, this.U);
        return C0589Fq2.a;
    }
}
