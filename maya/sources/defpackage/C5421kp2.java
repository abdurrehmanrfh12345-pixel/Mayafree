package defpackage;

import java.util.ArrayList;

/* renamed from: kp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5421kp2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5671lp2 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5421kp2(C5671lp2 c5671lp2, long j, CS cs) {
        super(2, cs);
        this.R = c5671lp2;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5421kp2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5421kp2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        ArrayList arrayList;
        LX2.c(obj);
        C5671lp2 c5671lp2 = this.R;
        Object obj2 = c5671lp2.b;
        long j = this.S;
        synchronized (obj2) {
            C5671lp2.a(c5671lp2);
            Iterable iterable = (Iterable) c5671lp2.e.getValue();
            arrayList = new ArrayList();
            for (Object obj3 : iterable) {
                if (((C4168fp2) obj3).b == j) {
                    arrayList.add(obj3);
                }
            }
        }
        return arrayList;
    }
}
