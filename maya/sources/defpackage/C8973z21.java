package defpackage;

import android.content.Context;

/* renamed from: z21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8973z21 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ V41 R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C4536hI0 T;
    public final /* synthetic */ UG1 U;
    public final /* synthetic */ TG1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8973z21(V41 v41, Context context, C4536hI0 c4536hI0, UG1 ug1, TG1 tg1, CS cs) {
        super(2, cs);
        this.R = v41;
        this.S = context;
        this.T = c4536hI0;
        this.U = ug1;
        this.V = tg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8973z21) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8973z21(this.R, this.S, this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0098  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C8317wQ a;
        C3454cz0 c3454cz0;
        boolean z;
        StringBuilder sb;
        String str;
        LX2.c(obj);
        V41 v41 = this.R;
        boolean b = TX2.b(v41.j, "female");
        boolean z2 = v41.o;
        boolean z3 = v41.u;
        EnumC4457gz0 enumC4457gz0 = EnumC4457gz0.N;
        EnumC4457gz0 enumC4457gz02 = EnumC4457gz0.P;
        EnumC4457gz0 enumC4457gz03 = (!b && z2) ? z3 ? enumC4457gz02 : EnumC4457gz0.O : enumC4457gz0;
        String str2 = b ? "user_female" : (z2 || !z3) ? !z2 ? "not_chosen" : "" : "stale_rrated";
        C7562tO2 c7562tO2 = C7567tQ.f;
        Context context = this.S;
        C7567tQ r = c7562tO2.r(context);
        synchronized (r.d) {
            a = H03.a(r.m());
        }
        C4536hI0 c4536hI0 = this.T;
        c4536hI0.getClass();
        int[] iArr = C0723Gy0.a;
        if (!C0723Gy0.c) {
            switch (((EnumC4787iI0) c4536hI0.f.getValue()).ordinal()) {
                case 0:
                case 2:
                case 4:
                    z = true;
                    break;
                case 1:
                case 3:
                case 5:
                case 6:
                    break;
                default:
                    throw new RuntimeException();
            }
            IW1.g.getClass();
            c3454cz0 = new C3454cz0(z, (!v41.q || v41.p > 0) && v41.r > 0, v41.s, (!a.b ? null : a.a) == null, a.b, v41.t, SX2.d(context));
            sb = new StringBuilder(" stored=");
            sb.append(enumC4457gz03.a());
            if (enumC4457gz03 == enumC4457gz0 && (!AbstractC2396Xa2.p(str2))) {
                sb.append(" why=");
                sb.append(str2);
            }
            if (RX2.e(enumC4457gz03, c3454cz0) != enumC4457gz03) {
                QX2 d = RX2.d(enumC4457gz03, c3454cz0);
                C3203bz0 c3203bz0 = d instanceof C3203bz0 ? (C3203bz0) d : null;
                EnumC3704dz0 enumC3704dz0 = c3203bz0 != null ? c3203bz0.a : null;
                sb.append(" clamp=");
                if (enumC3704dz0 == null || (str = enumC3704dz0.name()) == null) {
                    str = "UNKNOWN";
                }
                sb.append(str);
            }
            this.U.N = sb.toString();
            QX2 d2 = RX2.d(enumC4457gz02, c3454cz0);
            C3203bz0 c3203bz02 = !(d2 instanceof C3203bz0) ? (C3203bz0) d2 : null;
            if (enumC4457gz03 == enumC4457gz02) {
                if ((c3203bz02 != null ? c3203bz02.a : null) == EnumC3704dz0.Q) {
                    this.V.N = BU2.f(a.c, 1L);
                }
            }
            return RX2.e(enumC4457gz03, c3454cz0);
        }
        z = false;
        IW1.g.getClass();
        c3454cz0 = new C3454cz0(z, (!v41.q || v41.p > 0) && v41.r > 0, v41.s, (!a.b ? null : a.a) == null, a.b, v41.t, SX2.d(context));
        sb = new StringBuilder(" stored=");
        sb.append(enumC4457gz03.a());
        if (enumC4457gz03 == enumC4457gz0) {
            sb.append(" why=");
            sb.append(str2);
        }
        if (RX2.e(enumC4457gz03, c3454cz0) != enumC4457gz03) {
        }
        this.U.N = sb.toString();
        QX2 d22 = RX2.d(enumC4457gz02, c3454cz0);
        if (!(d22 instanceof C3203bz0)) {
        }
        if (enumC4457gz03 == enumC4457gz02) {
        }
        return RX2.e(enumC4457gz03, c3454cz0);
    }
}
