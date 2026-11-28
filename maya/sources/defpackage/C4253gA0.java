package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: gA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4253gA0 extends AbstractC1790Rf0 implements InterfaceC1063Kf0 {
    public static final C4253gA0 V = new AbstractC1790Rf0(3, C5004jA0.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C5004jA0 c5004jA0 = (C5004jA0) obj;
        NR1 nr1 = (NR1) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5004jA0.N;
        while (true) {
            Object X = c5004jA0.X();
            if (!(X instanceof InterfaceC7446sw0)) {
                if (!(X instanceof RL)) {
                    X = WJ2.c(X);
                }
                ((MR1) nr1).R = X;
            } else if (c5004jA0.p0(X) >= 0) {
                ((MR1) nr1).P = AbstractC3599dY2.f(c5004jA0, false, new C3751eA0(c5004jA0, nr1, 0), 3);
                break;
            }
        }
        return C0589Fq2.a;
    }
}
