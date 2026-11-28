package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: cn0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3406cn0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ SG1 U;
    public final /* synthetic */ ML V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3406cn0(InterfaceC0543Ff0 interfaceC0543Ff0, Object obj, SG1 sg1, ML ml, CS cs) {
        super(2, cs);
        this.S = interfaceC0543Ff0;
        this.T = obj;
        this.U = sg1;
        this.V = ml;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3406cn0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3406cn0(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        ML ml = this.V;
        SG1 sg1 = this.U;
        Object obj2 = this.T;
        Object obj3 = null;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.S;
                this.R = 1;
                obj = interfaceC0543Ff0.l(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            obj3 = obj;
        } catch (CancellationException e) {
            UG.a(obj2, sg1, ml, obj3);
            throw e;
        } catch (Exception unused) {
        }
        UG.a(obj2, sg1, ml, obj3);
        return C0589Fq2.a;
    }
}
