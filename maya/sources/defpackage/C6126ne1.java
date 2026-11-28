package defpackage;

import java.util.Map;

/* renamed from: ne1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6126ne1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6126ne1(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.O = i2;
        this.R = obj;
        this.P = obj2;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC8375we1.d((AbstractC2054Tt0) this.R, (InterfaceC0439Ef0) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 1:
                int h = LU2.h(this.Q | 1);
                AbstractC5313kO2.b((C5137jh1) this.R, (C5982n41) ((InterfaceC0439Ef0) this.P), to, h);
                return C0589Fq2.a;
            case 2:
                AbstractC3312cP2.b((C5908mm1) this.R, (InterfaceC0439Ef0) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 3:
                AbstractC3312cP2.d((C6408om1) this.R, (InterfaceC0543Ff0) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 4:
                int h2 = LU2.h(this.Q | 1);
                AbstractC1303Mn1.f((EnumC1719Qn1) this.R, (F3) ((InterfaceC0543Ff0) this.P), to, h2);
                return C0589Fq2.a;
            case 5:
                AbstractC7074rR2.l((C2887ai2) this.R, (InterfaceC0439Ef0) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 6:
                AbstractC0808Ht1.a((EnumC1463Ob1) this.R, (InterfaceC0216Cb1) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 7:
                int h3 = LU2.h(this.Q | 1);
                AbstractC2842aX1.e((String) this.R, (C5802mM) ((InterfaceC0959Jf0) this.P), to, h3);
                return C0589Fq2.a;
            case 8:
                AbstractC7106rZ2.i((C5802mM) ((InterfaceC1063Kf0) this.R), (C5802mM) ((InterfaceC1063Kf0) this.P), to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 9:
                AbstractC4716i03.c((C8728y32) this.R, (A42) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 10:
                int h4 = LU2.h(this.Q | 1);
                AbstractC4716i03.d((C8728y32) this.R, (GU0) ((InterfaceC0439Ef0) this.P), to, h4);
                return C0589Fq2.a;
            case 11:
                int h5 = LU2.h(this.Q | 1);
                AbstractC3376cf2.d((C5802mM) ((InterfaceC0959Jf0) this.R), (InterfaceC0959Jf0) this.P, to, h5);
                return C0589Fq2.a;
            case 12:
                HJ2.e((String) this.R, (C6655pl2) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                AbstractC2020Tk2.a((C6655pl2) this.R, (InterfaceC0959Jf0) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                int h6 = LU2.h(this.Q | 1);
                HP2.e((C0889In2) this.R, (Q7) ((InterfaceC0543Ff0) this.P), to, h6);
                return C0589Fq2.a;
            case 15:
                ((C1620Po2) this.R).a(this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case 16:
                RS2.c((EnumC4208fz2) this.R, (InterfaceC0216Cb1) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                AbstractC6519pD2.a((C6422oq) this.R, (AbstractC8171vq) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                int h7 = LU2.h(this.Q | 1);
                AbstractC6519pD2.b((C4109fb) this.R, (C5241k62) ((InterfaceC0439Ef0) this.P), to, h7);
                return C0589Fq2.a;
            default:
                AbstractC6519pD2.c((AbstractC7171rq) this.R, (Map) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
        }
    }
}
