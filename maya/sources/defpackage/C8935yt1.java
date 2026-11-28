package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Set;

/* renamed from: yt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8935yt1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6906qm S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8935yt1(C6906qm c6906qm, CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.S = c6906qm;
        this.T = interfaceC1367Nd1;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8935yt1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8935yt1(this.S, cs, this.T, this.U);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                Set set = AbstractC1713Qm.a;
                C6906qm c6906qm = this.S;
                boolean add = AbstractC1713Qm.a.add(c6906qm.a);
                String str = c6906qm.a;
                if (add) {
                    File file = W5.a;
                    YK1.d("AVATAR self-heal refetch ", str);
                    LV lv = AbstractC7349sY.b;
                    C8685xt1 c8685xt1 = new C8685xt1(c6906qm, null, this.U);
                    this.R = 1;
                    if (KX2.h(lv, c8685xt1, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    AbstractC1713Qm.b.add(str);
                    File file2 = W5.a;
                    AbstractC8195vw.v("AVATAR self-heal gave up ", str, " -> orb");
                }
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        LX2.c(obj);
        interfaceC1367Nd1.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
