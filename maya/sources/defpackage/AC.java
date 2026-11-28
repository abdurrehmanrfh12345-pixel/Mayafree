package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: classes2.dex */
public final class AC extends GR1 {
    public final C4181ft R;
    public final /* synthetic */ AtomicReferenceArray S;

    public AC(long j, AC ac, C4181ft c4181ft, int i) {
        super(j, ac, i);
        this.R = c4181ft;
        this.S = new AtomicReferenceArray(AbstractC4683ht.b * 2);
    }

    @Override // defpackage.GR1
    public final int g() {
        return AbstractC4683ht.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x005b, code lost:
    
        n(r7, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x005e, code lost:
    
        if (r1 == false) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0060, code lost:
    
        r7 = r5.O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0062, code lost:
    
        if (r7 == null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0064, code lost:
    
        r7 = defpackage.UO2.a(r7, r0, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0068, code lost:
    
        if (r7 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x006a, code lost:
    
        defpackage.AbstractC5565lP0.c(r8, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x006d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:?, code lost:
    
        return;
     */
    @Override // defpackage.GR1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(int i, InterfaceC5580lT interfaceC5580lT) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        TL a;
        int i2 = AbstractC4683ht.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object obj = this.S.get(i * 2);
        while (true) {
            Object l = l(i);
            boolean z2 = l instanceof InterfaceC2388Wy2;
            C4181ft c4181ft = this.R;
            if (z2 || (l instanceof C2492Xy2)) {
                if (k(i, l, z ? AbstractC4683ht.j : AbstractC4683ht.k)) {
                    n(i, null);
                    m(i, !z);
                    if (!z || (interfaceC0543Ff0 = c4181ft.O) == null || (a = UO2.a(interfaceC0543Ff0, obj, null)) == null) {
                        return;
                    }
                    AbstractC5565lP0.c(interfaceC5580lT, a);
                    return;
                }
            } else {
                if (l == AbstractC4683ht.j || l == AbstractC4683ht.k) {
                    break;
                }
                if (l != AbstractC4683ht.g && l != AbstractC4683ht.f) {
                    if (l == AbstractC4683ht.i || l == AbstractC4683ht.d || l == AbstractC4683ht.l) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + l).toString());
                }
            }
        }
    }

    public final boolean k(int i, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.S;
        int i2 = (i * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i2, obj, obj2)) {
            if (atomicReferenceArray.get(i2) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object l(int i) {
        return this.S.get((i * 2) + 1);
    }

    public final void m(int i, boolean z) {
        if (z) {
            this.R.L((this.P * AbstractC4683ht.b) + i);
        }
        i();
    }

    public final void n(int i, Object obj) {
        this.S.set(i * 2, obj);
    }

    public final void o(int i, Object obj) {
        this.S.set((i * 2) + 1, obj);
    }
}
