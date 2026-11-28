package defpackage;

/* renamed from: vG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8027vG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8027vG(int i, int i2, String str, boolean z) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = z;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                FG.a(LU2.h(this.R | 1), to, this.P, this.Q);
                return C0589Fq2.a;
            case 1:
                FG.f(LU2.h(this.R | 1), to, this.P, this.Q);
                return C0589Fq2.a;
            default:
                FU2.f(LU2.h(this.R | 1), to, this.P, this.Q);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8027vG(String str, int i, boolean z) {
        super(2);
        this.O = 2;
        this.Q = z;
        this.P = str;
        this.R = i;
    }
}
