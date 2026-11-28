package defpackage;

import android.location.Location;

/* loaded from: classes.dex */
public final class KL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ LL0 S;
    public final /* synthetic */ Location T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KL0(LL0 ll0, Location location, CS cs) {
        super(2, cs);
        this.S = ll0;
        this.T = location;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((KL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new KL0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            JL0 jl0 = new JL0(this.S, this.T, null);
            this.R = 1;
            obj = KX2.h(lv, jl0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
