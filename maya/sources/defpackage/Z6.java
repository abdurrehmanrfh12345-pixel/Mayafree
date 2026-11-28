package defpackage;

import android.content.Context;
import androidx.compose.material3.internal.a;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class Z6 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ Object T;
    public Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z6(C4838iV c4838iV, CS cs) {
        super(1, cs);
        this.R = 5;
        this.T = c4838iV;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new Z6((C8741y7) this.U, (String) this.T, cs, 0).u(C0589Fq2.a);
            case 1:
                return new Z6((C6707py2) this.U, (String) this.T, cs, 1).u(C0589Fq2.a);
            case 2:
                return new Z6((C6027nF2) this.U, (C7999v9) ((InterfaceC1063Kf0) this.T), cs, 2).u(C0589Fq2.a);
            case 3:
                return new Z6((C0034Ai) this.U, (C7045rK1) this.T, cs, 3).u(C0589Fq2.a);
            case 4:
                return new Z6((C4280gH) this.U, (C4531hH) this.T, cs, 4).u(C0589Fq2.a);
            case 5:
                return new Z6((C4838iV) this.T, cs).u(C0589Fq2.a);
            case 6:
                return new Z6((C0204By1) this.U, (C5756mA1) this.T, cs, 6).u(C0589Fq2.a);
            case 7:
                return new Z6((C0204By1) this.U, (String) this.T, cs, 7).u(C0589Fq2.a);
            default:
                return new Z6((Context) this.U, (C6906qm) this.T, cs, 8).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Throwable th;
        I92 i92;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj2 = this.T;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.R) {
            case 0:
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = C8741y7.l((C8741y7) this.U, (String) obj2, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 1:
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    E72 e72 = ((C6707py2) this.U).b;
                    this.S = 1;
                    obj = e72.j((String) obj2, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 2:
                int i3 = this.S;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return c0589Fq2;
                }
                LX2.c(obj);
                C6027nF2 c6027nF2 = (C6027nF2) this.U;
                C6750q9 c6750q9 = new C6750q9(c6027nF2, 0);
                C6999r9 c6999r9 = new C6999r9((C7999v9) ((InterfaceC1063Kf0) obj2), c6027nF2, null);
                this.S = 1;
                return a.a(c6750q9, c6999r9, this) == enumC7579tT ? enumC7579tT : c0589Fq2;
            case 3:
                int i4 = this.S;
                if (i4 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = ((C0034Ai) this.U).d((C7045rK1) obj2, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 4:
                int i5 = this.S;
                if (i5 != 0) {
                    if (i5 != 1 && i5 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return c0589Fq2;
                }
                LX2.c(obj);
                C4280gH c4280gH = (C4280gH) this.U;
                if (c4280gH != null) {
                    C5520lE c5520lE = C5520lE.a;
                    this.S = 1;
                    if (c5520lE.u(c4280gH.a, this) != enumC7579tT) {
                        return c0589Fq2;
                    }
                } else {
                    C5520lE c5520lE2 = C5520lE.a;
                    this.S = 2;
                    if (C5520lE.t(c5520lE2, null, ((C4531hH) obj2).a, this, 1) != enumC7579tT) {
                        return c0589Fq2;
                    }
                }
                return enumC7579tT;
            case 5:
                int i6 = this.S;
                C4838iV c4838iV = (C4838iV) obj2;
                try {
                } catch (Throwable th2) {
                    th = th2;
                    C4103fZ1 f = c4838iV.f();
                    this.U = th;
                    this.S = 2;
                    obj = f.a();
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                if (i6 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = C4838iV.e(c4838iV, true, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.U;
                        LX2.c(obj);
                        i92 = new IE1(((Number) obj).intValue(), th);
                        return new C1727Qp1(i92, Boolean.TRUE);
                    }
                    LX2.c(obj);
                }
                i92 = (I92) obj;
                return new C1727Qp1(i92, Boolean.TRUE);
            case 6:
                int i7 = this.S;
                if (i7 == 0) {
                    LX2.c(obj);
                    String str = ((C5756mA1) obj2).a;
                    this.S = 1;
                    obj = ((C0204By1) this.U).U(str, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            case 7:
                int i8 = this.S;
                if (i8 == 0) {
                    LX2.c(obj);
                    this.S = 1;
                    obj = ((C0204By1) this.U).N((String) obj2, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            default:
                int i9 = this.S;
                if (i9 == 0) {
                    LX2.c(obj);
                    ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
                    Context context = (Context) this.U;
                    C6906qm c6906qm = (C6906qm) obj2;
                    AbstractC0570Fm.a(context, c6906qm);
                    C0021Ae2 c0021Ae2 = C1401Nm.a;
                    this.S = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C1297Mm(context, c6906qm, C2085Ub.q0, null), this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z6(Object obj, Object obj2, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.U = obj;
        this.T = obj2;
    }
}
