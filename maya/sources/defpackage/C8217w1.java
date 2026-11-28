package defpackage;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;

/* renamed from: w1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8217w1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8217w1(int i, InterfaceC4022fF0 interfaceC4022fF0, Object obj) {
        super(2);
        this.O = 23;
        this.Q = interfaceC4022fF0;
        this.P = i;
        this.R = obj;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj3 = this.Q;
        Object obj4 = this.R;
        int i = this.P;
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                KQ2.e((EnumC6462p) obj3, (EnumC3958f) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 1:
                ((Number) obj2).intValue();
                AbstractC5325kR2.c((EnumC3704dz0) obj3, (InterfaceC0439Ef0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 2:
                ((Number) obj2).intValue();
                AbstractC8324wR2.a((EnumC7733u5) obj3, (InterfaceC0216Cb1) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 3:
                ((Number) obj2).intValue();
                AndroidCompositionLocals_androidKt.a((C4105fa) obj3, (InterfaceC0959Jf0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 4:
                ((Number) obj2).intValue();
                AbstractC0118Bd.a((C9119zd) obj3, (List) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 5:
                ((Number) obj2).intValue();
                JT2.d((EnumC7496t80) obj3, (InterfaceC0543Ff0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 6:
                ((Number) obj2).intValue();
                JT2.h((EnumC6882qg) obj3, (InterfaceC0543Ff0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 7:
                ((Number) obj2).intValue();
                int h = LU2.h(i | 1);
                Set set = BrowserActivity.p0;
                ((BrowserActivity) obj3).m((InterfaceC0439Ef0) obj4, (TO) obj, h);
                return c0589Fq2;
            case 8:
                ((Number) obj2).intValue();
                FY2.a((InterfaceC0216Cb1) obj3, (InterfaceC0543Ff0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 9:
                ((Number) obj2).intValue();
                SY2.b((LY1) obj3, (InterfaceC0216Cb1) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 10:
                ((Number) obj2).intValue();
                GZ2.c((C8765yD) obj3, (String) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 11:
                ((Number) obj2).intValue();
                GZ2.d((CD) obj3, (AD) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 12:
                ((Number) obj2).intValue();
                ((C5802mM) obj3).e(obj4, (TO) obj, LU2.h(i) | 1);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                SD1[] sd1Arr = (SD1[]) obj3;
                AbstractC8466x03.b((SD1[]) Arrays.copyOf(sd1Arr, sd1Arr.length), (InterfaceC0959Jf0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                AbstractC8466x03.a((SD1) obj3, (InterfaceC0959Jf0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 15:
                ((Number) obj2).intValue();
                ((C7325sS) obj3).a((C5826mS) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 16:
                ((Number) obj2).intValue();
                C8900yk2 c8900yk2 = (C8900yk2) obj3;
                AbstractC3717e13.b(c8900yk2, (C5802mM) ((InterfaceC0959Jf0) obj4), (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                C8827yS1 c8827yS1 = (C8827yS1) obj3;
                AbstractC3717e13.a(c8827yS1, (C5802mM) ((InterfaceC0959Jf0) obj4), (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                GJ2.b((C6986r52) ((List) obj3), (List) ((Collection) obj4), (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                BP2.a((InterfaceC0543Ff0) obj3, (InterfaceC0543Ff0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 20:
                ((Number) obj2).intValue();
                I90.a((InterfaceC0439Ef0) obj3, (InterfaceC0959Jf0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 21:
                ((Number) obj2).intValue();
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) obj3;
                AbstractC5833mT2.a(interfaceC0216Cb1, (C5802mM) ((InterfaceC1063Kf0) obj4), (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 22:
                ((Number) obj2).intValue();
                AbstractC0163Bo0.f((IA2) obj3, (EnumC1463Ob1) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 23:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    ((InterfaceC4022fF0) obj3).c(i, obj4, to, 0);
                }
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj2).intValue();
                PZ2.f((DK0) obj3, (InterfaceC0216Cb1) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 25:
                ((Number) obj2).intValue();
                QP0 qp0 = (QP0) obj3;
                C8499x9.a(qp0, (C7818uQ0) ((InterfaceC0959Jf0) obj4), (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 26:
                ((Number) obj2).intValue();
                C8499x9.l((EnumC2308We2) obj3, (InterfaceC0543Ff0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 27:
                ((Number) obj2).intValue();
                WR0.j((C7571tR) obj3, (InterfaceC0543Ff0) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            case 28:
                ((Number) obj2).intValue();
                AbstractC4839iV0.k((C0801Hr2) obj3, (String) obj4, (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
            default:
                ((Number) obj2).intValue();
                String str = (String) obj3;
                J03.b(str, (C6585pU0) ((InterfaceC0543Ff0) obj4), (TO) obj, LU2.h(i | 1));
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8217w1(Object obj, Object obj2, int i, int i2) {
        super(2);
        this.O = i2;
        this.Q = obj;
        this.R = obj2;
        this.P = i;
    }
}
