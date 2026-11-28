package defpackage;

import android.content.Context;

/* renamed from: Lt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1223Lt1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8583xU S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1223Lt1(C8583xU c8583xU, long j, CS cs) {
        super(2, cs);
        this.S = c8583xU;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1223Lt1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1223Lt1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C5496l8 c5496l8 = C5496l8.a;
            Context context = this.S.a;
            long f = BU2.f(this.T, 1L);
            this.R = 1;
            obj = C5496l8.g(1, 4, f, this, context, false);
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
