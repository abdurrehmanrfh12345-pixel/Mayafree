package defpackage;

import android.content.Context;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

/* renamed from: oi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6391oi0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public InterfaceC1367Nd1 R;
    public int S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ C4195fw1 U;
    public final /* synthetic */ ZoneId V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6391oi0(Context context, C4195fw1 c4195fw1, ZoneId zoneId, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = context;
        this.U = c4195fw1;
        this.V = zoneId;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6391oi0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6391oi0(this.T, this.U, this.V, this.W, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C6141ni0 c6141ni0 = new C6141ni0(this.T, this.U, this.V, null);
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.W;
            this.R = interfaceC1367Nd12;
            this.S = 1;
            obj = KX2.h(lv, c6141ni0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
            interfaceC1367Nd1 = interfaceC1367Nd12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC1367Nd1 = this.R;
            LX2.c(obj);
        }
        DateTimeFormatter dateTimeFormatter = AbstractC6891qi0.a;
        interfaceC1367Nd1.setValue((C7390si0) obj);
        return C0589Fq2.a;
    }
}
