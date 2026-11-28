package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: vQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8067vQ extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ EnumC4457gz0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8067vQ() {
        super(1);
        this.O = 0;
        this.P = EnumC4457gz0.P;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0082, code lost:
    
        if (r4 != defpackage.EnumC4457gz0.P) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0085, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c3, code lost:
    
        if (r4 != defpackage.EnumC4457gz0.N) goto L53;
     */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(TX2.b(((C7817uQ) obj).d, this.P.a()));
            default:
                ArrayList h = AbstractC6644pj.h((String) obj);
                boolean z = true;
                ArrayList u0 = SK.u0(h, 2, 1, false);
                boolean isEmpty = u0.isEmpty();
                EnumC4457gz0 enumC4457gz0 = this.P;
                if (!isEmpty) {
                    Iterator it = u0.iterator();
                    while (it.hasNext()) {
                        List list = (List) it.next();
                        if (TX2.b(list.get(0), "heavy") && AbstractC2396Xa2.u((String) list.get(1), "breath", false)) {
                            break;
                        }
                    }
                }
                if (!h.isEmpty()) {
                    Iterator it2 = h.iterator();
                    while (it2.hasNext()) {
                        String str = (String) it2.next();
                        List list2 = AbstractC6644pj.c;
                        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                            Iterator it3 = list2.iterator();
                            while (it3.hasNext()) {
                                if (AbstractC2396Xa2.u(str, (String) it3.next(), false)) {
                                }
                            }
                        }
                    }
                }
                if (!h.isEmpty()) {
                    Iterator it4 = h.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            String str2 = (String) it4.next();
                            List list3 = AbstractC6644pj.d;
                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                Iterator it5 = list3.iterator();
                                while (it5.hasNext()) {
                                    if (AbstractC2396Xa2.u(str2, (String) it5.next(), false)) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8067vQ(EnumC4457gz0 enumC4457gz0) {
        super(1);
        this.O = 1;
        this.P = enumC4457gz0;
    }
}
