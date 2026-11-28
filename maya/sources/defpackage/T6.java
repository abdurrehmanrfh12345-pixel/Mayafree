package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class T6 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ AtomicBoolean S;
    public final /* synthetic */ OL T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T6(AtomicBoolean atomicBoolean, C2494Xz0 c2494Xz0, CS cs) {
        super(2, cs);
        this.S = atomicBoolean;
        this.T = c2494Xz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((T6) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new T6(this.S, (C2494Xz0) this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(15000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        this.S.set(true);
        ((C5004jA0) this.T).g(null);
        return C0589Fq2.a;
    }
}
