package defpackage;

import java.util.Locale;

/* renamed from: Qb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1671Qb1 {
    public int a;
    public int b;
    public volatile int c;

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(String str, String str2, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0) {
        C0883Im0 a;
        String str3;
        int i;
        String str4;
        String str5;
        String str6;
        synchronized (this) {
            int i2 = this.a + 1;
            C1671Qb1 c1671Qb1 = AbstractC1775Rb1.a;
            a = AbstractC1775Rb1.a(str, i2 - this.b, str2);
            if (z) {
                this.a = i2;
                if (a.a == 2) {
                    this.b = i2;
                }
            }
        }
        if (a.a == 1) {
            return null;
        }
        int i3 = this.c;
        int C = AbstractC8195vw.C(a.a);
        if (C != 0) {
            if (C == 1) {
                C6909qm2 c6909qm2 = C6909qm2.a;
                if (i3 == 1) {
                    str5 = "haha";
                } else if (i3 == 2) {
                    str5 = "हाहा";
                } else if (i3 == 3) {
                    str5 = "[laugh]";
                } else {
                    if (i3 != 4) {
                        throw null;
                    }
                    str5 = "[laughs softly]";
                }
                str3 = C6909qm2.c("moodLaughBack", new C1727Qp1("laugh", str5));
            } else if (C == 2) {
                C6909qm2 c6909qm22 = C6909qm2.a;
                str3 = C6909qm2.c("moodLaughHold", new C1727Qp1[0]);
            } else {
                if (C != 3) {
                    throw new RuntimeException();
                }
                C6909qm2 c6909qm23 = C6909qm2.a;
                str3 = C6909qm2.c("moodGentle", new C1727Qp1[0]);
                if (str3 != null) {
                    if (i3 == 1 || i3 == 2) {
                        str6 = null;
                    } else if (i3 == 3) {
                        str6 = "[calm]";
                    } else {
                        if (i3 != 4) {
                            throw null;
                        }
                        str6 = "[softly]";
                    }
                    String c = str6 != null ? C6909qm2.c("moodGentleTag", new C1727Qp1("tag", str6)) : null;
                    if (c != null) {
                        str3 = AbstractC3830eU.j(str3, "\n", c);
                    }
                }
            }
            if (z && interfaceC0543Ff0 != null) {
                i = a.a;
                if (i != 1) {
                    str4 = "NONE";
                } else if (i == 2) {
                    str4 = "LAUGH";
                } else if (i == 3) {
                    str4 = "HOLD";
                } else {
                    if (i != 4) {
                        throw null;
                    }
                    str4 = "GENTLE";
                }
                Locale locale = Locale.ROOT;
                String lowerCase = str4.toLowerCase(locale);
                String str7 = a.b;
                String lowerCase2 = AT0.n(this.c).toLowerCase(locale);
                boolean z2 = str3 != null;
                StringBuilder o = AbstractC8195vw.o("MOOD tone=", lowerCase, " why=", str7, " voice=");
                o.append(lowerCase2);
                o.append(" bundle=");
                o.append(z2);
                interfaceC0543Ff0.l(o.toString());
            }
            return str3;
        }
        str3 = null;
        if (z) {
            i = a.a;
            if (i != 1) {
            }
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = str4.toLowerCase(locale2);
            String str72 = a.b;
            String lowerCase22 = AT0.n(this.c).toLowerCase(locale2);
            if (str3 != null) {
            }
            StringBuilder o2 = AbstractC8195vw.o("MOOD tone=", lowerCase3, " why=", str72, " voice=");
            o2.append(lowerCase22);
            o2.append(" bundle=");
            o2.append(z2);
            interfaceC0543Ff0.l(o2.toString());
        }
        return str3;
    }
}
