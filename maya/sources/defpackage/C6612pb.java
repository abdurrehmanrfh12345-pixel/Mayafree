package defpackage;

import android.view.View;

/* renamed from: pb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6612pb extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1253Mb T;
    public final /* synthetic */ InterfaceC0543Ff0 U;
    public final /* synthetic */ C7111rb V;
    public final /* synthetic */ C5783mH0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6612pb(C1253Mb c1253Mb, P2 p2, C7111rb c7111rb, C5783mH0 c5783mH0, CS cs) {
        super(2, cs);
        this.T = c1253Mb;
        this.U = p2;
        this.V = c7111rb;
        this.W = c5783mH0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((C6612pb) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6612pb c6612pb = new C6612pb(this.T, (P2) this.U, this.V, this.W, cs);
        c6612pb.S = obj;
        return c6612pb;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C7111rb c7111rb = this.V;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                throw new RuntimeException();
            }
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            C6283oH0 c6283oH0 = AbstractC6533pH0.a;
            C1253Mb c1253Mb = this.T;
            View view = c1253Mb.N;
            c6283oH0.getClass();
            C7700tx0 c7700tx0 = new C7700tx0(view);
            C7282sH0 c7282sH0 = new C7282sH0(c1253Mb.N, new C6362ob(this.W), c7700tx0);
            if (AbstractC4112fb2.a) {
                KX2.d(interfaceC7329sT, null, 0, new C6112nb(c7111rb, c7700tx0, null), 3);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.U;
            if (interfaceC0543Ff0 != null) {
                interfaceC0543Ff0.l(c7282sH0);
            }
            c7111rb.c = c7282sH0;
            this.R = 1;
            c1253Mb.a(c7282sH0, this);
            return enumC7579tT;
        } catch (Throwable th) {
            c7111rb.c = null;
            throw th;
        }
    }
}
