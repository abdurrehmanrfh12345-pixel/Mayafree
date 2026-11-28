package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* renamed from: tg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7634tg2 {
    public final double a;
    public final Double b;
    public final Double c;
    public final Double d;
    public final Double e;
    public final PO0 f;
    public final C3409co g;
    public final Double h;
    public final Double i;
    public final Double j;
    public final Double k;
    public final Double l;
    public final Double m;
    public final Double n;
    public final Double o;
    public final Double p;
    public final Double q;
    public final Double r;
    public final EnumC3666dp2 s;
    public final int t;

    public C7634tg2(double d, Double d2, Double d3, Double d4, Double d5, PO0 po0, C3409co c3409co, Double d6, Double d7, Double d8, Double d9, Double d10, Double d11, Double d12, Double d13, Double d14, Double d15, Double d16, EnumC3666dp2 enumC3666dp2, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = po0;
        this.g = c3409co;
        this.h = d6;
        this.i = d7;
        this.j = d8;
        this.k = d9;
        this.l = d10;
        this.m = d11;
        this.n = d12;
        this.o = d13;
        this.p = d14;
        this.q = d15;
        this.r = d16;
        this.s = enumC3666dp2;
        this.t = i;
    }

    public static String a(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static double b(double d, double d2) {
        if (d2 == 0.0d) {
            return 0.0d;
        }
        return ((d - d2) / d2) * 100.0d;
    }

    public static String d(double d) {
        return AbstractC3830eU.j(d >= 0.0d ? "+" : "", (Double.isNaN(d) || Double.isInfinite(d)) ? "?" : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1)), "%");
    }

    public final String c() {
        Double d;
        String g;
        String str;
        String str2;
        StringBuilder sb = new StringBuilder();
        double d2 = this.a;
        sb.append("last close: ".concat(a(d2)));
        sb.append('\n');
        StringBuilder g2 = AbstractC8232w42.g("trend: ", this.s.N, " (from ");
        g2.append(this.t);
        g2.append(" bars)");
        sb.append(g2.toString());
        sb.append('\n');
        Double d3 = this.b;
        if (d3 != null) {
            double doubleValue = d3.doubleValue();
            sb.append(AT0.i("SMA20: ", a(doubleValue), " (price is ", d(b(d2, doubleValue)), " vs it)"));
            sb.append('\n');
        }
        Double d4 = this.c;
        if (d4 != null) {
            double doubleValue2 = d4.doubleValue();
            sb.append(AT0.i("SMA50: ", a(doubleValue2), " (price is ", d(b(d2, doubleValue2)), " vs it)"));
            sb.append('\n');
        }
        Double d5 = this.d;
        if (d5 != null) {
            double doubleValue3 = d5.doubleValue();
            sb.append(AT0.i("SMA200: ", a(doubleValue3), " (price is ", d(b(d2, doubleValue3)), " vs it)"));
            sb.append('\n');
        }
        Double d6 = this.e;
        if (d6 != null) {
            double doubleValue4 = d6.doubleValue();
            String str3 = doubleValue4 >= 70.0d ? "overbought zone" : doubleValue4 <= 30.0d ? "oversold zone" : "neutral zone";
            sb.append("RSI(14): " + a(doubleValue4) + " — " + str3);
            sb.append('\n');
        }
        String str4 = "";
        PO0 po0 = this.f;
        if (po0 != null) {
            Double d7 = po0.c;
            String str5 = d7 == null ? "" : d7.doubleValue() > 0.0d ? ", MACD above signal (bullish cross)" : ", MACD below signal (bearish cross)";
            String a = a(po0.a);
            Double d8 = po0.b;
            if (d8 == null || (str2 = ", signal ".concat(a(d8.doubleValue()))) == null) {
                str2 = "";
            }
            sb.append("MACD: line " + a + str2 + str5);
            sb.append('\n');
        }
        C3409co c3409co = this.g;
        if (c3409co != null) {
            String a2 = a(c3409co.a);
            String a3 = a(c3409co.b);
            String a4 = a(c3409co.c);
            StringBuilder o = AbstractC8195vw.o("Bollinger(20,2): ", a2, " / ", a3, " / ");
            o.append(a4);
            sb.append(o.toString());
            sb.append('\n');
        }
        Double d9 = this.h;
        if (d9 != null) {
            String a5 = a(d9.doubleValue());
            Double d10 = this.i;
            if (d10 == null || (str = AbstractC1815Rl1.g(" (", a(d10.doubleValue()), "% of price)")) == null) {
                str = "";
            }
            sb.append("ATR(14): " + a5 + str);
            sb.append('\n');
        }
        Double d11 = this.j;
        if (d11 != null && (d = this.k) != null) {
            String a6 = a(d.doubleValue());
            String a7 = a(d11.doubleValue());
            Double d12 = this.l;
            if (d12 != null && (g = AbstractC1815Rl1.g(" — price sits at ", a(d12.doubleValue()), "% of that range")) != null) {
                str4 = g;
            }
            sb.append(AT0.i("52-week range: ", a6, " to ", a7, str4));
            sb.append('\n');
        }
        Double d13 = this.m;
        if (d13 != null) {
            sb.append("1-week change: " + d(d13.doubleValue()));
            sb.append('\n');
        }
        Double d14 = this.n;
        if (d14 != null) {
            sb.append("1-month change: " + d(d14.doubleValue()));
            sb.append('\n');
        }
        Double d15 = this.o;
        if (d15 != null) {
            sb.append("3-month change: " + d(d15.doubleValue()));
            sb.append('\n');
        }
        Double d16 = this.p;
        if (d16 != null) {
            sb.append("nearest support (recent swing low): ".concat(a(d16.doubleValue())));
            sb.append('\n');
        }
        Double d17 = this.q;
        if (d17 != null) {
            sb.append("nearest resistance (recent swing high): ".concat(a(d17.doubleValue())));
            sb.append('\n');
        }
        Double d18 = this.r;
        if (d18 != null) {
            double doubleValue5 = d18.doubleValue();
            String str6 = doubleValue5 >= 2.0d ? "unusually heavy" : doubleValue5 >= 1.3d ? "above average" : doubleValue5 <= 0.6d ? "thin" : "normal";
            sb.append("volume vs 20-bar average: " + a(doubleValue5) + "x — " + str6);
            sb.append('\n');
        }
        return AbstractC4244g8.l(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7634tg2)) {
            return false;
        }
        C7634tg2 c7634tg2 = (C7634tg2) obj;
        return Double.compare(this.a, c7634tg2.a) == 0 && TX2.b(this.b, c7634tg2.b) && TX2.b(this.c, c7634tg2.c) && TX2.b(this.d, c7634tg2.d) && TX2.b(this.e, c7634tg2.e) && TX2.b(this.f, c7634tg2.f) && TX2.b(this.g, c7634tg2.g) && TX2.b(this.h, c7634tg2.h) && TX2.b(this.i, c7634tg2.i) && TX2.b(this.j, c7634tg2.j) && TX2.b(this.k, c7634tg2.k) && TX2.b(this.l, c7634tg2.l) && TX2.b(this.m, c7634tg2.m) && TX2.b(this.n, c7634tg2.n) && TX2.b(this.o, c7634tg2.o) && TX2.b(this.p, c7634tg2.p) && TX2.b(this.q, c7634tg2.q) && TX2.b(this.r, c7634tg2.r) && this.s == c7634tg2.s && this.t == c7634tg2.t;
    }

    public final int hashCode() {
        int hashCode = Double.hashCode(this.a) * 31;
        Double d = this.b;
        int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int hashCode3 = (hashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.d;
        int hashCode4 = (hashCode3 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Double d4 = this.e;
        int hashCode5 = (hashCode4 + (d4 == null ? 0 : d4.hashCode())) * 31;
        PO0 po0 = this.f;
        int hashCode6 = (hashCode5 + (po0 == null ? 0 : po0.hashCode())) * 31;
        C3409co c3409co = this.g;
        int hashCode7 = (hashCode6 + (c3409co == null ? 0 : c3409co.hashCode())) * 31;
        Double d5 = this.h;
        int hashCode8 = (hashCode7 + (d5 == null ? 0 : d5.hashCode())) * 31;
        Double d6 = this.i;
        int hashCode9 = (hashCode8 + (d6 == null ? 0 : d6.hashCode())) * 31;
        Double d7 = this.j;
        int hashCode10 = (hashCode9 + (d7 == null ? 0 : d7.hashCode())) * 31;
        Double d8 = this.k;
        int hashCode11 = (hashCode10 + (d8 == null ? 0 : d8.hashCode())) * 31;
        Double d9 = this.l;
        int hashCode12 = (hashCode11 + (d9 == null ? 0 : d9.hashCode())) * 31;
        Double d10 = this.m;
        int hashCode13 = (hashCode12 + (d10 == null ? 0 : d10.hashCode())) * 31;
        Double d11 = this.n;
        int hashCode14 = (hashCode13 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Double d12 = this.o;
        int hashCode15 = (hashCode14 + (d12 == null ? 0 : d12.hashCode())) * 31;
        Double d13 = this.p;
        int hashCode16 = (hashCode15 + (d13 == null ? 0 : d13.hashCode())) * 31;
        Double d14 = this.q;
        int hashCode17 = (hashCode16 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.r;
        return Integer.hashCode(this.t) + ((this.s.hashCode() + ((hashCode17 + (d15 != null ? d15.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TechRead(last=");
        sb.append(this.a);
        sb.append(", sma20=");
        sb.append(this.b);
        sb.append(", sma50=");
        sb.append(this.c);
        sb.append(", sma200=");
        sb.append(this.d);
        sb.append(", rsi14=");
        sb.append(this.e);
        sb.append(", macd=");
        sb.append(this.f);
        sb.append(", bands=");
        sb.append(this.g);
        sb.append(", atr14=");
        sb.append(this.h);
        sb.append(", atrPct=");
        sb.append(this.i);
        sb.append(", high52=");
        sb.append(this.j);
        sb.append(", low52=");
        sb.append(this.k);
        sb.append(", rangePos=");
        sb.append(this.l);
        sb.append(", chg1w=");
        sb.append(this.m);
        sb.append(", chg1m=");
        sb.append(this.n);
        sb.append(", chg3m=");
        sb.append(this.o);
        sb.append(", support=");
        sb.append(this.p);
        sb.append(", resistance=");
        sb.append(this.q);
        sb.append(", volumeVsAvg=");
        sb.append(this.r);
        sb.append(", trend=");
        sb.append(this.s);
        sb.append(", bars=");
        return AbstractC5894mj.m(sb, this.t, ")");
    }
}
