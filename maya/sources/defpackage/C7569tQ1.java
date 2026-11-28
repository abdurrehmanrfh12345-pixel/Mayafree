package defpackage;

import androidx.compose.foundation.gestures.a;

/* renamed from: tQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7569tQ1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ long S;
    public final /* synthetic */ C7819uQ1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7569tQ1(C7819uQ1 c7819uQ1, CS cs) {
        super(2, cs);
        this.T = c7819uQ1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        long j = ((C7891ui1) obj).a;
        C7569tQ1 c7569tQ1 = new C7569tQ1(this.T, (CS) obj2);
        c7569tQ1.S = j;
        return c7569tQ1.u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7569tQ1 c7569tQ1 = new C7569tQ1(this.T, cs);
        c7569tQ1.S = ((C7891ui1) obj).a;
        return c7569tQ1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            long j = this.S;
            FQ1 fq1 = this.T.p0;
            this.R = 1;
            obj = a.a(fq1, j, this);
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
