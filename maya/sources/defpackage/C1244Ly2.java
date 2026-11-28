package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Ly2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1244Ly2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ ArrayList T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1244Ly2(ArrayList arrayList, CS cs) {
        super(2, cs);
        this.T = arrayList;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1244Ly2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1244Ly2 c1244Ly2 = new C1244Ly2(this.T, cs);
        c1244Ly2.S = obj;
        return c1244Ly2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            if (AbstractC4040fJ2.d(45000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        ArrayList arrayList = this.T;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    ((TE1) it.next()).d();
                } catch (Throwable unused) {
                }
            }
        }
        return C0589Fq2.a;
    }
}
