package defpackage;

import java.util.List;
import java.util.Map;

/* renamed from: Gz0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0727Gz0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5756mA1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0727Gz0(C5756mA1 c5756mA1, int i) {
        super(1);
        this.O = i;
        this.P = c5756mA1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z = false;
        C5756mA1 c5756mA1 = this.P;
        switch (this.O) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (((C0623Fz0) entry.getValue()).c && TX2.b(((C0623Fz0) entry.getValue()).d.a, c5756mA1.a) && ((C0623Fz0) entry.getValue()).f.O) {
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                int intValue = ((Number) obj).intValue();
                List list = C2954az1.a;
                return C2954az1.v("block", intValue, c5756mA1.a, new C1727Qp1[0]);
        }
    }
}
