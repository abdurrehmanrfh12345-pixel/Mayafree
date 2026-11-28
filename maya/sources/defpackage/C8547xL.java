package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: xL, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8547xL extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1047Kb0[] S;
    public final /* synthetic */ int T;
    public final /* synthetic */ AtomicInteger U;
    public final /* synthetic */ InterfaceC5262kC V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8547xL(InterfaceC1047Kb0[] interfaceC1047Kb0Arr, int i, AtomicInteger atomicInteger, C4181ft c4181ft, CS cs) {
        super(2, cs);
        this.S = interfaceC1047Kb0Arr;
        this.T = i;
        this.U = atomicInteger;
        this.V = c4181ft;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8547xL) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8547xL(this.S, this.T, this.U, (C4181ft) this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        AtomicInteger atomicInteger = this.U;
        InterfaceC5262kC interfaceC5262kC = this.V;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC1047Kb0[] interfaceC1047Kb0Arr = this.S;
                int i2 = this.T;
                InterfaceC1047Kb0 interfaceC1047Kb0 = interfaceC1047Kb0Arr[i2];
                C8297wL c8297wL = new C8297wL((C4181ft) interfaceC5262kC, i2);
                this.R = 1;
                if (interfaceC1047Kb0.a(c8297wL, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                interfaceC5262kC.b(null);
            }
            return C0589Fq2.a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                interfaceC5262kC.b(null);
            }
        }
    }
}
