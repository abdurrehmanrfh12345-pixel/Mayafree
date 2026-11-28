package defpackage;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: z4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8979z4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C6906qm U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8979z4(C6906qm c6906qm, CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.T = context;
        this.U = c6906qm;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8979z4) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8979z4(this.U, cs, this.V, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            ConcurrentHashMap concurrentHashMap = C1609Pm.a;
            String str = this.U.a;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            C4109fb c4109fb = (C4109fb) C1609Pm.a.get(str);
            obj = c4109fb != null ? c4109fb : C1609Pm.b.contains(str) ? null : KX2.h(AbstractC7349sY.b, new C1505Om(null, this.T, str), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue((C4109fb) obj);
        return C0589Fq2.a;
    }
}
