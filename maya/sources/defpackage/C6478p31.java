package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: p31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6478p31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6478p31(long j, CS cs, MayaForegroundService mayaForegroundService) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6478p31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6478p31(this.T, cs, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(8000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        this.S.v3(this.T);
        return C0589Fq2.a;
    }
}
