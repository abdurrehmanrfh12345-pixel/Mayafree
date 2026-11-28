package defpackage;

import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: Ou, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1537Ou extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1537Ou(long j, Object obj, int i) {
        super(1);
        this.O = i;
        this.P = j;
        this.Q = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0340  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        String f;
        String obj2;
        String str;
        boolean z;
        switch (this.O) {
            case 0:
                C1018Ju c1018Ju = (C1018Ju) obj;
                int i = c1018Ju.c;
                if (i == 1 || i == 2 || i == 7) {
                    long j = c1018Ju.e;
                    if (j > 0) {
                        f = j < 60 ? AbstractC1815Rl1.f(j, " ", "s") : AbstractC1815Rl1.f(j / 60, " ", " min");
                        String str2 = c1018Ju.a;
                        obj2 = str2 == null ? AbstractC1564Pa2.s0(str2).toString() : null;
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        if (obj2.length() <= 0) {
                            String str3 = c1018Ju.b;
                            String str4 = str3 != null ? str3 : "";
                            StringBuilder sb = new StringBuilder();
                            int length = str4.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                char charAt = str4.charAt(i2);
                                if (Character.isDigit(charAt)) {
                                    sb.append(charAt);
                                }
                            }
                            String sb2 = sb.toString();
                            obj2 = sb2.length() < 3 ? "private number" : AbstractC1815Rl1.g("unsaved number (last 4 digits ", AbstractC1564Pa2.q0(4, sb2), ")");
                        }
                        switch (i) {
                            case 1:
                            case 7:
                                str = "aayi thi (incoming)";
                                break;
                            case 2:
                                str = "ki thi (outgoing)";
                                break;
                            case 3:
                                str = "missed";
                                break;
                            case 4:
                                str = "voicemail";
                                break;
                            case 5:
                                str = "kaati thi (rejected)";
                                break;
                            case 6:
                                str = "blocked";
                                break;
                            default:
                                str = "call";
                                break;
                        }
                        Instant ofEpochMilli = Instant.ofEpochMilli(c1018Ju.d);
                        ZoneId zoneId = (ZoneId) this.Q;
                        ZonedDateTime atZone = ofEpochMilli.atZone(zoneId);
                        LocalDate localDate = Instant.ofEpochMilli(this.P).atZone(zoneId).toLocalDate();
                        Locale locale = Locale.ENGLISH;
                        String format = atZone.format(DateTimeFormatter.ofPattern("h:mm a", locale));
                        LocalDate localDate2 = atZone.toLocalDate();
                        String s = !TX2.b(localDate2, localDate) ? AbstractC5894mj.s("aaj ", format) : TX2.b(localDate2, localDate.minusDays(1L)) ? AbstractC5894mj.s("kal ", format) : AbstractC3830eU.j(atZone.format(DateTimeFormatter.ofPattern("d MMM", locale)), " ", format);
                        StringBuilder h = AbstractC8232w42.h(obj2, " - ", str, f, " - ");
                        h.append(s);
                        return h.toString();
                    }
                }
                f = "";
                String str22 = c1018Ju.a;
                if (str22 == null) {
                }
                if (obj2 == null) {
                }
                if (obj2.length() <= 0) {
                }
                switch (i) {
                }
                Instant ofEpochMilli2 = Instant.ofEpochMilli(c1018Ju.d);
                ZoneId zoneId2 = (ZoneId) this.Q;
                ZonedDateTime atZone2 = ofEpochMilli2.atZone(zoneId2);
                LocalDate localDate3 = Instant.ofEpochMilli(this.P).atZone(zoneId2).toLocalDate();
                Locale locale2 = Locale.ENGLISH;
                String format2 = atZone2.format(DateTimeFormatter.ofPattern("h:mm a", locale2));
                LocalDate localDate22 = atZone2.toLocalDate();
                if (!TX2.b(localDate22, localDate3)) {
                }
                StringBuilder h2 = AbstractC8232w42.h(obj2, " - ", str, f, " - ");
                h2.append(s);
                return h2.toString();
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                if (((QZ) entry.getValue()).b instanceof SZ) {
                    if (this.P - ((QZ) entry.getValue()).c > ((C3208c00) this.Q).b) {
                        z = true;
                        return Boolean.valueOf(z);
                    }
                }
                z = false;
                return Boolean.valueOf(z);
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                long j2 = ((N90) entry2.getValue()).d;
                long j3 = this.P;
                return Boolean.valueOf(j3 - j2 > ((P90) this.Q).a || j3 < ((N90) entry2.getValue()).d);
            case 3:
                String str5 = (String) obj;
                return str5 + " " + ((((JSONObject) this.Q).optLong(str5) * 100) / this.P) + "%";
            case 4:
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                VF0 vf0 = (VF0) c1727Qp1.N;
                YF0 yf0 = (YF0) c1727Qp1.O;
                String str6 = vf0.c;
                String a = IB0.a(yf0.b);
                int i3 = vf0.q + 1;
                ((BG0) this.Q).getClass();
                int i4 = (int) ((this.P - vf0.m) / 86400000);
                if (i4 < 0) {
                    i4 = 0;
                }
                StringBuilder o = AbstractC8195vw.o("- ", str6, " [", a, "] ");
                AbstractC6454oy.h(i3, vf0.g, " - follow-up ", ", ", o);
                return AbstractC5894mj.m(o, i4, " din pehle aaya tha");
            case 5:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                List list = (List) this.Q;
                ArrayList arrayList = (ArrayList) list;
                double b0 = SK.b0(arrayList);
                double W = SK.W(arrayList);
                double d = W - b0;
                Double valueOf = Double.valueOf(d);
                if (d <= 0.0d) {
                    valueOf = null;
                }
                double doubleValue = valueOf != null ? valueOf.doubleValue() : 1.0d;
                float b = C5716m02.b(interfaceC2712a10.d()) * 0.12f;
                float f2 = 2;
                float b2 = C5716m02.b(interfaceC2712a10.d()) - (b * f2);
                float d2 = C5716m02.d(interfaceC2712a10.d()) / (list.size() - 1);
                C0526Fb a2 = TS2.a();
                double d3 = b2;
                a2.i(0.0f, ((float) (((W - ((Number) SK.K(list)).doubleValue()) / doubleValue) * d3)) + b);
                int i5 = 0;
                for (Object obj3 : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        TK.s();
                        throw null;
                    }
                    double doubleValue2 = ((Number) obj3).doubleValue();
                    if (i5 > 0) {
                        a2.h(i5 * d2, ((float) (((W - doubleValue2) / doubleValue) * d3)) + b);
                    }
                    i5 = i6;
                }
                C0526Fb a3 = TS2.a();
                InterfaceC5424kq1.d(a3, a2);
                a3.h(C5716m02.d(interfaceC2712a10.d()), C5716m02.b(interfaceC2712a10.d()));
                a3.h(0.0f, C5716m02.b(interfaceC2712a10.d()));
                a3.e();
                long j4 = this.P;
                InterfaceC2712a10.j(interfaceC2712a10, a3, UG.g0(TK.m(new ZK(ZK.b(0.18f, j4)), new ZK(ZK.b(0.02f, j4))), 0.0f, 0.0f, 14), 0.0f, null, 60);
                InterfaceC2712a10.O(interfaceC2712a10, a2, this.P, new C2500Ya2(interfaceC2712a10.B(f2), 0.0f, 1, 0, null, 26), 52);
                InterfaceC2712a10.G(interfaceC2712a10, this.P, interfaceC2712a10.B((float) 2.5d), HO2.a(C5716m02.d(interfaceC2712a10.d()), b + ((float) (((W - ((Number) SK.S(list)).doubleValue()) / doubleValue) * d3))), null, 120);
                return C0589Fq2.a;
            case 6:
                C4168fp2 c4168fp2 = (C4168fp2) obj;
                long j5 = c4168fp2.h;
                int i7 = (int) ((this.P - j5) / 86400000);
                String format3 = ((SimpleDateFormat) this.Q).format(new Date(j5));
                String i8 = i7 >= 7 ? AbstractC5894mj.i(", ", i7, " din purana") : "";
                StringBuilder sb3 = new StringBuilder("- ");
                AbstractC3637di0.o(sb3, c4168fp2.c, " [", format3, i8);
                sb3.append("] - hook: ");
                sb3.append(c4168fp2.e);
                return sb3.toString();
            case 7:
                InterfaceC2712a10.b0((InterfaceC2712a10) obj, this.P, 0L, 0L, ((Number) ((InterfaceC0439Ef0) this.Q).a()).floatValue(), null, 118);
                return C0589Fq2.a;
            case 8:
                C8270wE0 c8270wE0 = (C8270wE0) obj;
                C8270wE0.o(c8270wE0, C7686tt2.S, AbstractC5810mO.a);
                List list2 = AbstractC6691pu2.a;
                c8270wE0.p(list2.size(), null, new C6441ou2(0, list2), new C5802mM(new MG0(list2, (Q7) ((InterfaceC0543Ff0) this.Q), this.P, 1), true, 699646206));
                return C0589Fq2.a;
            default:
                Map.Entry entry3 = (Map.Entry) obj;
                long j6 = ((C1968Sx2) entry3.getValue()).b;
                long j7 = this.P;
                return Boolean.valueOf(j7 - j6 > ((C4039fJ1) this.Q).a || j7 < ((C1968Sx2) entry3.getValue()).b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1537Ou(Object obj, long j, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.P = j;
    }
}
