package defpackage;

import android.content.Context;
import java.time.format.DateTimeFormatter;

/* renamed from: te1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7625te1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7625te1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.T = interfaceC1367Nd1;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7625te1) r((CS) obj2, (RC1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7625te1 c7625te1 = new C7625te1(cs, this.T, this.U);
        c7625te1.S = obj;
        return c7625te1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        RC1 rc1;
        RC1 rc12;
        AbstractC1608Pl2 abstractC1608Pl2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            rc1 = (RC1) this.S;
            DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
            String str = (String) this.T.getValue();
            if (str == null) {
                abstractC1608Pl2 = C1400Nl2.a;
                rc1.setValue(abstractC1608Pl2);
                return C0589Fq2.a;
            }
            LV lv = AbstractC7349sY.b;
            C7375se1 c7375se1 = new C7375se1(null, this.U, str);
            this.S = rc1;
            this.R = 1;
            Object h = KX2.h(lv, c7375se1, this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            rc12 = rc1;
            obj = h;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rc12 = (RC1) this.S;
            LX2.c(obj);
        }
        RC1 rc13 = rc12;
        abstractC1608Pl2 = (AbstractC1608Pl2) obj;
        rc1 = rc13;
        rc1.setValue(abstractC1608Pl2);
        return C0589Fq2.a;
    }
}
