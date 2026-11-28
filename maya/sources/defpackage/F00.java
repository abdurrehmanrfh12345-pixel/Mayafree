package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class F00 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UG1 R;
    public UG1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ G00 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F00(G00 g00, CS cs) {
        super(2, cs);
        this.V = g00;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((F00) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        F00 f00 = new F00(this.V, cs);
        f00.U = obj;
        return f00;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:22|23|(1:42)|25|26|27|(2:32|(2:34|(1:36)))(2:29|(1:31))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e1, code lost:
    
        return r0;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:10:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0 A[Catch: CancellationException -> 0x00c0, TryCatch #0 {CancellationException -> 0x00c0, blocks: (B:27:0x00aa, B:29:0x00b0, B:32:0x00c2, B:34:0x00c6), top: B:26:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c2 A[Catch: CancellationException -> 0x00c0, TryCatch #0 {CancellationException -> 0x00c0, blocks: (B:27:0x00aa, B:29:0x00b0, B:32:0x00c2, B:34:0x00c6), top: B:26:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e2  */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.lang.Object, UG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0081 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00bd -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c4 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00d1 -> B:8:0x0056). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00df -> B:7:0x0027). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        UG1 ug1;
        UG1 ug12;
        InterfaceC7329sT interfaceC7329sT2;
        InterfaceC7329sT interfaceC7329sT3;
        Object obj2;
        E00 e00;
        AbstractC5714m00 abstractC5714m00;
        UG1 ug13;
        Object obj3;
        UG1 ug14;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        G00 g00 = this.V;
        switch (i) {
            case 0:
                LX2.c(obj);
                interfaceC7329sT = (InterfaceC7329sT) this.U;
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                    ?? obj4 = new Object();
                    InterfaceC5262kC interfaceC5262kC = g00.g0;
                    if (interfaceC5262kC != null) {
                        this.U = interfaceC7329sT;
                        this.R = obj4;
                        this.S = obj4;
                        this.T = 1;
                        obj = interfaceC5262kC.r(this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ug1 = obj4;
                        ug14 = obj4;
                        abstractC5714m00 = (AbstractC5714m00) obj;
                        ug13 = ug14;
                        ug13.N = abstractC5714m00;
                        obj3 = ug1.N;
                        if (obj3 instanceof C5213k00) {
                            this.U = interfaceC7329sT;
                            this.R = ug1;
                            this.S = null;
                            this.T = 2;
                            if (G00.U0(g00, (C5213k00) obj3, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            ug12 = ug1;
                            interfaceC7329sT2 = interfaceC7329sT;
                            e00 = new E00(ug12, g00, null);
                            this.U = interfaceC7329sT2;
                            this.R = ug12;
                            this.T = 3;
                            if (g00.X0(e00, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            interfaceC7329sT = interfaceC7329sT2;
                            obj2 = ug12.N;
                            if (obj2 instanceof C5464l00) {
                                this.U = interfaceC7329sT;
                                this.R = null;
                                this.T = 4;
                                if (G00.V0(g00, (C5464l00) obj2, this) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            } else if (obj2 instanceof C4713i00) {
                                this.U = interfaceC7329sT;
                                this.R = null;
                                this.T = 5;
                                if (G00.T0(g00, this) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                            }
                        }
                        if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                            return C0589Fq2.a;
                        }
                    } else {
                        ug1 = obj4;
                        abstractC5714m00 = null;
                        ug13 = obj4;
                        ug13.N = abstractC5714m00;
                        obj3 = ug1.N;
                        if (obj3 instanceof C5213k00) {
                        }
                        if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                        }
                    }
                }
            case 1:
                UG1 ug15 = this.S;
                ug1 = this.R;
                interfaceC7329sT = (InterfaceC7329sT) this.U;
                LX2.c(obj);
                ug14 = ug15;
                abstractC5714m00 = (AbstractC5714m00) obj;
                ug13 = ug14;
                ug13.N = abstractC5714m00;
                obj3 = ug1.N;
                if (obj3 instanceof C5213k00) {
                }
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 2:
                ug12 = this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.U;
                LX2.c(obj);
                e00 = new E00(ug12, g00, null);
                this.U = interfaceC7329sT2;
                this.R = ug12;
                this.T = 3;
                if (g00.X0(e00, this) == enumC7579tT) {
                }
                interfaceC7329sT = interfaceC7329sT2;
                obj2 = ug12.N;
                if (obj2 instanceof C5464l00) {
                }
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 3:
                ug12 = this.R;
                interfaceC7329sT2 = (InterfaceC7329sT) this.U;
                try {
                    LX2.c(obj);
                } catch (CancellationException unused) {
                    interfaceC7329sT3 = interfaceC7329sT2;
                    this.U = interfaceC7329sT3;
                    this.R = null;
                    this.T = 6;
                    if (G00.T0(g00, this) == enumC7579tT) {
                    }
                    interfaceC7329sT = interfaceC7329sT3;
                    if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                    }
                }
                interfaceC7329sT = interfaceC7329sT2;
                obj2 = ug12.N;
                if (obj2 instanceof C5464l00) {
                }
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 4:
                interfaceC7329sT3 = (InterfaceC7329sT) this.U;
                try {
                    LX2.c(obj);
                } catch (CancellationException unused2) {
                    this.U = interfaceC7329sT3;
                    this.R = null;
                    this.T = 6;
                    if (G00.T0(g00, this) == enumC7579tT) {
                    }
                    interfaceC7329sT = interfaceC7329sT3;
                    if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                    }
                }
                interfaceC7329sT = interfaceC7329sT3;
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 5:
                interfaceC7329sT3 = (InterfaceC7329sT) this.U;
                LX2.c(obj);
                interfaceC7329sT = interfaceC7329sT3;
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            case 6:
                interfaceC7329sT3 = (InterfaceC7329sT) this.U;
                LX2.c(obj);
                interfaceC7329sT = interfaceC7329sT3;
                if (!AbstractC5815mP0.d(interfaceC7329sT)) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
