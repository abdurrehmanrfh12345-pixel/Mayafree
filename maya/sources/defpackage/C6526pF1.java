package defpackage;

import java.util.List;

/* renamed from: pF1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6526pF1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C1267Me1 R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C7025rF1 U;
    public final /* synthetic */ InterfaceC1063Kf0 V;
    public final /* synthetic */ InterfaceC1359Nb1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6526pF1(C7025rF1 c7025rF1, C6776qF1 c6776qF1, InterfaceC1359Nb1 interfaceC1359Nb1, CS cs) {
        super(2, cs);
        this.U = c7025rF1;
        this.V = c6776qF1;
        this.W = interfaceC1359Nb1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6526pF1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6526pF1 c6526pF1 = new C6526pF1(this.U, (C6776qF1) this.V, this.W, cs);
        c6526pF1.T = obj;
        return c6526pF1;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        M92 m92;
        InterfaceC6686pt1 interfaceC6686pt1;
        C6436ot1 c6436ot1;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        Throwable th;
        C1267Me1 c1267Me1;
        List x;
        C7025rF1 c7025rF1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC1974Sz0 e = AbstractC3599dY2.e(((InterfaceC7329sT) this.T).i());
            C7025rF1 c7025rF12 = this.U;
            synchronized (c7025rF12.b) {
                Throwable th2 = c7025rF12.d;
                if (th2 != null) {
                    throw th2;
                }
                if (((EnumC5526lF1) c7025rF12.r.getValue()).compareTo(EnumC5526lF1.O) <= 0) {
                    throw new IllegalStateException("Recomposer shut down".toString());
                }
                if (c7025rF12.c != null) {
                    throw new IllegalStateException("Recomposer already running".toString());
                }
                c7025rF12.c = e;
                c7025rF12.u();
            }
            K k = new K(this.U, 29);
            C0556Fi1 c0556Fi1 = AbstractC2731a52.a;
            AbstractC2731a52.f(RU1.f0);
            synchronized (AbstractC2731a52.b) {
                AbstractC2731a52.g = SK.e0(k, AbstractC2731a52.g);
            }
            C1267Me1 c1267Me12 = new C1267Me1(k);
            M92 m922 = C7025rF1.v;
            C5435kt0 c5435kt0 = this.U.u;
            try {
                do {
                    m92 = C7025rF1.v;
                    interfaceC6686pt1 = (InterfaceC6686pt1) m92.getValue();
                    c6436ot1 = (C6436ot1) interfaceC6686pt1;
                    C3681dt1 c3681dt1 = c6436ot1.P;
                    if (!c3681dt1.containsKey(c5435kt0)) {
                        boolean isEmpty = c6436ot1.isEmpty();
                        C7363sb1 c7363sb1 = C7363sb1.g0;
                        if (isEmpty) {
                            c6436ot1 = new C6436ot1(c5435kt0, c5435kt0, c3681dt1.b(c5435kt0, new C4289gJ0(c7363sb1, c7363sb1)));
                        } else {
                            Object obj2 = c6436ot1.O;
                            c6436ot1 = new C6436ot1(c6436ot1.N, c5435kt0, c3681dt1.b(obj2, new C4289gJ0(((C4289gJ0) c3681dt1.get(obj2)).a, c5435kt0)).b(c5435kt0, new C4289gJ0(obj2, c7363sb1)));
                        }
                    }
                    if (interfaceC6686pt1 != c6436ot1) {
                    }
                    break;
                } while (!m92.h(interfaceC6686pt1, c6436ot1));
                break;
                C7025rF1 c7025rF13 = this.U;
                synchronized (c7025rF13.b) {
                    x = c7025rF13.x();
                }
                int size = x.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((YO) x.get(i2)).r();
                }
                C6276oF1 c6276oF1 = new C6276oF1((C6776qF1) this.V, this.W, null);
                this.T = e;
                this.R = c1267Me12;
                this.S = 1;
                if (AbstractC5815mP0.c(c6276oF1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                interfaceC1974Sz0 = e;
                c1267Me1 = c1267Me12;
            } catch (Throwable th3) {
                interfaceC1974Sz0 = e;
                th = th3;
                c1267Me1 = c1267Me12;
                c1267Me1.a();
                c7025rF1 = this.U;
                synchronized (c7025rF1.b) {
                    try {
                        if (c7025rF1.c == interfaceC1974Sz0) {
                            c7025rF1.c = null;
                        }
                        c7025rF1.u();
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                M92 m923 = C7025rF1.v;
                C3180bt0.c(this.U.u);
                throw th;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c1267Me1 = this.R;
            interfaceC1974Sz0 = (InterfaceC1974Sz0) this.T;
            try {
                LX2.c(obj);
            } catch (Throwable th5) {
                th = th5;
                c1267Me1.a();
                c7025rF1 = this.U;
                synchronized (c7025rF1.b) {
                }
            }
        }
        c1267Me1.a();
        C7025rF1 c7025rF14 = this.U;
        synchronized (c7025rF14.b) {
            try {
                if (c7025rF14.c == interfaceC1974Sz0) {
                    c7025rF14.c = null;
                }
                c7025rF14.u();
            } catch (Throwable th6) {
                throw th6;
            }
        }
        M92 m924 = C7025rF1.v;
        C3180bt0.c(this.U.u);
        return C0589Fq2.a;
    }
}
