package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.util.List;

/* renamed from: n80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5997n80 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5997n80(C6315oP0 c6315oP0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C2663Zp1 c2663Zp1, Context context, String str, String str2, List list) {
        super(1);
        this.U = list;
        this.P = str;
        this.V = str2;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.W = c6315oP0;
        this.X = interfaceC1367Nd14;
        this.Y = c2663Zp1;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                int ordinal = ((BX) obj).ordinal();
                if (ordinal == 0) {
                    AbstractC6996r80.d(this.P, (QL0) this.W, (InterfaceC1367Nd1) this.R, this.Q, this.S, (InterfaceC7329sT) this.X, (Context) this.U, "credential");
                } else if (ordinal == 2) {
                    this.Y.setValue(AbstractC8320wQ2.h(this.T, R.string.settings_safety_lock_refused, new Object[0]));
                    if (((Long) this.S.getValue()) == null && ((C7996v80) this.V).a.getBoolean("intruder_photos", true)) {
                        KX2.d((InterfaceC7329sT) this.X, AbstractC7349sY.b, 0, new C5747m80((Context) this.U, this.P, (QL0) this.W, ((QL0) this.W).f, this.S, null), 2);
                    }
                } else if (ordinal == 3) {
                    this.Y.setValue(AbstractC8320wQ2.h(this.T, R.string.settings_safety_lock_unavailable, new Object[0]));
                }
                return C0589Fq2.a;
            default:
                C8270wE0 c8270wE0 = (C8270wE0) obj;
                C5690lu1 c5690lu1 = C5690lu1.W;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.R;
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) ((J92) this.X);
                String str = this.P;
                List list = (List) this.U;
                String str2 = (String) this.V;
                C8270wE0.o(c8270wE0, c5690lu1, new C5802mM(new V4((C6315oP0) this.W, this.Q, interfaceC1367Nd1, this.S, interfaceC1367Nd12, (C2663Zp1) this.Y, this.T, str, str2, list), true, 1761699134));
                List list2 = (List) this.U;
                if (list2 != null) {
                    c8270wE0.p(list2.size(), new MR0(16, list2), new MR0(17, list2), new C5802mM(new C5157jm1(1, list2), true, 699646206));
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5997n80(Context context, C7996v80 c7996v80, QL0 ql0, InterfaceC7329sT interfaceC7329sT, String str, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context2, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(1);
        this.T = context;
        this.V = c7996v80;
        this.W = ql0;
        this.X = interfaceC7329sT;
        this.P = str;
        this.R = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.U = context2;
        this.Y = interfaceC1367Nd14;
    }
}
