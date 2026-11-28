package defpackage;

import java.util.concurrent.TimeUnit;

/* renamed from: Ir1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0904Ir1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1631Pr1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0904Ir1(C1631Pr1 c1631Pr1, int i) {
        super(0);
        this.O = i;
        this.P = c1631Pr1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C1631Pr1 c1631Pr1 = this.P;
                c1631Pr1.getClass();
                return C4971j2.f.t(c1631Pr1.a).e();
            default:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0764Hi1.b(15L, timeUnit);
                c0764Hi1.d(60L, timeUnit);
                c0764Hi1.e(60L, timeUnit);
                C0868Ii1 c0868Ii1 = new C0868Ii1(c0764Hi1);
                C1631Pr1 c1631Pr12 = this.P;
                return new C1839Rr1(new C0556Fi1(c0868Ii1, new C0904Ir1(c1631Pr12, 0), new C6428or1(c1631Pr12, 1), 0));
        }
    }
}
