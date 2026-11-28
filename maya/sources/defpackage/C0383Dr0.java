package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: Dr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0383Dr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6675pq2 S;
    public final /* synthetic */ C2331Wk1 T;
    public final /* synthetic */ Context U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0383Dr0(C6675pq2 c6675pq2, C2331Wk1 c2331Wk1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, CS cs) {
        super(2, cs);
        this.S = c6675pq2;
        this.T = c2331Wk1;
        this.U = context;
        this.V = interfaceC1367Nd1;
        this.W = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
        this.Y = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0383Dr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0383Dr0(this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C1727Qp1 c1727Qp1;
        String a;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C2331Wk1 c2331Wk1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C0279Cr0 c0279Cr0 = new C0279Cr0(this.U, c2331Wk1, null);
            this.R = 1;
            obj = KX2.h(lv, c0279Cr0, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C1727Qp1 c1727Qp12 = (C1727Qp1) obj;
        InterfaceC5404kl1 interfaceC5404kl1 = (InterfaceC5404kl1) c1727Qp12.N;
        this.V.setValue((List) c1727Qp12.O);
        boolean z = interfaceC5404kl1 instanceof C4903il1;
        C6675pq2 c6675pq2 = this.S;
        if (z) {
            c1727Qp1 = new C1727Qp1(Boolean.TRUE, c6675pq2.a(new Object[]{((C4903il1) interfaceC5404kl1).a.a.b}, R.string.settings_voice_hunter_imported));
        } else if (interfaceC5404kl1 instanceof C5153jl1) {
            Boolean bool = Boolean.FALSE;
            int C = AbstractC8195vw.C(((C5153jl1) interfaceC5404kl1).a);
            if (C == 0) {
                a = c6675pq2.a(new Object[]{c2331Wk1.a}, R.string.settings_voice_hunter_import_not_whole);
            } else if (C == 1) {
                a = c6675pq2.a(new Object[0], R.string.settings_voice_hunter_import_no_space);
            } else if (C == 2) {
                a = c6675pq2.a(new Object[]{c2331Wk1.a}, R.string.settings_voice_hunter_import_unreadable);
            } else if (C == 3) {
                a = c6675pq2.a(new Object[]{c2331Wk1.a}, R.string.settings_voice_hunter_import_changed);
            } else {
                if (C != 4) {
                    throw new RuntimeException();
                }
                a = c6675pq2.a(new Object[0], R.string.settings_voice_hunter_import_failed);
            }
            c1727Qp1 = new C1727Qp1(bool, a);
        } else {
            if (interfaceC5404kl1 != null) {
                throw new RuntimeException();
            }
            c1727Qp1 = new C1727Qp1(Boolean.FALSE, c6675pq2.a(new Object[0], R.string.settings_voice_hunter_import_failed));
        }
        this.W.setValue(c1727Qp1);
        this.X.setValue(Boolean.FALSE);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Y;
        interfaceC1367Nd1.setValue(Integer.valueOf(FU2.d(interfaceC1367Nd1) + 1));
        return C0589Fq2.a;
    }
}
