package defpackage;

/* renamed from: i42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4733i42 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3299cM1 P;
    public final /* synthetic */ C0204By1 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C0308Cy1 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4733i42(C3299cM1 c3299cM1, C0204By1 c0204By1, String str, C0308Cy1 c0308Cy1, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c3299cM1;
        this.Q = c0204By1;
        this.R = str;
        this.S = c0308Cy1;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                String str = this.R;
                C0308Cy1 c0308Cy1 = this.S;
                AbstractC2710a03.b(this.P, this.Q, str, c0308Cy1, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                String str2 = this.R;
                C0308Cy1 c0308Cy12 = this.S;
                AbstractC2710a03.b(this.P, this.Q, str2, c0308Cy12, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
