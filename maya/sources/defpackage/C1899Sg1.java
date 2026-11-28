package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: Sg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1899Sg1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1899Sg1(IW1 iw1, String str, Context context, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = str;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1899Sg1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1899Sg1(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        IW1 iw1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (DT2.c(UU1.a(IW1.g, iw1.a), new AW1(this.T, null), this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.c(this.U);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        this.R = 2;
        if (DT2.c(UU1.a(IW1.g, iw1.a), new MV1(false, null), this) == enumC7579tT) {
            return enumC7579tT;
        }
        C3160bo0 c3160bo02 = MayaForegroundService.p5;
        C3160bo0.c(this.U);
        return C0589Fq2.a;
    }
}
