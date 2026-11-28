package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: v11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7969v11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7969v11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7969v11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7969v11(this.S, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if ((java.lang.System.currentTimeMillis() - com.getmaya.android.core.MayaForegroundService.f7) < 15000) goto L16;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(1200L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        byte[] bArr = MayaForegroundService.e7;
        if (bArr != null) {
            MayaForegroundService.e7 = null;
        }
        bArr = null;
        if (bArr != null && (u41 = this.S.O) != null) {
            InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
            (interfaceC3945ew2 != null ? interfaceC3945ew2 : null).k("[Assist screenshot: Boss ki abhi ki screen — context ke liye]", bArr);
        }
        return C0589Fq2.a;
    }
}
