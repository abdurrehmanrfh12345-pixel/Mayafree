package defpackage;

/* renamed from: x70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8492x70 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8492x70(int i, String str, int i2) {
        super(2);
        this.O = 1;
        this.P = i;
        this.R = str;
        this.Q = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC8992z70.h((I70) this.R, this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 1:
                AbstractC6603pY2.c(this.P, (String) this.R, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            default:
                AbstractC1073Kh2.e((C6655pl2) this.R, to, LU2.h(this.P | 1), this.Q);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8492x70(Object obj, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.R = obj;
        this.P = i;
        this.Q = i2;
    }
}
