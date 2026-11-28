package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* renamed from: qw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6949qw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6949qw2(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, Context context) {
        super(2, cs);
        this.S = interfaceC1367Nd1;
        this.T = context;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
        this.X = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6949qw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.X;
        return new C6949qw2(cs, this.S, this.U, this.V, interfaceC1367Nd1, interfaceC1367Nd12, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = AbstractC1444Nw2.j(this, this.S, this.T);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                ArrayList arrayList = AbstractC1444Nw2.a;
                this.W.setValue(Boolean.FALSE);
                this.X.setValue((List) obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        LV lv = AbstractC7349sY.b;
        C6699pw2 c6699pw2 = new C6699pw2((String) obj, this.U, this.V, null);
        this.R = 2;
        obj = KX2.h(lv, c6699pw2, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        ArrayList arrayList2 = AbstractC1444Nw2.a;
        this.W.setValue(Boolean.FALSE);
        this.X.setValue((List) obj);
        return C0589Fq2.a;
    }
}
