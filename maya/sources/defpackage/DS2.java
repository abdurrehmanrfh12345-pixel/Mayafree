package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import java.util.UUID;

/* loaded from: classes.dex */
public abstract class DS2 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, C4097fY c4097fY, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        C4097fY c4097fY2;
        int i4;
        C4097fY c4097fY3;
        boolean g;
        Object Q;
        Object obj;
        Object obj2;
        boolean z;
        boolean i5;
        Object Q2;
        boolean i6;
        Object Q3;
        C5276kF1 v;
        to.d0(-2032877254);
        if ((i & 6) == 0) {
            i3 = (to.i(interfaceC0439Ef0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            c4097fY2 = c4097fY;
            i3 |= to.g(c4097fY2) ? 32 : 16;
            if ((i & 384) == 0) {
                i3 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            }
            i4 = i3;
            if ((i4 & 147) == 146 || !to.F()) {
                c4097fY3 = i7 == 0 ? new C4097fY(7) : c4097fY2;
                View view = (View) to.l(AndroidCompositionLocals_androidKt.f);
                PW pw = (PW) to.l(AbstractC3560dP.f);
                HD0 hd0 = (HD0) to.l(AbstractC3560dP.l);
                RO d = AbstractC7216s03.d(to);
                InterfaceC1367Nd1 m = AbstractC6217o03.m(c5802mM, to);
                UUID uuid = (UUID) AbstractC9098zX2.b(new Object[0], null, C7711u.g0, to, 3072, 6);
                g = to.g(view) | to.g(pw);
                Q = to.Q();
                obj = OO.a;
                if (!g || Q == obj) {
                    obj2 = obj;
                    z = true;
                    DialogC4850iY dialogC4850iY = new DialogC4850iY(interfaceC0439Ef0, c4097fY3, view, hd0, pw, uuid);
                    C5802mM c5802mM2 = new C5802mM(new C1353Na(m, 1), true, 488261145);
                    C3345cY c3345cY = dialogC4850iY.T;
                    c3345cY.setParentCompositionContext(d);
                    c3345cY.W.setValue(c5802mM2);
                    c3345cY.b0 = true;
                    c3345cY.c();
                    to.l0(dialogC4850iY);
                    Q = dialogC4850iY;
                } else {
                    z = true;
                    obj2 = obj;
                }
                DialogC4850iY dialogC4850iY2 = (DialogC4850iY) Q;
                i5 = to.i(dialogC4850iY2);
                Q2 = to.Q();
                if (!i5 || Q2 == obj2) {
                    Q2 = new C1146La(dialogC4850iY2, 0);
                    to.l0(Q2);
                }
                AbstractC6793qJ2.b(dialogC4850iY2, (InterfaceC0543Ff0) Q2, to);
                i6 = to.i(dialogC4850iY2) | ((i4 & 14) != 4 ? z : false) | ((i4 & 112) != 32 ? z : false) | to.g(hd0);
                Q3 = to.Q();
                if (!i6 || Q3 == obj2) {
                    Q3 = new C6246o8(dialogC4850iY2, interfaceC0439Ef0, c4097fY3, hd0);
                    to.l0(Q3);
                }
                AbstractC6793qJ2.i((InterfaceC0439Ef0) Q3, to);
                c4097fY2 = c4097fY3;
            } else {
                to.V();
            }
            v = to.v();
            if (v == null) {
                v.d = new C1249Ma(interfaceC0439Ef0, c4097fY2, c5802mM, i, i2, 0);
                return;
            }
            return;
        }
        c4097fY2 = c4097fY;
        if ((i & 384) == 0) {
        }
        i4 = i3;
        if ((i4 & 147) == 146) {
        }
        if (i7 == 0) {
        }
        View view2 = (View) to.l(AndroidCompositionLocals_androidKt.f);
        PW pw2 = (PW) to.l(AbstractC3560dP.f);
        HD0 hd02 = (HD0) to.l(AbstractC3560dP.l);
        RO d2 = AbstractC7216s03.d(to);
        InterfaceC1367Nd1 m2 = AbstractC6217o03.m(c5802mM, to);
        UUID uuid2 = (UUID) AbstractC9098zX2.b(new Object[0], null, C7711u.g0, to, 3072, 6);
        g = to.g(view2) | to.g(pw2);
        Q = to.Q();
        obj = OO.a;
        if (g) {
        }
        obj2 = obj;
        z = true;
        DialogC4850iY dialogC4850iY3 = new DialogC4850iY(interfaceC0439Ef0, c4097fY3, view2, hd02, pw2, uuid2);
        C5802mM c5802mM22 = new C5802mM(new C1353Na(m2, 1), true, 488261145);
        C3345cY c3345cY2 = dialogC4850iY3.T;
        c3345cY2.setParentCompositionContext(d2);
        c3345cY2.W.setValue(c5802mM22);
        c3345cY2.b0 = true;
        c3345cY2.c();
        to.l0(dialogC4850iY3);
        Q = dialogC4850iY3;
        DialogC4850iY dialogC4850iY22 = (DialogC4850iY) Q;
        i5 = to.i(dialogC4850iY22);
        Q2 = to.Q();
        if (!i5) {
        }
        Q2 = new C1146La(dialogC4850iY22, 0);
        to.l0(Q2);
        AbstractC6793qJ2.b(dialogC4850iY22, (InterfaceC0543Ff0) Q2, to);
        i6 = to.i(dialogC4850iY22) | ((i4 & 14) != 4 ? z : false) | ((i4 & 112) != 32 ? z : false) | to.g(hd02);
        Q3 = to.Q();
        if (!i6) {
        }
        Q3 = new C6246o8(dialogC4850iY22, interfaceC0439Ef0, c4097fY3, hd02);
        to.l0(Q3);
        AbstractC6793qJ2.i((InterfaceC0439Ef0) Q3, to);
        c4097fY2 = c4097fY3;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void b(InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-1177876616);
        if ((i & 6) == 0) {
            i2 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && to.F()) {
            to.V();
        } else {
            C1561Pa c1561Pa = C1561Pa.b;
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, interfaceC0216Cb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            int i4 = (((((i2 << 3) & 112) | (((i2 >> 3) & 14) | 384)) << 6) & 896) | 6;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, c1561Pa);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC3830eU.m((i4 >> 6) & 14, c5802mM, to, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1665Qa(interfaceC0216Cb1, c5802mM, i, 0);
        }
    }

    public static String c(EnumC2072Tx2 enumC2072Tx2, String str, long j, String str2) {
        String str3;
        switch (enumC2072Tx2) {
            case SENT_VOICE_NOTE:
                StringBuilder n = AbstractC8195vw.n("Voice note '", str, "' ko bhej diya — chat me check kiya, ", j);
                n.append("s ka voice note dikh raha hai.");
                return n.toString();
            case SENT_AS_AUDIO_FILE:
                str3 = "' ko bhej diya, PAR WhatsApp ne ise voice note ki tarah nahi, ek audio FILE ki tarah bheja hai (mic wala bubble nahi). Awaaz wahi hai. User ko seedha yahi batao. Ye ja chuka hai: dobara mat bhejna.";
                break;
            case SENT_UNVERIFIED:
                str3 = "' ko bhej diya — Send ho gaya aur note chat me pahunch gaya. Bas ye nahi padh payi ki mic wale voice note ki tarah dikh raha hai ya audio file ki tarah. Ye JA CHUKA HAI: dobara MAT bhejna. User ko 'bhej diya' bolo; 'pakka voice note ki tarah gaya' mat bolna — chahein to WhatsApp me dekh lein.";
                break;
            case SENT_UNSURE:
                return AbstractC5894mj.s("Send dabaya tha par confirm nahi hua ki gaya — pakka nahi pata. User ko kaho WhatsApp me dekh ", AbstractC1564Pa2.s0("le; bina dekhe dobara mat bhejna, warna do baar ja sakta hai. ".concat(str2)).toString());
            case NOT_SENT:
                return AbstractC1564Pa2.s0("Voice note '" + str + "' ko NAHI gaya — kuch bheja nahi. " + str2).toString();
            case NO_VOICE:
                return "Abhi meri koi aisi awaaz chalu nahi hai jisse file ban sake (session band hai ya key nahi hai) — voice note NAHI banaya, kuch bheja nahi. Chaho to text message bhej dun?";
            case ENCODER_UNAVAILABLE:
                return "Is phone pe voice note banane wala encoder nahi hai (Android 10 se purana) — kuch bheja NAHI. Chaho to text message bhej dun?";
            case RENDER_FAILED:
                return AbstractC1815Rl1.g("Voice note ki awaaz nahi ban payi", AbstractC2396Xa2.p(str2) ? "" : AbstractC1815Rl1.g(" (", str2, ")"), " — kuch bheja NAHI. Thodi der baad dobara bolo, ya text bhej dun?");
            default:
                throw new RuntimeException();
        }
        return AbstractC1815Rl1.g("'", str, str3);
    }

    public static final Typeface d(Typeface typeface, C3120be0 c3120be0, Context context) {
        ThreadLocal threadLocal = AbstractC1728Qp2.a;
        if (typeface == null) {
            return null;
        }
        if (c3120be0.a.isEmpty()) {
            return typeface;
        }
        ThreadLocal threadLocal2 = AbstractC1728Qp2.a;
        Paint paint = (Paint) threadLocal2.get();
        if (paint == null) {
            paint = new Paint();
            threadLocal2.set(paint);
        }
        paint.setTypeface(typeface);
        paint.setFontVariationSettings(FZ2.c(c3120be0.a, null, new C3071bS(AS2.a(context)), 31));
        return paint.getTypeface();
    }
}
