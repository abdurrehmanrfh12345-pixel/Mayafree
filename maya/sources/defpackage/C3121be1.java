package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: be1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3121be1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public Object S;
    public Object T;
    public C3371ce1 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ EnumC2407Xd1 X;
    public final /* synthetic */ C3371ce1 Y;
    public final /* synthetic */ InterfaceC0959Jf0 Z;
    public final /* synthetic */ Object a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3121be1(EnumC2407Xd1 enumC2407Xd1, C3371ce1 c3371ce1, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj, CS cs) {
        super(2, cs);
        this.X = enumC2407Xd1;
        this.Y = c3371ce1;
        this.Z = interfaceC0959Jf0;
        this.a0 = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3121be1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3121be1 c3121be1 = new C3121be1(this.X, this.Y, this.Z, this.a0, cs);
        c3121be1.W = obj;
        return c3121be1;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C3371ce1 c3371ce1;
        Object obj2;
        C2511Yd1 c2511Yd1;
        InterfaceC3872ee1 interfaceC3872ee1;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        C2511Yd1 c2511Yd12;
        C3371ce1 c3371ce12;
        Throwable th;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        ?? r1 = this.V;
        try {
            try {
                if (r1 == 0) {
                    LX2.c(obj);
                    C2511Yd1 c2511Yd13 = new C2511Yd1(this.X, (InterfaceC1974Sz0) ((InterfaceC7329sT) this.W).i().P(C1779Rc1.S));
                    while (true) {
                        c3371ce1 = this.Y;
                        AtomicReference atomicReference3 = c3371ce1.a;
                        C2511Yd1 c2511Yd14 = (C2511Yd1) atomicReference3.get();
                        if (c2511Yd14 != null && c2511Yd13.a.compareTo(c2511Yd14.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        while (!atomicReference3.compareAndSet(c2511Yd14, c2511Yd13)) {
                            if (atomicReference3.get() != c2511Yd14) {
                                break;
                            }
                        }
                        if (c2511Yd14 != null) {
                            c2511Yd14.b.g(new C5283kH0("Mutation interrupted", 2));
                        }
                        this.W = c2511Yd13;
                        C4625he1 c4625he1 = c3371ce1.b;
                        this.R = c4625he1;
                        InterfaceC0959Jf0 interfaceC0959Jf02 = this.Z;
                        this.S = interfaceC0959Jf02;
                        Object obj3 = this.a0;
                        this.T = obj3;
                        this.U = c3371ce1;
                        this.V = 1;
                        if (c4625he1.d(this, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        obj2 = obj3;
                        c2511Yd1 = c2511Yd13;
                        interfaceC3872ee1 = c4625he1;
                        interfaceC0959Jf0 = interfaceC0959Jf02;
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c3371ce12 = (C3371ce1) this.S;
                        interfaceC3872ee1 = this.R;
                        c2511Yd12 = (C2511Yd1) this.W;
                        try {
                            LX2.c(obj);
                            atomicReference2 = c3371ce12.a;
                            while (!atomicReference2.compareAndSet(c2511Yd12, null) && atomicReference2.get() == c2511Yd12) {
                            }
                            ((C4625he1) interfaceC3872ee1).f(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = c3371ce12.a;
                            while (!atomicReference.compareAndSet(c2511Yd12, null)) {
                            }
                            throw th;
                        }
                    }
                    C3371ce1 c3371ce13 = this.U;
                    obj2 = this.T;
                    interfaceC0959Jf0 = (InterfaceC0959Jf0) this.S;
                    InterfaceC3872ee1 interfaceC3872ee12 = this.R;
                    c2511Yd1 = (C2511Yd1) this.W;
                    LX2.c(obj);
                    c3371ce1 = c3371ce13;
                    interfaceC3872ee1 = interfaceC3872ee12;
                }
                this.W = c2511Yd1;
                this.R = interfaceC3872ee1;
                this.S = c3371ce1;
                this.T = null;
                this.U = null;
                this.V = 2;
                Object j = interfaceC0959Jf0.j(obj2, this);
                if (j == enumC7579tT) {
                    return enumC7579tT;
                }
                c3371ce12 = c3371ce1;
                obj = j;
                c2511Yd12 = c2511Yd1;
                atomicReference2 = c3371ce12.a;
                while (!atomicReference2.compareAndSet(c2511Yd12, null)) {
                }
                ((C4625he1) interfaceC3872ee1).f(null);
                return obj;
            } catch (Throwable th3) {
                c2511Yd12 = c2511Yd1;
                c3371ce12 = c3371ce1;
                th = th3;
                atomicReference = c3371ce12.a;
                while (!atomicReference.compareAndSet(c2511Yd12, null) && atomicReference.get() == c2511Yd12) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((C4625he1) r1).f(null);
            throw th4;
        }
    }
}
