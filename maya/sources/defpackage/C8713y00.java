package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: y00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8713y00 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ G00 T;
    public final /* synthetic */ C0329Dd2 U;
    public final /* synthetic */ InterfaceC1063Kf0 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ InterfaceC0439Ef0 X;
    public final /* synthetic */ InterfaceC0439Ef0 Y;
    public final /* synthetic */ InterfaceC0959Jf0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8713y00(G00 g00, C0329Dd2 c0329Dd2, C3726e4 c3726e4, C1 c1, C8963z00 c8963z00, C8963z00 c8963z002, K8 k8, CS cs) {
        super(2, cs);
        this.T = g00;
        this.U = c0329Dd2;
        this.V = c3726e4;
        this.W = c1;
        this.X = c8963z00;
        this.Y = c8963z002;
        this.Z = k8;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8713y00) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8713y00 c8713y00 = new C8713y00(this.T, this.U, (C3726e4) this.V, (C1) this.W, (C8963z00) this.X, (C8963z00) this.Y, (K8) this.Z, cs);
        c8713y00.S = obj;
        return c8713y00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [sT] */
    /* JADX WARN: Type inference failed for: r2v11, types: [sT] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.Object, TG1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        ?? r2 = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        G00 g00 = this.T;
        try {
            if (r2 == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                EnumC2135Un1 enumC2135Un1 = g00.c0;
                C0329Dd2 c0329Dd2 = this.U;
                InterfaceC1063Kf0 interfaceC1063Kf0 = this.V;
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.W;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.X;
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.Y;
                InterfaceC0959Jf0 interfaceC0959Jf0 = this.Z;
                this.S = interfaceC7329sT;
                this.R = 1;
                float f = AbstractC8463x00.a;
                Object b = AbstractC4574hR2.b(c0329Dd2, new C7213s00(interfaceC0439Ef02, new Object(), enumC2135Un1, interfaceC1063Kf0, interfaceC0959Jf0, interfaceC0439Ef0, interfaceC0543Ff0, null), this);
                r2 = b;
                if (b != enumC7579tT) {
                    r2 = c0589Fq2;
                }
                if (r2 == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r2 = (InterfaceC7329sT) this.S;
                LX2.c(obj);
            }
        } catch (CancellationException e) {
            InterfaceC5262kC interfaceC5262kC = g00.g0;
            if (interfaceC5262kC != null) {
                interfaceC5262kC.o(C4713i00.a);
            }
            if (!AbstractC5815mP0.d(r2)) {
                throw e;
            }
        }
        return c0589Fq2;
    }
}
