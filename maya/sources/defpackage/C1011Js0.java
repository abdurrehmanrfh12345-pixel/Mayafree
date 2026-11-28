package defpackage;

import java.util.Iterator;
import java.util.Objects;

/* renamed from: Js0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1011Js0 implements InterfaceC4334gU1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C1086Kl c;
    public final /* synthetic */ AbstractC5933ms2 d;
    public final /* synthetic */ InterfaceC6683ps2 e;

    public /* synthetic */ C1011Js0(AbstractC5933ms2 abstractC5933ms2, String str, InterfaceC6683ps2 interfaceC6683ps2, C1086Kl c1086Kl, int i) {
        this.a = i;
        this.d = abstractC5933ms2;
        this.b = str;
        this.e = interfaceC6683ps2;
        this.c = c1086Kl;
    }

    @Override // defpackage.InterfaceC4334gU1
    public final void a() {
        switch (this.a) {
            case 0:
                C1634Ps0 c1634Ps0 = (C1634Ps0) this.d;
                c1634Ps0.getClass();
                AbstractC2811aP2.a();
                C5447kw0 c5447kw0 = c1634Ps0.q;
                if (c5447kw0 != null) {
                    c5447kw0.a();
                    c1634Ps0.q = null;
                }
                c1634Ps0.m.d();
                String str = this.b;
                if (c1634Ps0.k(str)) {
                    c1634Ps0.B(c1634Ps0.D(str, (C2154Us0) this.e, this.c).d());
                    c1634Ps0.o();
                    return;
                }
                return;
            case 1:
                C3680dt0 c3680dt0 = (C3680dt0) this.d;
                String str2 = this.b;
                if (!c3680dt0.k(str2)) {
                    c3680dt0.C(false);
                    return;
                }
                C9130zf2 c9130zf2 = c3680dt0.t;
                c9130zf2.getClass();
                AbstractC2811aP2.a();
                c9130zf2.S = true;
                WJ1 wj1 = c9130zf2.Q;
                if (wj1 != null) {
                    AbstractC2811aP2.a();
                    if (!wj1.d.O.isDone()) {
                        C4182ft0 c4182ft0 = new C4182ft0(3, "The request is aborted silently and retried.", null);
                        AbstractC2811aP2.a();
                        wj1.g = true;
                        InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = wj1.h;
                        Objects.requireNonNull(interfaceFutureC8790yJ0);
                        interfaceFutureC8790yJ0.cancel(true);
                        wj1.e.c(c4182ft0);
                        wj1.f.b(null);
                        C9130zf2 c9130zf22 = wj1.b;
                        c9130zf22.getClass();
                        AbstractC2811aP2.a();
                        c9130zf22.N.addFirst(wj1.a);
                        c9130zf22.b();
                    }
                }
                c3680dt0.C(true);
                C4083fU1 D = c3680dt0.D(str2, (C3931et0) this.e, this.c);
                c3680dt0.r = D;
                c3680dt0.B(D.d());
                c3680dt0.o();
                C9130zf2 c9130zf23 = c3680dt0.t;
                c9130zf23.getClass();
                AbstractC2811aP2.a();
                c9130zf23.S = false;
                c9130zf23.b();
                return;
            case 2:
                ZB1 zb1 = (ZB1) this.d;
                String str3 = this.b;
                if (zb1.k(str3)) {
                    zb1.B(zb1.D(str3, (C2758aC1) this.e, this.c).d());
                    zb1.o();
                    return;
                }
                return;
            case 3:
                C1045Ka2 c1045Ka2 = (C1045Ka2) this.d;
                c1045Ka2.C();
                String str4 = this.b;
                if (c1045Ka2.k(str4)) {
                    c1045Ka2.B(c1045Ka2.D(str4, this.e, this.c));
                    c1045Ka2.o();
                    C1960Sv2 c1960Sv2 = c1045Ka2.n;
                    c1960Sv2.getClass();
                    AbstractC2811aP2.a();
                    Iterator it = c1960Sv2.N.iterator();
                    while (it.hasNext()) {
                        c1960Sv2.d((AbstractC5933ms2) it.next());
                    }
                    return;
                }
                return;
            default:
                ((C0397Du2) this.d).I(this.b, (C0501Eu2) this.e, this.c);
                return;
        }
    }
}
