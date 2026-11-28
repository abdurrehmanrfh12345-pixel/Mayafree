package defpackage;

/* renamed from: Gn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0681Gn2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0993Jn2 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0681Gn2(C0993Jn2 c0993Jn2, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = c0993Jn2;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                this.Q.setValue(bool);
                AbstractC4244g8.p(this.P.b, "voice_check", booleanValue);
                return C0589Fq2.a;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue2 = bool2.booleanValue();
                this.Q.setValue(bool2);
                AbstractC4244g8.p(this.P.b, "open_disarm", booleanValue2);
                return C0589Fq2.a;
            case 2:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue3 = bool3.booleanValue();
                this.Q.setValue(bool3);
                AbstractC4244g8.p(this.P.b, "warn_first", booleanValue3);
                return C0589Fq2.a;
            case 3:
                Boolean bool4 = (Boolean) obj;
                boolean booleanValue4 = bool4.booleanValue();
                this.Q.setValue(bool4);
                AbstractC4244g8.p(this.P.b, "relock", booleanValue4);
                return C0589Fq2.a;
            case 4:
                Boolean bool5 = (Boolean) obj;
                boolean booleanValue5 = bool5.booleanValue();
                this.Q.setValue(bool5);
                AbstractC4244g8.p(this.P.b, "torch", booleanValue5);
                return C0589Fq2.a;
            case 5:
                Boolean bool6 = (Boolean) obj;
                boolean booleanValue6 = bool6.booleanValue();
                this.Q.setValue(bool6);
                AbstractC4244g8.p(this.P.b, "alert_contacts", booleanValue6);
                return C0589Fq2.a;
            case 6:
                Boolean bool7 = (Boolean) obj;
                boolean booleanValue7 = bool7.booleanValue();
                this.Q.setValue(bool7);
                AbstractC4244g8.p(this.P.b, "unplug", booleanValue7);
                return C0589Fq2.a;
            default:
                Boolean bool8 = (Boolean) obj;
                boolean booleanValue8 = bool8.booleanValue();
                this.Q.setValue(bool8);
                AbstractC4244g8.p(this.P.b, "stealth", booleanValue8);
                return C0589Fq2.a;
        }
    }
}
