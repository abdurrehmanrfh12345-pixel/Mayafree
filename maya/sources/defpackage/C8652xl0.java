package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: xl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8652xl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8652xl0(C5802mM c5802mM, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, boolean z, R81 r81, InterfaceC8669xp1 interfaceC8669xp1, C7121rd1 c7121rd1, int i) {
        super(2);
        this.T = c5802mM;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
        this.U = interfaceC0959Jf0;
        this.V = interfaceC0959Jf02;
        this.R = z;
        this.W = r81;
        this.X = interfaceC8669xp1;
        this.Y = c7121rd1;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                String str = (String) this.W;
                C6035nH2.h((ArrayList) ((List) this.T), (String) this.U, (InterfaceC0543Ff0) this.Y, (String) this.V, this.P, this.Q, str, (String) this.X, this.R, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                R81 r81 = (R81) this.W;
                W81.b((C5802mM) ((InterfaceC0959Jf0) this.T), this.P, this.Q, (InterfaceC0959Jf0) this.U, (InterfaceC0959Jf0) this.V, this.R, r81, (InterfaceC8669xp1) this.X, (C7121rd1) this.Y, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.S | 1);
                InterfaceC5352kY1 interfaceC5352kY1 = (InterfaceC5352kY1) this.W;
                AbstractC8629xf1.d((C5802mM) ((InterfaceC0959Jf0) this.T), this.R, this.P, this.Q, (InterfaceC0959Jf0) this.U, (InterfaceC0959Jf0) this.V, interfaceC5352kY1, (BV) this.X, (C7121rd1) this.Y, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8652xl0(C5802mM c5802mM, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC5352kY1 interfaceC5352kY1, BV bv, C7121rd1 c7121rd1, int i) {
        super(2);
        this.T = c5802mM;
        this.R = z;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
        this.U = interfaceC0959Jf0;
        this.V = interfaceC0959Jf02;
        this.W = interfaceC5352kY1;
        this.X = bv;
        this.Y = c7121rd1;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8652xl0(ArrayList arrayList, String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, String str3, String str4, boolean z, int i) {
        super(2);
        this.T = arrayList;
        this.U = str;
        this.Y = interfaceC0543Ff0;
        this.V = str2;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
        this.W = str3;
        this.X = str4;
        this.R = z;
        this.S = i;
    }
}
