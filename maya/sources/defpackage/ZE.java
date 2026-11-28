package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Map;

/* loaded from: classes.dex */
public final class ZE extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ C4029fH P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZE(boolean z, C4029fH c4029fH, int i, int i2) {
        super(3);
        this.O = z;
        this.P = c4029fH;
        this.Q = i;
        this.R = i2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        if (r4.equals("capture") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0113, code lost:
    
        r4 = 9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c0, code lost:
    
        if (r4.equals("queen") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00ff, code lost:
    
        r4 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r4.equals("mates") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0136, code lost:
    
        r4 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d4, code lost:
    
        if (r4.equals("check") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00f3, code lost:
    
        if (r4.equals("king") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x00fc, code lost:
    
        if (r4.equals("values") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0107, code lost:
    
        if (r4.equals("knight") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x012a, code lost:
    
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0110, code lost:
    
        if (r4.equals("opening") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0127, code lost:
    
        if (r4.equals("tactics") == false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0132, code lost:
    
        if (r4.equals("special") == false) goto L72;
     */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        int i;
        C4029fH c4029fH;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        boolean z;
        C6060nO c6060nO3;
        C0995Jo0 c0995Jo0;
        int i2;
        C9113zb1 c9113zb1;
        C6060nO c6060nO4;
        boolean z2;
        int i3 = 1;
        InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(interfaceC9053zM1) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 b = a.b(LZ2.f(d.l(c9113zb12, AbstractC0443Eg0.B1), AbstractC6304oM1.b(AbstractC0443Eg0.E)), C0651Gg0.a, PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            C6060nO c6060nO5 = JO.f;
            YQ2.c(to, c6060nO5, e);
            C6060nO c6060nO6 = JO.e;
            YQ2.c(to, c6060nO6, n);
            C6060nO c6060nO7 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO7);
            }
            C6060nO c6060nO8 = JO.d;
            YQ2.c(to, c6060nO8, h);
            Map map = AbstractC8032vH0.a;
            C4029fH c4029fH2 = this.P;
            String str = c4029fH2.a;
            switch (str.hashCode()) {
                case -2008465223:
                    break;
                case -1551739333:
                    break;
                case -1388811331:
                    if (str.equals("bishop")) {
                        i = 3;
                        break;
                    }
                    i = 0;
                    break;
                case -1263184552:
                    break;
                case -1126830451:
                    break;
                case -823812830:
                    break;
                case 3292055:
                    break;
                case 3433608:
                    if (str.equals("pawn")) {
                        i = 1;
                        break;
                    }
                    i = 0;
                    break;
                case 3506393:
                    if (str.equals("rook")) {
                        i = 4;
                        break;
                    }
                    i = 0;
                    break;
                case 94627080:
                    break;
                case 103668238:
                    break;
                case 107943722:
                    break;
                case 552585030:
                    break;
                default:
                    i = 0;
                    break;
            }
            if (i != 0) {
                to.b0(-1763816572);
                InterfaceC0216Cb1 l = d.l(c9113zb12, 34);
                to.b0(-1763815673);
                boolean e2 = to.e(i);
                Object Q = to.Q();
                if (e2 || Q == OO.a) {
                    Q = new C2852aa(i, i3);
                    to.l0(Q);
                }
                to.r(false);
                FY2.a(l, (InterfaceC0543Ff0) Q, to, 6);
                to.r(false);
                c9113zb1 = c9113zb12;
                c6060nO4 = c6060nO8;
                c4029fH = c4029fH2;
                c6060nO = c6060nO7;
                c6060nO2 = c6060nO6;
                z = z3;
                c6060nO3 = c6060nO5;
                c0995Jo0 = c0995Jo02;
                z2 = true;
                i2 = 0;
            } else {
                to.b0(1156367386);
                c4029fH = c4029fH2;
                c6060nO = c6060nO7;
                c6060nO2 = c6060nO6;
                z = z3;
                c6060nO3 = c6060nO5;
                c0995Jo0 = c0995Jo02;
                i2 = 0;
                c9113zb1 = c9113zb12;
                c6060nO4 = c6060nO8;
                AbstractC2020Tk2.b(String.valueOf(this.Q + 1), null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.Z, to, 0, 1572864, 65530);
                to = to;
                to.r(false);
                z2 = true;
            }
            to.r(z2);
            AbstractC8216w03.a(to, d.p(c9113zb1, 12));
            InterfaceC0216Cb1 a = interfaceC9053zM1.a(z2);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, i2);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, a);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO3, a2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, c6060nO4, h2);
            C4029fH c4029fH3 = c4029fH;
            TO to2 = to;
            AbstractC2020Tk2.b(p13.g(AbstractC8032vH0.a(c4029fH3.a), to), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, (C6655pl2) to.l(AbstractC2020Tk2.a), to2, 0, 0, 65530);
            AbstractC2020Tk2.b(p13.h(R.string.toolsui_chess_learn_progress, new Object[]{String.valueOf(this.R), String.valueOf(c4029fH3.c.size())}, to2), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to2, 0, 1572864, 65530);
            to2.r(true);
            if (this.O) {
                AbstractC0699Gs0.a(M03.q(), null, null, C0651Gg0.A, to2, 48, 4);
            }
        }
        return C0589Fq2.a;
    }
}
