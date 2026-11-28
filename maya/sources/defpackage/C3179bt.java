package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* renamed from: bt, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C3179bt extends AbstractC1790Rf0 implements InterfaceC1063Kf0 {
    public static final C3179bt V = new AbstractC1790Rf0(3, C4181ft.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        return defpackage.C0589Fq2.a;
     */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        C4181ft c4181ft = (C4181ft) obj;
        NR1 nr1 = (NR1) obj2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = C4181ft.Q;
        c4181ft.getClass();
        AC ac = (AC) C4181ft.V.get(c4181ft);
        while (true) {
            if (c4181ft.z()) {
                ((MR1) nr1).R = AbstractC4683ht.l;
                break;
            }
            long andIncrement = C4181ft.R.getAndIncrement(c4181ft);
            long j = AbstractC4683ht.b;
            long j2 = andIncrement / j;
            int i = (int) (andIncrement % j);
            if (ac.P != j2) {
                AC p = c4181ft.p(j2, ac);
                if (p == null) {
                    continue;
                } else {
                    ac = p;
                }
            }
            Object J = c4181ft.J(ac, i, andIncrement, nr1);
            if (J == AbstractC4683ht.m) {
                InterfaceC2388Wy2 interfaceC2388Wy2 = nr1 instanceof InterfaceC2388Wy2 ? (InterfaceC2388Wy2) nr1 : null;
                if (interfaceC2388Wy2 != null) {
                    interfaceC2388Wy2.a(ac, i);
                }
            } else if (J == AbstractC4683ht.o) {
                if (andIncrement < c4181ft.w()) {
                    ac.a();
                }
            } else {
                if (J == AbstractC4683ht.n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                ac.a();
                ((MR1) nr1).R = J;
            }
        }
    }
}
