package defpackage;

/* renamed from: Yq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2564Yq2 implements InterfaceC5420kp1 {
    public volatile AbstractC3925er2 a;

    @Override // defpackage.InterfaceC5420kp1
    public final EnumC5169jp1 a(String str) {
        AbstractC3925er2 abstractC3925er2 = this.a;
        boolean z = abstractC3925er2 instanceof C3424cr2;
        EnumC5169jp1 enumC5169jp1 = EnumC5169jp1.Q;
        if (z) {
            C3424cr2 c3424cr2 = (C3424cr2) abstractC3925er2;
            EnumC5169jp1 a = c3424cr2.a.a(str);
            return (AbstractC2460Xq2.a[a.ordinal()] == 1 && c3424cr2.b == 2) ? enumC5169jp1 : a;
        }
        if (TX2.b(abstractC3925er2, C2923ar2.a)) {
            return EnumC5169jp1.R;
        }
        if (abstractC3925er2 instanceof C3674dr2) {
            return enumC5169jp1;
        }
        if (abstractC3925er2 instanceof C3174br2) {
            return AbstractC2628Zg2.f(((C3174br2) abstractC3925er2).a) ? EnumC5169jp1.P : enumC5169jp1;
        }
        throw new RuntimeException();
    }

    @Override // defpackage.InterfaceC5420kp1
    public final byte[] b(String str) {
        C2356Wq2 c2356Wq2;
        AbstractC3925er2 abstractC3925er2 = this.a;
        C3424cr2 c3424cr2 = abstractC3925er2 instanceof C3424cr2 ? (C3424cr2) abstractC3925er2 : null;
        if (c3424cr2 == null || (c2356Wq2 = c3424cr2.a) == null) {
            return null;
        }
        return c2356Wq2.b(str);
    }

    public final synchronized boolean c(AbstractC3925er2 abstractC3925er2) {
        C2356Wq2 c2356Wq2;
        try {
            AbstractC3925er2 abstractC3925er22 = this.a;
            this.a = abstractC3925er2;
            C3424cr2 c3424cr2 = abstractC3925er22 instanceof C3424cr2 ? (C3424cr2) abstractC3925er22 : null;
            if (c3424cr2 != null && (c2356Wq2 = c3424cr2.a) != null) {
                C3424cr2 c3424cr22 = abstractC3925er2 instanceof C3424cr2 ? (C3424cr2) abstractC3925er2 : null;
                C2356Wq2 c2356Wq22 = c3424cr22 != null ? c3424cr22.a : null;
                if (c2356Wq22 == null) {
                    c2356Wq2.f();
                    return true;
                }
                if (c2356Wq22 != c2356Wq2) {
                    c2356Wq2.c(c2356Wq22.d());
                }
                return false;
            }
            return false;
        } finally {
        }
    }
}
