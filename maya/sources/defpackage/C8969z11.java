package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: z11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8969z11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ byte[] T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8969z11(MayaForegroundService mayaForegroundService, byte[] bArr, String str, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = bArr;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8969z11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8969z11(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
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
        U41 u41 = this.S.O;
        if (u41 != null) {
            InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
            if (interfaceC3945ew2 == null) {
                interfaceC3945ew2 = null;
            }
            interfaceC3945ew2.k(this.U, this.T);
        }
        return C0589Fq2.a;
    }
}
