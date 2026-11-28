package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;

/* renamed from: lD0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5517lD0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ List T;
    public final /* synthetic */ BT1 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ SocketFactory X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5517lD0(List list, ET1 et1, int i, int i2, SocketFactory socketFactory, CS cs) {
        super(2, cs);
        this.T = list;
        this.U = et1;
        this.V = i;
        this.W = i2;
        this.X = socketFactory;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5517lD0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        int i = this.V;
        C5517lD0 c5517lD0 = new C5517lD0(this.T, (ET1) this.U, i, this.W, this.X, cs);
        c5517lD0.S = obj;
        return c5517lD0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            List list = this.T;
            ArrayList arrayList = new ArrayList(UK.t(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(KX2.b(interfaceC7329sT, null, new C5267kD0((ET1) this.U, (String) it.next(), this.V, this.W, this.X, null), 3));
            }
            this.R = 1;
            obj = LU2.b(arrayList, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return SK.I((Iterable) obj);
    }
}
