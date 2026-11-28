package defpackage;

import java.util.ArrayList;

/* renamed from: jG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5028jG0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6029nG0 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5028jG0(C6029nG0 c6029nG0, long j, CS cs) {
        super(2, cs);
        this.R = c6029nG0;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5028jG0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5028jG0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ArrayList arrayList;
        LX2.c(obj);
        C6029nG0 c6029nG0 = this.R;
        Object obj2 = c6029nG0.b;
        long j = this.S;
        synchronized (obj2) {
            c6029nG0.e();
            Iterable iterable = (Iterable) c6029nG0.e.getValue();
            arrayList = new ArrayList();
            for (Object obj3 : iterable) {
                if (((VF0) obj3).b == j) {
                    arrayList.add(obj3);
                }
            }
        }
        return arrayList;
    }
}
