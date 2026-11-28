package defpackage;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class LJ extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6544pK S;
    public final /* synthetic */ JSONObject T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LJ(C6544pK c6544pK, JSONObject jSONObject, CS cs) {
        super(2, cs);
        this.S = c6544pK;
        this.T = jSONObject;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((LJ) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new LJ(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C6544pK c6544pK = this.S;
            JK jk = c6544pK.e;
            JSONObject jSONObject = this.T;
            FI e = jk.e(c6544pK.p(jSONObject, true));
            if (e != null) {
                StringBuilder sb = new StringBuilder("'");
                sb.append(e.b);
                sb.append("' — banaya ");
                sb.append(C6544pK.f(e.f));
                sb.append('\n');
                String str = e.c;
                if (!AbstractC2396Xa2.p(str)) {
                    sb.append("Kyun: ");
                    sb.append(AbstractC1564Pa2.p0(300, str));
                    sb.append('\n');
                }
                List<EI> list = e.l;
                if (list.isEmpty()) {
                    sb.append("Abhi tak koi change nahi hua.\n");
                } else {
                    sb.append("Kaam ka hisaab:\n");
                    for (EI ei : list) {
                        sb.append("- ");
                        sb.append(C6544pK.f(ei.a));
                        sb.append(": ");
                        sb.append(AbstractC1564Pa2.p0(120, ei.b));
                        sb.append(" → ");
                        sb.append(ei.d ? "" : "(poora nahi hua) ");
                        sb.append(AbstractC1564Pa2.p0(160, ei.c));
                        String str2 = ei.g;
                        if (!AbstractC2396Xa2.p(str2)) {
                            sb.append(" [");
                            sb.append(AbstractC1564Pa2.p0(80, str2));
                            sb.append("]");
                        }
                        sb.append('\n');
                    }
                }
                List<DI> list2 = e.m;
                if (!list2.isEmpty()) {
                    sb.append("User ne kaha:\n");
                    for (DI di : list2) {
                        sb.append("- ");
                        sb.append(C6544pK.f(di.a));
                        sb.append(": ");
                        sb.append(di.b ? "pasand aaya" : "pasand nahi aaya");
                        String str3 = di.c;
                        if (!AbstractC2396Xa2.p(str3)) {
                            sb.append(" — ");
                            sb.append(AbstractC1564Pa2.p0(140, str3));
                        }
                        sb.append('\n');
                    }
                }
                String str4 = e.i;
                if (!AbstractC2396Xa2.p(str4)) {
                    sb.append("GitHub: ");
                    sb.append(str4);
                    sb.append('\n');
                }
                String str5 = e.k;
                if (!AbstractC2396Xa2.p(str5)) {
                    sb.append("Online: ");
                    sb.append(str5);
                    sb.append('\n');
                }
                return AbstractC8195vw.s("success", "message", sb.toString(), true);
            }
            String p = c6544pK.p(jSONObject, true);
            this.R = 1;
            obj = c6544pK.n(p, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
