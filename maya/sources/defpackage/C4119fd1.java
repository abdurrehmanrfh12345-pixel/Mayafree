package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: fd1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4119fd1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5372kd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4119fd1(C5372kd1 c5372kd1, CS cs) {
        super(2, cs);
        this.S = c5372kd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4119fd1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4119fd1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C5372kd1 c5372kd1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            Map map = C5372kd1.c;
            IW1 d = c5372kd1.d();
            this.R = 1;
            obj = d.f(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        ArrayList v = Z71.r.l(c5372kd1.a).v();
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (it.hasNext()) {
            O71 o71 = (O71) it.next();
            arrayList.add(new X90(o71.a, o71.b));
        }
        return new C1727Qp1(obj, arrayList);
    }
}
