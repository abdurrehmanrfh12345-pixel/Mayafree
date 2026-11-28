package defpackage;

import java.util.List;

/* renamed from: n32, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5979n32 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ long P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5979n32(long j, long j2, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(2);
        this.O = j;
        this.P = j2;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        float floatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        long j = this.O;
        float e = C7891ui1.e(j);
        long j2 = this.P;
        C7891ui1 c7891ui1 = new C7891ui1(HO2.a(((C7891ui1.e(j2) - C7891ui1.e(j)) * floatValue) + e, ((C7891ui1.f(j2) - C7891ui1.f(j)) * floatValue) + C7891ui1.f(j)));
        List list = AbstractC7478t32.a;
        this.Q.setValue(c7891ui1);
        return C0589Fq2.a;
    }
}
