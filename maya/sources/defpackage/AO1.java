package defpackage;

import java.time.ZoneId;
import java.util.Map;

/* loaded from: classes.dex */
public final class AO1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ DO1 P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ ZoneId R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AO1(DO1 do1, long j, ZoneId zoneId, int i) {
        super(1);
        this.O = i;
        this.P = do1;
        this.Q = j;
        this.R = zoneId;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        ZoneId zoneId = this.R;
        long j = this.Q;
        DO1 do1 = this.P;
        switch (this.O) {
            case 0:
                C8811yO1 c8811yO1 = (C8811yO1) obj;
                long j2 = c8811yO1.a;
                do1.getClass();
                String h = DO1.h(j2);
                Map map = AbstractC8311wO1.a;
                return AbstractC6454oy.g(AbstractC8195vw.o("id ", h, " ", AbstractC8311wO1.d(c8811yO1.d, j, zoneId), " \""), c8811yO1.c, "\"");
            default:
                C8811yO1 c8811yO12 = (C8811yO1) obj;
                String str2 = c8811yO12.b == EnumC8561xO1.Q ? "wake-up call" : "kaam";
                if (c8811yO12.b()) {
                    Map map2 = AbstractC8311wO1.a;
                    str = AbstractC1815Rl1.g(" (", AbstractC8311wO1.b(c8811yO12.e), ")");
                } else {
                    str = "";
                }
                String str3 = c8811yO12.i;
                String g = AbstractC2396Xa2.p(str3) ^ true ? AbstractC1815Rl1.g(" [pichhli baar: ", AbstractC1564Pa2.l0(str3, ':', str3), "]") : "";
                String str4 = c8811yO12.o ? " [phone kholne ki haan]" : "";
                do1.getClass();
                String h2 = DO1.h(c8811yO12.a);
                Map map3 = AbstractC8311wO1.a;
                String d = AbstractC8311wO1.d(c8811yO12.d, j, zoneId);
                String str5 = c8811yO12.c;
                String g2 = AbstractC2396Xa2.p(str5) ^ true ? AbstractC1815Rl1.g(": \"", str5, "\"") : "";
                StringBuilder o = AbstractC8195vw.o("• id ", h2, ": ", d, str);
                AbstractC3637di0.o(o, " — ", str2, g2, g);
                o.append(str4);
                return o.toString();
        }
    }
}
