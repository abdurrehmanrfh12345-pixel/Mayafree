package defpackage;

import java.util.List;

/* renamed from: Cg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0235Cg0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ List P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0235Cg0(String str, List list, String str2, String str3, boolean z, boolean z2, long j, int i) {
        super(2);
        this.O = str;
        this.P = list;
        this.Q = str2;
        this.R = str3;
        this.S = z;
        this.T = z2;
        this.U = j;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        String str = this.R;
        boolean z = this.S;
        LR2.d(this.O, this.P, this.Q, str, z, this.T, this.U, (TO) obj, h);
        return C0589Fq2.a;
    }
}
