package defpackage;

/* renamed from: sA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7255sA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC3872ee1 R;
    public int S;

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7255sA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0066, code lost:
    
        if (java.lang.System.currentTimeMillis() >= defpackage.GA1.j) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [ee1] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [ee1] */
    /* JADX WARN: Type inference failed for: r4v4, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long j;
        long currentTimeMillis;
        C4625he1 c4625he1;
        ?? r0;
        Throwable th;
        C4625he1 c4625he12;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        boolean z = true;
        try {
            if (i == 0 || i == 1) {
                LX2.c(obj);
                do {
                    synchronized (GA1.e) {
                        j = GA1.j;
                    }
                    currentTimeMillis = j - System.currentTimeMillis();
                    if (currentTimeMillis > 0) {
                        this.S = 1;
                    } else {
                        c4625he1 = GA1.d;
                        this.R = c4625he1;
                        this.S = 2;
                        if (c4625he1.d(this, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } while (AbstractC4040fJ2.d(currentTimeMillis, this) != enumC7579tT);
                return enumC7579tT;
            }
            if (i != 2) {
                if (i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r0 = this.R;
                try {
                    LX2.c(obj);
                    c4625he12 = r0;
                    c4625he1 = c4625he12;
                    c4625he1.f(null);
                    return C0589Fq2.a;
                } catch (Throwable th2) {
                    th = th2;
                    ((C4625he1) r0).f(null);
                    throw th;
                }
            }
            ?? r1 = this.R;
            LX2.c(obj);
            c4625he1 = r1;
            synchronized (GA1.e) {
                if (GA1.f != null && GA1.h == null) {
                }
                z = false;
            }
            if (z) {
                GA1 ga1 = GA1.a;
                V50 b = GA1.b();
                C0652Gg1 c0652Gg1 = C0652Gg1.O;
                b.getClass();
                InterfaceC5580lT c = AbstractC6588pV.c(b, c0652Gg1);
                ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                this.R = c4625he1;
                this.S = 3;
                if (KX2.h(c, abstractC8122vd2, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                c4625he12 = c4625he1;
                c4625he1 = c4625he12;
            }
            c4625he1.f(null);
            return C0589Fq2.a;
        } catch (Throwable th3) {
            r0 = c4625he1;
            th = th3;
            ((C4625he1) r0).f(null);
            throw th;
        }
    }
}
