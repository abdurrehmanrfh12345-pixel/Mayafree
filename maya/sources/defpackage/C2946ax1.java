package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* renamed from: ax1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2946ax1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C3197bx1 S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ CB2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2946ax1(C3197bx1 c3197bx1, C0204By1 c0204By1, CB2 cb2, CS cs) {
        super(2, cs);
        this.S = c3197bx1;
        this.T = c0204By1;
        this.U = cb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2946ax1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2946ax1 c2946ax1 = new C2946ax1(this.S, this.T, this.U, cs);
        c2946ax1.R = obj;
        return c2946ax1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C3197bx1 c3197bx1 = this.S;
        int i = c3197bx1.a;
        C0204By1 c0204By1 = this.T;
        int i2 = c0204By1.G;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        CB2 cb2 = this.U;
        if (i != i2) {
            try {
                ((C3271cF1) cb2).c(1000, "stale");
            } catch (Throwable unused) {
            }
            return c0589Fq2;
        }
        int incrementAndGet = c0204By1.S.incrementAndGet();
        NL a = AbstractC6717q03.a();
        Integer valueOf = Integer.valueOf(incrementAndGet);
        ConcurrentHashMap concurrentHashMap = c0204By1.T;
        concurrentHashMap.put(valueOf, a);
        List list = C2954az1.a;
        if (((C3271cF1) cb2).j(C2954az1.p("hello", incrementAndGet, new C1727Qp1("token", c3197bx1.b), new C1727Qp1("app", "5.2.67"), new C1727Qp1("since", 0L), new C1727Qp1("caps", new JSONArray((Collection) C2954az1.a))))) {
            KX2.d(c0204By1.w, null, 0, new C5956my1(c0204By1, incrementAndGet, a, i, null), 3);
        } else {
            concurrentHashMap.remove(Integer.valueOf(incrementAndGet));
            c0204By1.O(0);
        }
        return c0589Fq2;
    }
}
