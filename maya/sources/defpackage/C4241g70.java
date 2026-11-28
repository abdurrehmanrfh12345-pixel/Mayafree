package defpackage;

/* renamed from: g70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4241g70 implements InterfaceC8849yY {
    public final /* synthetic */ int a;
    public final /* synthetic */ C1634Ps0 b;
    public final /* synthetic */ UG1 c;
    public final /* synthetic */ ZB1 d;

    public /* synthetic */ C4241g70(C1634Ps0 c1634Ps0, C9099zY c9099zY, UG1 ug1, ZB1 zb1, int i) {
        this.a = i;
        this.b = c1634Ps0;
        this.c = ug1;
        this.d = zb1;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        ZB1 zb1 = this.d;
        UG1 ug1 = this.c;
        C1634Ps0 c1634Ps0 = this.b;
        switch (this.a) {
            case 0:
                c1634Ps0.C();
                try {
                    EC1 ec1 = (EC1) ug1.N;
                    if (ec1 != null) {
                        ec1.d(zb1, c1634Ps0);
                        return;
                    }
                    return;
                } catch (Throwable unused) {
                    return;
                }
            default:
                c1634Ps0.C();
                try {
                    EC1 ec12 = (EC1) ug1.N;
                    if (ec12 != null) {
                        ec12.d(zb1, c1634Ps0);
                        return;
                    }
                    return;
                } catch (Throwable unused2) {
                    return;
                }
        }
    }
}
