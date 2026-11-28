package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: oh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6388oh1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C5888mh1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6388oh1(C5888mh1 c5888mh1, CS cs) {
        super(2, cs);
        this.T = c5888mh1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6388oh1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6388oh1 c6388oh1 = new C6388oh1(this.T, cs);
        c6388oh1.S = obj;
        return c6388oh1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C5888mh1 c5888mh1 = this.T;
                this.R = 1;
                if (c5888mh1.b(true, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        C5888mh1 c5888mh12 = this.T;
        synchronized (c5888mh12.d) {
            try {
                ArrayList c = c5888mh12.c();
                if (!c.isEmpty()) {
                    Iterator it = c.iterator();
                    while (it.hasNext()) {
                        if (!((C5137jh1) it.next()).j) {
                            int size = c.size();
                            for (int i2 = 0; i2 < size; i2++) {
                                C5137jh1 c5137jh1 = (C5137jh1) c.get(i2);
                                c.set(i2, new C5137jh1(c5137jh1.a, c5137jh1.b, c5137jh1.c, c5137jh1.d, c5137jh1.e, c5137jh1.f, c5137jh1.g, c5137jh1.h, c5137jh1.i, true));
                            }
                            c5888mh12.f(c);
                            c5888mh12.e(c);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return C0589Fq2.a;
    }
}
