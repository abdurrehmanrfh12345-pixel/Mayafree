package defpackage;

import java.util.List;

/* renamed from: Wx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2383Wx1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2383Wx1(long j, int i, String str) {
        super(1);
        this.O = i;
        this.P = str;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str = this.P;
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj).intValue();
                List list = C2954az1.a;
                return C2954az1.p("dm.read", intValue, new C1727Qp1("from", str), new C1727Qp1("seq", Long.valueOf(this.Q)));
            default:
                return C8811yO1.a((C8811yO1) obj, 0L, 0L, 0L, 0, "deferred: " + str, 0L, 0L, this.Q, false, false, 30463);
        }
    }
}
