package defpackage;

import android.content.Context;
import com.getmaya.android.social.SocialAlarmReceiver;

/* loaded from: classes.dex */
public final class F52 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ SocialAlarmReceiver S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C3737e62 U;
    public final /* synthetic */ C3487d62 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F52(SocialAlarmReceiver socialAlarmReceiver, Context context, C3737e62 c3737e62, C3487d62 c3487d62, CS cs) {
        super(2, cs);
        this.S = socialAlarmReceiver;
        this.T = context;
        this.U = c3737e62;
        this.V = c3487d62;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((F52) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new F52(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (SocialAlarmReceiver.b(this.S, this.T, this.U, this.V, this) == enumC7579tT) {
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
