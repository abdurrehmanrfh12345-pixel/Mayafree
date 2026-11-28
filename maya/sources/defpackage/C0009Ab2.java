package defpackage;

import com.getmaya.android.R;
import java.util.Collections;

/* renamed from: Ab2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0009Ab2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ C6675pq2 T;
    public final /* synthetic */ C4363gb2 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0009Ab2(IW1 iw1, C6675pq2 c6675pq2, C4363gb2 c4363gb2, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = c6675pq2;
        this.U = c4363gb2;
        this.V = str;
        this.W = interfaceC1367Nd1;
        this.X = interfaceC1367Nd12;
        this.Y = interfaceC1367Nd13;
        this.Z = interfaceC1367Nd14;
        this.a0 = interfaceC1367Nd15;
        this.b0 = interfaceC1367Nd16;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0009Ab2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0009Ab2(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C4363gb2 d = AbstractC4508hB0.d(this.U, this.V, this.W, this.X, this.Y, this.Z);
            C9114zb2 c9114zb2 = new C9114zb2(this.S.g(), Collections.singletonList(d));
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C7864ub2(d, c9114zb2, null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C6115nb2 c6115nb2 = (C6115nb2) obj;
        Boolean valueOf = Boolean.valueOf(c6115nb2.a);
        boolean z = c6115nb2.a;
        C6675pq2 c6675pq2 = this.T;
        String str = c6115nb2.c;
        this.a0.setValue(new C1727Qp1(valueOf, z ? c6675pq2.a(new Object[]{c6115nb2.b, str}, R.string.settings_voice_subagents_works) : c6675pq2.a(new Object[]{str}, R.string.settings_voice_subagents_failed)));
        this.b0.setValue(Boolean.FALSE);
        return C0589Fq2.a;
    }
}
