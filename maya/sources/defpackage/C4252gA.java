package defpackage;

/* renamed from: gA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4252gA extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ String S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ int U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4252gA(boolean z, int i, int i2, int i3, int i4, boolean z2, String str, String str2) {
        super(2);
        this.O = str;
        this.P = i;
        this.Q = i2;
        this.R = z;
        this.S = str2;
        this.T = z2;
        this.U = i3;
        this.V = i4;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.U | 1);
        String str = this.S;
        boolean z = this.T;
        SY2.a(this.O, this.P, this.Q, this.R, str, z, (TO) obj, h, this.V);
        return C0589Fq2.a;
    }
}
