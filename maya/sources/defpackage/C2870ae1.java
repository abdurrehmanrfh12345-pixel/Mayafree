package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: ae1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2870ae1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public Object S;
    public C3622de1 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ int W;
    public final /* synthetic */ C3622de1 X;
    public final /* synthetic */ InterfaceC0543Ff0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2870ae1(int i, C3622de1 c3622de1, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.W = i;
        this.X = c3622de1;
        this.Y = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2870ae1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2870ae1 c2870ae1 = new C2870ae1(this.W, this.X, this.Y, cs);
        c2870ae1.V = obj;
        return c2870ae1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0074, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [ee1] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C3622de1 c3622de1;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        C2615Zd1 c2615Zd1;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        C2615Zd1 c2615Zd12;
        C3622de1 c3622de12;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        ?? r1 = this.U;
        try {
            try {
                if (r1 == 0) {
                    LX2.c(obj);
                    C2615Zd1 c2615Zd13 = new C2615Zd1(this.W, (InterfaceC1974Sz0) ((InterfaceC7329sT) this.V).i().P(C1779Rc1.S));
                    while (true) {
                        c3622de1 = this.X;
                        AtomicReference atomicReference3 = c3622de1.a;
                        C2615Zd1 c2615Zd14 = (C2615Zd1) atomicReference3.get();
                        if (c2615Zd14 != null) {
                            int i = c2615Zd13.a;
                            int i2 = c2615Zd14.a;
                            if (i == 0 || i2 == 0) {
                                break;
                            }
                            if (i - i2 < 0) {
                                throw new CancellationException("Current mutation had a higher priority");
                            }
                        }
                        while (!atomicReference3.compareAndSet(c2615Zd14, c2615Zd13)) {
                            if (atomicReference3.get() != c2615Zd14) {
                                break;
                            }
                        }
                        if (c2615Zd14 != null) {
                            c2615Zd14.b.g(new C5283kH0("Mutation interrupted", 3));
                        }
                        this.V = c2615Zd13;
                        C4625he1 c4625he12 = c3622de1.b;
                        this.R = c4625he12;
                        InterfaceC0543Ff0 interfaceC0543Ff02 = this.Y;
                        this.S = interfaceC0543Ff02;
                        this.T = c3622de1;
                        this.U = 1;
                        if (c4625he12.d(this, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        c2615Zd1 = c2615Zd13;
                        c4625he1 = c4625he12;
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3622de12 = (C3622de1) this.S;
                        interfaceC3872ee1 = this.R;
                        c2615Zd12 = (C2615Zd1) this.V;
                        try {
                            LX2.c(obj);
                            atomicReference2 = c3622de12.a;
                            while (!atomicReference2.compareAndSet(c2615Zd12, null) && atomicReference2.get() == c2615Zd12) {
                            }
                            ((C4625he1) interfaceC3872ee1).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c3622de12.a;
                            while (!atomicReference.compareAndSet(c2615Zd12, null)) {
                            }
                            throw th;
                        }
                    }
                    C3622de1 c3622de13 = this.T;
                    interfaceC0543Ff0 = (InterfaceC0543Ff0) this.S;
                    ?? r5 = this.R;
                    c2615Zd1 = (C2615Zd1) this.V;
                    LX2.c(obj);
                    c3622de1 = c3622de13;
                    c4625he1 = r5;
                }
                this.V = c2615Zd1;
                this.R = interfaceC3872ee1;
                this.S = c3622de1;
                this.T = null;
                this.U = 2;
                Object l = interfaceC0543Ff0.l(this);
                if (l == enumC7579tT) {
                    return enumC7579tT;
                }
                c3622de12 = c3622de1;
                obj = l;
                c2615Zd12 = c2615Zd1;
                atomicReference2 = c3622de12.a;
                while (!atomicReference2.compareAndSet(c2615Zd12, null)) {
                }
                ((C4625he1) interfaceC3872ee1).f(null);
                return obj;
            } catch (Throwable th3) {
                c2615Zd12 = c2615Zd1;
                c3622de12 = c3622de1;
                th = th3;
                atomicReference = c3622de12.a;
                while (!atomicReference.compareAndSet(c2615Zd12, null) && atomicReference.get() == c2615Zd12) {
                }
                throw th;
            }
            interfaceC3872ee1 = c4625he1;
        } catch (Throwable th4) {
            ((C4625he1) r1).f(null);
            throw th4;
        }
    }
}
