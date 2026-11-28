package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: pO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6561pO0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C8060vO0 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Set S;
    public final /* synthetic */ Set T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6561pO0(C8060vO0 c8060vO0, int i, ArrayList arrayList, int i2, Set set, Set set2, int i3, int i4) {
        super(2);
        this.O = c8060vO0;
        this.P = i;
        this.Q = arrayList;
        this.R = i2;
        this.S = set;
        this.T = set2;
        this.U = i3;
        this.V = i4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.U | 1);
        int i = this.V;
        ArrayList arrayList = (ArrayList) this.Q;
        AbstractC5967n03.b(this.O, this.P, arrayList, this.R, this.S, this.T, (TO) obj, h, i);
        return C0589Fq2.a;
    }
}
