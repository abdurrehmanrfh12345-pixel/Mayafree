package defpackage;

import android.content.Context;
import android.util.Base64;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: wP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8315wP1 {
    public final Context a;

    public C8315wP1(Context context) {
        this.a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0052 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, CS cs) {
        C7565tP1 c7565tP1;
        int i;
        C8315wP1 c8315wP1;
        String str2;
        String str3;
        String obj;
        String obj2;
        String upperCase;
        if (cs instanceof C7565tP1) {
            c7565tP1 = (C7565tP1) cs;
            int i2 = c7565tP1.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7565tP1.U = i2 - Integer.MIN_VALUE;
                Object obj3 = c7565tP1.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7565tP1.U;
                Boolean bool = null;
                if (i != 0) {
                    LX2.c(obj3);
                    c7565tP1.Q = this;
                    c7565tP1.R = str;
                    c7565tP1.U = 1;
                    obj3 = c(c7565tP1);
                    if (obj3 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8315wP1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj3);
                        str3 = (String) obj3;
                        List list = AbstractC4509hB1.a;
                        if (str3 != null && (obj2 = AbstractC1564Pa2.s0(str3).toString()) != null) {
                            upperCase = obj2.toUpperCase(Locale.ROOT);
                            if (!AbstractC2396Xa2.u(upperCase, "YES", false)) {
                                bool = Boolean.TRUE;
                            } else if (AbstractC2396Xa2.u(upperCase, "NO", false)) {
                                bool = Boolean.FALSE;
                            }
                        }
                        File file = W5.a;
                        W5.c("SOCIAL verify -> " + (bool != null ? "unknown" : bool) + " (" + ((str3 != null || (obj = AbstractC1564Pa2.s0(str3).toString()) == null) ? "no answer" : AbstractC1564Pa2.p0(60, obj)) + ")");
                        return bool;
                    }
                    str = c7565tP1.R;
                    C8315wP1 c8315wP12 = c7565tP1.Q;
                    LX2.c(obj3);
                    c8315wP1 = c8315wP12;
                }
                str2 = (String) obj3;
                if (str2 != null) {
                    return null;
                }
                String g = AbstractC1815Rl1.g("Condition: \"", str, "\". Is it clearly true on this screen right now?");
                c7565tP1.Q = null;
                c7565tP1.R = null;
                c7565tP1.U = 2;
                c8315wP1.getClass();
                obj3 = KX2.h(AbstractC7349sY.b, new C7315sP1(c8315wP1, "You verify a condition on a phone screenshot. Answer ONLY YES or NO, then optionally one short reason. YES only if you can clearly SEE it — never guess.", g, str2, null), c7565tP1);
                if (obj3 == enumC7579tT) {
                    return enumC7579tT;
                }
                str3 = (String) obj3;
                List list2 = AbstractC4509hB1.a;
                if (str3 != null) {
                    upperCase = obj2.toUpperCase(Locale.ROOT);
                    if (!AbstractC2396Xa2.u(upperCase, "YES", false)) {
                    }
                }
                File file2 = W5.a;
                if (bool != null) {
                }
                if (str3 != null) {
                }
                W5.c("SOCIAL verify -> " + (bool != null ? "unknown" : bool) + " (" + ((str3 != null || (obj = AbstractC1564Pa2.s0(str3).toString()) == null) ? "no answer" : AbstractC1564Pa2.p0(60, obj)) + ")");
                return bool;
            }
        }
        c7565tP1 = new C7565tP1(this, cs);
        Object obj32 = c7565tP1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7565tP1.U;
        Boolean bool2 = null;
        if (i != 0) {
        }
        str2 = (String) obj32;
        if (str2 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x012a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, List list, CS cs) {
        C7815uP1 c7815uP1;
        int i;
        String str2;
        List list2;
        Object c;
        C8315wP1 c8315wP1;
        String str3;
        List list3;
        String str4;
        String obj;
        int length;
        int i2;
        int i3;
        int i4;
        Integer k;
        if (cs instanceof C7815uP1) {
            c7815uP1 = (C7815uP1) cs;
            int i5 = c7815uP1.V;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c7815uP1.V = i5 - Integer.MIN_VALUE;
                Object obj2 = c7815uP1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7815uP1.V;
                Integer num = null;
                if (i != 0) {
                    LX2.c(obj2);
                    if (list.isEmpty()) {
                        return null;
                    }
                    c7815uP1.Q = this;
                    str2 = str;
                    c7815uP1.R = str2;
                    list2 = list;
                    c7815uP1.S = list2;
                    c7815uP1.V = 1;
                    c = c(c7815uP1);
                    if (c == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c8315wP1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        list3 = (List) c7815uP1.Q;
                        LX2.c(obj2);
                        str4 = (String) obj2;
                        List list4 = AbstractC4509hB1.a;
                        int size = list3.size();
                        if (str4 != null && (obj = AbstractC1564Pa2.s0(str4).toString()) != null && !AbstractC2396Xa2.u(obj.toUpperCase(Locale.ROOT), "NONE", false)) {
                            length = obj.length();
                            i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    i3 = 1;
                                    i4 = 10;
                                    break;
                                }
                                if (!Character.isDigit(obj.charAt(i2))) {
                                    obj = obj.substring(0, i2);
                                    i4 = 10;
                                    i3 = 1;
                                    break;
                                }
                                i2++;
                            }
                            k = AbstractC2292Wa2.k(i4, obj);
                            if (k != null) {
                                int intValue = k.intValue() - i3;
                                Integer valueOf = Integer.valueOf(intValue);
                                if (intValue >= 0 && intValue < size) {
                                    num = valueOf;
                                }
                            }
                        }
                        File file = W5.a;
                        if (num != null || (r1 = (String) list3.get(num.intValue())) == null) {
                            String str5 = "none";
                        }
                        W5.c("SOCIAL pick -> " + str5 + " of " + list3.size());
                        return num;
                    }
                    list2 = c7815uP1.S;
                    String str6 = c7815uP1.R;
                    C8315wP1 c8315wP12 = (C8315wP1) c7815uP1.Q;
                    LX2.c(obj2);
                    c8315wP1 = c8315wP12;
                    c = obj2;
                    str2 = str6;
                }
                str3 = (String) c;
                if (str3 != null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(UK.t(list2, 10));
                int i6 = 0;
                for (Object obj3 : list2) {
                    int i7 = i6 + 1;
                    if (i6 < 0) {
                        TK.s();
                        throw null;
                    }
                    arrayList.add(i7 + ". " + ((String) obj3));
                    i6 = i7;
                }
                String k2 = AbstractC3830eU.k("Goal: ", str2, "\n\nOptions on screen:\n", SK.R(arrayList, "\n", null, null, null, 62));
                c7815uP1.Q = list2;
                c7815uP1.R = null;
                c7815uP1.S = null;
                c7815uP1.V = 2;
                c8315wP1.getClass();
                obj2 = KX2.h(AbstractC7349sY.b, new C7315sP1(c8315wP1, "You choose which button to press on a phone screenshot. Answer with ONLY the number of one option, or NONE. Never pick an option you are unsure of.", k2, str3, null), c7815uP1);
                if (obj2 == enumC7579tT) {
                    return enumC7579tT;
                }
                list3 = list2;
                str4 = (String) obj2;
                List list42 = AbstractC4509hB1.a;
                int size2 = list3.size();
                if (str4 != null) {
                    length = obj.length();
                    i2 = 0;
                    while (true) {
                        if (i2 < length) {
                        }
                        i2++;
                    }
                    k = AbstractC2292Wa2.k(i4, obj);
                    if (k != null) {
                    }
                }
                File file2 = W5.a;
                if (num != null) {
                }
                String str52 = "none";
                W5.c("SOCIAL pick -> " + str52 + " of " + list3.size());
                return num;
            }
        }
        c7815uP1 = new C7815uP1(this, cs);
        Object obj22 = c7815uP1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7815uP1.V;
        Integer num2 = null;
        if (i != 0) {
        }
        str3 = (String) c;
        if (str3 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(CS cs) {
        C8065vP1 c8065vP1;
        int i;
        byte[] bArr;
        if (cs instanceof C8065vP1) {
            c8065vP1 = (C8065vP1) cs;
            int i2 = c8065vP1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c8065vP1.S = i2 - Integer.MIN_VALUE;
                Object obj = c8065vP1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c8065vP1.S;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    if (mayaAccessibilityService2 == null) {
                        return null;
                    }
                    c8065vP1.S = 1;
                    obj = MayaAccessibilityService.N(mayaAccessibilityService2, c8065vP1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                bArr = (byte[]) obj;
                if (bArr != null) {
                    return null;
                }
                return Base64.encodeToString(bArr, 2);
            }
        }
        c8065vP1 = new C8065vP1(this, cs);
        Object obj2 = c8065vP1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c8065vP1.S;
        if (i != 0) {
        }
        bArr = (byte[]) obj2;
        if (bArr != null) {
        }
    }
}
