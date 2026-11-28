package defpackage;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: w41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8231w41 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ U41 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ X7 Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;
    public final /* synthetic */ W7 S;
    public final /* synthetic */ C3233c6 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C2258Vs0 V;
    public final /* synthetic */ InterfaceC0543Ff0 W;
    public final /* synthetic */ String X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ List Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8231w41(U41 u41, int i, X7 x7, W7 w7, C3233c6 c3233c6, boolean z, C2258Vs0 c2258Vs0, C4230g41 c4230g41, String str, String str2, List list) {
        super(2);
        P31 p31 = P31.U;
        this.O = u41;
        this.P = i;
        this.Q = x7;
        this.R = p31;
        this.S = w7;
        this.T = c3233c6;
        this.U = z;
        this.V = c2258Vs0;
        this.W = c4230g41;
        this.X = str;
        this.Y = str2;
        this.Z = list;
    }

    public static final C2142Up0 c(String str, C3233c6 c3233c6, U41 u41, String str2, List list, InterfaceC7329sT interfaceC7329sT, InterfaceC0543Ff0 interfaceC0543Ff0, C4230g41 c4230g41, boolean z) {
        String str3 = c3233c6.i;
        String str4 = u41.f0;
        if (str4 == null) {
            str4 = str2;
        }
        String str5 = (String) SK.M(list);
        if (str5 == null) {
            str5 = "";
        }
        C0031Ah0 c0031Ah0 = new C0031Ah0(str, str3, str4, str5);
        if (z) {
            String str6 = c0031Ah0.g;
            String str7 = c0031Ah0.h;
            if (str7.length() == 0) {
                str7 = "auto";
            }
            StringBuilder sb = new StringBuilder("model=");
            AbstractC3637di0.o(sb, c0031Ah0.b, " voice=", str6, " lang=");
            sb.append((Object) str7);
            String sb2 = sb.toString();
            String str8 = u41.f0;
            if (str8 != null) {
                str2 = str8;
            }
            IB0.l("VOICE gemini-tts ", sb2, " persona_voice=", str2);
        }
        return new C2142Up0(interfaceC7329sT, c0031Ah0, interfaceC0543Ff0, new AQ0(z, c4230g41, 1), null, 224);
    }

    public static final C8617xc1 e(InterfaceC7329sT interfaceC7329sT, U41 u41, String str, C2258Vs0 c2258Vs0, InterfaceC0543Ff0 interfaceC0543Ff0, String str2) {
        String str3 = u41.f0;
        return new C8617xc1(interfaceC7329sT, str3 == null ? str : str3, c2258Vs0, new K8(25, str2, c2258Vs0), interfaceC0543Ff0);
    }

    /* JADX WARN: Type inference failed for: r16v2, types: [E72, java.lang.Object] */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        H20 h20;
        EnumC7174rq2 enumC7174rq2;
        int i = 4;
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj;
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) obj2;
        U41 u41 = this.O;
        String str = u41.S ? "" : "live";
        int i2 = this.P;
        int C = AbstractC8195vw.C(i2);
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.W;
        if (C == 0) {
            return new C6707py2("live", e(interfaceC7329sT, this.O, this.X, this.V, interfaceC0543Ff0, this.Y), c(this.Y, this.T, this.O, this.X, this.Z, interfaceC7329sT, interfaceC0543Ff0, (C4230g41) interfaceC0543Ff02, false), "gemini_tts", null, false, false, false, false, 496);
        }
        X7 x7 = this.Q;
        W7 w7 = this.S;
        if (C == 1) {
            return new C6707py2(AbstractC4244g8.a(i2), new C2142Up0(interfaceC7329sT, new C8676xr0(x7.e), interfaceC0543Ff0, new C7981v41(i2, (C4230g41) interfaceC0543Ff02, 0), null, 224), u41.S ? null : e(interfaceC7329sT, u41, this.X, this.V, interfaceC0543Ff0, this.Y), str, w7.b("hunterScript"), true, true, false, false, 384);
        }
        if (C == 2) {
            C1080Kj1 c1080Kj1 = C1080Kj1.a;
            C7981v41 c7981v41 = new C7981v41(i2, (C4230g41) interfaceC0543Ff02, 1);
            Context applicationContext = u41.a.getApplicationContext();
            GA1 ga1 = GA1.a;
            return new C6707py2(AbstractC4244g8.a(i2), new C2227Vk1(interfaceC7329sT, new C6819qQ0(applicationContext, 18), interfaceC0543Ff0, c7981v41, new C4495h8(applicationContext, i), new Q7(applicationContext, 12), new C6819qQ0(applicationContext, 19)), u41.S ? null : e(interfaceC7329sT, u41, this.X, this.V, interfaceC0543Ff0, this.Y), str, w7.b("hunterScript"), true, true, false, false, 384);
        }
        if (C == 3) {
            return new C6707py2(AbstractC4244g8.a(i2), c(this.Y, this.T, this.O, this.X, this.Z, interfaceC7329sT, interfaceC0543Ff0, (C4230g41) interfaceC0543Ff02, true), e(interfaceC7329sT, this.O, this.X, this.V, interfaceC0543Ff0, this.Y), "live", null, false, false, false, false, 496);
        }
        C3233c6 c3233c6 = this.T;
        if (C == 4) {
            return new C6707py2(AbstractC4244g8.a(i2), new C2142Up0(interfaceC7329sT, new C3654dm1(x7.b, c3233c6.b, c3233c6.j, this.U ? "nova" : "onyx", this.V), interfaceC0543Ff0, new C7981v41(i2, (C4230g41) interfaceC0543Ff02, 2), null, 224), u41.S ? null : e(interfaceC7329sT, u41, this.X, this.V, interfaceC0543Ff0, this.Y), str, null, false, false, false, false, 496);
        }
        if (C != 5) {
            throw new RuntimeException();
        }
        Map map = I20.a;
        C7266sD0 c7266sD0 = u41.M;
        String str2 = c7266sD0.a;
        boolean a = GD1.a("actingMode");
        boolean z = w7.g;
        if (z || a) {
            boolean contains = AbstractC7016rD0.a.contains(str2);
            boolean z2 = u41.j != EnumC4457gz0.N;
            StringBuilder sb = new StringBuilder();
            sb.append(z ? w7.b("elevenTags") : (String) CP0.c("elevenTags", I20.a));
            if (contains) {
                sb.append("\n\n");
                sb.append(z ? w7.b("elevenDevanagari") : (String) CP0.c("elevenDevanagari", I20.a));
            }
            sb.append("\n\n");
            String str3 = z2 ? "elevenReel" : "elevenReelFriend";
            sb.append(z ? w7.b(str3) : (String) CP0.c(str3, I20.a));
            h20 = new H20(sb.toString(), z ? "pack" : "insider_local", z2 ? "romantic" : "friend", contains);
        } else {
            h20 = null;
        }
        InterfaceC0543Ff0 interfaceC0543Ff03 = this.R;
        if (h20 == null && u41.S) {
            interfaceC0543Ff03.l("VOICE ultra: no notes in the rule pack, open register - not spoken");
            return new C6707py2(AbstractC4244g8.a(i2), new Object(), null, null, null, false, false, false, false, 508);
        }
        if (h20 == null) {
            interfaceC0543Ff03.l("VOICE ultra: no notes in the rule pack - the live voice reads");
            return new C6707py2("live", e(interfaceC7329sT, this.O, this.X, this.V, interfaceC0543Ff0, this.Y), c(this.Y, this.T, this.O, this.X, this.Z, interfaceC7329sT, interfaceC0543Ff0, (C4230g41) interfaceC0543Ff02, false), "gemini_tts", null, false, false, false, false, 496);
        }
        C1543Ov1 c1543Ov1 = C1543Ov1.a;
        String f = C1543Ov1.f();
        String str4 = c3233c6.k;
        EnumC7174rq2[] values = EnumC7174rq2.values();
        int length = values.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                enumC7174rq2 = null;
                break;
            }
            enumC7174rq2 = values[i3];
            if (TX2.b(enumC7174rq2.N, str4)) {
                break;
            }
            i3++;
        }
        if (enumC7174rq2 == null) {
            enumC7174rq2 = EnumC7174rq2.CUTE;
        }
        Set set = J20.a;
        C6925qq2 c6925qq2 = new C6925qq2(f, enumC7174rq2, J20.a(c7266sD0.a, c7266sD0.c), new C3979f41(u41, 15), this.R);
        String str5 = c6925qq2.c.N;
        String str6 = c6925qq2.d;
        if (str6.length() == 0) {
            str6 = "auto";
        }
        String str7 = "voice=" + str5 + " lang=" + ((Object) str6);
        String str8 = h20.b ? "devanagari" : "own";
        StringBuilder g = AbstractC8232w42.g("VOICE ultra ", str7, " notes=");
        g.append(h20.c);
        g.append(" reel=");
        g.append(h20.d);
        g.append(" script=");
        g.append(str8);
        interfaceC0543Ff03.l(g.toString());
        return new C6707py2(AbstractC4244g8.a(i2), new C2142Up0(interfaceC7329sT, c6925qq2, interfaceC0543Ff0, new C7981v41(i2, (C4230g41) interfaceC0543Ff02, 3), new C4230g41(u41, 11), 96), u41.S ? null : e(interfaceC7329sT, u41, this.X, this.V, interfaceC0543Ff0, this.Y), str, h20.a, true, false, true, h20.b, 64);
    }
}
