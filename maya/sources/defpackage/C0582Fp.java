package defpackage;

import android.os.SystemClock;

/* renamed from: Fp, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0582Fp extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0894Ip T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0582Fp(C0894Ip c0894Ip, CS cs) {
        super(2, cs);
        this.T = c0894Ip;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0582Fp) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0582Fp c0582Fp = new C0582Fp(this.T, cs);
        c0582Fp.S = obj;
        return c0582Fp;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0039 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0037 -> B:5:0x003a). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC7329sT = (InterfaceC7329sT) this.S;
        LX2.c(obj);
        if (SystemClock.elapsedRealtime() - this.T.g > 60000) {
            this.T.c();
            return C0589Fq2.a;
        }
        if (AbstractC5815mP0.d(interfaceC7329sT) && !this.T.f) {
            this.S = interfaceC7329sT;
            this.R = 1;
            if (AbstractC4040fJ2.d(10000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
            if (SystemClock.elapsedRealtime() - this.T.g > 60000) {
            }
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                this.S = interfaceC7329sT;
                this.R = 1;
                if (AbstractC4040fJ2.d(10000L, this) == enumC7579tT) {
                }
                if (SystemClock.elapsedRealtime() - this.T.g > 60000) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                }
            }
        }
        return C0589Fq2.a;
    }
}
