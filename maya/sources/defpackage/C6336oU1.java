package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: oU1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6336oU1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0543Ff0 T;
    public final /* synthetic */ AtomicReference U;
    public final /* synthetic */ InterfaceC0959Jf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6336oU1(InterfaceC0543Ff0 interfaceC0543Ff0, AtomicReference atomicReference, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.T = interfaceC0543Ff0;
        this.U = atomicReference;
        this.V = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6336oU1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6336oU1 c6336oU1 = new C6336oU1(this.T, this.U, this.V, cs);
        c6336oU1.S = obj;
        return c6336oU1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C6086nU1 c6086nU1;
        InterfaceC1974Sz0 interfaceC1974Sz0;
        C6086nU1 c6086nU12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        AtomicReference atomicReference = this.U;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                c6086nU1 = new C6086nU1(AbstractC3599dY2.e(interfaceC7329sT.i()), this.T.l(interfaceC7329sT));
                C6086nU1 c6086nU13 = (C6086nU1) atomicReference.getAndSet(c6086nU1);
                if (c6086nU13 != null && (interfaceC1974Sz0 = c6086nU13.a) != null) {
                    this.S = c6086nU1;
                    this.R = 1;
                    if (AbstractC3599dY2.c(interfaceC1974Sz0, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c6086nU12 = (C6086nU1) this.S;
                    try {
                        LX2.c(obj);
                        while (!atomicReference.compareAndSet(c6086nU12, null) && atomicReference.get() == c6086nU12) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(c6086nU12, null) && atomicReference.get() == c6086nU12) {
                        }
                        throw th;
                    }
                }
                c6086nU1 = (C6086nU1) this.S;
                LX2.c(obj);
            }
            InterfaceC0959Jf0 interfaceC0959Jf0 = this.V;
            Object obj2 = c6086nU1.b;
            this.S = c6086nU1;
            this.R = 2;
            obj = interfaceC0959Jf0.j(obj2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            c6086nU12 = c6086nU1;
            while (!atomicReference.compareAndSet(c6086nU12, null)) {
            }
            return obj;
        } catch (Throwable th2) {
            th = th2;
            c6086nU12 = c6086nU1;
            while (!atomicReference.compareAndSet(c6086nU12, null)) {
            }
            throw th;
        }
    }
}
