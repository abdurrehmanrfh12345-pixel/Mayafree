package defpackage;

import android.content.Context;

/* renamed from: gk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4398gk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4398gk1(Context context, Object obj, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4398gk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4398gk1 c4398gk1 = new C4398gk1(this.T, this.U, cs);
        c4398gk1.S = obj;
        return c4398gk1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        do {
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                C5149jk1 c5149jk1 = C5149jk1.a;
                if (C5149jk1.c(this.T)) {
                    this.S = interfaceC7329sT;
                    this.R = 1;
                } else {
                    GA1.a.a(this.U);
                }
            }
            return C0589Fq2.a;
        } while (AbstractC4040fJ2.d(250L, this) != enumC7579tT);
        return enumC7579tT;
    }
}
