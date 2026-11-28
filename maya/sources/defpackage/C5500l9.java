package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: l9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5500l9 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0959Jf0 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ InterfaceC7329sT U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5500l9(InterfaceC0959Jf0 interfaceC0959Jf0, Object obj, InterfaceC7329sT interfaceC7329sT, CS cs) {
        super(2, cs);
        this.S = interfaceC0959Jf0;
        this.T = obj;
        this.U = interfaceC7329sT;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5500l9) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5500l9(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (this.S.j(this.T, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC5815mP0.b(this.U, new CancellationException());
        return C0589Fq2.a;
    }
}
