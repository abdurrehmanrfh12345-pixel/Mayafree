package defpackage;

import java.util.Iterator;

/* renamed from: aS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2820aS extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3572dS R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2820aS(C3572dS c3572dS, long j, CS cs) {
        super(2, cs);
        this.R = c3572dS;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2820aS) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2820aS(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        C7571tR c7571tR;
        LX2.c(obj);
        C3572dS c3572dS = this.R;
        Object obj3 = c3572dS.b;
        long j = this.S;
        synchronized (obj3) {
            try {
                c3572dS.c();
                Iterator it = ((Iterable) c3572dS.f.getValue()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    if (((C7571tR) obj2).a == j) {
                        break;
                    }
                }
                c7571tR = (C7571tR) obj2;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c7571tR;
    }
}
