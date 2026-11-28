package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: iA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C4755iA0 extends AbstractC1790Rf0 implements InterfaceC1063Kf0 {
    public static final C4755iA0 V = new AbstractC1790Rf0(3, C5004jA0.class, "registerSelectForOnJoin", "registerSelectForOnJoin(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        C5004jA0 c5004jA0 = (C5004jA0) obj;
        NR1 nr1 = (NR1) obj2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5004jA0.N;
        while (true) {
            Object X = c5004jA0.X();
            if (!(X instanceof InterfaceC7446sw0)) {
                z = false;
                break;
            }
            if (c5004jA0.p0(X) >= 0) {
                z = true;
                break;
            }
        }
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z) {
            ((MR1) nr1).P = AbstractC3599dY2.f(c5004jA0, false, new C3751eA0(c5004jA0, nr1, 1), 3);
        } else {
            ((MR1) nr1).R = c0589Fq2;
        }
        return c0589Fq2;
    }
}
