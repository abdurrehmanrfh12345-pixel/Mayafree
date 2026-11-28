package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: Jt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1014Jt extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1221Lt R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1014Jt(C1221Lt c1221Lt, long j, CS cs) {
        super(2, cs);
        this.R = c1221Lt;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1014Jt) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1014Jt(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        boolean z;
        Boolean valueOf;
        LX2.c(obj);
        C1221Lt c1221Lt = this.R;
        Object obj2 = c1221Lt.b;
        long j = this.S;
        synchronized (obj2) {
            try {
                c1221Lt.d();
                Iterable iterable = (Iterable) c1221Lt.e.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((C8683xt) it.next()).a == j) {
                            c1221Lt.e((List) c1221Lt.e.getValue(), j);
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
                valueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return valueOf;
    }
}
