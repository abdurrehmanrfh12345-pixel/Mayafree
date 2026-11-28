package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* renamed from: is0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4930is0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C7680ts0 S;
    public InterfaceC0439Ef0 T;
    public SG1 U;
    public SG1 V;
    public SG1 W;
    public int X;
    public final /* synthetic */ C7680ts0 Y;
    public final /* synthetic */ InterfaceC0439Ef0 Z;
    public final /* synthetic */ SG1 a0;
    public final /* synthetic */ SG1 b0;
    public final /* synthetic */ SG1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4930is0(C7680ts0 c7680ts0, InterfaceC0439Ef0 interfaceC0439Ef0, SG1 sg1, SG1 sg12, SG1 sg13, CS cs) {
        super(2, cs);
        this.Y = c7680ts0;
        this.Z = interfaceC0439Ef0;
        this.a0 = sg1;
        this.b0 = sg12;
        this.c0 = sg13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4930is0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4930is0(this.Y, this.Z, this.a0, this.b0, this.c0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C7680ts0 c7680ts0;
        C4625he1 c4625he1;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        SG1 sg1;
        SG1 sg12;
        SG1 sg13;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.X;
        if (i == 0) {
            LX2.c(obj);
            c7680ts0 = this.Y;
            c4625he1 = c7680ts0.j;
            this.R = c4625he1;
            this.S = c7680ts0;
            interfaceC0439Ef0 = this.Z;
            this.T = interfaceC0439Ef0;
            sg1 = this.a0;
            this.U = sg1;
            sg12 = this.b0;
            this.V = sg12;
            SG1 sg14 = this.c0;
            this.W = sg14;
            this.X = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            sg13 = sg14;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sg13 = this.W;
            sg12 = this.V;
            sg1 = this.U;
            interfaceC0439Ef0 = this.T;
            c7680ts0 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        C7680ts0 c7680ts02 = c7680ts0;
        C4625he1 c4625he12 = c4625he1;
        try {
            C7680ts0.b(c7680ts02);
            Collection<C8696xw0> collection = (Collection) interfaceC0439Ef0.a();
            sg1.N = collection.size();
            HashMap hashMap = new HashMap(collection.size() * 2);
            for (C8696xw0 c8696xw0 : collection) {
                hashMap.put(new Long(c8696xw0.a), c8696xw0);
            }
            Set keySet = c7680ts02.k.keySet();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : keySet) {
                if (!hashMap.containsKey((Long) obj2)) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (C7680ts0.c(c7680ts02, ((Long) it.next()).longValue())) {
                    sg12.N++;
                }
            }
            for (C8696xw0 c8696xw02 : collection) {
                if (c7680ts02.q(c8696xw02.a, c8696xw02.b, c8696xw02.c, c8696xw02.d)) {
                    sg13.N++;
                }
            }
            c7680ts02.f();
            c4625he12.f(null);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c4625he12.f(null);
            throw th;
        }
    }
}
