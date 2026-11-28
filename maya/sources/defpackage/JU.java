package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class JU extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public Object R;
    public Serializable S;
    public Object T;
    public Object U;
    public Iterator V;
    public int W;
    public int X;
    public final /* synthetic */ C4838iV Y;
    public final /* synthetic */ C1476Oe2 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JU(C4838iV c4838iV, C1476Oe2 c1476Oe2, CS cs) {
        super(1, cs);
        this.Y = c4838iV;
        this.Z = c1476Oe2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        return new JU(this.Y, this.Z, (CS) obj).u(C0589Fq2.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0100 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [UG1] */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [UG1] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v7, types: [UG1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC3872ee1 a;
        ?? r9;
        QG1 qg1;
        ?? r1;
        Iterator it;
        InterfaceC3872ee1 interfaceC3872ee1;
        QG1 qg12;
        UG1 ug1;
        IU iu;
        QG1 qg13;
        C4625he1 c4625he1;
        UG1 ug12;
        QG1 qg14;
        Object obj2;
        Object obj3;
        Integer a2;
        int i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.X;
        C1476Oe2 c1476Oe2 = this.Z;
        C4838iV c4838iV = this.Y;
        if (i2 == 0) {
            LX2.c(obj);
            a = SN2.a();
            ?? obj4 = new Object();
            Object obj5 = new Object();
            this.R = a;
            this.S = obj4;
            this.T = obj5;
            this.U = obj5;
            this.X = 1;
            obj = C4838iV.e(c4838iV, true, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            r9 = obj5;
            r1 = obj5;
            qg1 = obj4;
        } else if (i2 == 1) {
            UG1 ug13 = (UG1) this.U;
            r9 = (UG1) this.T;
            QG1 qg15 = (QG1) this.S;
            a = (InterfaceC3872ee1) this.R;
            LX2.c(obj);
            r1 = ug13;
            qg1 = qg15;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i = this.W;
                    obj3 = this.R;
                    LX2.c(obj);
                    return new AU(obj3, i, ((Number) obj).intValue());
                }
                Object obj6 = (InterfaceC3872ee1) this.T;
                ug12 = (UG1) this.S;
                qg14 = (QG1) this.R;
                LX2.c(obj);
                obj2 = obj6;
                try {
                    qg14.N = true;
                    ((C4625he1) obj2).f(null);
                    obj3 = ug12.N;
                    int hashCode = obj3 == null ? obj3.hashCode() : 0;
                    C4103fZ1 f = c4838iV.f();
                    this.R = obj3;
                    this.S = null;
                    this.T = null;
                    this.W = hashCode;
                    this.X = 4;
                    a2 = f.a();
                    if (a2 != enumC7579tT) {
                        return enumC7579tT;
                    }
                    i = hashCode;
                    obj = a2;
                    return new AU(obj3, i, ((Number) obj).intValue());
                } catch (Throwable th) {
                    ((C4625he1) obj2).f(null);
                    throw th;
                }
            }
            it = this.V;
            iu = (IU) this.U;
            ug1 = (UG1) this.T;
            qg12 = (QG1) this.S;
            interfaceC3872ee1 = (InterfaceC3872ee1) this.R;
            LX2.c(obj);
            while (it.hasNext()) {
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) it.next();
                this.R = interfaceC3872ee1;
                this.S = qg12;
                this.T = ug1;
                this.U = iu;
                this.V = it;
                this.X = 2;
                if (interfaceC0959Jf0.j(iu, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
            r9 = ug1;
            qg13 = qg12;
            a = interfaceC3872ee1;
            c1476Oe2.Q = null;
            this.R = qg13;
            this.S = r9;
            this.T = a;
            this.U = null;
            this.V = null;
            this.X = 3;
            c4625he1 = (C4625he1) a;
            if (c4625he1.d(this, null) != enumC7579tT) {
                return enumC7579tT;
            }
            ug12 = r9;
            qg14 = qg13;
            obj2 = c4625he1;
            qg14.N = true;
            ((C4625he1) obj2).f(null);
            obj3 = ug12.N;
            if (obj3 == null) {
            }
            C4103fZ1 f2 = c4838iV.f();
            this.R = obj3;
            this.S = null;
            this.T = null;
            this.W = hashCode;
            this.X = 4;
            a2 = f2.a();
            if (a2 != enumC7579tT) {
            }
        }
        r1.N = ((AU) obj).b;
        IU iu2 = new IU(a, qg1, r9, c4838iV);
        List list = (List) c1476Oe2.Q;
        qg13 = qg1;
        if (list != null) {
            it = list.iterator();
            interfaceC3872ee1 = a;
            qg12 = qg1;
            ug1 = r9;
            iu = iu2;
            while (it.hasNext()) {
            }
            r9 = ug1;
            qg13 = qg12;
            a = interfaceC3872ee1;
        }
        c1476Oe2.Q = null;
        this.R = qg13;
        this.S = r9;
        this.T = a;
        this.U = null;
        this.V = null;
        this.X = 3;
        c4625he1 = (C4625he1) a;
        if (c4625he1.d(this, null) != enumC7579tT) {
        }
    }
}
