package defpackage;

/* loaded from: classes.dex */
public abstract class PD1 {
    public final UF0 a;

    public PD1(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.a = new UF0(interfaceC0439Ef0);
    }

    public abstract SD1 a(Object obj);

    public InterfaceC6687pt2 b() {
        return this.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0032, code lost:
    
        if (r0 != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0034, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0041, code lost:
    
        if (r0 == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC6687pt2 c(SD1 sd1, InterfaceC6687pt2 interfaceC6687pt2) {
        C3218c20 c3218c20;
        InterfaceC6687pt2 c3607da2;
        C3218c20 c3218c202 = null;
        if (interfaceC6687pt2 instanceof C3218c20) {
            if (sd1.d) {
                c3218c202 = (C3218c20) interfaceC6687pt2;
                c3218c202.a.setValue(sd1.a());
            }
        } else if (interfaceC6687pt2 instanceof C3607da2) {
            if ((sd1.b || sd1.e != null) && !sd1.d) {
                C3607da2 c3607da22 = (C3607da2) interfaceC6687pt2;
                boolean b = TX2.b(sd1.a(), c3607da22.a);
                c3218c20 = c3607da22;
            }
        } else if (interfaceC6687pt2 instanceof C4312gP) {
            sd1.getClass();
            C4312gP c4312gP = (C4312gP) interfaceC6687pt2;
            InterfaceC0543Ff0 interfaceC0543Ff0 = c4312gP.a;
            c3218c20 = c4312gP;
        }
        if (c3218c202 != null) {
            return c3218c202;
        }
        if (sd1.d) {
            InterfaceC4486h52 interfaceC4486h52 = sd1.c;
            if (interfaceC4486h52 == null) {
                interfaceC4486h52 = C7562tO2.d0;
            }
            c3607da2 = new C3218c20(AbstractC6217o03.g(sd1.e, interfaceC4486h52));
        } else {
            c3607da2 = new C3607da2(sd1.a());
        }
        return c3607da2;
    }
}
