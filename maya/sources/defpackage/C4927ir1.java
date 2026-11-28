package defpackage;

import java.util.Iterator;
import java.util.List;

/* renamed from: ir1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4927ir1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4927ir1(String str, CS cs) {
        super(2, cs);
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4927ir1) r((CS) obj2, (List) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4927ir1 c4927ir1 = new C4927ir1(this.S, cs);
        c4927ir1.R = obj;
        return c4927ir1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        int i;
        LX2.c(obj);
        Iterator it = ((List) this.R).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (TX2.b(((C6432os1) obj2).a, this.S)) {
                break;
            }
        }
        C6432os1 c6432os1 = (C6432os1) obj2;
        boolean z = false;
        if (c6432os1 != null && (i = c6432os1.h) != 0 && !AbstractC2628Zg2.b(i)) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
