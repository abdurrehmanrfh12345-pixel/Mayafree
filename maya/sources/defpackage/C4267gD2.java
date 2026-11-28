package defpackage;

import java.io.File;
import java.util.concurrent.CancellationException;

/* renamed from: gD2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4267gD2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public UZ R;
    public long S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C5269kD2 V;
    public final /* synthetic */ UZ W;
    public final /* synthetic */ ZZ X;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4267gD2(C5269kD2 c5269kD2, UZ uz, ZZ zz, boolean z, CS cs) {
        super(2, cs);
        this.V = c5269kD2;
        this.W = uz;
        this.X = zz;
        this.Y = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4267gD2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4267gD2 c4267gD2 = new C4267gD2(this.V, this.W, this.X, this.Y, cs);
        c4267gD2.U = obj;
        return c4267gD2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00d2 A[Catch: all -> 0x00de, TRY_LEAVE, TryCatch #5 {all -> 0x00de, blocks: (B:7:0x0013, B:8:0x00ca, B:10:0x00d2, B:44:0x00b8), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    /* JADX WARN: Type inference failed for: r15v6, types: [jA0, NL] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C3208c00 c3208c00;
        long j;
        long currentTimeMillis;
        UZ uz;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        TZ tz = this.T;
        try {
            try {
            } catch (CancellationException e) {
                C5269kD2 c5269kD2 = this.V;
                C3208c00 c3208c002 = C5269kD2.n;
                c5269kD2.getClass();
                C3208c00 c3208c003 = C5269kD2.n;
                ZZ zz = this.X;
                synchronized (c3208c003) {
                    VZ vz = (VZ) c3208c003.d.get(zz.a);
                    if ((vz != null ? vz.b : null) == zz.c) {
                        c3208c003.d.remove(zz.a);
                    }
                    ((NL) zz.c).t0(new RuntimeException());
                    throw e;
                }
            }
        } catch (Throwable unused) {
        }
        if (tz == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.U;
            long currentTimeMillis2 = System.currentTimeMillis();
            try {
                CP cp = this.V.g;
                UZ uz2 = this.W;
                String str = uz2.a;
                String str2 = uz2.b;
                String str3 = uz2.c;
                String str4 = uz2.d;
                String str5 = uz2.e;
                this.U = interfaceC7329sT;
                this.S = currentTimeMillis2;
                this.T = 1;
                obj = cp.z(str, str2, str3, str4, str5, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                j = currentTimeMillis2;
            } catch (Exception e2) {
                e = e2;
                j = currentTimeMillis2;
                File file = W5.a;
                W5.c("WHATSAPP draft threw ".concat(e.getClass().getSimpleName()));
                tz = new Object();
                currentTimeMillis = System.currentTimeMillis() - j;
                if (currentTimeMillis > 30000) {
                }
                if (tz instanceof SZ) {
                }
                C5269kD2 c5269kD22 = this.V;
                C3208c00 c3208c004 = C5269kD2.n;
                c5269kD22.getClass();
                c3208c00 = C5269kD2.n;
                ZZ zz2 = this.X;
                long j2 = AbstractC0389Ds2.a.get();
                synchronized (c3208c00) {
                }
            }
        } else {
            if (tz != 1) {
                if (tz != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                uz = this.R;
                TZ tz2 = (TZ) this.U;
                LX2.c(obj);
                tz = tz2;
                if (((Boolean) obj).booleanValue()) {
                    JT1.e(JT1.a, uz.a, tz.a);
                }
                C5269kD2 c5269kD222 = this.V;
                C3208c00 c3208c0042 = C5269kD2.n;
                c5269kD222.getClass();
                c3208c00 = C5269kD2.n;
                ZZ zz22 = this.X;
                long j22 = AbstractC0389Ds2.a.get();
                synchronized (c3208c00) {
                    try {
                        VZ vz2 = (VZ) c3208c00.d.get(zz22.a);
                        if ((vz2 != null ? vz2.b : null) == zz22.c) {
                            c3208c00.d.remove(zz22.a);
                        }
                        c3208c00.e.put(zz22.a, new QZ(zz22.b, tz, ((Number) c3208c00.a.a()).longValue(), j22));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                ((NL) zz22.c).h0(tz);
                return C0589Fq2.a;
            }
            j = this.S;
            try {
                LX2.c(obj);
            } catch (Exception e3) {
                e = e3;
                File file2 = W5.a;
                W5.c("WHATSAPP draft threw ".concat(e.getClass().getSimpleName()));
                tz = new Object();
                currentTimeMillis = System.currentTimeMillis() - j;
                if (currentTimeMillis > 30000) {
                }
                if (tz instanceof SZ) {
                }
                C5269kD2 c5269kD2222 = this.V;
                C3208c00 c3208c00422 = C5269kD2.n;
                c5269kD2222.getClass();
                c3208c00 = C5269kD2.n;
                ZZ zz222 = this.X;
                long j222 = AbstractC0389Ds2.a.get();
                synchronized (c3208c00) {
                }
            }
        }
        MO mo = (MO) obj;
        tz = mo != null ? new SZ(mo.b) : new Object();
        currentTimeMillis = System.currentTimeMillis() - j;
        if (currentTimeMillis > 30000) {
            File file3 = W5.a;
            W5.c("WHATSAPP draft late ms=" + currentTimeMillis + " written=" + (tz instanceof SZ));
        }
        if (tz instanceof SZ) {
            C5269kD2 c5269kD23 = this.V;
            UZ uz3 = this.W;
            boolean z = this.Y;
            String str6 = uz3.a;
            this.U = tz;
            this.R = uz3;
            this.T = 2;
            C3208c00 c3208c005 = C5269kD2.n;
            obj = c5269kD23.o(this, str6, z);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            uz = uz3;
            tz = tz;
            if (((Boolean) obj).booleanValue()) {
            }
        }
        C5269kD2 c5269kD22222 = this.V;
        C3208c00 c3208c004222 = C5269kD2.n;
        c5269kD22222.getClass();
        c3208c00 = C5269kD2.n;
        ZZ zz2222 = this.X;
        long j2222 = AbstractC0389Ds2.a.get();
        synchronized (c3208c00) {
        }
    }
}
