package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: go2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4415go2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ EnumC2995b9 S;
    public final /* synthetic */ C5166jo2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4415go2(EnumC2995b9 enumC2995b9, C5166jo2 c5166jo2, String str, boolean z, CS cs) {
        super(2, cs);
        this.S = enumC2995b9;
        this.T = c5166jo2;
        this.U = str;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4415go2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4415go2(this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        r5.T.k = null;
        r5.T.i.i(java.lang.Boolean.FALSE, r5.U, r6);
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                int ordinal = this.S.ordinal();
                if (ordinal == 0) {
                    C5166jo2 c5166jo2 = this.T;
                    String str = this.U;
                    boolean z = this.V;
                    this.R = 1;
                    if (C5166jo2.b(c5166jo2, str, z, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (ordinal == 1) {
                    C5166jo2 c5166jo22 = this.T;
                    EnumC2995b9 enumC2995b9 = EnumC2995b9.Q;
                    this.R = 2;
                    if (C5166jo2.a(c5166jo22, enumC2995b9, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else if (ordinal == 2) {
                    C5166jo2 c5166jo23 = this.T;
                    EnumC2995b9 enumC2995b92 = EnumC2995b9.R;
                    this.R = 3;
                    if (C5166jo2.a(c5166jo23, enumC2995b92, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            } else {
                if (i != 1 && i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String s = AbstractC5894mj.s("Analysis beech me ruk gayi: ", e2.getMessage());
            String str2 = this.T.k;
            if (str2 != null) {
                this.T.d.e(str2, "failed", s);
            }
            this.T.k = null;
            this.T.i.i(Boolean.FALSE, this.U, s);
        }
        return C0589Fq2.a;
    }
}
