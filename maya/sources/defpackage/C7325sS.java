package defpackage;

/* renamed from: sS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7325sS {
    public final C6986r52 a = new C6986r52();

    public static void b(C7325sS c7325sS, C7211s c7211s, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0) {
        C9113zb1 c9113zb1 = C9113zb1.b;
        c7325sS.getClass();
        c7325sS.a.add(new C5802mM(new C7075rS(0, c7211s, c9113zb1, null, interfaceC0439Ef0, z), true, 262103052));
    }

    public final void a(C5826mS c5826mS, TO to, int i) {
        to.d0(1320309496);
        int i2 = (i & 6) == 0 ? (to.g(c5826mS) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= to.g(this) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            C6986r52 c6986r52 = this.a;
            int size = c6986r52.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((InterfaceC1063Kf0) c6986r52.get(i3)).i(c5826mS, to, Integer.valueOf(i2 & 14));
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(this, c5826mS, i, 15);
        }
    }
}
