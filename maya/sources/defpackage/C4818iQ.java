package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: iQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4818iQ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ WP S;
    public final /* synthetic */ YP T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ Context X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4818iQ(WP wp, YP yp, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context, CS cs) {
        super(2, cs);
        this.S = wp;
        this.T = yp;
        this.U = interfaceC1367Nd1;
        this.V = interfaceC1367Nd12;
        this.W = interfaceC1367Nd13;
        this.X = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4818iQ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4818iQ(this.S, this.T, this.U, this.V, this.W, this.X, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0058  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object a;
        Throwable a2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        YP yp = this.T;
        WP wp = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.W;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.V;
        InterfaceC1367Nd1 interfaceC1367Nd13 = this.U;
        SK1 sk1 = null;
        if (i == 0) {
            LX2.c(obj);
            G03.f(interfaceC1367Nd13, true);
            interfaceC1367Nd12.setValue(null);
            interfaceC1367Nd1.setValue(null);
            String str = yp.a;
            this.R = 1;
            obj = wp.a(str, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                a = ((SK1) obj).N;
                sk1 = new SK1(a);
                if (sk1 != null) {
                    Object obj2 = sk1.N;
                    if (!(obj2 instanceof RK1)) {
                        C7884ug2 c7884ug2 = (C7884ug2) obj2;
                        wp.k(yp.a, "chat_id", c7884ug2.a);
                        String str2 = yp.a;
                        String str3 = c7884ug2.b;
                        wp.k(str2, "chat_name", str3);
                        interfaceC1367Nd1.setValue(AbstractC8320wQ2.h(this.X, R.string.shell_conn_messages_will_go, str3));
                    }
                }
                if (sk1 != null && (a2 = SK1.a(sk1.N)) != null) {
                    interfaceC1367Nd12.setValue(a2.getMessage());
                }
                G03.f(interfaceC1367Nd13, false);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        String str4 = (String) obj;
        if (str4 != null) {
            C8634xg2 c8634xg2 = C8634xg2.a;
            this.R = 2;
            a = c8634xg2.a(str4, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
            sk1 = new SK1(a);
        }
        if (sk1 != null) {
        }
        if (sk1 != null) {
            interfaceC1367Nd12.setValue(a2.getMessage());
        }
        G03.f(interfaceC1367Nd13, false);
        return C0589Fq2.a;
    }
}
