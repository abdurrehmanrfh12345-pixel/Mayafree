package defpackage;

import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import java.util.concurrent.CancellationException;

/* renamed from: uC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7761uC implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public C7761uC(C5129jf1 c5129jf1, InterfaceC7329sT interfaceC7329sT, InterfaceC7329sT interfaceC7329sT2, String str, C5218k10 c5218k10) {
        this.N = 3;
        this.O = c5129jf1;
        this.P = interfaceC7329sT2;
        this.Q = str;
        this.R = c5218k10;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014a  */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        C7511tC c7511tC;
        int i;
        C7761uC c7761uC;
        boolean z = true;
        switch (this.N) {
            case 0:
                if (cs instanceof C7511tC) {
                    c7511tC = (C7511tC) cs;
                    int i2 = c7511tC.U;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c7511tC.U = i2 - Integer.MIN_VALUE;
                        Object obj2 = c7511tC.S;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = c7511tC.U;
                        if (i != 0) {
                            LX2.c(obj2);
                            InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) ((UG1) this.O).N;
                            if (interfaceC1974Sz0 != null) {
                                interfaceC1974Sz0.g(new CancellationException("Child of the scoped flow was cancelled"));
                                c7511tC.Q = this;
                                c7511tC.R = obj;
                                c7511tC.getClass();
                                c7511tC.U = 1;
                                if (interfaceC1974Sz0.r0(c7511tC) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                            c7761uC = this;
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = c7511tC.R;
                            c7761uC = c7511tC.Q;
                            LX2.c(obj2);
                        }
                        ((UG1) c7761uC.O).N = KX2.d((InterfaceC7329sT) c7761uC.P, null, 4, new C7261sC((C8261wC) c7761uC.Q, (InterfaceC1151Lb0) c7761uC.R, obj, null), 1);
                        return C0589Fq2.a;
                    }
                }
                c7511tC = new C7511tC(this, cs);
                Object obj22 = c7511tC.S;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c7511tC.U;
                if (i != 0) {
                }
                ((UG1) c7761uC.O).N = KX2.d((InterfaceC7329sT) c7761uC.P, null, 4, new C7261sC((C8261wC) c7761uC.Q, (InterfaceC1151Lb0) c7761uC.R, obj, null), 1);
                return C0589Fq2.a;
            case 1:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C7032rH0 c7032rH0 = (C7032rH0) this.O;
                if (booleanValue && c7032rH0.b()) {
                    C8900yk2 c8900yk2 = (C8900yk2) this.Q;
                    AbstractC1417Nq.f((C1292Mk2) this.P, c7032rH0, c8900yk2.l(), (C2478Xv0) this.R, c8900yk2.b);
                } else {
                    AbstractC1417Nq.e(c7032rH0);
                }
                return C0589Fq2.a;
            case 2:
                InterfaceC1139Ky0 interfaceC1139Ky0 = (InterfaceC1139Ky0) obj;
                boolean z2 = interfaceC1139Ky0 instanceof SB1;
                SG1 sg1 = (SG1) this.Q;
                SG1 sg12 = (SG1) this.P;
                SG1 sg13 = (SG1) this.O;
                if (z2) {
                    sg13.N++;
                } else if (interfaceC1139Ky0 instanceof TB1) {
                    sg13.N--;
                } else if (interfaceC1139Ky0 instanceof RB1) {
                    sg13.N--;
                } else if (interfaceC1139Ky0 instanceof C2138Uo0) {
                    sg12.N++;
                } else if (interfaceC1139Ky0 instanceof C2242Vo0) {
                    sg12.N--;
                } else if (interfaceC1139Ky0 instanceof C0115Bc0) {
                    sg1.N++;
                } else if (interfaceC1139Ky0 instanceof C0219Cc0) {
                    sg1.N--;
                }
                boolean z3 = false;
                boolean z4 = sg13.N > 0;
                boolean z5 = sg12.N > 0;
                boolean z6 = sg1.N > 0;
                C9087zV c9087zV = (C9087zV) this.R;
                if (c9087zV.b0 != z4) {
                    c9087zV.b0 = z4;
                    z3 = true;
                }
                if (c9087zV.c0 != z5) {
                    c9087zV.c0 = z5;
                    z3 = true;
                }
                if (c9087zV.d0 != z6) {
                    c9087zV.d0 = z6;
                } else {
                    z = z3;
                }
                if (z) {
                    AbstractC4044fK2.d(c9087zV);
                }
                return C0589Fq2.a;
            default:
                ((Number) obj).intValue();
                AbstractC3876ef1 f = ((C5129jf1) this.O).f();
                if (TX2.b(f != null ? f.U : null, "home")) {
                    C1310Mp0 c1310Mp0 = MainActivity.k0;
                    if (MainActivity.l0 && AbstractC1177Lh2.a()) {
                        C6139nh2 c6139nh2 = C6139nh2.a;
                        if (C6139nh2.w == 0 || SystemClock.elapsedRealtime() - C6139nh2.w > 30000) {
                            try {
                                L7.k((InterfaceC7329sT) this.P, (String) this.Q, (C5129jf1) this.O, (C5218k10) this.R, "terminal");
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                return C0589Fq2.a;
        }
    }

    public /* synthetic */ C7761uC(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
        this.R = obj4;
    }
}
