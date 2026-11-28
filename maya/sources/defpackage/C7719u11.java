package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: u11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7719u11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ long T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7719u11(MayaForegroundService mayaForegroundService, long j, String str, String str2, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = j;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7719u11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7719u11(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String obj2 = AbstractC1564Pa2.s0(this.U).toString();
            String obj3 = AbstractC1564Pa2.s0(this.V).toString();
            this.R = 1;
            if (MayaForegroundService.m1(this.S, this.T, obj2, obj3, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
