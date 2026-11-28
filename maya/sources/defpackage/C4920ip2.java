package defpackage;

import java.util.ArrayList;

/* renamed from: ip2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4920ip2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5671lp2 R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4920ip2(C5671lp2 c5671lp2, long j, CS cs) {
        super(2, cs);
        this.R = c5671lp2;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4920ip2 c4920ip2 = (C4920ip2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4920ip2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4920ip2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5671lp2 c5671lp2 = this.R;
        Object obj2 = c5671lp2.b;
        long j = this.S;
        synchronized (obj2) {
            try {
                C5671lp2.a(c5671lp2);
                Iterable iterable = (Iterable) c5671lp2.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((C4168fp2) obj3).b != j) {
                        arrayList.add(obj3);
                    }
                }
                c5671lp2.b(arrayList);
            } catch (Throwable th) {
                throw th;
            }
        }
        return C0589Fq2.a;
    }
}
