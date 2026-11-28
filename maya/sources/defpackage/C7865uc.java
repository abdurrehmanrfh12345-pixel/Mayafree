package defpackage;

import android.view.Choreographer;
import java.util.List;

/* renamed from: uc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7865uc implements InterfaceC1359Nb1 {
    public final /* synthetic */ int N;
    public final Object O;
    public final Object P;

    public C7865uc(Choreographer choreographer, C7365sc c7365sc) {
        this.N = 0;
        this.O = choreographer;
        this.P = c7365sc;
    }

    @Override // defpackage.InterfaceC5580lT
    public final Object D(Object obj, InterfaceC0959Jf0 interfaceC0959Jf0) {
        switch (this.N) {
            case 0:
                return interfaceC0959Jf0.j(obj, this);
            default:
                return interfaceC0959Jf0.j(obj, this);
        }
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT I(InterfaceC5580lT interfaceC5580lT) {
        switch (this.N) {
            case 0:
                return AbstractC6588pV.c(this, interfaceC5580lT);
            default:
                return AbstractC6588pV.c(this, interfaceC5580lT);
        }
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5079jT P(InterfaceC5330kT interfaceC5330kT) {
        switch (this.N) {
            case 0:
                return AbstractC7204ry0.b(this, interfaceC5330kT);
            default:
                return AbstractC7204ry0.b(this, interfaceC5330kT);
        }
    }

    @Override // defpackage.InterfaceC5580lT
    public final InterfaceC5580lT f0(InterfaceC5330kT interfaceC5330kT) {
        switch (this.N) {
            case 0:
                return AbstractC7204ry0.d(this, interfaceC5330kT);
            default:
                return AbstractC7204ry0.d(this, interfaceC5330kT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    @Override // defpackage.InterfaceC1359Nb1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        C1419Nq1 c1419Nq1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        boolean z;
        Object u;
        C7865uc c7865uc;
        switch (this.N) {
            case 0:
                C7365sc c7365sc = (C7365sc) this.P;
                if (c7365sc == null) {
                    InterfaceC5079jT P = cs.h().P(C7363sb1.f0);
                    c7365sc = P instanceof C7365sc ? (C7365sc) P : null;
                }
                C1865Ry c1865Ry = new C1865Ry(1, UX2.b(cs));
                c1865Ry.w();
                ChoreographerFrameCallbackC7615tc choreographerFrameCallbackC7615tc = new ChoreographerFrameCallbackC7615tc(c1865Ry, this, interfaceC0543Ff0);
                if (c7365sc == null || !TX2.b(c7365sc.O, (Choreographer) this.O)) {
                    ((Choreographer) this.O).postFrameCallback(choreographerFrameCallbackC7615tc);
                    c1865Ry.y(new C1(10, this, choreographerFrameCallbackC7615tc));
                } else {
                    synchronized (c7365sc.Q) {
                        c7365sc.S.add(choreographerFrameCallbackC7615tc);
                        if (!c7365sc.V) {
                            c7365sc.V = true;
                            c7365sc.O.postFrameCallback(c7365sc.W);
                        }
                    }
                    c1865Ry.y(new C1(9, c7365sc, choreographerFrameCallbackC7615tc));
                }
                return c1865Ry.u();
            default:
                if (cs instanceof C1419Nq1) {
                    c1419Nq1 = (C1419Nq1) cs;
                    int i2 = c1419Nq1.U;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c1419Nq1.U = i2 - Integer.MIN_VALUE;
                        obj = c1419Nq1.S;
                        enumC7579tT = EnumC7579tT.N;
                        i = c1419Nq1.U;
                        if (i != 0) {
                            LX2.c(obj);
                            C0311Cz0 c0311Cz0 = (C0311Cz0) this.P;
                            c1419Nq1.Q = this;
                            c1419Nq1.R = interfaceC0543Ff0;
                            c1419Nq1.U = 1;
                            synchronized (c0311Cz0.b) {
                                z = c0311Cz0.a;
                            }
                            if (z) {
                                u = C0589Fq2.a;
                            } else {
                                C1865Ry c1865Ry2 = new C1865Ry(1, UX2.b(c1419Nq1));
                                c1865Ry2.w();
                                synchronized (c0311Cz0.b) {
                                    ((List) c0311Cz0.c).add(c1865Ry2);
                                }
                                c1865Ry2.y(new C80(8, c0311Cz0, c1865Ry2));
                                u = c1865Ry2.u();
                                if (u != enumC7579tT) {
                                    u = C0589Fq2.a;
                                }
                            }
                            if (u == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c7865uc = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                LX2.c(obj);
                                return obj;
                            }
                            interfaceC0543Ff0 = c1419Nq1.R;
                            c7865uc = c1419Nq1.Q;
                            LX2.c(obj);
                        }
                        InterfaceC1359Nb1 interfaceC1359Nb1 = (InterfaceC1359Nb1) c7865uc.O;
                        c1419Nq1.Q = null;
                        c1419Nq1.R = null;
                        c1419Nq1.U = 2;
                        obj = interfaceC1359Nb1.z(interfaceC0543Ff0, c1419Nq1);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return obj;
                    }
                }
                c1419Nq1 = new C1419Nq1(this, cs);
                obj = c1419Nq1.S;
                enumC7579tT = EnumC7579tT.N;
                i = c1419Nq1.U;
                if (i != 0) {
                }
                InterfaceC1359Nb1 interfaceC1359Nb12 = (InterfaceC1359Nb1) c7865uc.O;
                c1419Nq1.Q = null;
                c1419Nq1.R = null;
                c1419Nq1.U = 2;
                obj = interfaceC1359Nb12.z(interfaceC0543Ff0, c1419Nq1);
                if (obj == enumC7579tT) {
                }
                return obj;
        }
    }

    public C7865uc(InterfaceC1359Nb1 interfaceC1359Nb1) {
        this.N = 1;
        this.O = interfaceC1359Nb1;
        this.P = new C0311Cz0(1, false);
    }
}
