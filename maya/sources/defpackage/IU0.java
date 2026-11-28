package defpackage;

/* loaded from: classes.dex */
public final class IU0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5129jf1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IU0(C2401Xc c2401Xc, C5129jf1 c5129jf1) {
        super(1);
        this.O = 0;
        this.P = c5129jf1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r3.equals("ludo") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0064, code lost:
    
        if (r3.equals("snakes") == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006d, code lost:
    
        if (r3.equals("carrom") == false) goto L27;
     */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        String str;
        switch (this.O) {
            case 0:
                String str2 = (String) obj;
                int hashCode = str2.hashCode();
                if (hashCode == -1367590532) {
                    str = "carrom";
                    break;
                } else if (hashCode == -898031821) {
                    str = "snakes";
                    break;
                } else {
                    if (hashCode == 3333076) {
                        str = "ludo";
                        break;
                    }
                    str = "chess";
                }
                try {
                    this.P.i(ZR0.Z, str);
                } catch (Throwable unused) {
                }
                return C0589Fq2.a;
            case 1:
                try {
                    this.P.i(ZR0.c0, (String) obj);
                } catch (Throwable unused2) {
                }
                return C0589Fq2.a;
            case 2:
                return Boolean.valueOf(!this.P.m.containsKey(Integer.valueOf(((AbstractC3876ef1) obj).T)));
            default:
                return Boolean.valueOf(!this.P.m.containsKey(Integer.valueOf(((AbstractC3876ef1) obj).T)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IU0(C5129jf1 c5129jf1, int i) {
        super(1);
        this.O = i;
        this.P = c5129jf1;
    }
}
