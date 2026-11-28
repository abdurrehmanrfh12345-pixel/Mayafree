package defpackage;

import android.content.Context;

/* renamed from: aq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2916aq implements InterfaceC8286wI0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C2916aq(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    @Override // defpackage.InterfaceC8286wI0
    public final void w(InterfaceC9036zI0 interfaceC9036zI0, EnumC5787mI0 enumC5787mI0) {
        Object obj = this.P;
        Object obj2 = this.O;
        switch (this.N) {
            case 0:
                if (enumC5787mI0 != EnumC5787mI0.ON_RESUME || ((EnumC6418op) ((InterfaceC1367Nd1) obj2).getValue()) == null) {
                    return;
                }
                AbstractC4244g8.o(1, (C2663Zp1) obj);
                return;
            case 1:
                if (enumC5787mI0 == EnumC5787mI0.ON_CREATE) {
                    C3642dj1 c3642dj1 = (C3642dj1) obj2;
                    c3642dj1.e = ZL.a.a((AbstractActivityC3798eM) obj);
                    c3642dj1.e(c3642dj1.g);
                    return;
                }
                return;
            case 2:
                if (enumC5787mI0 == ((EnumC5787mI0) obj2)) {
                    ((InterfaceC0439Ef0) ((J92) obj).getValue()).a();
                    return;
                }
                return;
            case 3:
                if (enumC5787mI0 == EnumC5787mI0.ON_RESUME) {
                    KX2.d((InterfaceC7329sT) obj2, null, 0, new JT0((C5888mh1) obj, null), 3);
                    return;
                }
                return;
            case 4:
                int i = AbstractC0184Bt1.a[enumC5787mI0.ordinal()];
                C8190vu2 c8190vu2 = (C8190vu2) obj;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj2;
                if (i == 1) {
                    interfaceC1367Nd1.setValue(Boolean.TRUE);
                    c8190vu2.g();
                    return;
                } else {
                    if (i != 2) {
                        return;
                    }
                    interfaceC1367Nd1.setValue(Boolean.FALSE);
                    c8190vu2.f();
                    c8190vu2.j();
                    return;
                }
            default:
                int i2 = AbstractC0033Ah2.a[enumC5787mI0.ordinal()];
                Context context = (Context) obj2;
                if (i2 != 1) {
                    if (i2 != 2) {
                        return;
                    }
                    C6139nh2 c6139nh2 = C6139nh2.a;
                    C6139nh2.o(context, false);
                    return;
                }
                C6139nh2 c6139nh22 = C6139nh2.a;
                C6139nh2.o(context, true);
                C0341Dg2 c0341Dg2 = AbstractC1073Kh2.a;
                AbstractC4244g8.o(1, (C2663Zp1) obj);
                return;
        }
    }

    public /* synthetic */ C2916aq(C8190vu2 c8190vu2, InterfaceC1367Nd1 interfaceC1367Nd1) {
        this.N = 4;
        this.P = c8190vu2;
        this.O = interfaceC1367Nd1;
    }
}
