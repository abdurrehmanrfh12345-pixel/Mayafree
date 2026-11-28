package defpackage;

/* renamed from: mT1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5832mT1 {
    public String a;
    public long b;
    public String c;
    public long d = -4611686018427387904L;
    public boolean e;

    public final String a(InterfaceC3828eT1 interfaceC3828eT1, long j) {
        String str;
        if (!(interfaceC3828eT1 instanceof C2826aT1)) {
            if (interfaceC3828eT1 instanceof C3077bT1) {
                if (this.e) {
                    return null;
                }
                this.e = true;
                if (j - this.d < 2500) {
                    return null;
                }
                this.c = "bas aise hi ruko";
                this.d = j;
                return "bas aise hi ruko";
            }
            if (!(interfaceC3828eT1 instanceof C3578dT1)) {
                if (interfaceC3828eT1.equals(C3327cT1.a)) {
                    return null;
                }
                throw new RuntimeException();
            }
            if (TX2.b(this.c, "perfect, smile!")) {
                return null;
            }
            this.c = "perfect, smile!";
            this.d = j;
            return "perfect, smile!";
        }
        this.e = false;
        switch (((C2826aT1) interfaceC3828eT1).a.ordinal()) {
            case 0:
                str = "chehra nahi dikh raha, camera ki taraf dekho";
                break;
            case 1:
                str = "roshni kam hai, light ki taraf mudo";
                break;
            case 2:
                str = "thoda paas aao";
                break;
            case 3:
                str = "thoda door jao";
                break;
            case 4:
                str = "chehra thoda upar";
                break;
            case 5:
                str = "chehra thoda neeche";
                break;
            case 6:
                str = "chehra beech me lao";
                break;
            case 7:
                str = "seedha camera me dekho";
                break;
            case 8:
                str = "sir seedha karo";
                break;
            default:
                throw new RuntimeException();
        }
        if (!str.equals(this.a)) {
            this.a = str;
            this.b = j;
            return null;
        }
        if (j - this.b < 600) {
            return null;
        }
        if ((str.equals(this.c) && j - this.d < 6000) || j - this.d < 2500) {
            return null;
        }
        this.c = str;
        this.d = j;
        return str;
    }
}
