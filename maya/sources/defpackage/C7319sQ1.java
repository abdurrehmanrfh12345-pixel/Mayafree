package defpackage;

import androidx.compose.foundation.gestures.a;

/* renamed from: sQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7319sQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7819uQ1 S;
    public final /* synthetic */ float T;
    public final /* synthetic */ float U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7319sQ1(C7819uQ1 c7819uQ1, float f, float f2, CS cs) {
        super(2, cs);
        this.S = c7819uQ1;
        this.T = f;
        this.U = f2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7319sQ1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7319sQ1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            FQ1 fq1 = this.S.p0;
            long a = HO2.a(this.T, this.U);
            this.R = 1;
            if (a.a(fq1, a, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
