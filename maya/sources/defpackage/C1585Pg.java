package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* renamed from: Pg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1585Pg extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(AS as, WP wp, YP yp, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(0);
        this.O = 2;
        this.R = as;
        this.U = wp;
        this.W = yp;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.T = context;
        this.S = interfaceC1367Nd13;
        this.V = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        String uuid;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putBoolean;
        SharedPreferences.Editor edit2;
        SharedPreferences.Editor remove;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj = this.R;
        Object obj2 = this.T;
        Object obj3 = this.W;
        Object obj4 = this.S;
        Object obj5 = this.V;
        Object obj6 = this.U;
        switch (this.O) {
            case 0:
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.P;
                if (((Number) interfaceC1367Nd13.getValue()).intValue() == 0) {
                    InterfaceC1367Nd1 interfaceC1367Nd14 = this.Q;
                    interfaceC1367Nd14.setValue(null);
                    interfaceC1367Nd13.setValue(1);
                    KX2.d((InterfaceC7329sT) obj, null, 0, new C1897Sg((Context) obj2, (InterfaceC0259Cm0) obj6, (InterfaceC0439Ef0) obj5, (DE1) obj3, interfaceC1367Nd13, (InterfaceC1367Nd1) obj4, interfaceC1367Nd14, null), 3);
                }
                return c0589Fq2;
            case 1:
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.P;
                AbstractC8848yX2.b((AS) ((InterfaceC7329sT) obj), (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj2, (InterfaceC1367Nd1) obj6, (C2723a32) obj5, (SC) ((InterfaceC0543Ff0) obj3), interfaceC1367Nd15, ((Boolean) interfaceC1367Nd15.getValue()).booleanValue() ? (String) interfaceC1367Nd1.getValue() : null);
                return c0589Fq2;
            case 2:
                KX2.d((InterfaceC7329sT) obj, null, 0, new C3814eQ((WP) obj6, (YP) obj3, this.P, this.Q, (Context) obj2, (InterfaceC1367Nd1) obj4, (InterfaceC0439Ef0) obj5, null), 3);
                return c0589Fq2;
            case 3:
                ((N20) obj).b().edit().clear().apply();
                interfaceC1367Nd12.setValue("");
                interfaceC1367Nd1.setValue("");
                ((InterfaceC1367Nd1) obj4).setValue("");
                ((InterfaceC1367Nd1) obj2).setValue("");
                ((InterfaceC1367Nd1) obj6).setValue("");
                ((InterfaceC1367Nd1) obj5).setValue("");
                ((InterfaceC1367Nd1) obj3).setValue(null);
                return c0589Fq2;
            case 4:
                interfaceC1367Nd12.setValue(Boolean.TRUE);
                interfaceC1367Nd1.setValue(null);
                KX2.d((InterfaceC7329sT) obj, null, 0, new C0383Dr0((C6675pq2) obj6, (C2331Wk1) obj5, (Context) obj2, (InterfaceC1367Nd1) obj4, this.Q, this.P, (InterfaceC1367Nd1) obj3, null), 3);
                return c0589Fq2;
            case 5:
                C5188ju0 c5188ju0 = (C5188ju0) obj2;
                if (c5188ju0 == null || (uuid = c5188ju0.a) == null) {
                    uuid = UUID.randomUUID().toString();
                }
                String str = uuid;
                String obj7 = AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString();
                ((InterfaceC0543Ff0) obj).l(new C5188ju0(str, AbstractC2396Xa2.p(obj7) ? (String) obj6 : obj7, (String) interfaceC1367Nd1.getValue(), AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj4).getValue()).toString(), AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj5).getValue()).toString(), AbstractC1564Pa2.s0((String) ((InterfaceC1367Nd1) obj3).getValue()).toString(), c5188ju0 != null ? c5188ju0.g : true));
                return c0589Fq2;
            case 6:
                C4437gu0 c4437gu0 = (C4437gu0) obj;
                interfaceC1367Nd12.setValue(c4437gu0.a);
                interfaceC1367Nd1.setValue(c4437gu0.b);
                ((InterfaceC1367Nd1) obj4).setValue(c4437gu0.c);
                ((InterfaceC1367Nd1) obj2).setValue(c4437gu0.d);
                ((InterfaceC1367Nd1) obj6).setValue(c4437gu0.e);
                InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) obj5;
                if (AbstractC2396Xa2.p((String) interfaceC1367Nd16.getValue())) {
                    interfaceC1367Nd16.setValue(c4437gu0.a);
                }
                ((InterfaceC1367Nd1) obj3).setValue(Boolean.FALSE);
                return c0589Fq2;
            case 7:
                if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                    interfaceC1367Nd12.setValue(Boolean.TRUE);
                    interfaceC1367Nd1.setValue(((C6675pq2) obj6).a(new Object[0], R.string.settings_voice_images_generating));
                    ((InterfaceC1367Nd1) obj4).setValue(Boolean.FALSE);
                    ((InterfaceC1367Nd1) obj5).setValue(null);
                    KX2.d((InterfaceC7329sT) obj, null, 0, new C6939qu0((Context) obj2, (IW1) obj3, (C6675pq2) obj6, (InterfaceC1367Nd1) obj4, this.Q, (InterfaceC1367Nd1) obj5, this.P, null), 3);
                }
                return c0589Fq2;
            case 8:
                KX2.d((InterfaceC7329sT) obj, null, 0, new C7318sQ0((QP0) obj2, this.P, (InterfaceC1367Nd1) ((J92) obj6), (InterfaceC1367Nd1) ((J92) obj5), this.Q, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj3, null), 3);
                return c0589Fq2;
            case 9:
                C6100nY c6100nY = (C6100nY) obj5;
                C7486t52 c7486t52 = (C7486t52) obj6;
                Object obj8 = c7486t52.get(c6100nY.a.a);
                Boolean bool = Boolean.TRUE;
                if (!TX2.b(obj8, bool)) {
                    c7486t52.put(c6100nY.a.a, bool);
                    KX2.d((InterfaceC7329sT) obj, null, 0, new B31((C2723a32) obj3, (C6100nY) obj5, (C7486t52) obj6, (Context) obj2, this.P, this.Q, (InterfaceC1367Nd1) obj4, null), 3);
                }
                return c0589Fq2;
            case 10:
                TU2.c(interfaceC1367Nd12, true);
                InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj;
                KX2.d(interfaceC7329sT, null, 0, new RF1((Context) obj2, (Context) obj6, this.P, this.Q, interfaceC7329sT, (InterfaceC1367Nd1) obj4, (InterfaceC1367Nd1) obj5, (InterfaceC1367Nd1) obj3, null), 3);
                return c0589Fq2;
            case 11:
                if (((List) interfaceC1367Nd12.getValue()) != null) {
                    interfaceC1367Nd12.setValue(null);
                    interfaceC1367Nd1.setValue(null);
                } else {
                    C0900Iq1 c0900Iq1 = C0900Iq1.a;
                    Context context = (Context) obj2;
                    SharedPreferences r = c0900Iq1.r(context);
                    if (r != null && (edit2 = r.edit()) != null && (remove = edit2.remove("pattern")) != null) {
                        remove.apply();
                    }
                    c0900Iq1.s(context);
                    if (!c0900Iq1.g(context)) {
                        SharedPreferences r2 = c0900Iq1.r(context);
                        if (r2 != null && (edit = r2.edit()) != null && (putBoolean = edit.putBoolean("enabled", false)) != null) {
                            putBoolean.apply();
                        }
                        C0900Iq1.t(context, false);
                    }
                    W5.c("PATTERN forgotten");
                    ((InterfaceC1367Nd1) obj4).setValue(H30.N);
                    ((InterfaceC1367Nd1) obj).setValue(Boolean.valueOf(c0900Iq1.k(context)));
                    ((InterfaceC1367Nd1) obj6).setValue(null);
                    AbstractC7102rY2.c(interfaceC1367Nd1, (InterfaceC1367Nd1) obj5, AbstractC8320wQ2.h(context, R.string.settings_safety_screenlock_note_pattern_cleared, new Object[0]), EnumC2685Zv.N);
                }
                InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) obj3;
                interfaceC1367Nd17.setValue(Integer.valueOf(((Number) interfaceC1367Nd17.getValue()).intValue() + 1));
                return c0589Fq2;
            case 12:
                if ((!AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue())) && (!AbstractC2396Xa2.p((String) interfaceC1367Nd1.getValue()))) {
                    String obj9 = AbstractC1564Pa2.s0((String) interfaceC1367Nd12.getValue()).toString();
                    String obj10 = AbstractC1564Pa2.s0((String) interfaceC1367Nd1.getValue()).toString();
                    Integer k = AbstractC2292Wa2.k(10, (String) ((InterfaceC1367Nd1) obj4).getValue());
                    Integer valueOf = Integer.valueOf(k != null ? BU2.l(k.intValue(), 1, 99) : 5);
                    Boolean bool2 = (Boolean) ((InterfaceC1367Nd1) obj2).getValue();
                    bool2.booleanValue();
                    Boolean bool3 = (Boolean) ((InterfaceC1367Nd1) obj6).getValue();
                    bool3.booleanValue();
                    Boolean bool4 = (Boolean) ((InterfaceC1367Nd1) obj5).getValue();
                    bool4.booleanValue();
                    Boolean bool5 = (Boolean) ((InterfaceC1367Nd1) obj3).getValue();
                    bool5.booleanValue();
                    ((InterfaceC1374Nf0) obj).d(obj9, obj10, valueOf, bool2, bool3, bool4, bool5);
                }
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                C7198rw2.c(interfaceC1367Nd12, false);
                if (((S7) obj) != null) {
                    ArrayList arrayList = AbstractC1444Nw2.a;
                    interfaceC1367Nd1.setValue(Boolean.TRUE);
                    ((InterfaceC1367Nd1) obj4).setValue("");
                    ((InterfaceC1367Nd1) obj2).setValue("");
                    AbstractC1444Nw2.k((InterfaceC1367Nd1) obj6, false);
                    ((InterfaceC1367Nd1) obj5).setValue(null);
                    ((InterfaceC1367Nd1) obj3).setValue(null);
                }
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                Boolean bool6 = Boolean.TRUE;
                InterfaceC1367Nd1 interfaceC1367Nd18 = this.P;
                interfaceC1367Nd18.setValue(bool6);
                InterfaceC1367Nd1 interfaceC1367Nd19 = this.Q;
                interfaceC1367Nd19.setValue("");
                KX2.d((InterfaceC7329sT) obj, null, 0, new C2692Zw2((Context) obj2, (C6675pq2) obj6, (C6986r52) obj5, interfaceC1367Nd18, interfaceC1367Nd19, (C6986r52) obj3, (InterfaceC1367Nd1) obj4, null), 3);
                return c0589Fq2;
            default:
                interfaceC1367Nd12.setValue(Boolean.TRUE);
                interfaceC1367Nd1.setValue("");
                KX2.d((InterfaceC7329sT) obj, null, 0, new C3949ex2((Context) obj2, (String) obj4, (C6986r52) obj6, (C6675pq2) obj5, this.P, (List) obj3, null), 3);
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(AS as, QP0 qp0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16) {
        super(0);
        this.O = 8;
        this.R = as;
        this.T = qp0;
        this.P = interfaceC1367Nd1;
        this.U = interfaceC1367Nd12;
        this.V = interfaceC1367Nd13;
        this.Q = interfaceC1367Nd14;
        this.S = interfaceC1367Nd15;
        this.W = interfaceC1367Nd16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, C6675pq2 c6675pq2, C2331Wk1 c2331Wk1, Context context, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14) {
        super(0);
        this.O = 4;
        this.R = as;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.U = c6675pq2;
        this.V = c2331Wk1;
        this.T = context;
        this.S = interfaceC1367Nd13;
        this.W = interfaceC1367Nd14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1585Pg(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, Object obj, Object obj2, Object obj3, InterfaceC1367Nd1 interfaceC1367Nd13, int i) {
        super(0);
        this.O = i;
        this.R = as;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.T = context;
        this.U = obj;
        this.V = obj2;
        this.W = obj3;
        this.S = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, String str, C6986r52 c6986r52, C6675pq2 c6675pq2, List list) {
        super(0);
        this.O = 15;
        this.R = as;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.T = context;
        this.S = str;
        this.U = c6986r52;
        this.V = c6675pq2;
        this.W = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, Context context2, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.O = 10;
        this.R = interfaceC7329sT;
        this.P = interfaceC1367Nd1;
        this.T = context;
        this.U = context2;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(InterfaceC0543Ff0 interfaceC0543Ff0, C5188ju0 c5188ju0, InterfaceC1367Nd1 interfaceC1367Nd1, String str, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(0);
        this.O = 5;
        this.R = interfaceC0543Ff0;
        this.T = c5188ju0;
        this.P = interfaceC1367Nd1;
        this.U = str;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = interfaceC1367Nd15;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, AS as, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, C2723a32 c2723a32, SC sc) {
        super(0);
        this.O = 1;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.R = as;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = c2723a32;
        this.W = sc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, Context context) {
        super(0);
        this.O = 11;
        this.T = context;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.R = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(C7486t52 c7486t52, C6100nY c6100nY, AS as, C2723a32 c2723a32, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(0);
        this.O = 9;
        this.U = c7486t52;
        this.V = c6100nY;
        this.R = as;
        this.W = c2723a32;
        this.T = context;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1585Pg(C6675pq2 c6675pq2, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, Context context, IW1 iw1) {
        super(0);
        this.O = 7;
        this.U = c6675pq2;
        this.R = as;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.T = context;
        this.W = iw1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1585Pg(Object obj, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, int i) {
        super(0);
        this.O = i;
        this.R = obj;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
    }
}
