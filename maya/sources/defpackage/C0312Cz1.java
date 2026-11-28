package defpackage;

/* renamed from: Cz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0312Cz1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0312Cz1(String str, int i, boolean z, boolean z2, int i2) {
        super(2);
        this.O = str;
        this.P = i;
        this.Q = z;
        this.R = z2;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.S | 1);
        boolean z = this.Q;
        boolean z2 = this.R;
        VS2.f(this.O, this.P, z, z2, (TO) obj, h);
        return C0589Fq2.a;
    }
}
