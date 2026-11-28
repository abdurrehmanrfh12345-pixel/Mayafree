package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: hV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4587hV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public SG1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ SG1 U;
    public final /* synthetic */ C4838iV V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ boolean X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4587hV(SG1 sg1, C4838iV c4838iV, Object obj, boolean z, CS cs) {
        super(2, cs);
        this.U = sg1;
        this.V = c4838iV;
        this.W = obj;
        this.X = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4587hV) r((CS) obj2, (C1803Ri1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4587hV c4587hV = new C4587hV(this.U, this.V, this.W, this.X, cs);
        c4587hV.T = obj;
        return c4587hV;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0069  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        SG1 sg1;
        C1803Ri1 c1803Ri1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        Object obj2 = this.W;
        C4838iV c4838iV = this.V;
        SG1 sg12 = this.U;
        if (i == 0) {
            LX2.c(obj);
            C1803Ri1 c1803Ri12 = (C1803Ri1) this.T;
            C4103fZ1 f = c4838iV.f();
            this.T = c1803Ri12;
            this.R = sg12;
            this.S = 1;
            Integer num = new Integer(((AtomicInteger) f.b.O).incrementAndGet());
            if (num == enumC7579tT) {
                return enumC7579tT;
            }
            sg1 = sg12;
            c1803Ri1 = c1803Ri12;
            obj = num;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                if (this.X) {
                    c4838iV.T.G(new AU(obj2, obj2 != null ? obj2.hashCode() : 0, sg12.N));
                }
                return C0589Fq2.a;
            }
            sg1 = this.R;
            c1803Ri1 = (C1803Ri1) this.T;
            LX2.c(obj);
        }
        sg1.N = ((Number) obj).intValue();
        this.T = null;
        this.R = null;
        this.S = 2;
        if (c1803Ri1.b(this, obj2) == enumC7579tT) {
            return enumC7579tT;
        }
        if (this.X) {
        }
        return C0589Fq2.a;
    }
}
