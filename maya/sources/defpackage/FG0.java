package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class FG0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FG0(A1 a1, VF0 vf0, long j, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(0);
        this.O = 1;
        this.P = a1;
        this.Q = vf0;
        this.R = j;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj = this.Q;
        long j = this.R;
        Object obj2 = this.P;
        Object obj3 = this.S;
        switch (this.O) {
            case 0:
                SG0.e((A1) ((InterfaceC0543Ff0) obj2), j, (VF0) obj, (ZF0) obj3);
                return c0589Fq2;
            case 1:
                VF0 vf0 = (VF0) obj;
                List list = vf0.l;
                Map map = SG0.a;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj3;
                ((InterfaceC0543Ff0) obj2).l(VF0.a(vf0, 0L, 0L, null, null, null, null, null, null, null, null, null, SK.m0(40, SK.e0(new WF0(j, AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString()), list)), 0L, 0L, 0L, 0L, 0, 129023));
                interfaceC1367Nd1.setValue("");
                return c0589Fq2;
            case 2:
                return WP2.a(((C1839Rr1) obj3).a, "PUT", "/files/" + ((String) obj2) + "/chunk?offset=" + j, (byte[]) obj, "application/octet-stream", null, 16);
            default:
                return WP2.a(((C1839Rr1) obj3).a, "PUT", "/files/" + ((UG1) obj2).N + "/chunk?offset=" + j, (byte[]) obj, "application/octet-stream", null, 16);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FG0(Object obj, Serializable serializable, long j, Object obj2, int i) {
        super(0);
        this.O = i;
        this.S = obj;
        this.P = serializable;
        this.R = j;
        this.Q = obj2;
    }
}
