package defpackage;

import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* renamed from: s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7211s extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7211s(int i, int i2) {
        super(2);
        this.O = i2;
        this.P = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i;
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                AbstractC7070rQ2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                AbstractC7070rQ2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                AbstractC7070rQ2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 3:
                ((Number) obj2).intValue();
                KQ2.b(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 4:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(this.P, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 5:
                ((Number) obj2).intValue();
                AbstractC7074rR2.o(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 6:
                ((Number) obj2).intValue();
                AbstractC8824yR2.e(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 7:
                ((Number) obj2).intValue();
                JT2.e(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 8:
                ((Number) obj2).intValue();
                JT2.e(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 9:
                ((Number) obj2).intValue();
                FU2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 10:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    to2.b0(110778516);
                    int i2 = this.P;
                    String g = i2 == 0 ? p13.g(R.string.settings_voice_awareness_off, to2) : AbstractC8195vw.f(i2, "s");
                    to2.r(false);
                    AbstractC2020Tk2.b(g, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 11:
                ((Number) obj2).intValue();
                VU2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 12:
                ((Number) obj2).intValue();
                AbstractC4590hV2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    String g2 = p13.g(this.P, to3);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                ((Number) obj2).intValue();
                GZ2.t(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 15:
                ((Number) obj2).intValue();
                XZ2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 16:
                ((Number) obj2).intValue();
                AbstractC2961b03.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                ((Number) obj2).intValue();
                G03.b(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to4 = (TO) obj;
                ((Number) obj2).intValue();
                to4.b0(-1451087197);
                int i3 = this.P;
                if (i3 == 1) {
                    i = android.R.string.cut;
                } else if (i3 == 2) {
                    i = android.R.string.copy;
                } else if (i3 == 3) {
                    i = android.R.string.paste;
                } else {
                    if (i3 != 4) {
                        throw null;
                    }
                    i = android.R.string.selectAll;
                }
                String g3 = p13.g(i, to4);
                to4.r(false);
                return g3;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((Number) obj2).intValue();
                UJ2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 20:
                ((Number) obj2).intValue();
                AbstractC6563pO2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 21:
                ((Number) obj2).intValue();
                AbstractC4315gP2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 22:
                ((Number) obj2).intValue();
                AbstractC8066vP2.a(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 23:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(this.P, to5), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                ((Number) obj2).intValue();
                C8499x9.b(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 25:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(this.P, to6), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to6, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 26:
                ((Number) obj2).intValue();
                WR0.d(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 27:
                ((Number) obj2).intValue();
                AbstractC4839iV0.b(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            case 28:
                ((Number) obj2).intValue();
                L03.d(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                L03.f(LU2.h(this.P | 1), (TO) obj);
                return C0589Fq2.a;
        }
    }
}
