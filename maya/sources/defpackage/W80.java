package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class W80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public Iterator S;
    public P80 T;
    public long U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ Context X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W80(Context context, CS cs) {
        super(2, cs);
        this.X = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((W80) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        W80 w80 = new W80(this.X, cs);
        w80.W = obj;
        return w80;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00f9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00ee -> B:5:0x00f3). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        String str;
        String l0;
        Iterator it;
        long j;
        int i = 0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.V;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj2 = null;
        if (i2 == 0) {
            LX2.c(obj);
            try {
                rk1 = YO2.g("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ==");
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = "https://getmaya.online";
            }
            String v0 = AbstractC1564Pa2.v0((String) rk1, '/');
            String X = AbstractC1564Pa2.X("https://", v0);
            str = v0;
            l0 = AbstractC1564Pa2.l0(X, '/', X);
            it = Y80.c.iterator();
            j = 0;
            while (it.hasNext()) {
            }
            C0589Fq2 c0589Fq22 = c0589Fq2;
            W5.c("FACE models ready");
            M92 m92 = Y80.e;
            T80 t80 = T80.a;
            m92.getClass();
            m92.j(null, t80);
            return c0589Fq22;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = this.U;
        P80 p80 = this.T;
        it = this.S;
        String str2 = this.R;
        String str3 = (String) this.W;
        LX2.c(obj);
        Object h = obj;
        EnumC7579tT enumC7579tT2 = enumC7579tT;
        C0589Fq2 c0589Fq23 = c0589Fq2;
        str = str3;
        InterfaceC3186bu2 interfaceC3186bu2 = (InterfaceC3186bu2) h;
        if (!(interfaceC3186bu2 instanceof C2680Zt2)) {
            File file = W5.a;
            String str4 = p80.a;
            C2680Zt2 c2680Zt2 = (C2680Zt2) interfaceC3186bu2;
            int i3 = c2680Zt2.a;
            StringBuilder g = AbstractC8232w42.g("FACE model download failed ", str4, " ");
            g.append(AbstractC2628Zg2.v(i3));
            g.append(" ");
            String str5 = c2680Zt2.b;
            AbstractC8195vw.y(g, str5);
            M92 m922 = Y80.e;
            int i4 = c2680Zt2.a;
            Object r80 = i4 == 6 ? S80.a : new R80(i4, str5);
            m922.getClass();
            m922.j(null, r80);
            return c0589Fq23;
        }
        j += p80.b;
        enumC7579tT = enumC7579tT2;
        l0 = str2;
        c0589Fq2 = c0589Fq23;
        i = 0;
        obj2 = null;
        while (it.hasNext()) {
            P80 p802 = (P80) it.next();
            P80 p803 = Y80.a;
            File e = Y80.e(this.X, p802);
            long length = e.length();
            EnumC7579tT enumC7579tT3 = enumC7579tT;
            long j2 = p802.b;
            if (length == j2) {
                j += j2;
                enumC7579tT = enumC7579tT3;
            } else {
                M92 m923 = Y80.e;
                Q80 q80 = new Q80(j, Y80.d);
                m923.getClass();
                m923.j(obj2, q80);
                C0021Ae2 c0021Ae2 = AbstractC3686du2.a;
                StringBuilder i5 = AbstractC1815Rl1.i(str, "/models/face/v1/");
                i5.append(p802.a);
                String sb = i5.toString();
                V80 v80 = new V80(i, j);
                this.W = str;
                this.R = l0;
                this.S = it;
                this.T = p802;
                this.U = j;
                this.V = 1;
                c0589Fq23 = c0589Fq2;
                String str6 = str;
                h = KX2.h(AbstractC7349sY.b, new C3436cu2(sb, l0, e, p802.b, p802.c, v80, null), this);
                enumC7579tT2 = enumC7579tT3;
                if (h == enumC7579tT2) {
                    return enumC7579tT2;
                }
                str2 = l0;
                str = str6;
                p80 = p802;
                InterfaceC3186bu2 interfaceC3186bu22 = (InterfaceC3186bu2) h;
                if (!(interfaceC3186bu22 instanceof C2680Zt2)) {
                }
            }
        }
        C0589Fq2 c0589Fq222 = c0589Fq2;
        W5.c("FACE models ready");
        M92 m924 = Y80.e;
        T80 t802 = T80.a;
        m924.getClass();
        m924.j(null, t802);
        return c0589Fq222;
    }
}
