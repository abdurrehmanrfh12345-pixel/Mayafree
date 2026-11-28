package defpackage;

import java.util.List;
import java.util.Set;

/* renamed from: uB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7757uB extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C1569Pc T;
    public final /* synthetic */ LY1 U;
    public final /* synthetic */ List V;
    public final /* synthetic */ SG1 W;
    public final /* synthetic */ Set X;
    public final /* synthetic */ InterfaceC0259Cm0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7757uB(C1569Pc c1569Pc, LY1 ly1, List list, SG1 sg1, Set set, InterfaceC0259Cm0 interfaceC0259Cm0, CS cs) {
        super(2, cs);
        this.T = c1569Pc;
        this.U = ly1;
        this.V = list;
        this.W = sg1;
        this.X = set;
        this.Y = interfaceC0259Cm0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7757uB) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7757uB c7757uB = new C7757uB(this.T, this.U, this.V, this.W, this.X, this.Y, cs);
        c7757uB.S = obj;
        return c7757uB;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            KX2.d((InterfaceC7329sT) this.S, null, 0, new C7507tB(this.V, null), 3);
            LY1 ly1 = this.U;
            Float f = new Float(ly1.d.size() - 1);
            int a = (int) ly1.a();
            if (a < 1) {
                a = 1;
            }
            C0793Hp2 q = AbstractC4833iT2.q(a, 0, AbstractC5473l20.d, 2);
            A1 a1 = new A1(this.W, this.X, this.Y, 9);
            this.R = 1;
            obj = C1569Pc.c(this.T, f, q, a1, this, 4);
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
