package defpackage;

/* renamed from: i62, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4741i62 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3737e62 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4741i62(int i, InterfaceC1367Nd1 interfaceC1367Nd1, C3737e62 c3737e62) {
        super(1);
        this.O = i;
        this.P = c3737e62;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                String str = (String) obj;
                this.Q.setValue(str);
                this.P.a.edit().putString("handle", AbstractC1564Pa2.s0(str).toString()).apply();
                return C0589Fq2.a;
            case 1:
                String str2 = (String) obj;
                this.Q.setValue(str2);
                this.P.a.edit().putString("caption_tone", AbstractC1564Pa2.s0(str2).toString()).apply();
                return C0589Fq2.a;
            default:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                this.Q.setValue(bool);
                AbstractC4244g8.p(this.P.a, "daily_auto", booleanValue);
                return C0589Fq2.a;
        }
    }
}
