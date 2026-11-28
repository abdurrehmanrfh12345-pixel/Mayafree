package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: qk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6900qk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0460Ek1 S;
    public final /* synthetic */ C2998b92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6900qk1(C0460Ek1 c0460Ek1, C2998b92 c2998b92, CS cs) {
        super(2, cs);
        this.S = c0460Ek1;
        this.T = c2998b92;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6900qk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6900qk1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            try {
                if (i == 0) {
                    LX2.c(obj);
                    HK1 hk1 = this.S.d;
                    C2998b92 c2998b92 = this.T;
                    String str2 = c2998b92.a;
                    boolean z = c2998b92.b;
                    this.R = 1;
                    obj = ((C7636th0) hk1).b(this, str2, z);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                str = (String) obj;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
                str = null;
            }
            if (str != null) {
                this.S.c.d(this.T.a, str);
            } else {
                C0460Ek1 c0460Ek1 = this.S;
                Object obj2 = c0460Ek1.l;
                C2998b92 c2998b922 = this.T;
                synchronized (obj2) {
                    c0460Ek1.n.put(c2998b922.a, new Long(((Number) c0460Ek1.i.a()).longValue() + 120000));
                }
            }
            C0460Ek1 c0460Ek12 = this.S;
            Object obj3 = c0460Ek12.l;
            C2998b92 c2998b923 = this.T;
            synchronized (obj3) {
            }
            return C0589Fq2.a;
        } catch (Throwable th) {
            C0460Ek1 c0460Ek13 = this.S;
            Object obj4 = c0460Ek13.l;
            C2998b92 c2998b924 = this.T;
            synchronized (obj4) {
                throw th;
            }
        }
    }
}
