package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: Qg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1691Qg1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691Qg1(CS cs, IW1 iw1, Context context) {
        super(2, cs);
        this.S = iw1;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1691Qg1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1691Qg1(cs, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        IW1 iw1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (DT2.c(UU1.a(IW1.g, iw1.a), new AW1("", null), this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.c(this.T);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        this.R = 2;
        if (DT2.c(UU1.a(IW1.g, iw1.a), new MV1(true, null), this) == enumC7579tT) {
            return enumC7579tT;
        }
        C3160bo0 c3160bo02 = MayaForegroundService.p5;
        C3160bo0.c(this.T);
        return C0589Fq2.a;
    }
}
