package defpackage;

import java.io.File;

/* renamed from: oh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6387oh0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C6637ph0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6387oh0(C6637ph0 c6637ph0, CS cs) {
        super(2, cs);
        this.T = c6637ph0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6387oh0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6387oh0 c6387oh0 = new C6387oh0(this.T, cs);
        c6387oh0.S = obj;
        return c6387oh0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:30|(2:36|(1:38))|39|40|41|42|(1:44)(6:79|(1:96)(1:83)|84|(1:86)(1:95)|(1:94)(1:92)|93)|(1:46)(9:48|49|50|51|(3:53|(1:55)(1:57)|56)|58|(1:60)|61|(4:63|(2:65|(1:67))|68|(6:76|22|23|(1:25)|5|(0)(0))))|47|22|23|(0)|5|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0035  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x002c -> B:5:0x002f). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        C3271cF1 c3271cF1;
        EnumC7579tT enumC7579tT;
        InterfaceC7329sT interfaceC7329sT2;
        C2284Vy2 c2284Vy2;
        long j;
        boolean z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i = this.R;
        boolean z2 = true;
        z2 = true;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            this.S = interfaceC7329sT;
            this.R = z2 ? 1 : 0;
            if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT2) {
            }
            c3271cF1 = this.T.m;
            if (c3271cF1 == null) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
            c3271cF1 = this.T.m;
            if (c3271cF1 == null) {
                return C0589Fq2.a;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (!this.T.J && !this.T.I && !this.T.L && currentTimeMillis - this.T.t > 45000) {
                this.T.L = z2;
                File file = W5.a;
                W5.c("LIVE open-timeout ms=" + (currentTimeMillis - this.T.t) + " — cancelling, will retry");
                c3271cF1.a();
            } else if (this.T.J) {
                C6637ph0 c6637ph0 = this.T;
                if (!c6637ph0.E && !c6637ph0.D && c6637ph0.t != 0) {
                    long j2 = currentTimeMillis - c6637ph0.t;
                    if (j2 >= 480000) {
                        c6637ph0.E = z2;
                        File file2 = W5.a;
                        W5.c("LIVE rotate age=" + j2 + "ms reason=no-goaway");
                        ((C1088Kl1) c6637ph0.g.O).a.g(8000L);
                    }
                }
                this.T.getClass();
                C6637ph0.d(c3271cF1);
                long j3 = this.T.x;
                int i2 = this.T.u.get();
                boolean z3 = this.T.C;
                long j4 = this.T.A;
                long j5 = this.T.y;
                enumC7579tT = enumC7579tT2;
                interfaceC7329sT2 = interfaceC7329sT;
                long j6 = this.T.z;
                if (j3 <= 0) {
                    c2284Vy2 = null;
                } else {
                    long j7 = currentTimeMillis - j3;
                    boolean z4 = j7 >= 6000 && currentTimeMillis - j4 >= 5000;
                    long max = Math.max(j3, j5);
                    c2284Vy2 = new C2284Vy2(j7, z4, !z3 && i2 == 0 && !((j6 > max ? 1 : (j6 == max ? 0 : -1)) >= 0) && currentTimeMillis - max >= 12000);
                }
                if (c2284Vy2 == null) {
                    this.T.w = false;
                    this.T.C = false;
                } else {
                    long j8 = c2284Vy2.a;
                    try {
                    } catch (Exception unused) {
                        j = -1;
                    }
                    j = c3271cF1.g();
                    long j9 = currentTimeMillis - this.T.p;
                    if (c2284Vy2.b) {
                        this.T.A = currentTimeMillis;
                        File file3 = W5.a;
                        long j10 = this.T.q == 0 ? -1L : currentTimeMillis - this.T.q;
                        StringBuilder f = AbstractC8232w42.f(j8, "WAIT no-generation waiting_ms=", " since_frame_ms=");
                        f.append(j9);
                        YK1.f(f, " since_audio_ms=", j10, " queue=");
                        f.append(j);
                        W5.c(f.toString());
                    }
                    if (c2284Vy2.c) {
                        this.T.C = true;
                        ((C1088Kl1) this.T.g.O).a.e(j8, j);
                    }
                    C6637ph0 c6637ph02 = this.T;
                    if (!c6637ph02.w) {
                        if (c6637ph02.u.get() > 0) {
                            if (System.currentTimeMillis() - c6637ph02.v >= 90000) {
                                c6637ph02.u.set(0);
                            }
                        }
                        if (c6637ph02.x != 0 && j9 >= c6637ph02.b.Q && (j == 0 || j9 >= 45000)) {
                            z = true;
                            c6637ph02.w = true;
                            File file4 = W5.a;
                            StringBuilder f2 = AbstractC8232w42.f(j9, "LIVE stall since_frame_ms=", " queue=");
                            f2.append(j);
                            f2.append(" — resuming");
                            W5.c(f2.toString());
                            ((C1088Kl1) c6637ph02.g.O).a.d(j9);
                            z2 = z;
                            enumC7579tT2 = enumC7579tT;
                            interfaceC7329sT = interfaceC7329sT2;
                            this.S = interfaceC7329sT;
                            this.R = z2 ? 1 : 0;
                            if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            c3271cF1 = this.T.m;
                            if (c3271cF1 == null) {
                            }
                        }
                    }
                }
                z = true;
                z2 = z;
                enumC7579tT2 = enumC7579tT;
                interfaceC7329sT = interfaceC7329sT2;
                this.S = interfaceC7329sT;
                this.R = z2 ? 1 : 0;
                if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT2) {
                }
                c3271cF1 = this.T.m;
                if (c3271cF1 == null) {
                }
            }
            enumC7579tT = enumC7579tT2;
            interfaceC7329sT2 = interfaceC7329sT;
            z = z2;
            z2 = z;
            enumC7579tT2 = enumC7579tT;
            interfaceC7329sT = interfaceC7329sT2;
            this.S = interfaceC7329sT;
            this.R = z2 ? 1 : 0;
            if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT2) {
            }
            c3271cF1 = this.T.m;
            if (c3271cF1 == null) {
            }
        }
    }
}
