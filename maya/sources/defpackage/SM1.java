package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes2.dex */
public final class SM1 implements CS, InterfaceC7829uT {
    public static final AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(SM1.class, Object.class, "result");
    public final CS N;
    private volatile Object result;

    public SM1(CS cs, Object obj) {
        this.N = cs;
        this.result = obj;
    }

    public final Object a() {
        Object obj = this.result;
        EnumC7579tT enumC7579tT = EnumC7579tT.O;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        if (obj == enumC7579tT) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC7579tT, enumC7579tT2)) {
                if (atomicReferenceFieldUpdater.get(this) != enumC7579tT) {
                    obj = this.result;
                }
            }
            return enumC7579tT2;
        }
        if (obj == EnumC7579tT.P) {
            return enumC7579tT2;
        }
        if (obj instanceof RK1) {
            throw ((RK1) obj).N;
        }
        return obj;
    }

    @Override // defpackage.InterfaceC7829uT
    public final InterfaceC7829uT e() {
        CS cs = this.N;
        if (cs instanceof InterfaceC7829uT) {
            return (InterfaceC7829uT) cs;
        }
        return null;
    }

    @Override // defpackage.CS
    public final InterfaceC5580lT h() {
        return this.N.h();
    }

    @Override // defpackage.CS
    public final void k(Object obj) {
        while (true) {
            Object obj2 = this.result;
            EnumC7579tT enumC7579tT = EnumC7579tT.O;
            if (obj2 == enumC7579tT) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = O;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, enumC7579tT, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != enumC7579tT) {
                        break;
                    }
                }
                return;
            }
            EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
            if (obj2 != enumC7579tT2) {
                throw new IllegalStateException("Already resumed");
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = O;
            EnumC7579tT enumC7579tT3 = EnumC7579tT.P;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, enumC7579tT2, enumC7579tT3)) {
                if (atomicReferenceFieldUpdater2.get(this) != enumC7579tT2) {
                    break;
                }
            }
            this.N.k(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.N;
    }

    public SM1(CS cs) {
        this(cs, EnumC7579tT.O);
    }
}
