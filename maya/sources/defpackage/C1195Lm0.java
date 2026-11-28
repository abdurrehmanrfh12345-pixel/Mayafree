package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: Lm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1195Lm0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public int S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1195Lm0(Context context, CS cs) {
        super(2, cs);
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1195Lm0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1195Lm0(this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x007e A[LOOP:0: B:7:0x0078->B:9:0x007e, LOOP_END] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2876ag q;
        Collection collection;
        Iterator it;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            q = C2876ag.i.q(this.T);
            this.R = q;
            this.S = 1;
            obj = q.b(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                collection = (Collection) this.R;
                LX2.c(obj);
                Iterable iterable = (Iterable) obj;
                ArrayList arrayList = new ArrayList(UK.t(iterable, 10));
                it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1685Qf) it.next()).a);
                }
                return SK.d0(arrayList, collection);
            }
            q = (C2876ag) this.R;
            LX2.c(obj);
        }
        Iterable iterable2 = (Iterable) obj;
        ArrayList arrayList2 = new ArrayList(UK.t(iterable2, 10));
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((C9127zf) it2.next()).b);
        }
        this.R = arrayList2;
        this.S = 2;
        obj = q.g(this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        collection = arrayList2;
        Iterable iterable3 = (Iterable) obj;
        ArrayList arrayList3 = new ArrayList(UK.t(iterable3, 10));
        it = iterable3.iterator();
        while (it.hasNext()) {
        }
        return SK.d0(arrayList3, collection);
    }
}
