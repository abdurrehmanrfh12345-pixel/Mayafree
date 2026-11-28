package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: fe1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C4123fe1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4625he1 P;
    public final /* synthetic */ C4374ge1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4123fe1(C4625he1 c4625he1, C4374ge1 c4374ge1, int i) {
        super(1);
        this.O = i;
        this.P = c4625he1;
        this.Q = c4374ge1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.f(this.Q.O);
                return C0589Fq2.a;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C4625he1.h;
                C4374ge1 c4374ge1 = this.Q;
                Object obj2 = c4374ge1.O;
                C4625he1 c4625he1 = this.P;
                atomicReferenceFieldUpdater.set(c4625he1, obj2);
                c4625he1.f(c4374ge1.O);
                return C0589Fq2.a;
        }
    }
}
