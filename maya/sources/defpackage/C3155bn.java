package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: bn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3155bn extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O = 6;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(C6668pp c6668pp, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, AS as, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, C2723a32 c2723a32, SC sc) {
        super(0);
        this.V = c6668pp;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.S = as;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.W = c2723a32;
        this.X = sc;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.setValue(Boolean.TRUE);
                this.Q.setValue("");
                KX2.d((InterfaceC7329sT) this.S, null, 0, new C2904an((C6675pq2) this.V, (Context) this.W, (InterfaceC1367Nd1) this.R, (C2663Zp1) this.X, (InterfaceC1367Nd1) this.T, (InterfaceC1367Nd1) this.U, this.P, this.Q, null), 3);
                return C0589Fq2.a;
            case 1:
                this.P.setValue((C6668pp) this.V);
                this.Q.setValue("");
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.FALSE);
                AbstractC8848yX2.b((AS) ((InterfaceC7329sT) this.S), this.P, (InterfaceC1367Nd1) this.T, (InterfaceC1367Nd1) this.U, (C2723a32) this.W, (SC) ((InterfaceC0543Ff0) this.X), (InterfaceC1367Nd1) this.R, null);
                return C0589Fq2.a;
            case 2:
                OH oh = (OH) this.S;
                JK jk = (JK) this.U;
                C6536pI c6536pI = (C6536pI) this.V;
                Context context = (Context) this.W;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) this.R;
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) this.T;
                C2663Zp1 c2663Zp1 = (C2663Zp1) this.X;
                String obj = AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString();
                if (AbstractC2396Xa2.p(obj)) {
                    obj = "Ye dekh ke batao.";
                }
                String str = obj;
                FI fi = (FI) interfaceC1367Nd12.getValue();
                List list = (List) interfaceC1367Nd13.getValue();
                oh.getClass();
                if (OH.e != null) {
                    interfaceC1367Nd14.setValue(AbstractC8320wQ2.h(context, R.string.toolsui_code_reply_busy, new Object[0]));
                } else {
                    OH.e = fi.a;
                    C3841eW2 c3841eW2 = OH.d;
                    Context context2 = oh.a;
                    String str2 = fi.a;
                    long currentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList(UK.t(list, 10));
                    for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                        arrayList.add(((EH) it.next()).a);
                    }
                    c3841eW2.L(context2, str2, new FH(currentTimeMillis, true, str, arrayList));
                    KX2.d(OH.g, null, 0, new NH(oh, fi, str, list, jk, c6536pI, null), 3);
                    interfaceC1367Nd1.setValue("");
                    interfaceC1367Nd13.setValue(H30.N);
                    interfaceC1367Nd14.setValue("");
                    AbstractC4244g8.o(1, c2663Zp1);
                }
                return C0589Fq2.a;
            case 3:
                DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.P;
                if (!((Boolean) interfaceC1367Nd15.getValue()).booleanValue()) {
                    interfaceC1367Nd15.setValue(Boolean.TRUE);
                    KX2.d((InterfaceC7329sT) this.S, null, 0, new C6876qe1((Context) this.W, (AbstractC2054Tt0) this.T, (InterfaceC0439Ef0) this.U, this.Q, (InterfaceC1367Nd1) ((J92) this.V), (InterfaceC1367Nd1) this.R, (Context) this.X, this.P, null), 3);
                }
                return C0589Fq2.a;
            case 4:
                Context context3 = (Context) this.X;
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) this.R;
                Context context4 = (Context) this.W;
                C5926mr c5926mr = new C5926mr(context4, (InterfaceC7329sT) this.S, this.P, this.Q, context3, interfaceC1367Nd16, 6);
                AbstractC4068fQ2.a(context4, (String) this.T, (String) this.U, (String) this.V, c5926mr);
                return C0589Fq2.a;
            case 5:
                TU2.c(this.P, true);
                Context context5 = (Context) this.X;
                Context context6 = (Context) this.W;
                InterfaceC1367Nd1 interfaceC1367Nd17 = this.Q;
                InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) this.R;
                InterfaceC1367Nd1 interfaceC1367Nd19 = this.P;
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
                KX2.d(interfaceC7329sT, null, 0, new SF1(context6, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC7329sT, (InterfaceC1367Nd1) this.T, (InterfaceC1367Nd1) this.U, (InterfaceC1367Nd1) this.V, context5, null), 3);
                return C0589Fq2.a;
            case 6:
                KY2.b(this.P, false);
                Boolean bool = Boolean.FALSE;
                this.Q.setValue(bool);
                ((InterfaceC1367Nd1) this.R).setValue(bool);
                ((InterfaceC1367Nd1) this.T).setValue(bool);
                ((InterfaceC1367Nd1) this.U).setValue(bool);
                ((InterfaceC1367Nd1) this.V).setValue(0);
                KX2.d((InterfaceC7329sT) this.S, null, 0, new C8823yR1(null, (IW1) this.X, (Context) this.W), 3);
                return C0589Fq2.a;
            case 7:
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                this.P.setValue(Boolean.TRUE);
                KX2.d((InterfaceC7329sT) this.S, null, 0, new C2709a02((Context) this.W, (KZ1) this.R, (JK) this.T, (C8105vZ1) this.U, (InterfaceC0439Ef0) this.V, this.P, this.Q, (C2663Zp1) this.X, null), 3);
                return C0589Fq2.a;
            default:
                InterfaceC1367Nd1 interfaceC1367Nd110 = this.P;
                if (!((Boolean) interfaceC1367Nd110.getValue()).booleanValue()) {
                    interfaceC1367Nd110.setValue(Boolean.TRUE);
                    this.Q.setValue(Boolean.FALSE);
                    KX2.d((InterfaceC7329sT) this.S, null, 0, new C2184Uz2((Context) this.W, (InterfaceC9036zI0) this.U, (C3417cq) ((InterfaceC0439Ef0) this.V), (InterfaceC1367Nd1) this.R, (InterfaceC1367Nd1) this.T, this.P, (C2663Zp1) this.X, null), 3);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(OH oh, JK jk, C6536pI c6536pI, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C2663Zp1 c2663Zp1) {
        super(0);
        this.S = oh;
        this.U = jk;
        this.V = c6536pI;
        this.W = context;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.X = c2663Zp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, IW1 iw1, Context context) {
        super(0);
        this.S = as;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.X = iw1;
        this.W = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6675pq2 c6675pq2, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.S = as;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.V = c6675pq2;
        this.W = context;
        this.R = interfaceC1367Nd13;
        this.X = c2663Zp1;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC9036zI0 interfaceC9036zI0, C3417cq c3417cq, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C2663Zp1 c2663Zp1) {
        super(0);
        this.S = as;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.W = context;
        this.U = interfaceC9036zI0;
        this.V = c3417cq;
        this.R = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.X = c2663Zp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, AbstractC2054Tt0 abstractC2054Tt0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, Context context2) {
        super(0);
        this.S = as;
        this.P = interfaceC1367Nd1;
        this.W = context;
        this.T = abstractC2054Tt0;
        this.U = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.R = interfaceC1367Nd14;
        this.X = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, KZ1 kz1, JK jk, C8105vZ1 c8105vZ1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd12, C2663Zp1 c2663Zp1) {
        super(0);
        this.S = as;
        this.P = interfaceC1367Nd1;
        this.W = context;
        this.R = kz1;
        this.T = jk;
        this.U = c8105vZ1;
        this.V = interfaceC0439Ef0;
        this.Q = interfaceC1367Nd12;
        this.X = c2663Zp1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, Context context2) {
        super(0);
        this.S = interfaceC7329sT;
        this.P = interfaceC1367Nd1;
        this.W = context;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.X = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3155bn(Context context, String str, String str2, String str3, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context2, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.W = context;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.S = interfaceC7329sT;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.X = context2;
        this.R = interfaceC1367Nd13;
    }
}
