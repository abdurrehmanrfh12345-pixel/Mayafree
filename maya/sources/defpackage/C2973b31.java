package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: b31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2973b31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2973b31(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2973b31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2973b31 c2973b31 = new C2973b31(this.T, cs);
        c2973b31.S = obj;
        return c2973b31;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                MayaForegroundService mayaForegroundService = this.T;
                this.R = 1;
                if (MayaForegroundService.j1(mayaForegroundService, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
