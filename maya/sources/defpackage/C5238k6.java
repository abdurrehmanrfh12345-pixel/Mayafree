package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;

/* renamed from: k6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5238k6 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Map P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5238k6(Map map, int i) {
        super(1);
        this.O = i;
        this.P = map;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C3577dT0 b;
        String str;
        switch (this.O) {
            case 0:
                String str2 = (String) this.P.get((EnumC0585Fp2) obj);
                return str2 == null ? "" : str2;
            case 1:
                String group = ((C3577dT0) obj).a.group();
                if (!C4166fp0.d.a(group) || (b = C6534pH1.b(C4166fp0.c, group)) == null || (str = (String) ((C3076bT0) b.a()).get(1)) == null || C4166fp0.b(str)) {
                    return group;
                }
                String l0 = AbstractC1564Pa2.l0(str, '?', str);
                String str3 = (String) this.P.get(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("./", AbstractC1564Pa2.l0(l0, '#', l0))).toString());
                return str3 == null ? group : AbstractC1815Rl1.g("<style>\n", str3, "\n</style>");
            case 2:
                C3577dT0 c3577dT0 = (C3577dT0) obj;
                String str4 = (String) ((C3076bT0) c3577dT0.a()).get(1);
                boolean b2 = C4166fp0.b(str4);
                Matcher matcher = c3577dT0.a;
                if (b2) {
                    return matcher.group();
                }
                String l02 = AbstractC1564Pa2.l0(str4, '?', str4);
                String str5 = (String) this.P.get(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("./", AbstractC1564Pa2.l0(l02, '#', l02))).toString());
                return str5 == null ? matcher.group() : AbstractC1815Rl1.g("<script>\n", AbstractC2396Xa2.s(str5, "</script", "<\\/script", false), "\n</script>");
            case 3:
                C8970z12 c8970z12 = (C8970z12) obj;
                List<C8720y12> list = c8970z12.m;
                ArrayList arrayList = new ArrayList(UK.t(list, 10));
                for (C8720y12 c8720y12 : list) {
                    String str6 = (String) this.P.get(Integer.valueOf(c8720y12.b));
                    if (str6 != null) {
                        c8720y12 = C8720y12.a(c8720y12, null, str6, false, 95);
                    }
                    arrayList.add(c8720y12);
                }
                return C8970z12.a(c8970z12, null, null, null, null, null, null, false, 0, false, null, arrayList, null, 0L, 28671);
            default:
                return (String) this.P.get((String) obj);
        }
    }
}
