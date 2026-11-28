package defpackage;

/* renamed from: gy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4455gy2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ IW1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4455gy2(IW1 iw1, boolean z, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = iw1;
        this.Q = z;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                HS2.a(this.P, this.Q, to, LU2.h(this.R | 1), this.S);
                return C0589Fq2.a;
            default:
                HS2.a(this.P, this.Q, to, LU2.h(this.R | 1), this.S);
                return C0589Fq2.a;
        }
    }
}
