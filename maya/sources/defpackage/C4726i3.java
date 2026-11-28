package defpackage;

import java.util.List;
import java.util.Map;

/* renamed from: i3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4726i3 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ Object P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4726i3(EnumC7725u3 enumC7725u3, EnumC7975v3 enumC7975v3, EnumC3704dz0 enumC3704dz0, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, C8073vR1 c8073vR1, CR1 cr1, C2571Ys1 c2571Ys1, int i) {
        super(2);
        this.R = enumC7725u3;
        this.S = enumC7975v3;
        this.T = enumC3704dz0;
        this.U = interfaceC0543Ff0;
        this.P = interfaceC0439Ef0;
        this.W = c8073vR1;
        this.V = cr1;
        this.X = c2571Ys1;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Q | 1);
                C8073vR1 c8073vR1 = (C8073vR1) ((InterfaceC0439Ef0) this.W);
                CR1 cr1 = (CR1) ((InterfaceC0543Ff0) this.V);
                C2571Ys1 c2571Ys1 = (C2571Ys1) ((InterfaceC0439Ef0) this.X);
                AbstractC5325kR2.a((EnumC7725u3) this.R, (EnumC7975v3) this.S, (EnumC3704dz0) this.T, (InterfaceC0543Ff0) this.U, (InterfaceC0439Ef0) this.P, c8073vR1, cr1, c2571Ys1, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Q | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.V;
                String str = (String) this.W;
                AbstractC9082zT2.a((String) this.R, (C2022Tl0) this.S, (C2022Tl0) this.T, (String) this.U, interfaceC0216Cb1, str, (String) this.X, (InterfaceC0439Ef0) this.P, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.Q | 1);
                C7818uQ0 c7818uQ0 = (C7818uQ0) ((InterfaceC0959Jf0) this.W);
                C8318wQ0 c8318wQ0 = (C8318wQ0) ((InterfaceC0543Ff0) this.U);
                C4523hF c4523hF = (C4523hF) ((InterfaceC1167Lf0) this.X);
                C80 c80 = (C80) ((InterfaceC0543Ff0) this.V);
                C8499x9.n((List) this.R, (Map) this.S, (List) this.T, (QP0) this.P, c7818uQ0, c8318wQ0, c4523hF, c80, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4726i3(String str, C2022Tl0 c2022Tl0, C2022Tl0 c2022Tl02, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, String str4, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.R = str;
        this.S = c2022Tl0;
        this.T = c2022Tl02;
        this.U = str2;
        this.V = interfaceC0216Cb1;
        this.W = str3;
        this.X = str4;
        this.P = interfaceC0439Ef0;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4726i3(List list, Map map, List list2, QP0 qp0, C7818uQ0 c7818uQ0, C8318wQ0 c8318wQ0, C4523hF c4523hF, C80 c80, int i) {
        super(2);
        this.R = list;
        this.S = map;
        this.T = list2;
        this.P = qp0;
        this.W = c7818uQ0;
        this.U = c8318wQ0;
        this.X = c4523hF;
        this.V = c80;
        this.Q = i;
    }
}
