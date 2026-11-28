package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: kF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5274kF extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5274kF(String str, int i, ArrayList arrayList, int i2, boolean z, boolean z2, InterfaceC0959Jf0 interfaceC0959Jf0, int i3, int i4) {
        super(2);
        this.O = str;
        this.P = i;
        this.Q = arrayList;
        this.R = i2;
        this.S = z;
        this.T = z2;
        this.U = interfaceC0959Jf0;
        this.V = i3;
        this.W = i4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        boolean z = this.T;
        ArrayList arrayList = (ArrayList) this.Q;
        GZ2.g(this.O, this.P, arrayList, this.R, this.S, z, this.U, (TO) obj, h, this.W);
        return C0589Fq2.a;
    }
}
