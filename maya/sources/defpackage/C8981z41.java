package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: z41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8981z41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ U41 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8981z41(U41 u41, long j, long j2, String str, String str2, boolean z, String str3, CS cs) {
        super(2, cs);
        this.S = u41;
        this.T = j;
        this.U = j2;
        this.V = str;
        this.W = str2;
        this.X = z;
        this.Y = str3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8981z41) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8981z41(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012a  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean z;
        C9109za1 c9109za1;
        C4796iK1 c4796iK1;
        OP1 op1;
        DH dh;
        C5166jo2 c5166jo2;
        C6323oR0 c6323oR0;
        Object c82;
        String str;
        boolean z2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(2500L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        if (this.S.L0 > this.T || AbstractC0389Ds2.a.get() != this.U) {
            W5.c("STALL skip=not_quiet");
            return C0589Fq2.a;
        }
        Set set = E82.a;
        String str2 = this.V;
        String str3 = this.W;
        int i2 = this.S.B0.get();
        if (this.S.N0 != this.U) {
            JT1 jt1 = JT1.a;
            long currentTimeMillis = System.currentTimeMillis();
            LinkedHashMap linkedHashMap = JT1.b;
            synchronized (linkedHashMap) {
                try {
                    JT1.d(currentTimeMillis);
                    Collection<IT1> values = linkedHashMap.values();
                    if (!(values instanceof Collection) || !values.isEmpty()) {
                        for (IT1 it1 : values) {
                            AtomicLong atomicLong = AbstractC0389Ds2.a;
                            if (!AbstractC0389Ds2.a(it1.b)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z2) {
                z = false;
                boolean z3 = this.S.A0;
                boolean z4 = this.S.M0 != this.U;
                WW0 ww0 = this.S.c;
                S5 s5 = ww0.a.C1;
                boolean z5 = (s5 == null && s5.m()) || ((c9109za1 = ww0.a.D1) != null && c9109za1.k()) || (((c4796iK1 = ww0.a.E1) != null && c4796iK1.e()) || (((op1 = ww0.a.F1) != null && op1.e()) || (((dh = ww0.a.I1) != null && dh.h()) || (((c5166jo2 = ww0.a.H1) != null && c5166jo2.f()) || ((c6323oR0 = ww0.a.M1) != null && c6323oR0.j())))));
                boolean z6 = !this.X || this.S.u0;
                if (this.S.Y == null) {
                    c82 = new C82(1);
                } else if (z6) {
                    c82 = new C82(2);
                } else if (!z3) {
                    c82 = new C82(3);
                } else if (z4) {
                    c82 = new C82(4);
                } else if (i2 > 0) {
                    c82 = new C82(5);
                } else if (z) {
                    c82 = new C82(6);
                } else if (z5) {
                    c82 = new C82(7);
                } else {
                    if (str3 != null) {
                        str2 = str3;
                    }
                    ArrayList e = E82.e(str2);
                    if (e.isEmpty()) {
                        c82 = new C82(8);
                    } else {
                        List m0 = SK.m0(2, e);
                        if (!m0.isEmpty()) {
                            Iterator it = m0.iterator();
                            while (it.hasNext()) {
                                if (E82.b((String) it.next())) {
                                    c82 = new C82(9);
                                    break;
                                }
                            }
                        }
                        String str4 = (String) SK.S(e);
                        c82 = !E82.d(str4) ? new C82(8) : (str3 == null || e.size() != 1) ? new D82(AbstractC1564Pa2.s0(str4).toString()) : new C82(10);
                    }
                }
                if (!(c82 instanceof C82)) {
                    File file = W5.a;
                    switch (((C82) c82).a) {
                        case 1:
                            str = "AGENTIC";
                            break;
                        case 2:
                            str = "CUT";
                            break;
                        case 3:
                            str = "NOT_USERS_TURN";
                            break;
                        case 4:
                            str = "ALREADY_NUDGED";
                            break;
                        case 5:
                            str = "TOOL_RUNNING";
                            break;
                        case 6:
                            str = "CONFIRM_PENDING";
                            break;
                        case 7:
                            str = "BACKGROUND_JOB";
                            break;
                        case 8:
                            str = "NO_PROMISE";
                            break;
                        case 9:
                            str = "QUESTION";
                            break;
                        case 10:
                            str = "PROMISE_BEFORE_CALL";
                            break;
                        default:
                            throw null;
                    }
                    W5.c("STALL skip=".concat(str.toLowerCase(Locale.ROOT)));
                } else if (c82 instanceof D82) {
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    D82 d82 = (D82) c82;
                    C1727Qp1 c1727Qp1 = new C1727Qp1("said", AbstractC1564Pa2.p0(160, d82.a));
                    String str5 = this.Y;
                    String c = C6909qm2.c("liveStallNudge", c1727Qp1, new C1727Qp1("words", str5 != null ? AbstractC1564Pa2.p0(300, str5) : "(upar wali baat)"));
                    if (c == null) {
                        W5.c("STALL nudge skipped: not in this bundle");
                    } else {
                        this.S.M0 = this.U;
                        File file2 = W5.a;
                        W5.c("STALL nudge chars=" + d82.a.length() + " after_call=" + (this.W != null));
                        U41.V(this.S, c, true, false, 4);
                        String str6 = this.Y;
                        if (str6 != null && !AbstractC2396Xa2.p(str6)) {
                            C8266wD0 c8266wD0 = C8266wD0.a;
                            C8266wD0.d(this.Y);
                        }
                    }
                }
                return C0589Fq2.a;
            }
        }
        z = true;
        boolean z32 = this.S.A0;
        if (this.S.M0 != this.U) {
        }
        WW0 ww02 = this.S.c;
        S5 s52 = ww02.a.C1;
        if (s52 == null) {
        }
        if (this.X) {
        }
        if (this.S.Y == null) {
        }
        if (!(c82 instanceof C82)) {
        }
        return C0589Fq2.a;
    }
}
