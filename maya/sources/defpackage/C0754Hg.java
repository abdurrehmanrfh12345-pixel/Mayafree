package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: Hg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0754Hg extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0543Ff0 S;
    public final /* synthetic */ int T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0754Hg(C2313Wg c2313Wg, String str, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, int i) {
        super(2);
        this.U = c2313Wg;
        this.V = str;
        this.P = z;
        this.S = interfaceC0543Ff0;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0439Ef02;
        this.W = interfaceC0439Ef03;
        this.X = interfaceC0439Ef04;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.W;
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) this.X;
                FT2.d((C2313Wg) this.U, (String) this.V, this.P, this.S, this.Q, this.R, interfaceC0439Ef0, interfaceC0439Ef02, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                ArrayList arrayList = (ArrayList) ((List) this.W);
                C8036vI0 c8036vI0 = (C8036vI0) this.S;
                C8499x9.f((C4757iA2) this.U, (U42) this.V, arrayList, this.P, (QP0) this.X, this.Q, this.R, c8036vI0, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0754Hg(C4757iA2 c4757iA2, U42 u42, ArrayList arrayList, boolean z, QP0 qp0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, C8036vI0 c8036vI0, int i) {
        super(2);
        this.U = c4757iA2;
        this.V = u42;
        this.W = arrayList;
        this.P = z;
        this.X = qp0;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0439Ef02;
        this.S = c8036vI0;
        this.T = i;
    }
}
