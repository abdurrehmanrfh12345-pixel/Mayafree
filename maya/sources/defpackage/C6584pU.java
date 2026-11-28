package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: pU, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6584pU extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C6834qU S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6584pU(C6834qU c6834qU, CS cs) {
        super(2, cs);
        this.S = c6834qU;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6584pU) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6584pU c6584pU = new C6584pU(this.S, cs);
        c6584pU.R = obj;
        return c6584pU;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C6834qU c6834qU = this.S;
        InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) c6834qU.a.getAndSet(null);
        AtomicReference atomicReference = c6834qU.a;
        C6334oU c6334oU = new C6334oU(interfaceC1974Sz0, c6834qU, null);
        boolean z = false;
        F82 d = KX2.d(interfaceC7329sT, null, 0, c6334oU, 3);
        while (true) {
            if (atomicReference.compareAndSet(null, d)) {
                z = true;
                break;
            }
            if (atomicReference.get() != null) {
                break;
            }
        }
        return Boolean.valueOf(z);
    }
}
