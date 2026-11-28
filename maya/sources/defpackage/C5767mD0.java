package defpackage;

import java.util.List;
import javax.net.SocketFactory;

/* renamed from: mD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5767mD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ List T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;
    public final /* synthetic */ SocketFactory W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5767mD0(int i, List list, int i2, int i3, SocketFactory socketFactory, CS cs) {
        super(2, cs);
        this.S = i;
        this.T = list;
        this.U = i2;
        this.V = i3;
        this.W = socketFactory;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5767mD0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5767mD0(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C5517lD0 c5517lD0 = new C5517lD0(this.T, FT1.a(this.S), this.U, this.V, this.W, null);
            this.R = 1;
            obj = AbstractC5815mP0.c(c5517lD0, this);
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
