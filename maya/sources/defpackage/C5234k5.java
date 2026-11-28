package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;

/* renamed from: k5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5234k5 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5234k5(Object obj, int i, int i2) {
        super(2);
        this.O = i2;
        this.Q = obj;
        this.P = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.P | 1);
                AbstractC8324wR2.b((EnumC7733u5) this.Q, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.P | 1);
                BrowserActivity.o((BrowserActivity) this.Q, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.P | 1);
                GZ2.a((C8015vD) this.Q, (TO) obj, h3);
                return C0589Fq2.a;
            case 3:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.P | 1);
                ((LO) this.Q).a(h4, (TO) obj);
                return C0589Fq2.a;
            case 4:
                ((Number) obj2).intValue();
                int h5 = LU2.h(this.P | 1);
                AbstractC1417Nq.c((C8900yk2) this.Q, (TO) obj, h5);
                return C0589Fq2.a;
            case 5:
                ((Number) obj2).intValue();
                int h6 = LU2.h(this.P | 1);
                GJ2.a((C3846eY) this.Q, (TO) obj, h6);
                return C0589Fq2.a;
            case 6:
                ((Number) obj2).intValue();
                int h7 = LU2.h(this.P | 1);
                ((C3345cY) this.Q).a(h7, (TO) obj);
                return C0589Fq2.a;
            case 7:
                ((Number) obj2).intValue();
                int h8 = LU2.h(this.P | 1);
                AbstractC6996r80.c((SL0) this.Q, (TO) obj, h8);
                return C0589Fq2.a;
            case 8:
                ((Number) obj2).intValue();
                int h9 = LU2.h(this.P | 1);
                ((C0767Hj0) this.Q).o(h9, (TO) obj);
                return C0589Fq2.a;
            case 9:
                ((Number) obj2).intValue();
                int h10 = LU2.h(this.P | 1);
                ((C3696dx0) this.Q).a(h10, (TO) obj);
                return C0589Fq2.a;
            case 10:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    C3874ef c3874ef = ((C8520xE0) this.Q).b.b;
                    int i = this.P;
                    C2698Zy0 h11 = c3874ef.h(i);
                    ((C7770uE0) h11.c).d.q(C9020zE0.a, Integer.valueOf(i - h11.a), to, 6);
                }
                return C0589Fq2.a;
            case 11:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AF0 af0 = (AF0) this.Q;
                    C3874ef c3874ef2 = af0.b.a;
                    int i2 = this.P;
                    C2698Zy0 h12 = c3874ef2.h(i2);
                    int i3 = i2 - h12.a;
                    ((C8774yF0) h12.c).c.q(af0.c, Integer.valueOf(i3), to2, 0);
                }
                return C0589Fq2.a;
            case 12:
                ((Number) obj2).intValue();
                int h13 = LU2.h(this.P | 1);
                C8499x9.h((Map) this.Q, (TO) obj, h13);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                int h14 = LU2.h(this.P | 1);
                C8499x9.c((C7634tg2) this.Q, (TO) obj, h14);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                int h15 = LU2.h(this.P | 1);
                C8499x9.e((EnumC3666dp2) this.Q, (TO) obj, h15);
                return C0589Fq2.a;
            case 15:
                ((Number) obj2).intValue();
                int h16 = LU2.h(this.P | 1);
                ((C2083Ua1) this.Q).a(h16, (TO) obj);
                return C0589Fq2.a;
            case 16:
                ((Number) obj2).intValue();
                int h17 = LU2.h(this.P | 1);
                AbstractC3940ev1.g((EnumC2267Vu1) this.Q, (TO) obj, h17);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                int h18 = LU2.h(this.P | 1);
                YS2.b((C0204By1) this.Q, (TO) obj, h18);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                int h19 = LU2.h(this.P | 1);
                ((YA1) this.Q).a(h19, (TO) obj);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                int h20 = LU2.h(this.P | 1);
                ((C3150bl2) this.Q).a(h20, (TO) obj);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h21 = LU2.h(this.P | 1);
                AbstractC6519pD2.e((C6672pq) this.Q, (TO) obj, h21);
                return C0589Fq2.a;
        }
    }
}
