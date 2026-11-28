package defpackage;

import java.io.File;
import java.util.Locale;

/* loaded from: classes.dex */
public final class M71 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ N71 W;
    public final /* synthetic */ byte[] X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M71(String str, String str2, N71 n71, byte[] bArr, CS cs) {
        super(2, cs);
        this.U = str;
        this.V = str2;
        this.W = n71;
        this.X = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((M71) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        M71 m71 = new M71(this.U, this.V, this.W, this.X, cs);
        m71.T = obj;
        return m71;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0129  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        int i;
        String str;
        Object rk1;
        AbstractC0523Fa0 abstractC0523Fa0;
        Object g71;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        String str2 = this.V;
        if (i2 == 0) {
            LX2.c(obj);
            String lowerCase = AbstractC1564Pa2.j0(this.U, '.', "").toLowerCase(Locale.ROOT);
            i = (TX2.b(str2, "application/pdf") || lowerCase.equals("pdf")) ? 1 : 0;
            boolean z = AbstractC2396Xa2.u(str2, "image/", false) || N71.c.contains(lowerCase);
            N71 n71 = this.W;
            if (i == 0 && !z) {
                boolean contains = N71.d.contains(lowerCase);
                byte[] bArr = this.X;
                if (!contains) {
                    return new H71(new String(bArr, GC.a));
                }
                File file = new File(n71.a.getCacheDir(), "memory_doc_read.".concat(lowerCase));
                try {
                    AbstractC1250Ma0.n(file, bArr);
                    rk1 = C2848aZ.e(file);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                String str3 = (String) (rk1 instanceof RK1 ? null : rk1);
                file.delete();
                return str3 != null ? new H71(str3) : new G71("could not read the file");
            }
            C6909qm2 c6909qm2 = C6909qm2.a;
            String c = C6909qm2.c("memoryDocTranscribe", new C1727Qp1[0]);
            if (c == null) {
                return new G71("no transcribe prompt on this phone");
            }
            IW1 d = IW1.g.d(n71.a);
            this.T = c;
            this.R = i;
            this.S = 1;
            Object i3 = AbstractC7070rQ2.i(d.f, this);
            if (i3 == enumC7579tT) {
                return enumC7579tT;
            }
            str = c;
            obj = i3;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                abstractC0523Fa0 = (AbstractC0523Fa0) obj;
                if (!(abstractC0523Fa0 instanceof C0419Ea0)) {
                    g71 = new H71(((C0419Ea0) abstractC0523Fa0).a);
                } else {
                    if (!(abstractC0523Fa0 instanceof C0315Da0)) {
                        throw new RuntimeException();
                    }
                    g71 = new G71(((C0315Da0) abstractC0523Fa0).a);
                }
                return g71;
            }
            i = this.R;
            String str4 = (String) this.T;
            LX2.c(obj);
            str = str4;
        }
        String str5 = ((V41) obj).a;
        String str6 = i == 0 ? AbstractC2396Xa2.p(str2) ? "image/jpeg" : str2 : "application/pdf";
        C1147La0 c1147La0 = new C1147La0(str5);
        this.T = null;
        this.S = 2;
        obj = KX2.h(AbstractC7349sY.b, new C0835Ia0(c1147La0, str6, this.X, str, null), this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        abstractC0523Fa0 = (AbstractC0523Fa0) obj;
        if (!(abstractC0523Fa0 instanceof C0419Ea0)) {
        }
        return g71;
    }
}
