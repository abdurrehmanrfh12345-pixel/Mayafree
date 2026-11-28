package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: Qh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1695Qh1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4265gD0 R;
    public C8683xt S;
    public String T;
    public C1727Qp1 U;
    public String V;
    public Iterator W;
    public int X;
    public final /* synthetic */ Map Y;
    public final /* synthetic */ C4265gD0 Z;
    public final /* synthetic */ C8683xt a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ C1727Qp1 c0;
    public final /* synthetic */ String d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1695Qh1(Map map, C4265gD0 c4265gD0, C8683xt c8683xt, String str, C1727Qp1 c1727Qp1, String str2, CS cs) {
        super(2, cs);
        this.Y = map;
        this.Z = c4265gD0;
        this.a0 = c8683xt;
        this.b0 = str;
        this.c0 = c1727Qp1;
        this.d0 = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1695Qh1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1695Qh1(this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x00bb -> B:5:0x00c1). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Iterator it;
        C4265gD0 c4265gD0;
        C8683xt c8683xt;
        String str;
        C1727Qp1 c1727Qp1;
        String str2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.X;
        if (i == 0) {
            LX2.c(obj);
            it = this.Y.entrySet().iterator();
            C4265gD0 c4265gD02 = this.Z;
            C8683xt c8683xt2 = this.a0;
            c4265gD0 = c4265gD02;
            c8683xt = c8683xt2;
            str = this.b0;
            c1727Qp1 = this.c0;
            str2 = this.d0;
            if (it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.W;
            String str3 = this.V;
            C1727Qp1 c1727Qp12 = this.U;
            String str4 = this.T;
            C8683xt c8683xt3 = this.S;
            C4265gD0 c4265gD03 = this.R;
            LX2.c(obj);
            EnumC7579tT enumC7579tT2 = enumC7579tT;
            str2 = str3;
            c1727Qp1 = c1727Qp12;
            str = str4;
            c8683xt = c8683xt3;
            c4265gD0 = c4265gD03;
            boolean z = true;
            enumC7579tT = enumC7579tT2;
            if (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                EnumC7579tT enumC7579tT3 = enumC7579tT;
                C8683xt c8683xt4 = c8683xt;
                C4265gD0 c4265gD04 = c4265gD0;
                Iterator it2 = it;
                String str5 = str2;
                String str6 = str;
                C1727Qp1 c1727Qp13 = c1727Qp1;
                SC0 sc0 = new SC0(c8683xt.a, (XC0) entry.getKey(), ((Number) entry.getValue()).doubleValue(), str, ((Number) c1727Qp1.N).longValue(), ((Number) c1727Qp1.O).longValue(), str5);
                this.R = c4265gD04;
                this.S = c8683xt4;
                this.T = str6;
                this.U = c1727Qp13;
                this.V = str5;
                this.W = it2;
                z = true;
                this.X = 1;
                c4265gD04.getClass();
                enumC7579tT2 = enumC7579tT3;
                if (KX2.h(AbstractC7349sY.b, new ZC0(c4265gD04, sc0, null), this) == enumC7579tT2) {
                    return enumC7579tT2;
                }
                c8683xt = c8683xt4;
                str = str6;
                c4265gD0 = c4265gD04;
                it = it2;
                c1727Qp1 = c1727Qp13;
                str2 = str5;
                enumC7579tT = enumC7579tT2;
                if (it.hasNext()) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
