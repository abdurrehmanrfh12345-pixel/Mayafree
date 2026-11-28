package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class G90 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6986r52 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G90(C6986r52 c6986r52, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = c6986r52;
        this.T = context;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((G90) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new G90(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            F90 f90 = new F90(this.T, null);
            this.R = 1;
            obj = KX2.h(lv, f90, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        this.S.clear();
        this.S.addAll(SK.k0((List) obj, AbstractC6467p03.a(C5501l90.Q, C5501l90.R)));
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.U;
        C5751m90 c5751m90 = C5751m90.a;
        boolean z = C5751m90.l;
        List list = I90.b;
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
        return C0589Fq2.a;
    }
}
