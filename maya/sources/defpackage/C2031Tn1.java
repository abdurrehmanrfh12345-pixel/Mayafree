package defpackage;

import java.util.concurrent.ExecutorService;

/* renamed from: Tn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2031Tn1 implements InterfaceC8849yY {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public C2031Tn1(C1634Ps0 c1634Ps0, C9099zY c9099zY, ExecutorService executorService, UG1 ug1, ZB1 zb1) {
        this.b = c1634Ps0;
        this.c = executorService;
        this.d = ug1;
        this.e = zb1;
    }

    @Override // defpackage.InterfaceC8849yY
    public final void a() {
        switch (this.a) {
            case 0:
                ((BI0) this.b).f((InterfaceC8286wI0) this.c);
                ((C2903am2) this.d).b();
                C1823Rn1 c1823Rn1 = (C1823Rn1) this.e;
                c1823Rn1.a = 0.0f;
                c1823Rn1.b = 0.0f;
                return;
            default:
                C1634Ps0 c1634Ps0 = (C1634Ps0) this.b;
                c1634Ps0.C();
                try {
                    EC1 ec1 = (EC1) ((UG1) this.d).N;
                    if (ec1 != null) {
                        ec1.d((ZB1) this.e, c1634Ps0);
                    }
                } catch (Throwable unused) {
                }
                ((ExecutorService) this.c).shutdown();
                return;
        }
    }

    public C2031Tn1(BI0 bi0, C8717y1 c8717y1, C2903am2 c2903am2, C1823Rn1 c1823Rn1) {
        this.b = bi0;
        this.c = c8717y1;
        this.d = c2903am2;
        this.e = c1823Rn1;
    }
}
