package defpackage;

/* renamed from: du, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3683du extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3683du(int i, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(1);
        this.O = i;
        this.P = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i;
        switch (this.O) {
            case 0:
                WD0 wd0 = (WD0) obj;
                this.P.l(wd0);
                wd0.b();
                return C0589Fq2.a;
            case 1:
                return new C5218k10((EnumC5469l10) obj, this.P);
            case 2:
                long j = ((C0411Dy0) obj).a;
                return new C0411Dy0(OX2.a((int) (j >> 32), ((Number) this.P.l(Integer.valueOf((int) (j & 4294967295L)))).intValue()));
            case 3:
                long j2 = ((C0411Dy0) obj).a;
                return new C0411Dy0(OX2.a((int) (j2 >> 32), ((Number) this.P.l(Integer.valueOf((int) (j2 & 4294967295L)))).intValue()));
            case 4:
                return new C8454wy0(MX2.a(0, ((Number) this.P.l(Integer.valueOf((int) (((C0411Dy0) obj).a & 4294967295L)))).intValue()));
            case 5:
                return new C8454wy0(MX2.a(0, ((Number) this.P.l(Integer.valueOf((int) (((C0411Dy0) obj).a & 4294967295L)))).intValue()));
            case 6:
                Z42 z42 = (Z42) obj;
                synchronized (AbstractC2731a52.b) {
                    i = AbstractC2731a52.d;
                    AbstractC2731a52.d = i + 1;
                }
                return new LE1(i, z42, this.P);
            case 7:
                return this.P.l(Long.valueOf(((Number) obj).longValue() / 1000000));
            case 8:
                this.P.l(Integer.valueOf((int) ((Number) obj).floatValue()));
                return C0589Fq2.a;
            case 9:
                this.P.l(Integer.valueOf(AbstractC4078fT0.e(((Number) obj).floatValue() / 10.0f) * 10));
                return C0589Fq2.a;
            case 10:
                this.P.l(Integer.valueOf((int) ((Number) obj).floatValue()));
                return C0589Fq2.a;
            case 11:
                return Boolean.valueOf(!((Boolean) this.P.l(((C3522dF1) obj).a)).booleanValue());
            case 12:
                C3522dF1 c3522dF1 = (C3522dF1) obj;
                return "- (" + this.P.l(Long.valueOf(c3522dF1.b)) + (TX2.b(c3522dF1.c, "doc") ? ", document" : "") + ") " + c3522dF1.a;
            case TYPE_UINT32_VALUE:
                V42 v42 = (V42) this.P.l((Z42) obj);
                synchronized (AbstractC2731a52.b) {
                    AbstractC2731a52.c = AbstractC2731a52.c.i(v42.d());
                }
                return v42;
            case TYPE_ENUM_VALUE:
                return this.P.l(Long.valueOf(((Number) obj).longValue()));
            default:
                return (CharSequence) this.P.l((String) obj);
        }
    }
}
