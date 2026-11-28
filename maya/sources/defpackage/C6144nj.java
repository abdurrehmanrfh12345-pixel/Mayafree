package defpackage;

/* renamed from: nj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6144nj {
    public final /* synthetic */ int a;
    public final StringBuilder b;
    public boolean c;

    public C6144nj(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new StringBuilder();
                return;
            case 2:
                this.b = new StringBuilder();
                return;
            default:
                this.b = new StringBuilder();
                return;
        }
    }

    public final String a(String str) {
        Object next;
        CharSequence charSequence;
        StringBuilder sb = this.b;
        switch (this.a) {
            case 0:
                StringBuilder sb2 = new StringBuilder(str.length());
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (sb.length() != 0) {
                        sb.append(charAt);
                        int length2 = sb.length();
                        if (length2 == 2 && !AbstractC6644pj.d(charAt)) {
                            sb2.append((CharSequence) sb);
                            sb.setLength(0);
                        } else if (charAt == ']') {
                            if (length2 < 4) {
                                sb2.append((CharSequence) sb);
                            } else {
                                this.c = true;
                            }
                            sb.setLength(0);
                        } else if (!AbstractC6644pj.c(charAt) || length2 >= 48) {
                            sb2.append((CharSequence) sb);
                            sb.setLength(0);
                        }
                    } else if (charAt == '[') {
                        sb.append(charAt);
                    } else if (this.c && charAt == ' ') {
                        this.c = false;
                    } else {
                        this.c = false;
                        sb2.append(charAt);
                    }
                }
                return sb2.toString();
            case 1:
                StringBuilder sb3 = new StringBuilder(str.length());
                int length3 = str.length();
                for (int i2 = 0; i2 < length3; i2++) {
                    char charAt2 = str.charAt(i2);
                    if (sb.length() != 0) {
                        sb.append(charAt2);
                        if (charAt2 == ']') {
                            if (sb.length() < 4) {
                                sb3.append((CharSequence) sb);
                            } else {
                                this.c = true;
                            }
                            sb.setLength(0);
                        } else if ((('a' > charAt2 || charAt2 >= '{') && (('A' > charAt2 || charAt2 >= '[') && charAt2 != '_')) || sb.length() > 26) {
                            sb3.append((CharSequence) sb);
                            sb.setLength(0);
                        }
                    } else if (charAt2 == '[') {
                        sb.append(charAt2);
                    } else if (this.c && charAt2 == ' ') {
                        this.c = false;
                    } else {
                        this.c = false;
                        sb3.append(charAt2);
                    }
                }
                return sb3.toString();
            default:
                if (this.c) {
                    int length4 = str.length();
                    int i3 = 0;
                    while (true) {
                        if (i3 < length4) {
                            char charAt3 = str.charAt(i3);
                            if (Character.isDigit(charAt3) || charAt3 == '.') {
                                i3++;
                            } else {
                                charSequence = str.subSequence(i3, str.length());
                            }
                        } else {
                            charSequence = "";
                        }
                    }
                    str = charSequence.toString();
                    if (str.length() == 0) {
                        return "";
                    }
                    this.c = false;
                }
                sb.append(str);
                String sb4 = sb.toString();
                C6534pH1 c6534pH1 = TG0.a;
                if (AbstractC1564Pa2.x(sb4, "string=\"", false) || AbstractC1564Pa2.x(sb4, "DSML", false)) {
                    C6534pH1 c6534pH12 = TG0.b;
                    C6534pH1 c6534pH13 = TG0.a;
                    C1486Oh0 c1486Oh0 = new C1486Oh0(C6534pH1.c(c6534pH12, c6534pH13.g(sb4, "")));
                    if (c1486Oh0.hasNext()) {
                        next = c1486Oh0.next();
                        while (c1486Oh0.hasNext()) {
                            next = c1486Oh0.next();
                        }
                    } else {
                        next = null;
                    }
                    C3577dT0 c3577dT0 = (C3577dT0) next;
                    this.c = c3577dT0 != null && c3577dT0.b().O == c6534pH13.g(sb4, "").length() - 1;
                }
                String a = TG0.a(sb4);
                int length5 = a.length() - 64;
                if (length5 < 0) {
                    length5 = 0;
                }
                int length6 = a.length();
                int i4 = length5;
                while (true) {
                    if (i4 >= length6) {
                        i4 = -1;
                    } else {
                        char charAt4 = a.charAt(i4);
                        if (charAt4 != '\"' && charAt4 != '<') {
                            i4++;
                        }
                    }
                }
                if (i4 < 0) {
                    length5 = a.length();
                } else {
                    int i5 = i4 - 24;
                    if (i5 >= length5) {
                        length5 = i5;
                    }
                    if (length5 < 0) {
                        length5 = 0;
                    }
                }
                sb.setLength(0);
                sb.append((CharSequence) a, length5, a.length());
                return a.substring(0, length5);
        }
    }

    public String b() {
        switch (this.a) {
            case 0:
                StringBuilder sb = this.b;
                String sb2 = sb.toString();
                sb.setLength(0);
                this.c = false;
                return sb2;
            default:
                StringBuilder sb3 = this.b;
                String sb4 = sb3.toString();
                sb3.setLength(0);
                this.c = false;
                return sb4;
        }
    }
}
