package defpackage;

import android.content.Context;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;

/* renamed from: gQ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4316gQ extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4316gQ(int i, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, Object obj, Object obj2, Object obj3) {
        super(0);
        this.O = i;
        this.P = obj;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.Q = obj2;
        this.R = obj3;
        this.V = interfaceC1367Nd14;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        boolean z;
        C3419cq1 c3419cq1;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.S;
        Object obj = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj2 = this.V;
        Object obj3 = this.P;
        Object obj4 = this.U;
        Object obj5 = this.Q;
        switch (this.O) {
            case 0:
                KX2.d((InterfaceC7329sT) obj3, null, 0, new C4065fQ((WP) obj5, (YP) obj, this.S, this.T, (InterfaceC1367Nd1) obj4, (InterfaceC0439Ef0) obj2, null), 3);
                return c0589Fq2;
            case 1:
                KX2.d((InterfaceC7329sT) obj3, null, 0, new C4818iQ((WP) obj5, (YP) obj, this.S, this.T, (InterfaceC1367Nd1) obj4, (Context) obj2, null), 3);
                return c0589Fq2;
            case 2:
                AbstractC6996r80.d((String) obj5, (QL0) obj, (InterfaceC1367Nd1) ((J92) obj4), this.S, this.T, (InterfaceC7329sT) obj3, (Context) obj2, "no-check-possible");
                return c0589Fq2;
            case 3:
                interfaceC1367Nd12.setValue(Boolean.TRUE);
                interfaceC1367Nd1.setValue(null);
                KX2.d((InterfaceC7329sT) obj3, null, 0, new C1422Nr0((Context) obj5, this.R, (C6675pq2) obj2, this.T, this.S, (InterfaceC1367Nd1) obj4, null), 3);
                return c0589Fq2;
            case 4:
                C4006fB0 c4006fB0 = (C4006fB0) obj5;
                C2753aB0 a = c4006fB0.a();
                if (a != null) {
                    if (a.a == 1) {
                        z = true;
                        c3419cq1 = c4006fB0.f;
                        if (!((Boolean) c3419cq1.getValue()).booleanValue() && c4006fB0.b()) {
                            c3419cq1.setValue(Boolean.TRUE);
                            KX2.d((InterfaceC7329sT) obj3, null, 0, new C8008vB0((Context) obj, (IW1) obj2, (C4006fB0) obj5, z, this.S, this.T, (InterfaceC1367Nd1) obj4, null), 3);
                        }
                        return c0589Fq2;
                    }
                }
                z = false;
                c3419cq1 = c4006fB0.f;
                if (!((Boolean) c3419cq1.getValue()).booleanValue()) {
                    c3419cq1.setValue(Boolean.TRUE);
                    KX2.d((InterfaceC7329sT) obj3, null, 0, new C8008vB0((Context) obj, (IW1) obj2, (C4006fB0) obj5, z, this.S, this.T, (InterfaceC1367Nd1) obj4, null), 3);
                }
                return c0589Fq2;
            case 5:
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                interfaceC1367Nd1.setValue(Boolean.TRUE);
                KX2.d((InterfaceC7329sT) obj3, null, 0, new IK0((C0204By1) obj5, (C3299cM1) obj, (C0208Bz1) ((InterfaceC0439Ef0) obj2), this.T, (InterfaceC1367Nd1) obj4, null), 3);
                return c0589Fq2;
            case 6:
                if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                    interfaceC1367Nd12.setValue(Boolean.TRUE);
                    interfaceC1367Nd1.setValue(null);
                    KX2.d((InterfaceC7329sT) obj3, null, 0, new PK0((C0204By1) obj5, (String) obj, (InterfaceC0439Ef0) obj2, (C2663Zp1) obj4, this.S, this.T, null), 3);
                }
                return c0589Fq2;
            case 7:
                String obj6 = AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString();
                if (obj6.length() > 0) {
                    interfaceC1367Nd1.setValue(Boolean.TRUE);
                    ((InterfaceC1367Nd1) obj4).setValue("");
                    KX2.d((InterfaceC7329sT) obj3, null, 0, new C6319oQ0((QP0) obj5, obj6, (Context) obj, (InterfaceC1367Nd1) obj2, this.T, (InterfaceC1367Nd1) obj4, null), 3);
                }
                return c0589Fq2;
            case 8:
                DateTimeFormatter dateTimeFormatter = AbstractC8375we1.a;
                if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                    interfaceC1367Nd12.setValue(Boolean.TRUE);
                    KX2.d((InterfaceC7329sT) obj3, null, 0, new C6376oe1((Context) obj5, (AbstractC2054Tt0) obj, (InterfaceC0439Ef0) obj2, this.T, (InterfaceC1367Nd1) obj4, this.S, null), 3);
                }
                return c0589Fq2;
            case 9:
                if (AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue())) {
                    interfaceC1367Nd1.setValue(AbstractC8320wQ2.h((Context) obj5, R.string.toolsui_pc_email_first, new Object[0]));
                } else {
                    AbstractC2819aR2.d((InterfaceC1367Nd1) obj4, true);
                    interfaceC1367Nd1.setValue("");
                    KX2.d((InterfaceC7329sT) obj3, null, 0, new C2567Yr1((C4971j2) obj, (Context) obj5, this.S, (InterfaceC1367Nd1) obj4, this.T, (InterfaceC1367Nd1) obj2, null), 3);
                }
                return c0589Fq2;
            case 10:
                interfaceC1367Nd12.setValue(Boolean.FALSE);
                KX2.d((InterfaceC7329sT) obj3, null, 0, new C1859Rw1((C0204By1) obj5, (String) obj, (C4628hf0) obj4, (String) obj2, this.T, null), 3);
                return c0589Fq2;
            case 11:
                TU2.c(interfaceC1367Nd12, true);
                KX2.d((InterfaceC7329sT) obj3, null, 0, new NF1((Context) obj5, this.T, this.S, (Context) obj, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj2, null), 3);
                return c0589Fq2;
            case 12:
                BU0 bu0 = (BU0) ((InterfaceC0543Ff0) obj4);
                AS as = (AS) ((InterfaceC7329sT) obj3);
                float f = AbstractC2842aX1.a;
                String str = (String) interfaceC1367Nd12.getValue();
                if (!AbstractC2396Xa2.p(str)) {
                    KX2.d(as, null, 0, new YW1((Context) obj2, str, interfaceC1367Nd1, null), 3);
                }
                I62 i62 = (I62) obj;
                if (i62 != null) {
                    ((BW) i62).a();
                }
                bu0.l((AU1) obj5);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                C9169zp1 c9169zp1 = AbstractC5466l02.a;
                interfaceC1367Nd12.setValue(Boolean.TRUE);
                KX2.d((InterfaceC7329sT) obj3, null, 0, new WZ1((Context) obj5, (KZ1) obj, (C8105vZ1) obj4, (C7105rZ1) ((InterfaceC7355sZ1) obj2), this.S, this.T, null), 3);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                Boolean bool = Boolean.TRUE;
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.S;
                interfaceC1367Nd13.setValue(bool);
                InterfaceC1367Nd1 interfaceC1367Nd14 = this.T;
                interfaceC1367Nd14.setValue(null);
                KX2.d((InterfaceC7329sT) obj3, null, 0, new J02((B02) obj5, true, (InterfaceC1367Nd1) obj4, interfaceC1367Nd14, (InterfaceC1367Nd1) obj, (InterfaceC1367Nd1) obj2, interfaceC1367Nd13, null), 3);
                return c0589Fq2;
            case 15:
                ((InterfaceC0543Ff0) obj3).l(AbstractC4508hB0.d((C4363gb2) obj5, (String) obj, this.S, this.T, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj2));
                return c0589Fq2;
            case 16:
                C4614hb2 c4614hb2 = (C4614hb2) obj3;
                interfaceC1367Nd12.setValue(c4614hb2.a);
                interfaceC1367Nd1.setValue(c4614hb2.b);
                ((InterfaceC1367Nd1) obj4).setValue(c4614hb2.c);
                ((InterfaceC1367Nd1) obj5).setValue(c4614hb2.d);
                InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj;
                if (AbstractC2396Xa2.p((String) interfaceC1367Nd15.getValue())) {
                    interfaceC1367Nd15.setValue(c4614hb2.a);
                }
                ((InterfaceC1367Nd1) obj2).setValue(Boolean.FALSE);
                return c0589Fq2;
            default:
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                C2172Uw2.P((String) obj3);
                AS2.f((C6986r52) obj5, this.S, this.T, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj, (InterfaceC1367Nd1) obj2);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, B02 b02, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.O = 14;
        this.P = as;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.Q = b02;
        this.U = interfaceC1367Nd13;
        this.R = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4316gQ(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Object obj, Object obj2, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(0);
        this.O = i;
        this.P = as;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.Q = obj;
        this.R = obj2;
        this.V = obj3;
        this.U = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, AbstractC2054Tt0 abstractC2054Tt0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.O = 8;
        this.P = as;
        this.S = interfaceC1367Nd1;
        this.Q = context;
        this.R = abstractC2054Tt0;
        this.V = interfaceC0439Ef0;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, Context context2, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(0);
        this.O = 11;
        this.P = interfaceC7329sT;
        this.S = interfaceC1367Nd1;
        this.Q = context;
        this.T = interfaceC1367Nd12;
        this.R = context2;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4316gQ(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, Object obj, Object obj2, Object obj3, Object obj4, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC7329sT;
        this.S = interfaceC1367Nd1;
        this.Q = obj;
        this.R = obj2;
        this.U = obj3;
        this.V = obj4;
        this.T = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(C4006fB0 c4006fB0, AS as, Context context, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.O = 4;
        this.Q = c4006fB0;
        this.P = as;
        this.R = context;
        this.V = iw1;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(AU1 au1, I62 i62, BU0 bu0, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12) {
        super(0);
        this.O = 12;
        this.Q = au1;
        this.R = i62;
        this.U = bu0;
        this.P = as;
        this.S = interfaceC1367Nd1;
        this.V = context;
        this.T = interfaceC1367Nd12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(Context context, InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, C4971j2 c4971j2, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(0);
        this.O = 9;
        this.Q = context;
        this.P = interfaceC7329sT;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.R = c4971j2;
        this.V = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4316gQ(Object obj, Object obj2, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Object obj4, int i) {
        super(0);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(String str, QL0 ql0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC7329sT interfaceC7329sT, Context context) {
        super(0);
        this.O = 2;
        this.Q = str;
        this.R = ql0;
        this.U = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
        this.P = interfaceC7329sT;
        this.V = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4316gQ(String str, C6986r52 c6986r52, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.O = 17;
        this.P = str;
        this.Q = c6986r52;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.R = interfaceC1367Nd14;
        this.V = interfaceC1367Nd15;
    }
}
