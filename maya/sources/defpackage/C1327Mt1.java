package defpackage;

import java.util.concurrent.CancellationException;

/* renamed from: Mt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1327Mt1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C8583xU T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1327Mt1(C8583xU c8583xU, long j, CS cs) {
        super(2, cs);
        this.T = c8583xU;
        this.U = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1327Mt1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1327Mt1 c1327Mt1 = new C1327Mt1(this.T, this.U, cs);
        c1327Mt1.S = obj;
        return c1327Mt1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c4 A[Catch: Exception -> 0x0017, CancellationException -> 0x001a, TryCatch #3 {CancellationException -> 0x001a, Exception -> 0x0017, blocks: (B:6:0x0013, B:7:0x006f, B:9:0x007d, B:11:0x008f, B:14:0x00b0, B:16:0x00c4, B:20:0x00df, B:21:0x00e8, B:23:0x00e4, B:24:0x00f3, B:26:0x00f7, B:28:0x0102, B:31:0x0109, B:34:0x0114, B:39:0x011f, B:40:0x0124, B:41:0x009b, B:43:0x009f, B:45:0x00aa, B:46:0x00af, B:50:0x002c, B:52:0x003a, B:54:0x0042, B:56:0x0053, B:59:0x0125, B:61:0x0129, B:63:0x0134, B:64:0x0139), top: B:2:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f3 A[Catch: Exception -> 0x0017, CancellationException -> 0x001a, TryCatch #3 {CancellationException -> 0x001a, Exception -> 0x0017, blocks: (B:6:0x0013, B:7:0x006f, B:9:0x007d, B:11:0x008f, B:14:0x00b0, B:16:0x00c4, B:20:0x00df, B:21:0x00e8, B:23:0x00e4, B:24:0x00f3, B:26:0x00f7, B:28:0x0102, B:31:0x0109, B:34:0x0114, B:39:0x011f, B:40:0x0124, B:41:0x009b, B:43:0x009f, B:45:0x00aa, B:46:0x00af, B:50:0x002c, B:52:0x003a, B:54:0x0042, B:56:0x0053, B:59:0x0125, B:61:0x0129, B:63:0x0134, B:64:0x0139), top: B:2:0x000b }] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        J40 j40;
        InterfaceC2639Zj1 O;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        EnumC5169jp1 enumC5169jp1 = EnumC5169jp1.N;
        try {
            if (i == 0) {
                LX2.c(obj);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                InterfaceC3916ep1 a = C1080Kj1.a(C1080Kj1.a, this.T.a);
                if (!(a instanceof C3665dp1)) {
                    if (a instanceof C3415cp1) {
                        return C8583xU.a(this.T, ((C3415cp1) a).a);
                    }
                    throw new RuntimeException();
                }
                j40 = ((C3665dp1) a).a;
                if (j40 instanceof I40) {
                    C5496l8 c5496l8 = C5496l8.a;
                    if (C5496l8.d.a(((I40) j40).a.a) != enumC5169jp1) {
                        long f = BU2.f(this.U, 1L);
                        C1223Lt1 c1223Lt1 = new C1223Lt1(this.T, this.U, null);
                        this.S = interfaceC7329sT;
                        this.R = 1;
                        if (AbstractC6067nP2.e(f, c1223Lt1, this) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                }
                O = C0767Hj0.O(this.T.a, j40.b(), C0767Hj0.z(j40));
                if (!(O instanceof C2535Yj1)) {
                    double d = ((C2535Yj1) O).a;
                    GA1 ga1 = GA1.a;
                    Long l = new Long(GA1.k);
                    Long l2 = l.longValue() > 0 ? l : null;
                    return new C0248Cj1(j40, new Z82(d, l2 != null ? l2.longValue() : ((C2535Yj1) O).c));
                }
                if (O instanceof C2431Xj1) {
                    return new C0144Bj1(1800000L, "speed_too_slow");
                }
                if (!(O instanceof C2327Wj1) && O != null) {
                    throw new RuntimeException();
                }
                C8583xU c8583xU = this.T;
                try {
                    C5149jk1 c5149jk1 = C5149jk1.a;
                    C5149jk1.d(60000L, c8583xU.a, "standby");
                } catch (Throwable unused) {
                }
                return new C0144Bj1(300000L, "speed_not_checked");
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            InterfaceC3916ep1 a2 = C1080Kj1.a(C1080Kj1.a, this.T.a);
            if (!(a2 instanceof C3665dp1)) {
                if (a2 instanceof C3415cp1) {
                    return C8583xU.a(this.T, ((C3415cp1) a2).a);
                }
                throw new RuntimeException();
            }
            j40 = ((C3665dp1) a2).a;
            C5496l8 c5496l82 = C5496l8.a;
            EnumC5169jp1 a3 = C5496l8.d.a(j40.b());
            if (a3 != enumC5169jp1) {
                return C8583xU.a(this.T, new C6896qj1(a3));
            }
            O = C0767Hj0.O(this.T.a, j40.b(), C0767Hj0.z(j40));
            if (!(O instanceof C2535Yj1)) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new C0144Bj1(60000L, "gate threw ".concat(e2.getClass().getSimpleName()));
        }
    }
}
