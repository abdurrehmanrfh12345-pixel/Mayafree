package defpackage;

import android.view.View;
import androidx.compose.ui.viewinterop.a;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class B1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(X7 x7, C3233c6 c3233c6, int i) {
        super(2);
        this.O = 3;
        P31 p31 = P31.U;
        this.R = x7;
        this.P = c3233c6;
        this.Q = i;
        this.S = p31;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.Q | 1);
                NQ2.a((InterfaceC9036zI0) this.R, (InterfaceC0543Ff0) this.S, (InterfaceC0439Ef0) this.P, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.Q | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.P;
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) this.S;
                AbstractC5325kR2.f((EnumC7975v3) this.R, interfaceC0439Ef0, interfaceC0439Ef02, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.Q | 1);
                AbstractC7074rR2.u((String) this.R, (F3) ((InterfaceC0543Ff0) this.S), (InterfaceC0543Ff0) this.P, (TO) obj, h3);
                return C0589Fq2.a;
            case 3:
                String str = (String) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                boolean z = ((C3233c6) this.P).e;
                X7 x7 = (X7) this.R;
                boolean b = x7.b();
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.S;
                if (!b) {
                    return new O7(x7.a.b, x7.b, str, z, this.Q, booleanValue, null, null, 15000L, interfaceC0543Ff0, 192);
                }
                return new O7(C1543Ov1.f(), "", str, z, 0, false, C1543Ov1.a, Collections.singletonMap("X-Maya-Purpose", "brain"), 15000L, interfaceC0543Ff0, 48);
            case 4:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.Q | 1);
                InterfaceC9141zi1 interfaceC9141zi1 = (InterfaceC9141zi1) this.R;
                C5802mM c5802mM = (C5802mM) ((InterfaceC0959Jf0) this.P);
                VS2.c(interfaceC9141zi1, (P8) this.S, c5802mM, (TO) obj, h4);
                return C0589Fq2.a;
            case 5:
                ((Number) obj2).intValue();
                int h5 = LU2.h(this.Q | 1);
                InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) this.P;
                a.a((InterfaceC0543Ff0) this.S, (InterfaceC0216Cb1) this.R, interfaceC0543Ff02, (TO) obj, h5);
                return C0589Fq2.a;
            case 6:
                ((Number) obj2).intValue();
                int h6 = LU2.h(this.Q | 1);
                ZT2.a((C6819qQ0) ((InterfaceC0439Ef0) this.P), (C6819qQ0) ((InterfaceC0439Ef0) this.R), (InterfaceC0216Cb1) this.S, (TO) obj, h6);
                return C0589Fq2.a;
            case 7:
                ((Number) obj2).intValue();
                int h7 = LU2.h(this.Q | 1);
                C8147vk c8147vk = (C8147vk) this.S;
                AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) this.P;
                FU2.g((C6648pk) this.R, c8147vk, abstractC3925er2, (TO) obj, h7);
                return C0589Fq2.a;
            case 8:
                ((Number) obj2).intValue();
                int h8 = LU2.h(this.Q | 1);
                C8970z12 c8970z12 = (C8970z12) this.R;
                C6246o8 c6246o8 = (C6246o8) ((InterfaceC0439Ef0) this.S);
                AbstractC4925ir.d(c8970z12, (InterfaceC0439Ef0) this.P, c6246o8, (TO) obj, h8);
                return C0589Fq2.a;
            case 9:
                ((Number) obj2).intValue();
                int h9 = LU2.h(this.Q | 1);
                String str2 = (String) this.S;
                InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) this.P;
                AbstractC3102bZ2.b((EnumC2999bA) this.R, str2, interfaceC0959Jf0, (TO) obj, h9);
                return C0589Fq2.a;
            case 10:
                ((Number) obj2).intValue();
                int h10 = LU2.h(this.Q | 1);
                InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) this.P;
                InterfaceC0439Ef0 interfaceC0439Ef04 = (InterfaceC0439Ef0) this.S;
                GZ2.n((C9015zD) this.R, interfaceC0439Ef03, interfaceC0439Ef04, (TO) obj, h10);
                return C0589Fq2.a;
            case 11:
                ((Number) obj2).intValue();
                int h11 = LU2.h(this.Q | 1);
                InterfaceC0439Ef0 interfaceC0439Ef05 = (InterfaceC0439Ef0) this.P;
                InterfaceC1167Lf0 interfaceC1167Lf0 = (InterfaceC1167Lf0) this.S;
                GZ2.f((C5770mE) this.R, interfaceC0439Ef05, interfaceC1167Lf0, (TO) obj, h11);
                return C0589Fq2.a;
            case 12:
                ((Number) obj2).intValue();
                int h12 = LU2.h(this.Q | 1);
                InterfaceC0439Ef0 interfaceC0439Ef06 = (InterfaceC0439Ef0) this.P;
                InterfaceC0439Ef0 interfaceC0439Ef07 = (InterfaceC0439Ef0) this.S;
                GZ2.j((CD) this.R, interfaceC0439Ef06, interfaceC0439Ef07, (TO) obj, h12);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                ((Number) obj2).intValue();
                int h13 = LU2.h(this.Q) | 1;
                Object obj3 = this.S;
                Object obj4 = this.P;
                ((C5802mM) this.R).f(obj3, obj4, (TO) obj, h13);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                int h14 = LU2.h(this.Q | 1);
                C8115vc c8115vc = (C8115vc) this.S;
                InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) this.P;
                AbstractC3560dP.a((InterfaceC1723Qo1) this.R, c8115vc, interfaceC0959Jf02, (TO) obj, h14);
                return C0589Fq2.a;
            case 15:
                ((Number) obj2).intValue();
                int h15 = LU2.h(this.Q | 1);
                ZP zp = (ZP) this.S;
                InterfaceC0439Ef0 interfaceC0439Ef08 = (InterfaceC0439Ef0) this.P;
                G03.a((YP) this.R, zp, interfaceC0439Ef08, (TO) obj, h15);
                return C0589Fq2.a;
            case 16:
                ((Number) obj2).intValue();
                int h16 = LU2.h(this.Q | 1);
                C5826mS c5826mS = (C5826mS) this.R;
                C5802mM c5802mM2 = (C5802mM) ((InterfaceC1063Kf0) this.P);
                AbstractC8825yS.a(c5826mS, (InterfaceC0216Cb1) this.S, c5802mM2, (TO) obj, h16);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                int h17 = LU2.h(this.Q | 1);
                InterfaceC0216Cb1 interfaceC0216Cb1 = (InterfaceC0216Cb1) this.R;
                C5802mM c5802mM3 = (C5802mM) ((InterfaceC0959Jf0) this.P);
                AbstractC1417Nq.b(interfaceC0216Cb1, (C8900yk2) this.S, c5802mM3, (TO) obj, h17);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                ((Number) obj2).intValue();
                int h18 = LU2.h(this.Q | 1);
                PW pw = (PW) this.S;
                InterfaceC0439Ef0 interfaceC0439Ef09 = (InterfaceC0439Ef0) this.P;
                B60.b((View) this.R, pw, interfaceC0439Ef09, (TO) obj, h18);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                int h19 = LU2.h(this.Q | 1);
                C7958uz0 c7958uz0 = (C7958uz0) this.R;
                C6246o8 c6246o82 = (C6246o8) ((InterfaceC0439Ef0) this.S);
                AbstractC8066vP2.c(c7958uz0, (InterfaceC0439Ef0) this.P, c6246o82, (TO) obj, h19);
                return C0589Fq2.a;
            case 20:
                ((Number) obj2).intValue();
                int h20 = LU2.h(this.Q | 1);
                Set set = (Set) this.R;
                L80 l80 = (L80) ((InterfaceC0543Ff0) this.S);
                HP2.a(set, (InterfaceC0439Ef0) this.P, l80, (TO) obj, h20);
                return C0589Fq2.a;
            case 21:
                ((Number) obj2).intValue();
                int h21 = LU2.h(this.Q | 1);
                AbstractC5333kT2.f((String) this.R, (YT0) ((InterfaceC0439Ef0) this.P), (InterfaceC0216Cb1) this.S, (TO) obj, h21);
                return C0589Fq2.a;
            case 22:
                ((Number) obj2).intValue();
                int h22 = LU2.h(this.Q | 1);
                InterfaceC0216Cb1 interfaceC0216Cb12 = (InterfaceC0216Cb1) this.P;
                AbstractC5333kT2.g((List) this.R, (InterfaceC0543Ff0) this.S, interfaceC0216Cb12, (TO) obj, h22);
                return C0589Fq2.a;
            case 23:
                ((Number) obj2).intValue();
                int h23 = LU2.h(this.Q | 1);
                C4006fB0 c4006fB0 = (C4006fB0) this.S;
                String str3 = (String) this.P;
                AbstractC6603pY2.a((C7797uL) this.R, c4006fB0, str3, (TO) obj, h23);
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj2).intValue();
                int h24 = LU2.h(this.Q | 1);
                NF0 nf0 = (NF0) this.R;
                C5802mM c5802mM4 = (C5802mM) ((InterfaceC0959Jf0) this.P);
                nf0.e(this.S, c5802mM4, (TO) obj, h24);
                return C0589Fq2.a;
            case 25:
                ((Number) obj2).intValue();
                int h25 = LU2.h(this.Q | 1);
                EnumC4787iI0 enumC4787iI0 = (EnumC4787iI0) this.S;
                String str4 = (String) this.P;
                AbstractC6607pZ2.a((C4536hI0) this.R, enumC4787iI0, str4, (TO) obj, h25);
                return C0589Fq2.a;
            case 26:
                ((Number) obj2).intValue();
                int h26 = LU2.h(this.Q | 1);
                EnumC5787mI0 enumC5787mI0 = (EnumC5787mI0) this.S;
                C0489Er2 c0489Er2 = (C0489Er2) ((InterfaceC0439Ef0) this.P);
                AbstractC7106rZ2.c(enumC5787mI0, (InterfaceC9036zI0) this.R, c0489Er2, (TO) obj, h26);
                return C0589Fq2.a;
            case 27:
                ((Number) obj2).intValue();
                int h27 = LU2.h(this.Q | 1);
                C4224g3 c4224g3 = (C4224g3) ((InterfaceC0439Ef0) this.P);
                C8628xf0 c8628xf0 = (C8628xf0) ((InterfaceC0439Ef0) this.S);
                PZ2.d((C0623Fz0) this.R, c4224g3, c8628xf0, (TO) obj, h27);
                return C0589Fq2.a;
            case 28:
                ((Number) obj2).intValue();
                int h28 = LU2.h(this.Q | 1);
                TM0 tm0 = (TM0) this.R;
                K8 k8 = (K8) ((InterfaceC0959Jf0) this.S);
                AbstractC5967n03.c(tm0, (InterfaceC0439Ef0) this.P, k8, (TO) obj, h28);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h29 = LU2.h(this.Q | 1);
                C8683xt c8683xt = (C8683xt) this.R;
                C8036vI0 c8036vI0 = (C8036vI0) ((InterfaceC0543Ff0) this.S);
                WR0.f(c8683xt, (InterfaceC0439Ef0) this.P, c8036vI0, (TO) obj, h29);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B1(C6819qQ0 c6819qQ0, C6819qQ0 c6819qQ02, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.O = 6;
        this.P = c6819qQ0;
        this.R = c6819qQ02;
        this.S = interfaceC0216Cb1;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B1(Object obj, InterfaceC0439Ef0 interfaceC0439Ef0, Object obj2, int i, int i2) {
        super(2);
        this.O = i2;
        this.R = obj;
        this.P = interfaceC0439Ef0;
        this.S = obj2;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B1(Object obj, Object obj2, InterfaceC0751Hf0 interfaceC0751Hf0, int i, int i2) {
        super(2);
        this.O = i2;
        this.S = obj;
        this.R = obj2;
        this.P = interfaceC0751Hf0;
        this.Q = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B1(Object obj, Object obj2, Object obj3, int i, int i2) {
        super(2);
        this.O = i2;
        this.R = obj;
        this.S = obj2;
        this.P = obj3;
        this.Q = i;
    }
}
