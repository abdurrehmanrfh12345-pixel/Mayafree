package defpackage;

import android.text.Spanned;

/* renamed from: y03, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8716y03 {
    public static final boolean a(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static final Object b(InterfaceC3431ct1 interfaceC3431ct1, PD1 pd1) {
        C3181bt1 c3181bt1 = (C3181bt1) interfaceC3431ct1;
        Object obj = c3181bt1.get(pd1);
        if (obj == null) {
            obj = pd1.b();
        }
        return ((InterfaceC6687pt2) obj).a(c3181bt1);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ft1, at1] */
    public static final C3181bt1 c(SD1[] sd1Arr, InterfaceC3431ct1 interfaceC3431ct1, InterfaceC3431ct1 interfaceC3431ct12) {
        C3181bt1 c3181bt1 = C3181bt1.Q;
        ?? c4183ft1 = new C4183ft1(c3181bt1);
        c4183ft1.T = c3181bt1;
        for (SD1 sd1 : sd1Arr) {
            PD1 pd1 = sd1.a;
            if (sd1.f || !((C3181bt1) interfaceC3431ct1).containsKey(pd1)) {
                c4183ft1.put(pd1, pd1.c(sd1, (InterfaceC6687pt2) ((C3181bt1) interfaceC3431ct12).get(pd1)));
            }
        }
        return c4183ft1.build();
    }
}
