package defpackage;

import java.util.Locale;
import java.util.Set;

/* renamed from: f7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3989f7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8487x6 S;
    public final /* synthetic */ C8741y7 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3989f7(C8487x6 c8487x6, C8741y7 c8741y7, String str, boolean z, boolean z2, CS cs) {
        super(2, cs);
        this.S = c8487x6;
        this.T = c8741y7;
        this.U = str;
        this.V = z;
        this.W = z2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3989f7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3989f7(this.S, this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C5738m6 c5738m6;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            NL nl = this.S.d;
            this.R = 1;
            obj = nl.x(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        EnumC1385Ni enumC1385Ni = (EnumC1385Ni) obj;
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.T.r;
        StringBuilder n = AbstractC8195vw.n("ATTEND voice who=", enumC1385Ni.name().toLowerCase(Locale.ROOT), " wait_ms=", System.currentTimeMillis() - this.S.a);
        n.append(" path=verify");
        interfaceC0543Ff0.l(n.toString());
        if (this.T.t0) {
            return C0589Fq2.a;
        }
        Set set = AbstractC1489Oi.a;
        if (enumC1385Ni == EnumC1385Ni.P) {
            C8741y7 c8741y7 = this.T;
            Object obj2 = c8741y7.C;
            String str = this.U;
            synchronized (obj2) {
                c8741y7.U("attendOverheard", str);
                C5738m6 c5738m62 = c8741y7.Y;
                c5738m6 = null;
                if (c5738m62 != null) {
                    if (!G03.o(c5738m62.a, str)) {
                        c5738m62 = null;
                    }
                    if (c5738m62 != null) {
                        c8741y7.Y = null;
                        c5738m6 = c5738m62;
                    }
                }
            }
            if (c5738m6 != null) {
                this.T.d0(c5738m6, "overheard", "");
            }
            this.T.r.l("ATTEND overheard chars=" + this.U.length() + " via=verify");
        } else {
            C8741y7.N0(this.T, this.U, true, null, true, null, this.V, this.W, null, 148);
        }
        return C0589Fq2.a;
    }
}
