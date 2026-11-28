package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: Vy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2282Vy0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public Object S;
    public C2386Wy0 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ EnumC2407Xd1 W;
    public final /* synthetic */ C2386Wy0 X;
    public final /* synthetic */ InterfaceC0543Ff0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2282Vy0(EnumC2407Xd1 enumC2407Xd1, C2386Wy0 c2386Wy0, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(2, cs);
        this.W = enumC2407Xd1;
        this.X = c2386Wy0;
        this.Y = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2282Vy0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2282Vy0 c2282Vy0 = new C2282Vy0(this.W, this.X, this.Y, cs);
        c2282Vy0.V = obj;
        return c2282Vy0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v6, types: [ee1] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C2386Wy0 c2386Wy0;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        C2178Uy0 c2178Uy0;
        C4625he1 c4625he1;
        InterfaceC3872ee1 interfaceC3872ee1;
        C2178Uy0 c2178Uy02;
        C2386Wy0 c2386Wy02;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        ?? r1 = this.U;
        try {
            try {
                if (r1 == 0) {
                    LX2.c(obj);
                    C2178Uy0 c2178Uy03 = new C2178Uy0(this.W, (InterfaceC1974Sz0) ((InterfaceC7329sT) this.V).i().P(C1779Rc1.S));
                    while (true) {
                        c2386Wy0 = this.X;
                        AtomicReference atomicReference3 = c2386Wy0.a;
                        C2178Uy0 c2178Uy04 = (C2178Uy0) atomicReference3.get();
                        if (c2178Uy04 != null && c2178Uy03.a.compareTo(c2178Uy04.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        while (!atomicReference3.compareAndSet(c2178Uy04, c2178Uy03)) {
                            if (atomicReference3.get() != c2178Uy04) {
                                break;
                            }
                        }
                        if (c2178Uy04 != null) {
                            c2178Uy04.b.g(null);
                        }
                        this.V = c2178Uy03;
                        C4625he1 c4625he12 = c2386Wy0.b;
                        this.R = c4625he12;
                        InterfaceC0543Ff0 interfaceC0543Ff02 = this.Y;
                        this.S = interfaceC0543Ff02;
                        this.T = c2386Wy0;
                        this.U = 1;
                        if (c4625he12.d(this, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        c2178Uy0 = c2178Uy03;
                        c4625he1 = c4625he12;
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2386Wy02 = (C2386Wy0) this.S;
                        interfaceC3872ee1 = this.R;
                        c2178Uy02 = (C2178Uy0) this.V;
                        try {
                            LX2.c(obj);
                            atomicReference2 = c2386Wy02.a;
                            while (!atomicReference2.compareAndSet(c2178Uy02, null) && atomicReference2.get() == c2178Uy02) {
                            }
                            ((C4625he1) interfaceC3872ee1).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c2386Wy02.a;
                            while (!atomicReference.compareAndSet(c2178Uy02, null)) {
                            }
                            throw th;
                        }
                    }
                    C2386Wy0 c2386Wy03 = this.T;
                    interfaceC0543Ff0 = (InterfaceC0543Ff0) this.S;
                    ?? r5 = this.R;
                    c2178Uy0 = (C2178Uy0) this.V;
                    LX2.c(obj);
                    c2386Wy0 = c2386Wy03;
                    c4625he1 = r5;
                }
                this.V = c2178Uy0;
                this.R = interfaceC3872ee1;
                this.S = c2386Wy0;
                this.T = null;
                this.U = 2;
                Object l = interfaceC0543Ff0.l(this);
                if (l == enumC7579tT) {
                    return enumC7579tT;
                }
                c2386Wy02 = c2386Wy0;
                obj = l;
                c2178Uy02 = c2178Uy0;
                atomicReference2 = c2386Wy02.a;
                while (!atomicReference2.compareAndSet(c2178Uy02, null)) {
                }
                ((C4625he1) interfaceC3872ee1).f(null);
                return obj;
            } catch (Throwable th3) {
                c2178Uy02 = c2178Uy0;
                c2386Wy02 = c2386Wy0;
                th = th3;
                atomicReference = c2386Wy02.a;
                while (!atomicReference.compareAndSet(c2178Uy02, null) && atomicReference.get() == c2178Uy02) {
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
