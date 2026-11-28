package defpackage;

import android.content.Context;
import java.util.ArrayList;

/* renamed from: gw2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4447gw2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ IW1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4447gw2(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1, Context context) {
        super(2, cs);
        this.T = iw1;
        this.U = interfaceC1367Nd1;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4447gw2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4447gw2 c4447gw2 = new C4447gw2(cs, this.U, this.T, this.V);
        c4447gw2.S = obj;
        return c4447gw2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            IW1 iw1 = this.T;
            String E = iw1.E("agentic_llm_key_hint");
            if (E == null) {
                E = "";
            }
            if (E.length() == 0) {
                String E2 = iw1.E("agentic_llm_api_key");
                E = AbstractC1564Pa2.q0(4, E2 != null ? E2 : "");
            }
            ArrayList arrayList = AbstractC1444Nw2.a;
            this.U.setValue(E);
            LV lv = AbstractC7349sY.b;
            C4196fw2 c4196fw2 = new C4196fw2(this.V, null);
            this.S = interfaceC7329sT;
            this.R = 1;
            obj = KX2.h(lv, c4196fw2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            Context context = this.V;
            C5496l8 c5496l8 = C5496l8.a;
            this.S = null;
            this.R = 2;
            obj = C5496l8.g(3, 12, 0L, this, context, false);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
