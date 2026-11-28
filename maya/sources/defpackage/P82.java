package defpackage;

/* loaded from: classes.dex */
public final class P82 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C2928at R;
    public String S;
    public int T;
    public final /* synthetic */ S82 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;
    public final /* synthetic */ ML W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P82(S82 s82, InterfaceC0959Jf0 interfaceC0959Jf0, NL nl, CS cs) {
        super(2, cs);
        this.U = s82;
        this.V = interfaceC0959Jf0;
        this.W = nl;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((P82) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new P82(this.U, this.V, (NL) this.W, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0068  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005b -> B:6:0x005e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C2928at c2928at;
        C2928at c2928at2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            C4181ft c4181ft = this.U.k;
            c4181ft.getClass();
            c2928at = new C2928at(c4181ft);
            this.R = c2928at;
            this.S = null;
            this.T = 1;
            obj = c2928at.b(this);
            if (obj == enumC7579tT) {
            }
            c2928at2 = c2928at;
            if (((Boolean) obj).booleanValue()) {
            }
            return C0589Fq2.a;
        }
        if (i == 1) {
            c2928at = this.R;
            LX2.c(obj);
            c2928at2 = c2928at;
            if (((Boolean) obj).booleanValue()) {
            }
            return C0589Fq2.a;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = this.S;
        c2928at2 = this.R;
        LX2.c(obj);
        int ordinal = ((M82) obj).ordinal();
        ML ml = this.W;
        if (ordinal == 0) {
            ((NL) ml).h0(str);
        } else if (ordinal != 2) {
            c2928at = c2928at2;
            this.R = c2928at;
            this.S = null;
            this.T = 1;
            obj = c2928at.b(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            c2928at2 = c2928at;
            if (((Boolean) obj).booleanValue()) {
                str = (String) c2928at2.c();
                this.R = c2928at2;
                this.S = str;
                this.T = 2;
                obj = this.V.j(str, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                int ordinal2 = ((M82) obj).ordinal();
                ML ml2 = this.W;
                if (ordinal2 == 0) {
                }
            }
        } else {
            ((NL) ml2).h0(null);
        }
        return C0589Fq2.a;
    }
}
