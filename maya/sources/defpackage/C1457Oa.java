package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;

/* renamed from: Oa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1457Oa extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ List P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1457Oa(int i, List list) {
        super(1);
        this.O = i;
        this.P = list;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.O) {
            case 0:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                List list = this.P;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    AbstractC8443wv1.f(abstractC8443wv1, (AbstractC8693xv1) list.get(i), 0, 0);
                }
                return C0589Fq2.a;
            case 1:
                AbstractC8443wv1 abstractC8443wv12 = (AbstractC8443wv1) obj;
                List list2 = this.P;
                int l = TK.l(list2);
                if (l >= 0) {
                    int i2 = 0;
                    while (true) {
                        AbstractC8443wv1.f(abstractC8443wv12, (AbstractC8693xv1) list2.get(i2), 0, 0);
                        if (i2 != l) {
                            i2++;
                        }
                    }
                }
                return C0589Fq2.a;
            case 2:
                AbstractC8443wv1 abstractC8443wv13 = (AbstractC8443wv1) obj;
                List list3 = this.P;
                int size2 = list3.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    AbstractC8443wv1.d(abstractC8443wv13, (AbstractC8693xv1) list3.get(i3), 0, 0);
                }
                return C0589Fq2.a;
            case 3:
                AbstractC8443wv1 abstractC8443wv14 = (AbstractC8443wv1) obj;
                List list4 = this.P;
                int size3 = list4.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    AbstractC8443wv1.f(abstractC8443wv14, (AbstractC8693xv1) list4.get(i4), 0, 0);
                }
                return C0589Fq2.a;
            case 4:
                return Long.valueOf(((C8679xs) this.P.get(((Number) obj).intValue())).a);
            case 5:
                this.P.get(((Number) obj).intValue());
                return null;
            case 6:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float b = C5716m02.b(interfaceC2712a10.d());
                int i5 = 0;
                for (Object obj4 : this.P) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        TK.s();
                        throw null;
                    }
                    C1779Rc1.r(interfaceC2712a10, ((Number) obj4).intValue(), HO2.a(i5 * b * 0.6f, 0.0f), b, 0.0f, 0.0f, 0.0f, 0.0f, 240);
                    i5 = i6;
                }
                return C0589Fq2.a;
            case 7:
                C3067bR c3067bR = (C3067bR) this.P.get(((Number) obj).intValue());
                return c3067bR.a + c3067bR.b;
            case 8:
                this.P.get(((Number) obj).intValue());
                return null;
            case 9:
                return Boolean.valueOf(this.P.contains((String) obj));
            case 10:
                return ((C1381Nh) this.P.get(((Number) obj).intValue())).a;
            case 11:
                this.P.get(((Number) obj).intValue());
                return null;
            case 12:
                int intValue = ((Number) obj).intValue();
                return (intValue + 1) + ": " + this.P.get(intValue);
            case TYPE_UINT32_VALUE:
                int intValue2 = ((Number) obj).intValue();
                return intValue2 + ": " + this.P.get(intValue2 - 1);
            case TYPE_ENUM_VALUE:
                int intValue3 = ((Number) obj).intValue();
                return intValue3 + ": " + this.P.get(intValue3 - 1);
            case 15:
                List list5 = this.P;
                int size4 = list5.size();
                for (int i7 = 0; i7 < size4; i7++) {
                    ((InterfaceC0543Ff0) list5.get(i7)).l(obj);
                }
                return C0589Fq2.a;
            case 16:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                long j = C0651Gg0.M;
                AbstractC4833iT2.i(interfaceC2712a102, 1.0f, 1.0f, 76.0f, 76.0f, 8.0f, j);
                AbstractC4833iT2.i(interfaceC2712a102, 4.0f, 4.0f, 28.0f, 28.0f, 5.0f, C0651Gg0.D);
                AbstractC4833iT2.i(interfaceC2712a102, 46.0f, 4.0f, 28.0f, 28.0f, 5.0f, C0651Gg0.E);
                AbstractC4833iT2.i(interfaceC2712a102, 4.0f, 46.0f, 28.0f, 28.0f, 5.0f, C0651Gg0.F);
                AbstractC4833iT2.i(interfaceC2712a102, 46.0f, 46.0f, 28.0f, 28.0f, 5.0f, C0651Gg0.G);
                AbstractC4833iT2.k(interfaceC2712a102, 18.0f, 18.0f, 6.0f, j);
                AbstractC4833iT2.k(interfaceC2712a102, 60.0f, 18.0f, 6.0f, j);
                AbstractC4833iT2.k(interfaceC2712a102, 18.0f, 60.0f, 6.0f, j);
                AbstractC4833iT2.k(interfaceC2712a102, 60.0f, 60.0f, 6.0f, j);
                for (C1727Qp1 c1727Qp1 : this.P) {
                    InterfaceC2712a10.O(interfaceC2712a102, (InterfaceC5424kq1) c1727Qp1.N, ((ZK) c1727Qp1.O).a, null, 60);
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                this.P.get(((Number) obj).intValue());
                return null;
            case TYPE_SINT64_VALUE:
                return ((C3899el0) this.P.get(((Number) obj).intValue())).a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P.get(((Number) obj).intValue());
                return null;
            case 20:
                return Boolean.valueOf(TX2.b(((C1922Sm0) obj).a, this.P));
            case 21:
                this.P.get(((Number) obj).intValue());
                return null;
            case 22:
                return (CharSequence) this.P.get(((Number) obj).intValue());
            case 23:
                return Long.valueOf(((VF0) ((C1727Qp1) this.P.get(((Number) obj).intValue())).N).a);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                this.P.get(((Number) obj).intValue());
                return null;
            case 25:
                int intValue4 = ((Number) obj).intValue();
                if (intValue4 >= 0) {
                    List list6 = this.P;
                    if (intValue4 <= TK.l(list6)) {
                        obj2 = list6.get(intValue4);
                        return (CharSequence) obj2;
                    }
                }
                obj2 = "?";
                return (CharSequence) obj2;
            case 26:
                int intValue5 = ((Number) obj).intValue();
                if (intValue5 >= 0) {
                    List list7 = this.P;
                    if (intValue5 <= TK.l(list7)) {
                        obj3 = list7.get(intValue5);
                        return (CharSequence) obj3;
                    }
                }
                obj3 = "?";
                return (CharSequence) obj3;
            case 27:
                return YG0.s0.l(this.P.get(((Number) obj).intValue()));
            case 28:
                this.P.get(((Number) obj).intValue());
                return null;
            default:
                return Long.valueOf(((C7571tR) this.P.get(((Number) obj).intValue())).a);
        }
    }
}
