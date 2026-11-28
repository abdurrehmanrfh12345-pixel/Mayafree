package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: yx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8951yx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0204By1 R;
    public final /* synthetic */ ML S;
    public final /* synthetic */ InterfaceC0543Ff0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8951yx1(C0204By1 c0204By1, NL nl, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.R = c0204By1;
        this.S = nl;
        this.T = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8951yx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8951yx1(this.R, (NL) this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0204By1 c0204By1 = this.R;
        C3271cF1 c3271cF1 = c0204By1.E;
        int i = -1;
        if (c3271cF1 == null || !c0204By1.F) {
            return new Integer(-1);
        }
        int incrementAndGet = c0204By1.S.incrementAndGet();
        Integer num = new Integer(incrementAndGet);
        ConcurrentHashMap concurrentHashMap = c0204By1.T;
        concurrentHashMap.put(num, this.S);
        if (c3271cF1.j((String) this.T.l(new Integer(incrementAndGet)))) {
            i = incrementAndGet;
        } else {
            concurrentHashMap.remove(new Integer(incrementAndGet));
        }
        return new Integer(i);
    }
}
