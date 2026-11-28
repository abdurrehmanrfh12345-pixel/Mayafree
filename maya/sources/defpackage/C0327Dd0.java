package defpackage;

/* renamed from: Dd0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0327Dd0 implements InterfaceC0119Bd0 {
    public final C2856ab a;
    public final InterfaceC0508Ew1 b;
    public final WW c;
    public final C0951Jd0 d;
    public final C2258Vs0 e;
    public final I f;

    public C0327Dd0(C2856ab c2856ab, C3357cb c3357cb) {
        WW ww = AbstractC0431Ed0.a;
        C0951Jd0 c0951Jd0 = new C0951Jd0(AbstractC0431Ed0.b);
        C2258Vs0 c2258Vs0 = new C2258Vs0(10);
        this.a = c2856ab;
        this.b = c3357cb;
        this.c = ww;
        this.d = c0951Jd0;
        this.e = c2258Vs0;
        this.f = new I(this, 27);
    }

    public final InterfaceC2919aq2 a(C2456Xp2 c2456Xp2) {
        InterfaceC2919aq2 interfaceC2919aq2;
        WW ww = this.c;
        C80 c80 = new C80(3, this, c2456Xp2);
        synchronized (((C5435kt0) ww.O)) {
            interfaceC2919aq2 = (InterfaceC2919aq2) ((C3164bp0) ww.P).b(c2456Xp2);
            if (interfaceC2919aq2 != null) {
                if (!interfaceC2919aq2.a()) {
                }
            }
            try {
                interfaceC2919aq2 = (InterfaceC2919aq2) c80.l(new C6401ok2(8, ww, c2456Xp2));
                synchronized (((C5435kt0) ww.O)) {
                    if (((C3164bp0) ww.P).b(c2456Xp2) == null && interfaceC2919aq2.a()) {
                        ((C3164bp0) ww.P).e(c2456Xp2, interfaceC2919aq2);
                    }
                }
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
        return interfaceC2919aq2;
    }

    public final InterfaceC2919aq2 b(AbstractC0223Cd0 abstractC0223Cd0, C3370ce0 c3370ce0, int i, int i2) {
        InterfaceC0508Ew1 interfaceC0508Ew1 = this.b;
        interfaceC0508Ew1.getClass();
        C3370ce0 a = interfaceC0508Ew1.a(c3370ce0);
        this.a.getClass();
        return a(new C2456Xp2(abstractC0223Cd0, a, i, i2, null));
    }
}
