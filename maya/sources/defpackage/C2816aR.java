package defpackage;

import java.util.List;

/* renamed from: aR, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2816aR extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2816aR(Y8 y8, List list, boolean z, boolean z2, int i) {
        super(2);
        this.S = y8;
        this.T = list;
        this.P = z;
        this.Q = z2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.R | 1);
                boolean z = this.Q;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.T;
                K03.b((C3067bR) this.S, this.P, z, interfaceC0439Ef0, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.R | 1);
                boolean z2 = this.P;
                boolean z3 = this.Q;
                C8499x9.g((Y8) this.S, (List) this.T, z2, z3, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2816aR(C3067bR c3067bR, boolean z, boolean z2, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.S = c3067bR;
        this.P = z;
        this.Q = z2;
        this.T = interfaceC0439Ef0;
        this.R = i;
    }
}
