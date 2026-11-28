package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: Sm, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1921Sm extends AbstractC2749aA0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(C1921Sm.class, Object.class, "_disposer$volatile");
    public final InterfaceC1761Qy R;
    public BY S;
    public final /* synthetic */ C2129Um T;
    private volatile /* synthetic */ Object _disposer$volatile;

    public C1921Sm(C2129Um c2129Um, C1865Ry c1865Ry) {
        this.T = c2129Um;
        this.R = c1865Ry;
    }

    @Override // defpackage.InterfaceC2074Ty0
    public final void b(Throwable th) {
        InterfaceC1761Qy interfaceC1761Qy = this.R;
        if (th != null) {
            R50 C = interfaceC1761Qy.C(th);
            if (C != null) {
                interfaceC1761Qy.K(C);
                C2025Tm c2025Tm = (C2025Tm) U.get(this);
                if (c2025Tm != null) {
                    c2025Tm.a();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C2129Um.b;
        C2129Um c2129Um = this.T;
        if (atomicIntegerFieldUpdater.decrementAndGet(c2129Um) == 0) {
            InterfaceC5592lW[] interfaceC5592lWArr = c2129Um.a;
            ArrayList arrayList = new ArrayList(interfaceC5592lWArr.length);
            for (InterfaceC5592lW interfaceC5592lW : interfaceC5592lWArr) {
                arrayList.add(interfaceC5592lW.m());
            }
            interfaceC1761Qy.k(arrayList);
        }
    }
}
